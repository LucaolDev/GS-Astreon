package Lucas_557945.Astraeon.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "tb_satelite")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Satelite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "altitude", nullable = false)
    private Double altitude;

    @Column(name = "tipo", nullable = false, length = 100)
    private String tipo;

    @Column(name = "data_lancamento", nullable = false)
    private LocalDate dataLancamento;

    @OneToMany(mappedBy = "satelite")
    private List<EventoClimatico> eventos;
}