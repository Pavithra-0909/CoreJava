package corejava.collections.list;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;

public class StudentManagementSystem
{
    ArrayList<Student> students=new ArrayList<>();
    Scanner sc=new Scanner(System.in);

    public void addStudent()
    {
        System.out.println("Enter Student ID:");
        int id=sc.nextInt();

        for(int i=0;i<students.size();i++)
        {
            if(students.get(i).getStudentId()==id)
            {
                System.out.println("Student ID Already Exists");
                return;
            }
        }

        sc.nextLine();

        System.out.println("Enter Student Name:");
        String name=sc.nextLine();

        System.out.println("Enter Age:");
        int age=sc.nextInt();

        sc.nextLine();

        System.out.println("Enter Course:");
        String course=sc.nextLine();

        Student s=new Student(id,name,age,course);
        students.add(s);

        System.out.println("Student Added Successfully");
    }

    public void getStudentById()
    {
        System.out.println("Enter Student ID:");
        int id=sc.nextInt();

        for(int i=0;i<students.size();i++)
        {
            if(students.get(i).getStudentId()==id)
            {
                System.out.println("Student Found");
                students.get(i).display();
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    public void displayAllStudents()
    {
        if(students.isEmpty())
        {
            System.out.println("No Students Available");
            return;
        }

        for(int i=0;i<students.size();i++)
        {
            students.get(i).display();
            System.out.println("----------------");
        }
    }

    public void updateStudent()
    {
        System.out.println("Enter Student ID:");
        int id=sc.nextInt();

        for(int i=0;i<students.size();i++)
        {
            if(students.get(i).getStudentId()==id)
            {
                sc.nextLine();

                System.out.println("Enter New Name:");
                String name=sc.nextLine();

                System.out.println("Enter New Age:");
                int age=sc.nextInt();

                sc.nextLine();

                System.out.println("Enter New Course:");
                String course=sc.nextLine();

                students.get(i).setStudentName(name);
                students.get(i).setAge(age);
                students.get(i).setCourse(course);

                System.out.println("Student Updated Successfully");
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    public void deleteStudent()
    {
        System.out.println("Enter Student ID:");
        int id=sc.nextInt();

        for(int i=0;i<students.size();i++)
        {
            if(students.get(i).getStudentId()==id)
            {
                students.remove(i);
                System.out.println("Student Deleted Successfully");
                return;
            }
        }

        System.out.println("Student Not Found");
    }


    private void deleteStudentUsingFirstLetter() {
		System.out.println("Enter Student's First Letter:");
		char ch=sc.next().charAt(0);
		Iterator<Student> itr=students.iterator();
		while(itr.hasNext()) {

			Student s = itr.next();
			if(Character.toLowerCase(s.getStudentName().charAt(0))==Character.toLowerCase(ch)) {
				System.out.println("Student: "+s.getStudentName()+" Deleted Successfully!");
				itr.remove();

			}
		}
	}

    public void mainMenu()
    {
        int choice;

        System.out.println("------Welcome to Student Management System------");

        do
        {
            System.out.println("\n1.Add Student");
            System.out.println("2.Get Student By ID");
            System.out.println("3.Display All Students");
            System.out.println("4.Update Student");
            System.out.println("5.Delete Student");
            System.out.println("6.Delete Student Using First Letter");
            System.out.println("7.Exit");

            System.out.println("Enter Your Choice:");
            choice=sc.nextInt();

            switch(choice)
            {
                case 1:
                    addStudent();
                    break;

                case 2:
                    getStudentById();
                    break;

                case 3:
                    displayAllStudents();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    deleteStudentUsingFirstLetter();
                    break;

                case 7:
                    System.out.println("Thank You for using Student Mangement System!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        }while(choice!=7);
    }



	public static void main(String[] args)
    {
        StudentManagementSystem obj=new StudentManagementSystem();
        obj.mainMenu();
    }
}
