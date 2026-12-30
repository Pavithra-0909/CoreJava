package corejava.collections.list;

public class Student
{
    int studentId;
    String studentName;
    int age;
    String course;

    public Student(int studentId,String studentName,int age,String course)
    {
        this.studentId=studentId;
        this.studentName=studentName;
        this.age=age;
        this.course=course;
    }

    public int getStudentId()
    {
        return studentId;
    }

    public String getStudentName()
    {
        return studentName;
    }

    public void setStudentName(String studentName)
    {
        this.studentName=studentName;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        this.age=age;
    }

    public String getCourse()
    {
        return course;
    }

    public void setCourse(String course)
    {
        this.course=course;
    }

    public void display()
    {
        System.out.println("Student ID: "+studentId);
        System.out.println("Student Name: "+studentName);
        System.out.println("Age: "+age);
        System.out.println("Course: "+course);
    }


}
