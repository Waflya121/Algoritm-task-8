import java.util.Scanner;

public class ThirdTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringHashTable table = new StringHashTable();

        if (!sc.hasNextLine()) {
            sc.close();
            return;
        }

        int q = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < q; i++) {
            if (!sc.hasNextLine()) break;
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            String cmd = parts[0];

            if (cmd.equals("PUT")) {
                if (parts.length != 3) {
                    System.out.println("ERROR");
                } else {
                    table.put(parts[1], parts[2]);
                    System.out.println("OK");
                }
            } else if (cmd.equals("GET")) {
                if (parts.length != 2) {
                    System.out.println("ERROR");
                } else {
                    String val = table.get(parts[1]);
                    System.out.println(val == null ? "NOT FOUND" : val);
                }
            } else if (cmd.equals("REMOVE")) {
                if (parts.length != 2) {
                    System.out.println("ERROR");
                } else {
                    boolean res = table.remove(parts[1]);
                    System.out.println(res ? "OK" : "NOT FOUND");
                }
            } else if (cmd.equals("HAS")) {
                if (parts.length != 2) {
                    System.out.println("ERROR");
                } else {
                    System.out.println(table.containsKey(parts[1]) ? "YES" : "NO");
                }
            } else if (cmd.equals("SIZE")) {
                if (parts.length != 1) {
                    System.out.println("ERROR");
                } else {
                    System.out.println(table.size());
                }
            } else {
                System.out.println("ERROR");
            }
        }
        sc.close();
    }
}
