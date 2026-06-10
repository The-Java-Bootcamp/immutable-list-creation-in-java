package academy.javapro;

import java.util.List;

public class ModernImmutableList {
    public static void main(String[] args) {
        List<String> list = List.of("a", "b", "c");

        System.out.println(list);
        System.out.println("Size: " + list.size());

        try {
            list.add("d");
        } catch (UnsupportedOperationException e) {
            System.out.println("Modification blocked: " + e.getClass().getSimpleName());
        }
    }
}