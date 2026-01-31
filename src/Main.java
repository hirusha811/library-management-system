import java.util.*;
import service.*;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        BookService bookservice = new BookService();
        MemberService memberService = new MemberService();
        ReportService reportService = new ReportService();

        
        String choice;

        while (true) {

            
            System.out.println("========== Library Management System ==========");
            System.out.println();
            System.out.println("              1. Book Management");
            System.out.println("              2. Member Management");
            System.out.println("              3. Issue Book");
            System.out.println("              4. Return Book");
            System.out.println("              5. Reports");
            System.out.println("              0. Exit");

            System.out.println();
            System.out.print("Enter your Choice: ");
            
            choice = sc.nextLine();

            switch(choice) {


                //Book services
                case "1":
                    while(true) {
                        System.out.println();
                        System.out.println("1. Add Book");
                        System.out.println("2. View Book");
                        System.out.println("3. Update Book");
                        System.out.println("4. Delete Book");
                        System.out.println("0. Back");
                        
                        System.out.println();
                        System.out.print("Enter option: ");
                        String option = sc.nextLine();
                        

                        if(option.equals("1")){
                            System.out.print("Id: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Title: ");
                            String title = sc.nextLine();

                            System.out.print("Author: ");
                            String author = sc.nextLine();

                            bookservice.addBook(id, title, author);
                        } else if(option.equals("2")){

                            bookservice.viewBooks();

                        } else if (option.equals("3")){

                            System.out.print("Enter Book Id: ");
                            int bookId = sc.nextInt();
                            sc.nextLine();

                            System.out.println("1. Update Title");
                            System.out.println("2. Update Author");
                            System.out.print("Enter your Choice: ");
                            int option2 = sc.nextInt();
                            sc.nextLine();
                            
                            System.out.print("Enter new Title/Author: ");
                            String newValue = sc.nextLine();

                            bookservice.updateBook(bookId, option2, newValue);
                        } else if(option.equals("4")){
                            System.out.print("Enter Book Id: ");
                            int bookId = sc.nextInt();
                            sc.nextLine();

                            bookservice.delete(bookId);
                        } else if(option.equals("0")){
                            break;
                        } else {
                            System.out.println("Invalid Option!");
                            System.out.println();
                            System.out.println();
                        }
                    }
                        break;


                //member services
                case "2":
                    while(true) {
                        System.out.println();
                        System.out.println("1. Add Member");
                        System.out.println("2. View Members");
                        System.out.println("3. update Member");
                        System.out.println("4. Delete Member");
                        System.out.println("0. Back");

                        System.out.println();
                        System.out.print("Enter option: ");
                        String option1 = sc.nextLine();
                        
                        if(option1.equals("1")){

                            System.out.print("Enter Id: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter name: ");
                            String name = sc.nextLine();
                            
                            memberService.addMember(id, name);

                        } else if(option1.equals("2")){
                            memberService.viewMembers();
                        } else if(option1.equals("3")){  
                            System.out.print("Enter member Id: ");
                            int mid = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter member name: ");
                            String mname = sc.nextLine();

                            memberService.updateMember(mid, mname);

                        } else if(option1.equals("4")){
                            System.out.print("Enter member Id: ");
                            int mid = sc.nextInt();
                            sc.nextLine();

                            memberService.deleteMember(mid);
                        } else if(option1.equals("0")){
                            break;
                        }else {
                            System.out.println("                Invalid Option!");
                            System.out.println();
                            System.out.println();
                        }
                        
                    } break;
                //issued book service
                case "3":
                    System.out.print("Enter Book Id: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Member Id: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();

                    bookservice.IssueBook(bookId, memberId);
                    break;

                case "4":
                    System.out.print("Enter Book Id: ");
                    int BookId = sc.nextInt();
                    sc.nextLine();

                    bookservice.returnBook(BookId);
                    break;

                //Report service
                case "5":
                    while(true){
                        System.out.println();
                        System.out.println("1. Book Report");
                        System.out.println("2. Members Report");
                        System.out.println("3. Book Issued & Returned Report");
                        System.out.println("4. Back");

                        System.out.println();
                        System.out.print("Enter your report: ");
                        String report = sc.nextLine();

                        if(report.equals("1")){
                            reportService.bookReportView();
                        } else if(report.equals("2")){
                            reportService.memberReportView();
                        } else if(report.equals("3")){
                            reportService.issuedReportView();
                        } else if(report.equals("4")){
                            break;
                        } else {
                            System.out.println("                Invalid option.");
                            System.out.println();
                            System.out.println();
                        }
                    }
                        break;

                //Exit
                case "0":
                    System.out.println("Good Buy!");
                    sc.close();
                    return;
                default: 
                    System.out.println();
                    System.out.println("                !Invalid choice!");
                    System.out.println();
                    System.out.println();
            } 
        }
        
    }
   
}
