package service;

import java.io.*;


public class ReportService {

    BookService bookService = new BookService();
    MemberService memberReportView = new MemberService();

    public void bookReportView(){
        
        try(BufferedReader br = new BufferedReader(new FileReader(bookService.BOOK_FILE))){
            String line;

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                line = "Book ID: " + data[0] +" | Book Name: " + data[1] + " | Book Author: " + data[2] + " | Book Status: " + data[3];
                System.out.println(line);
                
            }
        } catch(Exception e){
            e.printStackTrace();
            return;
        }
    } 

     public void memberReportView(){
        
        try(BufferedReader br = new BufferedReader(new FileReader(memberReportView.MEMBER_FILE))){
            String line;

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                line = "Member ID: " + data[0] +" | Member Name: " + data[1];
                System.out.println(line);
                
            }
        } catch(Exception e){
            e.printStackTrace();
            return;
        }
    } 


     public void issuedReportView(){
        
        try(BufferedReader br = new BufferedReader(new FileReader(IssuedService.ISSUED_LIST))){
            String line;

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                String status = data[data.length - 1];

                if(status.equals("NotReturned")){
                    line = "Book ID: " + data[0] +" | Member Id: " + data[1] + " | Issued Date: " + data[2] + " | Book Status: NoT Returned";
                    System.out.println(line);
                } else {
                    line = "Book ID: " + data[0] +" | Member Id: " + data[1] + " | Issued Date: " + data[2] + " | Returned Date: " + data[3] +" | Book Status: Returned";
                    System.out.println(line);
                }
                
                
            }
        } catch(Exception e){
            e.printStackTrace();
            return;
        }
    } 

}
