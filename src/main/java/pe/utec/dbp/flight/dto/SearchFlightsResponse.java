
package pe.utec.dbp.flight.dto;

import java.util.List;

public class SearchFlightsResponse {
    private List<FlightResponse> items;
    public SearchFlightsResponse(List<FlightResponse> items){this.items=items;}
    public List<FlightResponse> getItems(){return items;}
}
