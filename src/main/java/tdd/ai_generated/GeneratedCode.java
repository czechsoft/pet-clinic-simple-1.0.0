
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment; 
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;  // Import AppointmentRepository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class GeneratedCode {

    private final AppointmentRepository appointmentRepository;

    @Autowired
    public GeneratedCode(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public String getAppointmentsForToday() {
        Iterable<Appointment> appointments = appointmentRepository.findAll();
        StringBuilder result = new StringBuilder();
        int i = 1;
        for (Appointment appointment : appointments) {
            if (appointment.getDate().isEqual(LocalDate.now())) {
                result.append("Appointment ").append(i).append("\n");
                i++;
            }
        }
        return result.toString();
    }
}


