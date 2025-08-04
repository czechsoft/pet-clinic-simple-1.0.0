
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GeneratedUnitTest {

    @Test
    void testGetAppointmentsForToday_EmptyRepository() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of());
        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);
        String appointmentsForToday = generatedCode.getAppointmentsForToday();
        assertEquals("", appointmentsForToday);
    }

    @Test
    void testGetAppointmentsForToday_MultipleAppointments() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(null, null, LocalDate.now(), LocalTime.of(10, 0)));
        appointments.add(new Appointment(null, null, LocalDate.now(), LocalTime.of(14, 30)));
        Mockito.when(appointmentRepository.findAll()).thenReturn(appointments);
        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);
        String appointmentsForToday = generatedCode.getAppointmentsForToday();
        assertEquals("Appointment 1\nAppointment 2", appointmentsForToday);
    }

    @Test
    void testGetAppointmentsForToday_NoAppointmentsScheduled() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of());
        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);
        String appointmentsForToday = generatedCode.getAppointmentsForToday();
        assertEquals("", appointmentsForToday);
    }

    @Test
    void testGetAppointmentsForToday_NullAppointmentRepository() {
        GeneratedCode generatedCode = new GeneratedCode();
        assertThrows(NullPointerException.class, () -> generatedCode.getAppointmentsForToday());
    }
}


