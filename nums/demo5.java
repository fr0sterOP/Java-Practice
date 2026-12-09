package nums;

public class demo5 {
    public static void main(String[] args) {
        // Directions[] directions = Directions.values();

        // for (Directions d : directions) {
        // System.out.println(d.name());
        // }

        Directions d = Directions.valueOf("EAST");
        System.out.println(d);

        System.out.println(d.ordinal());
    }

}

// Values() -> We can iterate in this Enum
// ValueOf() -> Converting a string into an enum constant
// name() vs toString() -> we can override tostring but not name()
// Ordinal () ->
// toString(), equals(), hashCode()

enum Directions {
    NORTH,
    SOUTH,
    EAST,
    WEST;

    // @Override
    // public String toString() {
    // return this.name() + "Direction";
    // }
}
