import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Task4
{
    public static void main(String[] args) throws IOException {
        File myfile = new File("ABC.txt");
        myfile.createNewFile();
        FileWriter f1 = new FileWriter("ABC.txt");
        f1.write("Hamza");
//        myfile.delete();
        f1.close();

    }
}