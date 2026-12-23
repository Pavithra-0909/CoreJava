package corejava.projects.hospitalmanagementsystem;

public class Doctor {
	private int doctorId;
	private String doctorName;
	private String specialization;
	
	public Doctor(int doctorId, String doctorName, String specialization) {
		this.doctorId=doctorId;
		this.doctorName=doctorName;
		this.specialization=specialization;
	}
	
	public int getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}
	
	public void displayDetails() {
		System.out.println("Doctor ID : "+doctorId);
		System.out.println("Doctor Name : Dr. "+doctorName);
		System.out.println("Specialization : "+specialization);
		}

}
