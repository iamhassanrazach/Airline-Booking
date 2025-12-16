package com.timeoutairline.demo.service;

import com.timeoutairline.demo.model.*;
import com.timeoutairline.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final FlightRepository flightRepository;
    private final ClientRepository clientRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final MilesRewardRepository milesRewardRepository;

    public List<Flight> searchFlights(String departureCity, String arrivalCity, LocalDate departureDate) {
        LocalDateTime start = departureDate.atStartOfDay();
        LocalDateTime end = departureDate.plusDays(1).atStartOfDay();
        return flightRepository.findByDepartureCityAndArrivalCityAndDepartureHourBetween(departureCity, arrivalCity,
                start, end);
    }

    public Booking bookFlight(String lastname, String firstname, String passportNumber, LocalDate birthdate,
            String flightNumber, String typeOfSeat) {

        Optional<Client> existingClient = clientRepository.findAll().stream()
                .filter(c -> c.getNumPassport().equals(passportNumber))
                .findFirst();

        Client client = existingClient.orElseGet(() -> {
            User user = new User();
            user.setFirstname(firstname);
            user.setLastname(lastname);
            user.setBirthdate(birthdate);
            user.setEmail(firstname + "." + lastname + "@example.com");
            user.setPhone("0000000000");
            user.setAddress("N/A");

            Client newClient = new Client();
            newClient.setNumPassport(passportNumber);
            return createClientWithUser(newClient, user);
        });

        Flight flight = flightRepository.findById(flightNumber)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        int available = getAvailableSeats(flight, typeOfSeat);
        if (available <= 0) {
            throw new RuntimeException("No available seats in " + typeOfSeat);
        }

        Booking booking = new Booking();
        booking.setIdFlight(flight);
        booking.setIdClient(client);
        booking.setTypeOfSeat(typeOfSeat);
        bookingRepository.save(booking);

        decrementSeat(flight, typeOfSeat);
        flightRepository.save(flight);

        MilesReward reward = new MilesReward();
        reward.setClient(client);
        reward.setFlight(flight);
        reward.setDate(LocalDate.now());
        milesRewardRepository.save(reward);

        int currentYear = Year.now().getValue();
        List<MilesReward> rewardsThisYear = milesRewardRepository.findByClientIdAndYear(client.getIdClient(),
                currentYear);
        if (rewardsThisYear.size() >= 3 && reward.getDiscountCode() == null) {
            reward.setDiscountCode(UUID.randomUUID().toString().substring(0, 8).toUpperCase());
            milesRewardRepository.save(reward);
        }

        return booking;
    }

    private Client createClientWithUser(Client client, User user) {
        User saved = userRepository.save(user);
        client.setIdClient(saved.getIdUser());
        client.setUser(saved);
        return clientRepository.save(client);
    }

    private int getAvailableSeats(Flight flight, String typeOfSeat) {
        return switch (typeOfSeat.toUpperCase()) {
            case "FIRST" -> flight.getAvailableFirst();
            case "PREMIUM" -> flight.getAvailablePremium();
            case "BUSINESS" -> flight.getAvailableBusiness();
            case "ECONOMY" -> flight.getAvailableEconomy();
            default -> 0;
        };
    }

    private void decrementSeat(Flight flight, String typeOfSeat) {
        switch (typeOfSeat.toUpperCase()) {
            case "FIRST" -> flight.setAvailableFirst(flight.getAvailableFirst() - 1);
            case "PREMIUM" -> flight.setAvailablePremium(flight.getAvailablePremium() - 1);
            case "BUSINESS" -> flight.setAvailableBusiness(flight.getAvailableBusiness() - 1);
            case "ECONOMY" -> flight.setAvailableEconomy(flight.getAvailableEconomy() - 1);
        }
    }
}