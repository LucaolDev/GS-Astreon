package Lucas_557945.Astraeon.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_evento")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class EventoClimatico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo_evento", nullable = false, length = 100)
    private String tipoEvento;

    @Column(name = "severidade", nullable = false)
    private Integer severidade;

    @Column(name = "temperatura_mar", nullable = false)
    private Double temperaturaMar;

    @Column(name = "altura_ondas", nullable = false)
    private Double alturaOndas;

    @Column(name = "risco", nullable = false, length = 50)
    private String risco;

    @Column(name = "data_evento", nullable = false)
    private LocalDate dataEvento;

    @ManyToOne
    @JoinColumn(name = "satelite_id")
    private Satelite satelite;
}