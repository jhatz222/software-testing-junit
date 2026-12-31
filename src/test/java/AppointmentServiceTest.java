import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;

public class AppointmentServiceTest {
    private AppointmentService service;

    @BeforeEach
    public void setUp() {
        service = new AppointmentService();
    }

    @Test
    public void testAddAppointment() {
        Appointment appointment = new Appointment("123", new Date(System.currentTimeMillis() + 100000), "Description");
        service.addAppointment(appointment);
        assertEquals(appointment, service.getAppointment("123"));
    }

    @Test
    public void testAddDuplicateAppointment() {
        Appointment appointment = new Appointment("123", new Date(System.currentTimeMillis() + 100000), "Description");
        service.addAppointment(appointment);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(appointment);
        });
    }

    @Test
    public void testDeleteAppointment() {
        Appointment appointment = new Appointment("123", new Date(System.currentTimeMillis() + 100000), "Description");
        service.addAppointment(appointment);
        service.deleteAppointment("123");
        assertNull(service.getAppointment("123"));
    }

    @Test
    public void testDeleteNonExistentAppointment() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteAppointment("123");
        });
    }
}
