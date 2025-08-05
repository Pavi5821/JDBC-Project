package controller.controller;
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc=new Scanner(System.in);
        String url="jdbc:mysql://localhost:3306/todo";
        String username="root";
        String password="Rpavi538";
        Connection con=DriverManager.getConnection(url,username,password);

        int choice;
        do{
            System.out.println("***************** Welcome to To-Do List *****************");
            System.out.println("1. Add New Task");
            System.out.println("2. View Task");
            System.out.println("3. Delete Task");
            System.out.println("4. Update Task");
            System.out.println("5. Exit");
            System.out.println("*********************************************************");
            System.out.println("Enter your choice by numbers");
            choice=sc.nextInt();
            if(choice==1){
                sc.nextLine();
            System.out.println("*********************** Add New Task ************************");
            System.out.println("Enter the task name:");
            String task_name=sc.nextLine();
            System.out.println("Enter the Author name:");
            String author_name=sc.nextLine();
            System.out.println("Enter the status of the task:");
            String status=sc.next();
            //query execution
            String query="insert into todolist(task_name,author_name,task_status)values(?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1,task_name);
            ps.setString(2,author_name);
            ps.setString(3,status);
            ps.executeUpdate();
            System.out.println("Task Added Successfully!!!!");
            }
            if(choice==2){
                System.out.println("********************** View Task **************************");
                 System.out.printf("%-20s %-20s %-20s %s\n","Task ID","TaskName","Author name","Status");
                //query execution
                String query="select * from todolist";
                Statement s= con.createStatement();
                ResultSet rs=s.executeQuery(query);
                while (rs.next()) {
                    System.out.printf("%-20s %-20s %-20s %s\n",rs.getInt("tid"),rs.getString("task_name"),rs.getString("author_name"),rs.getString("task_status"));
                }
            }
            if(choice==3){
                System.out.println("********************** Delete Task ************************");
                System.out.println("Enter the ID to delete");
                int id=sc.nextInt();
                //query execution
                String query="delete from todolist where tid=?";
                PreparedStatement ps=con.prepareStatement(query);
                ps.setInt(1, id);
                ps.executeUpdate();
                System.out.println("Task Deleted Successfully!!!");
           }
            if(choice==4){
                System.out.println("************************ Update Task *****************************");
                 System.out.println("Enter the ID to update");
                 int id=sc.nextInt();
                 System.out.println("Enter the updated status");
                 String status=sc.next();
                 //query execution
                 String query="update todolist set task_status=? where tid=?";
                 PreparedStatement ps =con.prepareStatement(query);
                 ps.setString(1, status);
                 ps.setInt(2, id);
                 ps.executeUpdate();
                 System.out.println("Task Status Updated Successfully!!!");

            }
        }while(choice!=5);
        sc.close();;
    }
    
}
