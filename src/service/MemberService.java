package service;
import java.io.*;
import java.util.*;

import util.FileUtil;
public class MemberService {


    public final String MEMBER_FILE = "src\\data\\member.txt";

    public void addMember(int id, String name){;
        MemberService memberservice = new MemberService();

        File file = new File(MEMBER_FILE);
        if(!file.exists()){
            file.getParentFile().mkdir();
            try{
                file.createNewFile();
            } catch(IOException e){
                e.printStackTrace();
            }
        }
        
        try(BufferedReader br = new BufferedReader(new FileReader(memberservice.MEMBER_FILE))){
            String line;

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                int mid = Integer.parseInt(data[0].trim());

                if(mid == id){
                    System.out.println("MemberId already exists.");
                    return;
                }
            }

            FileUtil.write(MEMBER_FILE, id + "," + name);
            System.out.println("Member added Successfully!");
            
        } catch(Exception e){
            e.printStackTrace();
            return;
        }
        
    }

    public void viewMembers(){
        FileUtil.read(MEMBER_FILE);
    }





    //update member
    public void updateMember(int mid, String mname){
        
        List<String> lines = new ArrayList<>();
        boolean updated = false;

        try(BufferedReader br = new BufferedReader(new FileReader(MEMBER_FILE))){
            String line;

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);

                if(id == mid){
                    updated = true;
                    data[1] = mname;
                    line = data[0] + "," + data[1];
                    
                }
                lines.add(line);
            }

        } catch(Exception e){
            e.printStackTrace();
            return;
        }
        if(updated){
            FileUtil.overWrite(MEMBER_FILE, lines);
            System.out.println("Member updated successfully.");
        } else {
            System.out.println("Member not exits.");
        }
    }




    //hasIssuedBook
    public boolean hasIssuedBook(int mid){

        try(BufferedReader br = new BufferedReader(new  FileReader(IssuedService.ISSUED_LIST))){
            String line;

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                int id = Integer.parseInt(data[1]);
                String status = data[data.length - 1];

                if(id == mid && status.equals("NotReturned")){
                    return true;
                }
            }
        } catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    

    //deletemember
    public void deleteMember(int mid){
        
        if(hasIssuedBook(mid)){
            System.out.println("Can't delete. Member has issued books.");
            return; //exit the method if this true
        }
    

        List<String> lines = new ArrayList<>();
        boolean delete = false;

        try(BufferedReader br = new BufferedReader(new FileReader(MEMBER_FILE))){
            String line;

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);

                if(id != mid){
                    lines.add(line);
                } else {
                    delete = true;
                }
            }
        } catch(Exception e) {
            e.printStackTrace();
            return;
        }

        if(delete){
            FileUtil.overWrite(MEMBER_FILE, lines);
            System.out.println("Member delete successfully.");
        } else {
            System.out.println("Member not found.");
        }
    }
}
