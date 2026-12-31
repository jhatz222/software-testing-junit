import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private Map<String, Contact> contacts;

    public ContactService() {
        this.contacts = new HashMap<>();
    }

    public boolean addContact(Contact contact) {
        if (contacts.containsKey(contact.getContactID())) {
            return false;
        }
        contacts.put(contact.getContactID(), contact);
        return true;
    }

    public boolean deleteContact(String contactID) {
        if (!contacts.containsKey(contactID)) {
            return false;
        }
        contacts.remove(contactID);
        return true;
    }

    public boolean updateContact(String contactID, String firstName, String lastName, String phoneNumber, String address) {
        if (!contacts.containsKey(contactID)) {
            return false;
        }
        // The constructor validates every field before the map is changed.
        Contact updatedContact = new Contact(contactID, firstName, lastName, phoneNumber, address);
        contacts.put(contactID, updatedContact);
        return true;
    }

    public Contact getContact(String contactID) {
        return contacts.get(contactID);
    }
}
