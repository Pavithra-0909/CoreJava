package corejava.fundamentals.methods;

public class StudentResultManagementSystem {
    int english,hindi,maths,science,social,total,average;
    String grade;
    
	public void accpectMarks(int english,int hindi,int maths,int science,int social) {
		this.english=english;
		this.hindi=hindi;
		this.maths=maths;
		this.science=science;
		this.social=social;
		}
	
	public int calculateTotal() {
		total=english+hindi+maths+science+social;
		return total;
	}
	
	public int calculateAverage() {
		average=total/5;
		return average;
	}
	
	public String  findGrade() {
	    if(average<=100 && average >=90) {
	        grade="A+";
	    }
	    else if(average>=80 && average<=89) {
	    	grade="A";
	    }
	    else if(average>=70 && average<=79) {
	    	grade="B";
	    }
	    else if(average>= 60 && average<=69) {
	    	grade="C";
	    }
	    else {
	    	grade="Fail";
	    }
		return grade;
	}
	
	public void display() {
		System.out.println("Student Result");
		System.out.println("Total Marks:"+calculateTotal());
		System.out.println("Average Marks:"+calculateAverage());
		System.out.println("Grade: "+findGrade());	
	}
	public static void main(String[] args) {
		StudentResultManagementSystem s=new StudentResultManagementSystem();
		s.accpectMarks(95, 99, 90, 95, 100);
		s.display();
	}

}
