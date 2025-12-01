import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        FileReader in = new FileReader("studentsGroup4.txt");
        FileWriter out = new FileWriter("only5.txt");
        StringBuilder line = new StringBuilder();
        int ch;
        while ((ch = in.read()) != -1) {
            if (ch == '\n') {
                writeIfFive(line.toString(), out);
                line.setLength(0);
            } else {
                line.append((char) ch);
            }
        }
        writeIfFive(line.toString(), out);

        in.close();
        out.close();
        System.out.println("Checked only5.txt ");
    }

    private static void writeIfFive(String raw, FileWriter out) throws IOException {
        String[] p = raw.trim().split("\\s+");
        String last = p.length == 0 ? "" : p[p.length - 1];
        if ("5".equals(last)) {
            out.write(raw);
            out.write('\n');
        }
    }
}
