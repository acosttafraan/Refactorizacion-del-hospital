package org.jcr.entidades;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Medico extends Persona {
    private EspecialidadMedica especialidad;
    private Matricula matricula;
}
