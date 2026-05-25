package ra.edu.ex4.model;

import java.util.HashMap;
import java.util.Map;
import lombok.Data;

@Data
public class ErrorResponse {

    private Map<String, Object> body = new HashMap<>();

    public ErrorResponse() {
    }

    public ErrorResponse with(String key, Object value) {
        this.body.put(key, value);
        return this;
    }

}

