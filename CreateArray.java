// create array
// dataType arrayName[]=new dataType[size];
// int marks=new int[50];
// int numbers[]={1,2,3};


import java.util.*;
public class array{
    public static void main(String abc[]){
        int marks[]=new int[100];
        Scanner sc=new Scanner(System.in);
        System.out.println("enter phy mark:");
        marks[0]=sc.nextInt();
        System.out.println("enter chem mark:");
        marks[1]=sc.nextInt();
        System.out.println("enter math mark:");
        marks[2]=sc.nextInt();
        System.out.println("phy:"+marks[0]);
    System.out.println("chem:"+marks[1]);
    System.out.println("math:"+marks[2]);
int percentage =(marks[0]+marks[1]+marks[2])/3;
System.out.println("percentage="+percentage+"%");
System.out.println("length of array="+marks.length);
    }
}
