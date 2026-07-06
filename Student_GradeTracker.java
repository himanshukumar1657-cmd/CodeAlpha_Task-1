import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Student_GradeTracker{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<String> studentName=new ArrayList<>();
         ArrayList<Integer> Marks=new ArrayList<>();
         System.out.println("Enter the Number of Student");
         int n=sc.nextInt();
         sc.nextLine();

         for(int i=0;i<n;i++){
            System.out.print("Enter the Student Name : ");
            String name=sc.nextLine();
            studentName.add(name);
          
            System.out.print("Enter the Student Marks : ");
            int marks=sc.nextInt();
            Marks.add(marks);
             sc.nextLine();
             }
         int sumtomarks=0;
          int max = Collections.max(Marks);
           int min = Collections.min(Marks);

       for(int i:Marks){
        sumtomarks+=i;
         }
         int avg=sumtomarks/Marks.size();

           System.out.println("\nStudent Name And Marks");
     for (int i = 0; i < Marks.size(); i++) {
    System.out.println(studentName.get(i) + " : " + Marks.get(i));
        
    }
    System.out.println("Highest_Mark :"+ max);
    System.out.println("Average_Mark :"+ avg);
    System.out.println("Lowest_Mark  :"+ min);

  
}

}