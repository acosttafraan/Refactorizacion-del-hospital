package org.jcr.entidades;

import java.util.List;

public class Citaservice {
    private final CitaManager manager;

    public Citaservice(CitaManager manager) {
        this.manager = manager;
    }

    public void agendarCita(Cita cita) {
        manager.agregarCita(cita);
    }

    public List<Cita> listarCitas() {
        return manager.getCitas();
    }
}
