package academy.javapro;

import java.util.List;

public class ObjectList {

    static class Region {
        private final String name;
        private final String code;

        Region(String name, String code) {
            this.name = name;
            this.code = code;
        }

        public String getName() { return name; }
        public String getCode() { return code; }

        @Override
        public String toString() {
            return code + " (" + name + ")";
        }
    }

    public static void main(String[] args) {
        List<Region> regions = List.of(
                new Region("North America", "NA"),
                new Region("Europe", "EU"),
                new Region("Asia Pacific", "APAC")
        );

        System.out.println("Regions: " + regions);

        for (Region region : regions) {
            System.out.println(region.getCode() + " -> " + region.getName());
        }
    }
}