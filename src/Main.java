import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    try {
      // 1️ Create Folder
      File folder = new File("Folder");
      if (folder.mkdir()) {
        System.out.println("Folder created");
      } else {
        System.out.println("Folder already exists");
      }

      // 2️ Create File
      File file = new File("Folder/myfile.txt");
      if (file.createNewFile()) {
        System.out.println("File created");
      } else {
        System.out.println("File already exists");
      }

      // 3️ Write to File
      FileWriter writer = new FileWriter(file);
      writer.write("Joseph Aretola \n");

      writer.close();
      System.out.println("Text written to file");

      // 4️ Read from File
      Scanner reader = new Scanner(file);

      while (reader.hasNextLine()) {
        String data = reader.nextLine();
        System.out.println(data);
      }
      reader.close();

    } catch (Exception e) {
      System.out.println(e);

    }
  }
}
