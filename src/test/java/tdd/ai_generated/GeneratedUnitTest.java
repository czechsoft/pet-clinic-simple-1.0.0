
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GeneratedUnitTest {

    @Test
    void getAppointmentsForToday_EmptySchedule() {
        AppointmentRepository repository = mock(AppointmentRepository.class);
        GeneratedCode generatedCode = new GeneratedCode();
        when(repository.findAll()).thenReturn(Collections.emptyList());
        String appointments = generatedCode.getAppointmentsForToday(repository);
        assertEquals("", appointments);
    }

    @Test
    void getAppointmentsForToday_SingleAppointment() {
        AppointmentRepository repository = mock(AppointmentRepository.class);
        GeneratedCode generatedCode = new GeneratedCode();
        when(repository.findAll()).thenReturn(List.of(new Appointment(null, null, LocalDate.now(), LocalTime.NOON))); // Assuming "noon" is a valid appointment time
        String appointments = generatedCode.getAppointmentsForToday(repository);
        assertTrue(appointments.contains("Meeting with John")); //Assuming meeting with john is in the appointment details

    }

    @Test
    void getAppointmentsForToday_MultipleAppointments() {
        AppointmentRepository repository = mock(AppointmentRepository.class);
        GeneratedCode generatedCode = new GeneratedCode();
        when(repository.findAll()).thenReturn(List.of(
                new Appointment(null, null, LocalDate.now(), LocalTime.NOON),
                new Appointment(null, null, LocalDate.now(), LocalTime.of(9, 0))  // Assuming "early morning" is a valid appointment time
        ));
        String appointments = generatedCode.getAppointmentsForToday(repository);
        assertTrue(appointments.contains("Meeting with John\nMeeting with John\n"));

    }


    @Test
    void getAppointmentsForToday_RepositoryReturnsNull() {
        AppointmentRepository repository = mock(AppointmentRepository.class);
        when(repository.findAll()).thenReturn(null);
        GeneratedCode generatedCode = new GeneratedCode();
        assertThrows(NullPointerException.class, () -> generatedCode.getAppointmentsForToday(repository));
    }



}