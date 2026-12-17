package src.FileOperations;

import java.io.IOException;

public class Filewriter {
    public static void main(String[] args) {
//        File file=new File("sample.txt");
//        try {
//            if (file.createNewFile()) {
//                System.out.println("file created");
//            } else {
//                System.out.println("file already Existed");
//            }
//        } catch (IOException e) {
//            System.out.print(e.getMessage());
//        }
        java.io.FileWriter writer = null;
        try {
            writer = new java.io.FileWriter("sample.txt");
            writer.write("ch");
            writer.write("sadhvi\n");
            writer.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
        //true is needed to stop overwritting
        try {
            writer = new java.io.FileWriter("sample.txt", true);
            writer.write("Dept:DS\n");
            writer.write("!");
            writer.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close(); // Flushes and releases the file lock
                } catch (IOException e) {
                    System.out.println("Close failed: " + e.getMessage());
                }
            }


        }
    }
}
