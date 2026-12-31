import org.junit.jupiter.api.Test;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ValidationRegressionTest {
    @Test
    void acceptsTaskFieldsAtMaximumLength() {
        Task task = new Task("1".repeat(10), "N".repeat(20), "D".repeat(50));
        assertEquals(10, task.getTaskID().length());
        assertEquals(20, task.getName().length());
        assertEquals(50, task.getDescription().length());
    }

    @Test
    void failedTaskUpdateLeavesOriginalValuesUnchanged() {
        TaskService service = new TaskService();
        service.addTask(new Task("1", "Original", "Original description"));
        assertThrows(IllegalArgumentException.class,
                     () -> service.updateTask("1", "New name", "D".repeat(51)));
        assertEquals("Original", service.getTask("1").getName());
        assertEquals("Original description", service.getTask("1").getDescription());
    }

    @Test
    void acceptsContactFieldsAtMaximumLength() {
        Contact contact = new Contact("1".repeat(10), "A".repeat(10),
                                      "B".repeat(10), "0123456789", "C".repeat(30));
        assertEquals(10, contact.getContactID().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals("0123456789", contact.getPhoneNumber());
        assertEquals(30, contact.getAddress().length());
    }

    @Test
    void rejectsPhoneThatContainsLetters() {
        assertThrows(IllegalArgumentException.class,
                     () -> new Contact("1", "John", "Doe", "123456789A", "123 Main St"));
    }

    @Test
    void failedContactUpdateLeavesOriginalValuesUnchanged() {
        ContactService service = new ContactService();
        service.addContact(new Contact("1", "John", "Doe", "0123456789", "123 Main St"));
        assertThrows(IllegalArgumentException.class,
                     () -> service.updateContact("1", "Jane", "Smith", "0123456789", "X".repeat(31)));
        assertEquals("John", service.getContact("1").getFirstName());
        assertEquals("Doe", service.getContact("1").getLastName());
        assertEquals("123 Main St", service.getContact("1").getAddress());
    }

    @Test
    void appointmentDateCannotBeMutatedFromOutside() {
        Date date = new Date(System.currentTimeMillis() + 86400000);
        long expected = date.getTime();
        Appointment appointment = new Appointment("1", date, "Meeting");
        date.setTime(0);
        appointment.getAppointmentDate().setTime(0);
        assertEquals(expected, appointment.getAppointmentDate().getTime());
    }

    @Test
    void acceptsAppointmentDescriptionAtMaximumLength() {
        Appointment appointment = new Appointment("1".repeat(10),
            new Date(System.currentTimeMillis() + 86400000), "D".repeat(50));
        assertEquals(10, appointment.getAppointmentID().length());
        assertEquals(50, appointment.getDescription().length());
    }
}
