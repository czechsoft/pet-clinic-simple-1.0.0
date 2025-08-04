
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
        // Arrange
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of());

        // Act
        String result = generatedCode.getAppointmentsForToday();

        // Assert
        assertEquals("", result);
    }

    @Test
    void testGetAppointmentsForToday_AppointmentsForToday() {
        // Arrange
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);

        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(null, null, LocalDate.now(), LocalTime.of(10, 0))); // Today's appointment
        appointments.add(new Appointment(null, null, LocalDate.now().plusDays(1), LocalTime.of(14, 30))); // Tomorrow's appointment

        Mockito.when(appointmentRepository.findAll()).thenReturn(appointments);

        // Act
        String result = generatedCode.getAppointmentsForToday();

        // Assert
        assertEquals("Appointment 1\n", result);
    }

    @Test
    void testGetAppointmentsForToday_MultipleAppointmentsForToday() {
        // Arrange
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);

        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(null, null, LocalDate.now(), LocalTime.of(10, 0))); // Today's appointment
        appointments.add(new Appointment(null, null, LocalDate.now(), LocalTime.of(14, 30))); // Another today's appointment

        Mockito.when(appointmentRepository.findAll()).thenReturn(appointments);

        // Act
        String result = generatedCode.getAppointmentsForToday();

        // Assert
        assertEquals("Appointment 1\nAppointment 2\n", result);
    }

    @Test
    void testGetAppointmentsForToday_NullRepository() {
        // Arrange
        GeneratedCode generatedCode = new GeneratedCode();

        // Act & Assert
        assertThrows(NullPointerException.class, () -> generatedCode.getAppointmentsForToday());
    }
}


