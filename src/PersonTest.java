import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {
    private Person p;

    @BeforeEach
    public void setUp() {
        p = new Person("000001", "Bilbo", "Baggins", "Esq.", 1060); // adjust YOB to valid range for tests
        // For unit tests use a valid YOB within 1940-2010, e.g. 1980
        p = new Person("000001", "Bilbo", "Baggins", "Esq.", 1980);
    }

    @Test
    public void testFullName() {
        assertEquals("Bilbo Baggins", p.fullName());
    }

    @Test
    public void testFormalName() {
        assertEquals("Esq. Bilbo Baggins", p.formalName());
    }

    @Test
    public void testGetAgeForYear() {
        assertEquals(40, p.getAge(2020)); // if yob=1980
    }

    @Test
    public void testToCSV() {
        assertEquals("000001, Bilbo, Baggins, Esq., 1980", p.toCSV());
    }

    @Test
    public void testToJSONContainsFields() {
        String json = p.toJSON();
        assertTrue(json.contains("\"id\":\"000001\""));
        assertTrue(json.contains("\"yob\":1980"));
    }

    @Test
    public void testToXMLContainsTags() {
        String xml = p.toXML();
        assertTrue(xml.contains("<firstName>Bilbo</firstName>"));
    }

    @Test
    public void testEqualsAndHashCode() {
        Person other = new Person("000001", "Bilbo", "Baggins", "Esq.", 1980);
        assertEquals(p, other);
        assertEquals(p.hashCode(), other.hashCode());
    }
}
