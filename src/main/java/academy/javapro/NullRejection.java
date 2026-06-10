package academy.javapro;

import java.util.List;

public class NullRejection {
    public static void main(String[] args) {
        try {
            List<String> list = List.of("a", null, "c");
        } catch (NullPointerException e) {
            System.out.println("Null rejected at creation: " + e.getClass().getSimpleName());
        }

        // The old Collections.unmodifiableList allowed nulls through
        // List.of() makes the contract explicit: null is not a valid element
    }
}