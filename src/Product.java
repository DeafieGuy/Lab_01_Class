import java.util.Objects;

public class Product {

    private final String ID;     // immutable
    private String name;
    private String description;
    private double cost;

    public Product(String ID, String name, String description, double cost) {
        if (ID == null || ID.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (description == null) {
            description = "";
        }
        if (cost < 0) {
            throw new IllegalArgumentException("Cost cannot be negative");
        }
        this.ID = ID;
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public String getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getCost() {
        return cost;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = (description == null) ? "" : description;
    }

    public void setCost(double cost) {
        if (cost < 0) {
            throw new IllegalArgumentException("Cost cannot be negative");
        }
        this.cost = cost;
    }

    public String toCSV() {
        return String.format("%s, %s, %s, %s", ID, name, description, cost);
    }

    public String toJSON() {
        return "{"
                + "\"id\":\"" + escapeJson(ID) + "\","
                + "\"name\":\"" + escapeJson(name) + "\","
                + "\"description\":\"" + escapeJson(description) + "\","
                + "\"cost\":" + cost
                + "}";
    }

    public String toXML() {
        return "<product>"
                + "<id>" + escapeXml(ID) + "</id>"
                + "<name>" + escapeXml(name) + "</name>"
                + "<description>" + escapeXml(description) + "</description>"
                + "<cost>" + cost + "</cost>"
                + "</product>";
    }

    private String escapeJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String escapeXml(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    @Override
    public String toString() {
        return name + " (" + ID + ") - $" + cost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return Double.compare(product.cost, cost) == 0 &&
                ID.equals(product.ID) &&
                name.equals(product.name) &&
                description.equals(product.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ID, name, description, cost);
    }
}