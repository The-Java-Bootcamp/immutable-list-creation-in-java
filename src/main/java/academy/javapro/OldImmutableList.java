package academy.javapro;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class OldImmutableList {
    public static void main(String[] args) {
        List<String> list =
                Collections.unmodifiableList(
                        new ArrayList<>(
                                Arrays.asList("a", "b", "c")
                        )
                );

        System.out.println(list);

        try {
            list.add("d");
        } catch (UnsupportedOperationException e) {
            System.out.println("Modification blocked: " + e.getClass().getSimpleName());
        }
    }
}