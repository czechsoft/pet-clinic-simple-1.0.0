
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.model.Pet;
import io.github.jpanachida.genai.fortesting.petclinic.model.Vet;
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
    void test_getAppointmentsForToday_EmptyAppointments() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of());
        GeneratedCode generatedCode = new GeneratedCode(appointmentRepository);
        String result = generatedCode.getAppointmentsForToday();
        assertEquals("", result);

    }

    @Test
    void test_getAppointmentsForToday_SingleAppointment() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(new Pet("Fido"), new Vet("Dr. Smith"), LocalDate.now(), LocalTime.of(10, 0)));
        Mockito.when(appointmentRepository.findAll()).thenReturn(appointments);
        GeneratedCode generatedCode = new GeneratedCode(appointmentRepository);
        String result = generatedCode.getAppointmentsForToday();
        assertEquals("Appointment 1\n", result);

    }

    @Test
    void test_getAppointmentsForToday_MultipleAppointments() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(new Pet("Fido"), new Vet("Dr. Smith"), LocalDate.now(), LocalTime.of(10, 0)));
        appointments.add(new Appointment(new Pet("Buddy"), new Vet("Dr. Jones"), LocalDate.now(), LocalTime.of(14, 30)));
        Mockito.when(appointmentRepository.findAll()).thenReturn(appointments);
        GeneratedCode generatedCode = new GeneratedCode(appointmentRepository);
        String result = generatedCode.getAppointmentsForToday();
        assertEquals("Appointment 1\nAppointment 2\n", result);

    }

    @Test
    void test_getAppointmentsForToday_NullRepository() {
        GeneratedCode generatedCode = new GeneratedCode(null); // No appointment repository set
        assertThrows(NullPointerException.class, () -> generatedCode.getAppointmentsForToday());
    }
}


