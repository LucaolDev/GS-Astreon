package Lucas_557945.Astraeon.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class SateliteDTO {

    @NotBlank
    @Size(max = 100)
    private String nome;

    @NotBlank
    private String status;

    @Positive
    private Double altitude;

    @NotBlank
    private String tipo;

    @PastOrPresent
    private LocalDate dataLancamento;
}