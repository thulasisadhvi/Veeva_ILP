package src.FileOperations;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Filereader {
    public static void main(String[] args){
        FileWriter writer = null;
        try {
            writer = new FileWriter("sample.txt");
            writer.write("ch ");
            writer.write("sadhvi\n");
            writer.write("Dept:DS\n");
            writer.write("!");
            writer.close();
            FileReader reader=new FileReader("sample.txt");
            int data;
            while((data= reader.read())!=-1){
                System.out.print((char)data);
            }
            reader.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }
}
