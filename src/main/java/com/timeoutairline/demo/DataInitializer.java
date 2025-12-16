package com.timeoutairline.demo;

import com.timeoutairline.demo.model.*;
import com.timeoutairline.demo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AirportRepository airportRepo;
    private final PlaneRepository planeRepo;
    private final FlightRepository flightRepo;

    public DataInitializer(AirportRepository airportRepo, PlaneRepository planeRepo, FlightRepository flightRepo) {
        this.airportRepo = airportRepo;
        this.planeRepo = planeRepo;
        this.flightRepo = flightRepo;
    }

    @Override
    public void run(String... args) {
        Airport paris = new Airport();
        paris.setNameAirport("CDG");
        paris.setCityAirport("Paris");
        paris.setCountryAirport("France");
        airportRepo.save(paris);

        Airport london = new Airport();
        london.setNameAirport("LHR");
        london.setCityAirport("London");
        london.setCountryAirport("UK");
        airportRepo.save(london);

        Plane plane = new Plane();
        plane.setBrand("Boeing");
        plane.setModel("737");
        plane.setManufacturingYear(2020);
        planeRepo.save(plane);

        Flight flight = new Flight();
        flight.setFlightNumber("TA123");
        flight.setDepartureCity("Paris");
        flight.setArrivalCity("London");
        flight.setDepartureHour(LocalDateTime.now().plusDays(1));
        flight.setArrivalHour(LocalDateTime.now().plusDays(1).plusHours(2));
        flight.setDepartureAirport(paris);
        flight.setArrivalAirport(london);
        flight.setIdPlane(plane);
        flightRepo.save(flight);
    }
}