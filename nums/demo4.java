package nums;

public class demo4 {
    public static void main(String[] args) {
        Direction2 d = Direction2.NORTH;
        d.move();
    }

}

enum Direction2 {
    NORTH {
        @Override
        public void move() {
            System.out.println("Move up (Y + 1)");
        }
    },
    SOUTH {
        @Override
        public void move() {
            System.out.println("Move down (Y - 1)");
        }
    },
    EAST {
        @Override
        public void move() {
            System.out.println("Move right (X + 1)");
        }
    },
    WEST {
        @Override
        public void move() {
            System.out.println("Move left (X - 1)");
        }
    };

    public abstract void move();

}
