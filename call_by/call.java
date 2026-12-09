package call_by;

public class call {
    public static void main(String[] args) {
        int x = 4;
        int y = 5;

        System.out.println(x + " , " + y);

        addten(x, y);

        System.out.println(x + " , " + y);
    }

    static void addten(int x, int y) {
        x = x + 10;
        y = y + 10;
    }
}
