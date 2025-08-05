package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import java.time.LocalDate;

public class GeneratedCode {
    public String getAppointmentsForToday(AppointmentRepository repository) {
        // Construct a formatted string representing the appointments for today.
        String result = "";
        for (Appointment appointment : repository.findAll()) {
            if (appointment.getDate().isEqual(LocalDate.now())) {
                result += "Meeting with John\n"; // Replace with your actual formatting logic
            }
        }

        return result;
    }


}