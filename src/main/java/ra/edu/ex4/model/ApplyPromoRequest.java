package ra.edu.ex4.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyPromoRequest {

    @NotNull
    private Long orderId;

    @NotNull
    private String promoCode;

}

