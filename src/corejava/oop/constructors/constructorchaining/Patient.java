package corejava.oop.constructors.constructorchaining;

public class Patient {
    int patientID;
    String patientName;
    String disease;
    double bill;
    
   
    public Patient(int patientID) {
   	     this.patientID=patientID;
   	     System.out.println("Patient Registration Started");
    }
    
    public Patient(int patientID,String patientName) {
    	this(patientID);
    	this.patientName=patientName;
    }
    
    public Patient(int patientID,String patientName,String disease) {
    	this(patientID,patientName);
    	this.disease=disease;
    }
    
    public Patient(int patientID,String patientName,String disease,double bill) {
    	this(patientID,patientName,disease);
    	this.bill=bill;
    }
    
  
    public void display() {
    	System.out.println("Patient Id : "+patientID);
    	System.out.println("Patient Name : "+patientName);
    	System.out.println("Disease : "+disease);
    	System.out.println("Bill : "+bill);
    }
	public static void main(String[] args) {
		
		Patient p1=new Patient(101,"Pavithra","Fever",2000);
		p1.display();
	}

}
