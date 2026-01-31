package service;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

import util.FileUtil;

public class BookService {
    
    IssuedService issuedService = new IssuedService();
    
    final String BOOK_FILE = "src\\data\\books.txt";

    public void addBook(int id, String name, String author){

        File file = new File(BOOK_FILE);
        if(!file.exists()){
            file.getParentFile().mkdir();
            try{
                file.createNewFile();
            } catch(IOException e){
                e.printStackTrace();
            }
        }

        try(BufferedReader br = new BufferedReader(new FileReader(BOOK_FILE))){
            String line;

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                int bid = Integer.parseInt(data[0]);

                if(bid == id){
                    System.out.println("BookId already exists.");
                    return;
                }
                
            }

            String data1 = id + "," + name + "," + author + ",Available";
            FileUtil.write(BOOK_FILE, data1);
            System.out.println("Bood Added Successfully");
            
        } catch(Exception e){
            e.printStackTrace();
            return;
        }
        
    }

    public void viewBooks(){
        FileUtil.read(BOOK_FILE);
    }





    //isuued books
    public void IssueBook(int bookId, int memberId) {

        File file = new File(BOOK_FILE);

        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
                System.out.println("No books available.");
                return;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        List<String> lines = new ArrayList<>();
        boolean found = false;

        try(BufferedReader br = new BufferedReader(new FileReader(BOOK_FILE))){
            String line;
            
            while((line = br.readLine()) != null) {
                lines.add(line);
            }
        }
        catch(Exception e){
            e.printStackTrace();
            return;
        }

        for(int i = 0; i < lines.size(); i++){
            String[] data = lines.get(i).split(",");

            int id = Integer.parseInt(data[0]);
            String status = data[3];

            if(id == bookId) {
                found = true;

                if(status.equalsIgnoreCase("Available")){
                    data[3] = "NotAvailable";

                    lines.set(i, String.join(",", data));

                    FileUtil.overWrite(BOOK_FILE, lines);

                    issuedService.recordIssued(bookId, memberId, "NotReturned");
                    return;

                } else {
                    System.out.println("Book already issued!");
                    return;
                }
            }

        }
            if(!found){
                System.out.println("Book not found!");
            }
    }
    

    

    //returned books
    public void returnBook(int bookId){
        
        boolean success = updateBookStatus(bookId);

        if(success){
            issuedService.markReturned(bookId);
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book no found or not issued.");
        }
    }

    
    boolean updateBookStatus(int bookId){
        List<String> lines = new ArrayList<>();
        boolean changed = false;

        try(BufferedReader br = new BufferedReader(new FileReader(BOOK_FILE))){
            String line;
            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String issued = data[3].trim();

                if(id == bookId && issued.equalsIgnoreCase("NotAvailable")) {
                    data[3] = "Available";
                    line = data[0] + "," + data[1] + "," + data[2] + "," + data[3];
                    changed = true;
                }
                lines.add(line);

            }
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }

        if(changed) {
            FileUtil.overWrite(BOOK_FILE, lines);
        }

        return changed;
    }





    //update book
    public void updateBook(int bookId, int option2, String newValue){
        List<String> lines = new ArrayList<>();       
        boolean update = false;

        try(BufferedReader br = new BufferedReader(new FileReader(BOOK_FILE))){
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                boolean status = Boolean.parseBoolean(data[2]);

                if(id == bookId && !status){
                    if(option2 == 1){
                        data[1] = newValue;
                    } else if(option2 == 2){
                        data[2] = newValue;
                    }

                    line = data[0] + "," + data[1] + "," + data[2] + "," + data[3];
                    update = true;
                }
                lines.add(line);
            }
        } catch(Exception e){
            e.printStackTrace();
            return;
        }

        
        if(update){
            FileUtil.overWrite(BOOK_FILE, lines);
            System.out.println("Book updated successfully!");
        } else{
            System.out.println("Book not available.");
        }

    }

    public void delete(int bookid){
        List<String> lines = new ArrayList<>();
        boolean delete = false;

        try(BufferedReader br = new BufferedReader(new FileReader(BOOK_FILE))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                boolean status = Boolean.parseBoolean(data[3]);

                if(id == bookid && !status){
                    delete = true;
                    continue;
                }
                lines.add(line);
            }
        } catch(Exception e){
            e.printStackTrace();
        }

        if(delete){
            FileUtil.overWrite(BOOK_FILE, lines);
            System.out.println("Book delete successfully.");
        } else {
            System.out.println("Book not found or Currently no issued.");
        }
    }

}

