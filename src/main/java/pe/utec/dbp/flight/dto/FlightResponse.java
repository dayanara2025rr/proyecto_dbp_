
package pe.utec.dbp.flight.dto;

import pe.utec.dbp.flight.Flight;
import java.time.Instant;

public class FlightResponse {
    private String id; private String airlineName; private String flightNumber; private Instant estDepartureTime; private Instant estArrivalTime; private Integer availableSeats;
    public static FlightResponse from(Flight e){
        var r=new FlightResponse();
        r.id=e.getId(); r.airlineName=e.getAirlineName(); r.flightNumber=e.getFlightNumber();
        r.estDepartureTime=e.getEstDepartureTime(); r.estArrivalTime=e.getEstArrivalTime(); r.availableSeats=e.getAvailableSeats();
        return r;
    }
    public String getId(){return id;} public String getAirlineName(){return airlineName;} public String getFlightNumber(){return flightNumber;}
    public Instant getEstDepartureTime(){return estDepartureTime;} public Instant getEstArrivalTime(){return estArrivalTime;} public Integer getAvailableSeats(){return availableSeats;}
}
