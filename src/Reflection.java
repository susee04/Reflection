import java.lang.reflect.Field;

public class Reflection {
    public static void main(String[] args) {
        Student student = new Student("Susee");

        try {
            Class<?> clazz = student.getClass();
            Field nameField = clazz.getDeclaredField("name");
            nameField.setAccessible(true);

            // Read the private field
            String nameValue = (String) nameField.get(student);
            System.out.println("Accessed via reflection: " + nameValue);

            // Modify the private field
            nameField.set(student, "UpdatedName");

            // Display updated value
            student.display();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}   