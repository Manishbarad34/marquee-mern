```java
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("David");

        System.out.println(students);
        students.add(2, "Eve");
        System.out.println(students);
        System.out.println(students.size());
        System.out.println(students.get(3));
        System.out.println(students.contains("Bob"));
        int index = students.indexOf("Charlie");
        students.set(index, "Chris");
        System.out.println(students);
        students.remove(1);
        students.remove("David");
        System.out.println(students);
        Collections.sort(students);
        System.out.println(students);
        Collections.reverse(students);
        System.out.println(students);
        System.out.println(students.indexOf("Chris"));
        ArrayList<String> secondList = new ArrayList<>();
        secondList.add("Tom");
        secondList.add("Jerry");
        students.addAll(secondList);
        System.out.println(students);
        System.out.println(students.isEmpty());
        students.clear();
        System.out.println(students);
        System.out.println(students.size());
    }
}
