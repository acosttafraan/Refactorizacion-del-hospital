package org.jcr.entidades;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cita {
    private Paciente paciente;
    private Medico medico;
    private LocalDateTime fechaHora;
    private EstadoCita estado;
}
