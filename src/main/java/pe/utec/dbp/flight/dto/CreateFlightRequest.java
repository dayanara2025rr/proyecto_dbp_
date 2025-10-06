
package pe.utec.dbp.flight.dto;

import jakarta.validation.constraints.*;
import java.time.Instant;

public class CreateFlightRequest {
    @NotBlank private String airlineName;
    @NotBlank @Pattern(regexp="^[A-Z]{2,3}\\d{3}$", message="Formato inválido. Ej: LA123 o LAT123")
    private String flightNumber;
    @NotNull @Future(message="La salida debe estar en el futuro") private Instant estDepartureTime;
    @NotNull @Future(message="La llegada debe estar en el futuro") private Instant estArrivalTime;
    @NotNull @Min(value=1, message="Debe ser > 0") private Integer availableSeats;

    public String getAirlineName(){return airlineName;} public void setAirlineName(String v){airlineName=v;}
    public String getFlightNumber(){return flightNumber;} public void setFlightNumber(String v){flightNumber=v;}
    public Instant getEstDepartureTime(){return estDepartureTime;} public void setEstDepartureTime(Instant v){estDepartureTime=v;}
    public Instant getEstArrivalTime(){return estArrivalTime;} public void setEstArrivalTime(Instant v){estArrivalTime=v;}
    public Integer getAvailableSeats(){return availableSeats;} public void setAvailableSeats(Integer v){availableSeats=v;}
}
