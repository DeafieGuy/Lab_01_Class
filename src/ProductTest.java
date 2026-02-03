// java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    private Product p;

    @BeforeEach
    public void setUp() {
        p = new Product("000001", "Pipeweed", "Long Bottom Leaf", 600.0);
    }

    @Test
    public void testGettersAndToCSV() {
        assertEquals("000001", p.getID());
        assertEquals("Pipeweed", p.getName());
        assertEquals("Long Bottom Leaf", p.getDescription());
        assertEquals(600.0, p.getCost(), 0.0001);
        assertEquals("000001, Pipeweed, Long Bottom Leaf, 600.0", p.toCSV());
    }

    @Test
    public void testToJSONContainsFields() {
        String json = p.toJSON();
        assertTrue(json.contains("\"id\":\"000001\""));
        assertTrue(json.contains("\"cost\":600.0"));
    }

    @Test
    public void testToXMLContainsTags() {
        String xml = p.toXML();
        assertTrue(xml.contains("<name>Pipeweed</name>"));
    }

    @Test
    public void testSettersValidation() {
        assertThrows(IllegalArgumentException.class, () -> p.setCost(-1.0));
        assertThrows(IllegalArgumentException.class, () -> p.setName(""));
        // ID is immutable; validate via constructor instead of non-existent setter
        assertThrows(IllegalArgumentException.class, () -> new Product("", "Pipeweed", "Long Bottom Leaf", 600.0));
    }

    @Test
    public void testEqualsAndHashCode() {
        Product other = new Product("000001", "Pipeweed", "Long Bottom Leaf", 600.0);
        assertEquals(p, other);
        assertEquals(p.hashCode(), other.hashCode());
    }
}