package corejava.logicalproblems.findstudentswithsamegrade;
import java.util.*;

public class StudentGrade {

	public static void main(String[] args) {
		List<Student> students=new ArrayList<Student>();
		students.add(new Student(1,"Pavithra","A+"));
		students.add(new Student(2,"Arjun","A+"));
		students.add(new Student(3,"Avi","O"));
		students.add(new Student(4,"Reena","B+"));
		students.add(new Student(4,"Rina","B"));
		students.add(new Student(5,"Madhu","F"));
		students.add(new Student(6,"Mythri","F"));
		
		Map<String,List<Student>> stdList=new  HashMap<String,List<Student>>();
		for(Student s:students) {
			String grade=s.getGrade();
			if(stdList.containsKey(grade)) {
				List<Student> list=stdList.get(grade);
				list.add(s);
				stdList.put(grade, list);		
			}else {
				List<Student> list=new ArrayList<Student>();
				list.add(s);			
				stdList.put(grade, list);
			}
		}
		System.out.println(stdList);
	}
}
