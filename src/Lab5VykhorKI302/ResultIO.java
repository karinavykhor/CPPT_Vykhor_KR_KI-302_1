package Lab5VykhorKI302;
import java.io.*;


public class ResultIO {

    
    public void writeText(String fileName, double x, double y) throws IOException {
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write("x = " + x + ", y = " + y + "\n");
        }
    }

    
    public void readText(String fileName) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("Вміст текстового файлу:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    
    public void writeBinary(String fileName, double x, double y) throws IOException {
        try (DataOutputStream dos =
                     new DataOutputStream(new FileOutputStream(fileName, true))) {
            dos.writeDouble(x);
            dos.writeDouble(y);
        }
    }

    
    public void readBinary(String fileName) throws IOException {
        try (DataInputStream dis =
                     new DataInputStream(new FileInputStream(fileName))) {
            System.out.println("Вміст двійкового файлу:");
            while (dis.available() > 0) {
                double x = dis.readDouble();
                double y = dis.readDouble();
                System.out.println("x = " + x + ", y = " + y);
            }
        }
    }
}
