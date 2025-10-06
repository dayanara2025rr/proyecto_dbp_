
package pe.utec.dbp.flight;

import pe.utec.dbp.flight.dto.CreateFlightRequest;
import pe.utec.dbp.flight.dto.CreateManyFlightsRequest;
import pe.utec.dbp.flight.dto.FlightResponse;
import pe.utec.dbp.flight.dto.SearchFlightsResponse;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {
    private final FlightService service;
    public FlightController(FlightService service) { this.service = service; }

    @PostMapping("/create")
    public ResponseEntity<FlightResponse> create(@Valid @RequestBody CreateFlightRequest req) {
        var res = service.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @PostMapping("/create-many")
    public ResponseEntity<List<FlightResponse>> createMany(@Valid @RequestBody CreateManyFlightsRequest req) {
        var res = service.createMany(req.getInputs());
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @GetMapping("/search")
    public SearchFlightsResponse search(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant estDepartureTimeFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant estDepartureTimeTo
    ) {
        return service.search(flightNumber, airlineName, estDepartureTimeFrom, estDepartureTimeTo);
    }
}
