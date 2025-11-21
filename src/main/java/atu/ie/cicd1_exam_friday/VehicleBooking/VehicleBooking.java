package atu.ie.cicd1_exam_friday.VehicleBooking;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class VehicleBooking {

    @NotBlank @Size(max=50)
    private String driverName;

    @Pattern(regexp = "[0-9]{2,3}-[A-Z]{1,2}-[0-9]{1,6}")
    private String regNumber;

    @NotBlank @Email
    private String email;

    @Min(1) @Max(8)
    private int passengers;
}
