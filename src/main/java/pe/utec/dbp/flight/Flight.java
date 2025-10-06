
package pe.utec.dbp.flight;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "flights", indexes = {
        @Index(name = "idx_flight_number", columnList = "flightNumber"),
        @Index(name = "idx_departure_time", columnList = "estDepartureTime")
})
public class Flight {
    @Id
    private String id = UUID.randomUUID().toString();
    @Column(nullable=false) private String airlineName;
    @Column(nullable=false) private String flightNumber;
    @Column(nullable=false) private Instant estDepartureTime;
    @Column(nullable=false) private Instant estArrivalTime;
    @Column(nullable=false) private Integer availableSeats;
    @Column(nullable=false) private Instant createdAt = Instant.now();

    public String getId(){return id;} public String getAirlineName(){return airlineName;} public void setAirlineName(String v){airlineName=v;}
    public String getFlightNumber(){return flightNumber;} public void setFlightNumber(String v){flightNumber=v;}
    public Instant getEstDepartureTime(){return estDepartureTime;} public void setEstDepartureTime(Instant v){estDepartureTime=v;}
    public Instant getEstArrivalTime(){return estArrivalTime;} public void setEstArrivalTime(Instant v){estArrivalTime=v;}
    public Integer getAvailableSeats(){return availableSeats;} public void setAvailableSeats(Integer v){availableSeats=v;}
    public Instant getCreatedAt(){return createdAt;}
}
