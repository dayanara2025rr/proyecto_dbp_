
package pe.utec.dbp.flight.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class CreateManyFlightsRequest {
    @NotEmpty private List<CreateFlightRequest> inputs;
    public List<CreateFlightRequest> getInputs(){return inputs;}
    public void setInputs(List<CreateFlightRequest> inputs){this.inputs=inputs;}
}
