package org.jcr.entidades;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Paciente extends Persona {
    private TipoSangre tipoSangre;
    private HistoriaClinica historiaClinica;
}
