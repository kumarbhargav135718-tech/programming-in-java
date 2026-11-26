import java.io.IOException;
public class ThrowsKeywordDemo {
    static void checkFile() throws IOException { throw new IOException("Sample IO exception"); }
    public static void main(String[] args) {
        try { checkFile(); } catch (IOException e) { System.out.println(e.getMessage()); }
    }
}
