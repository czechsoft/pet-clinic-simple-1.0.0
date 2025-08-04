
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate; 

@Component
public class GeneratedCode {

    private final AppointmentRepository appointmentRepository;

    @Autowired
    public GeneratedCode(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public String getAppointmentsForToday() {
        List<Appointment> appointments = new ArrayList<>();
        for (Appointment appointment : appointmentRepository.findAll()) {
            if (appointment.getDate().equals(LocalDate.now())) {
                appointments.add(appointment);
            }
        }
        return  String.join("\n", appointments.stream()
                .map(appointment -> "Pet: " + appointment.getPet().getName()
                        + ", Vet: " + appointment.getVet().getName()
                        + ", Time: " + appointment.getTime())
                .toList());
    }
}
