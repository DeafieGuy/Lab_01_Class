import java.util.Objects;

public class Person {
    private final String id;
    private final String firstName;
    private final String lastName;
    private final String title;
    private final int yob;

    public Person(String id, String firstName, String lastName, String title, int yob) {
        if (id == null || firstName == null || lastName == null || title == null) {
            throw new IllegalArgumentException("Fields cannot be null");
        }
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.yob = yob;
    }

    public String fullName() {
        return firstName + " " + lastName;
    }

    public String formalName() {
        return title + " " + fullName();
    }

    public int getAge(int year) {
        return year - yob;
    }

    public String toCSV() {
        return String.format("%s, %s, %s, %s, %d", id, firstName, lastName, title, yob);
    }

    public String toJSON() {
        return String.format("{\"id\":\"%s\",\"firstName\":\"%s\",\"lastName\":\"%s\",\"title\":\"%s\",\"yob\":%d}",
                escapeJson(id), escapeJson(firstName), escapeJson(lastName), escapeJson(title), yob);
    }

    public String toXML() {
        return String.format("<person><id>%s</id><firstName>%s</firstName><lastName>%s</lastName><title>%s</title><yob>%d</yob></person>",
                escapeXml(id), escapeXml(firstName), escapeXml(lastName), escapeXml(title), yob);
    }

    private String escapeJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String escapeXml(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    public String getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getTitle() { return title; }
    public int getYob() { return yob; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return yob == person.yob &&
                id.equals(person.id) &&
                firstName.equals(person.firstName) &&
                lastName.equals(person.lastName) &&
                title.equals(person.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, title, yob);
    }
}