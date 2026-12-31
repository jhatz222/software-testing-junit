import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Date;

public class AppointmentTest {

    @Test
    public void testValidAppointment() {
        Appointment appointment = new Appointment("1234567890", new Date(System.currentTimeMillis() + 100000), "This is a valid description");
        assertEquals("1234567890", appointment.getAppointmentID());
        assertNotNull(appointment.getAppointmentDate());
        assertEquals("This is a valid description", appointment.getDescription());
    }

    @Test
    public void testInvalidAppointmentID() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment(null, new Date(System.currentTimeMillis() + 100000), "Description");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345678901", new Date(System.currentTimeMillis() + 100000), "Description");
        });
    }

    @Test
    public void testInvalidAppointmentDate() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("123", null, "Description");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("123", new Date(System.currentTimeMillis() - 100000), "Description");
        });
    }

    @Test
    public void testInvalidDescription() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("123", new Date(System.currentTimeMillis() + 100000), null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("123", new Date(System.currentTimeMillis() + 100000), "This description is way too long and exceeds the fifty characters limit");
        });
    }
}
