package org.java;

public class StudentArray {

    public static void main(String a[])
    {
        //we are creating objects and assigning to array
        StudentNew s1 = new StudentNew();
        s1.name = "Humera";
        s1.age = 38;
        s1.address = "padmanabha nagar colony";

        StudentNew s2 = new StudentNew();
        s2.name = "Irfan";
        s2.age = 44;
        s2.address = "padmanabha nagar colony";

        StudentNew s3 = new StudentNew();
        s3.name = "Asher";
        s3.age = 10;
        s3.address = "padmanabha nagar colony";

        StudentNew StudentNews[]  = new StudentNew[3];
        StudentNews[0] = s1;
        StudentNews[1] = s2;
        StudentNews[2] = s3;

//        for(int i = 0; i < StudentNews.length; i++)
//        {
//            System.out.println("StudentNew details of s1: " + StudentNews[i].name + " " + StudentNews[i].age + " " + StudentNews[i].address);
//        }

        //enhanced for loop or for each loop.
        //we need to mention return obj as the array instead of int obj as used previously
        for(StudentNew stud : StudentNews)
        {
            System.out.println("StudentNew details of s1: " + stud.name + " " + stud.age + " " + stud.address);
        }
    }
}
class StudentNew {

    int age;
    String name;
    String address;
}