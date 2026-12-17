package src.FileOperations;

import java.io.File;
import java.io.IOException;

public class Creation1 {
    public static void main(String[] args){
        File file=new File("sample.txt");
        File file1=new File("sample.txt");
        try{
            if(file.createNewFile()){
                System.out.println("file created");
            }
            else{
                System.out.println("file already Existed");
            }
            if(!file1.exists()){
                file.createNewFile();
            }
            else{
                System.out.println("file already Existed");
            }

            for(int i=1;i<=5;i++){
                File batchFile=new File("file"+i+".txt");
                batchFile.createNewFile();
                System.out.println(batchFile.getName());
            }

        }

        catch(IOException e){
            System.out.println(e.getMessage());
        }

    }
}
