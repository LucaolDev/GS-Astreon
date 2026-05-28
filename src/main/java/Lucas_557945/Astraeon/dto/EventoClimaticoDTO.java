package Lucas_557945.Astraeon.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class EventoClimaticoDTO {

    @NotBlank
    private String tipoEvento;

    @Min(1)
    @Max(10)
    private Integer severidade;

    @Positive
    private Double temperaturaMar;

    @Positive
    private Double alturaOndas;

    @PastOrPresent
    private LocalDate dataEvento;
}