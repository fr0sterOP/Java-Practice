package user_input;

import java.io.*;

public class user {
    public static void main(String[] args) throws IOException {

        // InputStreamReader isr = new InputStreamReader(System.in);

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String name = br.readLine();

        System.out.println("Hello " + name);
    }
}
