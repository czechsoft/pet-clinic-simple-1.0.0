
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList; // Import ArrayList
import java.util.Collection;
import java.util.List;

@Service
public class GeneratedCode {

    private AppointmentRepository appointmentRepository;

    public GeneratedCode() {
    }

    @Autowired
    public void setAppointmentRepository(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public String getAppointmentsForToday() {
        List<Appointment> appointments = new ArrayList<>((Collection) appointmentRepository.findAll());
        List<String> appointmentStrings = new ArrayList<>();
        for (Appointment appointment : appointments) {
            if (appointment.getDate().isEqual(LocalDate.now())) {
                appointmentStrings.add("Appointment " + (appointments.indexOf(appointment) + 1));
            }
        }
        return String.join("\n", appointmentStrings);
    }
}


