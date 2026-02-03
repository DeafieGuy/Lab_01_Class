public class ObjInputTest {
    public static void main(String[] args) {
        SafeInputObj sio = new SafeInputObj();

        String id = sio.getNonZeroLenString("Enter ID");
        String first = sio.getNonZeroLenString("Enter first name");
        String last = sio.getNonZeroLenString("Enter last name");
        String title = sio.getNonZeroLenString("Enter title (Mr., Ms., Dr., etc.)");
        int yob = sio.getRangedInt("Enter year of birth", 1940, 2010);
        boolean done = sio.getYNConfirm("Are you done entering people");

        System.out.println("\nYou entered:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + first + " " + last);
        System.out.println("Title: " + title);
        System.out.println("YOB: " + yob);
        System.out.println("Done flag: " + done);

        // close only if you created a non-System.in scanner for tests
        sio.close();
    }
}
