
package pe.utec.dbp.flight;

import pe.utec.dbp.flight.dto.CreateFlightRequest;
import pe.utec.dbp.flight.dto.FlightResponse;
import pe.utec.dbp.flight.dto.SearchFlightsResponse;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.util.List;

@Service
public class FlightService {
    private final FlightRepo repo;
    public FlightService(FlightRepo repo) { this.repo = repo; }

    public FlightResponse create(CreateFlightRequest req) {
        if (!req.getEstArrivalTime().isAfter(req.getEstDepartureTime()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La llegada debe ser posterior a la salida");
        var e = new Flight();
        e.setAirlineName(req.getAirlineName().trim());
        e.setFlightNumber(req.getFlightNumber().trim());
        e.setEstDepartureTime(req.getEstDepartureTime());
        e.setEstArrivalTime(req.getEstArrivalTime());
        e.setAvailableSeats(req.getAvailableSeats());
        repo.save(e);
        return FlightResponse.from(e);
    }

    public List<FlightResponse> createMany(List<CreateFlightRequest> inputs) {
        return inputs.stream().map(this::create).toList();
    }

    public SearchFlightsResponse search(String flightNumberLike, String airlineNameLike, Instant depFrom, Instant depTo) {
        Specification<Flight> spec = Specification.where(null);
        if (flightNumberLike != null && !flightNumberLike.isBlank()) {
            String v = "%" + flightNumberLike.trim().toUpperCase() + "%";
            spec = spec.and((root, q, cb) -> cb.like(cb.upper(root.get("flightNumber")), v));
        }
        if (airlineNameLike != null && !airlineNameLike.isBlank()) {
            String v = "%" + airlineNameLike.trim().toUpperCase() + "%";
            spec = spec.and((root, q, cb) -> cb.like(cb.upper(root.get("airlineName")), v));
        }
        if (depFrom != null) spec = spec.and((root, q, cb) -> cb.greaterThanOrEqualTo(root.get("estDepartureTime"), depFrom));
        if (depTo != null)   spec = spec.and((root, q, cb) -> cb.lessThanOrEqualTo(root.get("estDepartureTime"), depTo));
        var list = repo.findAll(spec).stream().map(FlightResponse::from).toList();
        return new SearchFlightsResponse(list);
    }
}
