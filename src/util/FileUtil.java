package util;
import java.io.*;
import java.util.*;

public class FileUtil {
    

    
    public static void write(String file, String lines){
        try{
            File  f = new File(file);

            if(f.getParentFile() != null && !f.getParentFile().exists()){
                f.getParentFile().mkdir();
            }

            if(!f.exists()){
                f.createNewFile();
            }

            try(FileWriter fw = new FileWriter(file, true)){
                fw.write(lines + System.lineSeparator());
            }
        } catch(IOException e){
                e.printStackTrace();
                System.out.println("File write error" + e.getMessage());
            }
        
    }



    public static void read(String file){
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (IOException e){
                System.out.println("File read error");
            }
        }
    


    public static void overWrite(String file, List<String> lines){
        try(FileWriter fw = new FileWriter(file, false)){
            for(String line: lines){
                fw.write(line + System.lineSeparator());
            }
        } catch (IOException e){
            System.out.println("Overwrite error!" + e.getMessage());
        }
    }


    
}


