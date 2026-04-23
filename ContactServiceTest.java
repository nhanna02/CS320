
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    @Test
    void testAddAndDeleteContact() {
        ContactService service = new ContactService();
        Contact c = new Contact("1", "John", "Doe", "1234567890", "Address");

        service.addContact(c);
        service.deleteContact("1");
    }

    @Test
    void testDuplicateContact() {
        ContactService service = new ContactService();
        Contact c = new Contact("1", "John", "Doe", "1234567890", "Address");

        service.addContact(c);
        assertThrows(IllegalArgumentException.class, () -> service.addContact(c));
    }
}
