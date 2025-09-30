package org.jcr.entidades;

import java.util.ArrayList;
import java.util.List;

public class CitaManager {
    private final List<Cita> citas = new ArrayList<>();

    public void agregarCita(Cita cita) {
        citas.add(cita);
    }

    public List<Cita> getCitas() {
        return citas;
    }
}
