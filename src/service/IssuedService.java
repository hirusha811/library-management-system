package service;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import util.FileUtil;

public class IssuedService {

    public static final String ISSUED_LIST = "src\\data\\issued.txt";

    public void recordIssued(int bid, int mid, String status) {
        FileUtil.write(ISSUED_LIST, bid + "," + mid + "," + LocalDate.now() + "," + status);
        System.out.println("Book Issued Successfully!");
    }

    public void viewIssued(){
        FileUtil.read(ISSUED_LIST);
    }

    

    public void markReturned(int bookId){

        List<String> lines = new ArrayList<>();
    

        try(BufferedReader br = new BufferedReader(new FileReader(ISSUED_LIST))){
            String line;
            while((line = br.readLine()) != null){
                String[] data = line.split(",");

                int bid = Integer.parseInt(data[0]);
                String type = data[3];
               

                if(type.equals("NotReturned") && bid == bookId) {
                    data[3] = "Returned";
                    line = data[0] + "," + data[1] + "," + data[2] + "," + LocalDate.now() + "," + data[3];
                }
                lines.add(line);

            }
        } catch (Exception e){
            e.printStackTrace();
            return;
        }
        

        FileUtil.overWrite(ISSUED_LIST, lines);
    }
    
}
