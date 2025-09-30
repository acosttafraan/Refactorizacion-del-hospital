package org.jcr;

import org.jcr.entidades.*;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // Crear entidades con Lombok Builder
        Departamento cardiologia = new Departamento("Cardiología");
        EspecialidadMedica especialidad = new EspecialidadMedica("Cardiología");
        Matricula matricula = new Matricula("MAT-12345");

        Medico medico = Medico.builder()
                .nombre("Juan")
                .apellido("Pérez")
                .dni("12345678")
                .edad(45)
                .especialidad(especialidad)
                .matricula(matricula)
                .build();

        TipoSangre tipoSangre = TipoSangre.O_POSITIVO;
        HistoriaClinica historia = new HistoriaClinica("Paciente con antecedentes cardíacos");

        Paciente paciente = Paciente.builder()
                .nombre("María")
                .apellido("Gómez")
                .dni("87654321")
                .edad(30)
                .tipoSangre(tipoSangre)
                .historiaClinica(historia)
                .build();

        Sala sala = new Sala("101", cardiologia);
        Hospital hospital = new Hospital("Hospital Central", cardiologia);

        // Crear una cita
        Cita cita = new Cita(paciente, medico, LocalDateTime.now().plusDays(1), EstadoCita.PROGRAMADA);

        // Usar servicio de citas
        CitaManager manager = new CitaManager();
        Citaservice service = new Citaservice(manager);

        service.agendarCita(cita);

        // Imprimir resultados
        System.out.println("Hospital: " + hospital.getNombre());
        System.out.println("Sala: " + sala.getNumero() + " - " + sala.getDepartamento().getNombre());
        System.out.println("Médico: " + medico.getNombre() + " " + medico.getApellido() + " - " + medico.getEspecialidad().getNombre());
        System.out.println("Paciente: " + paciente.getNombre() + " " + paciente.getApellido() + " - Tipo de sangre: " + paciente.getTipoSangre());
        System.out.println("Citas registradas: ");
        service.listarCitas().forEach(System.out::println);
    }
}
