package academy.javapro;

import java.util.List;

public class RealWorldUsage {

    // Immutable constant — defined once, used everywhere
    private static final List<String> SUPPORTED_FORMATS = List.of("JSON", "XML", "CSV");

    public static boolean isSupported(String format) {
        return SUPPORTED_FORMATS.contains(format);
    }

    public static void main(String[] args) {
        System.out.println("Supported formats: " + SUPPORTED_FORMATS);
        System.out.println("JSON supported: " + isSupported("JSON"));
        System.out.println("YAML supported: " + isSupported("YAML"));

        // Iteration works exactly as expected
        for (String format : SUPPORTED_FORMATS) {
            System.out.println("Format: " + format);
        }
    }
}