
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.model.Pet;
import io.github.jpanachida.genai.fortesting.petclinic.model.Vet;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

class GeneratedUnitTest {

    @Test
    void testGetAppointmentsForToday_AppointmentsForToday() {
        // Arrange
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        GeneratedCode generatedCode = new GeneratedCode(appointmentRepository);
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(new Pet("Pet"), new Vet("vet"), LocalDate.now(), LocalTime.of(11, 0))); // Today's appointment
        appointments.add(new Appointment(new Pet("Pet"), new Vet("vet"), LocalDate.now().plusDays(1), LocalTime.of(13, 30))); // Tomorrow's appointment
        Mockito.when(appointmentRepository.findAll()).thenReturn(appointments);
        // Act
        String result = generatedCode.getAppointmentsForToday();
        // Assert
        assertEquals("Pet: Pet, Vet: vet, Time: 11:00", result);
    }

    @Test
    void testGetAppointmentsForToday_MultipleAppointmentsForToday() {
        // Arrange
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        GeneratedCode generatedCode = new GeneratedCode(appointmentRepository);
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(new Pet("Pet"), new Vet("vet"), LocalDate.now(), LocalTime.of(11, 0))); // Today's appointment
        appointments.add(new Appointment(new Pet("Pet"), new Vet("vet"), LocalDate.now(), LocalTime.of(13, 30))); // Another today's appointment
        Mockito.when(appointmentRepository.findAll()).thenReturn(appointments);
        // Act
        String result = generatedCode.getAppointmentsForToday();
        // Assert
        assertEquals("Pet: Pet, Vet: vet, Time: 11:00\nPet: Pet, Vet: vet, Time: 13:30", result);
    }

    @Test
    void testGetAppointmentsForToday_EmptyRepository() {
        // Arrange
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        GeneratedCode generatedCode = new GeneratedCode(appointmentRepository);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of());
        // Act
        String result = generatedCode.getAppointmentsForToday();
        // Assert
        assertEquals("", result);
    }

    @Test
    void testGetAppointmentsForToday_NullRepository() {
        // Arrange
        GeneratedCode generatedCode = new GeneratedCode(null);
        // Act & Assert
        assertThrows(NullPointerException.class, () -> generatedCode.getAppointmentsForToday());
    }
}


