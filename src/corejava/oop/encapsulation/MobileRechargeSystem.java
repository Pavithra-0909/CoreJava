package corejava.oop.encapsulation;

public class MobileRechargeSystem {

	public static void main(String[] args) {
		MobileRechargeServices ms=new MobileRechargeServices ();	
		ms.setoperatorName("Pavithra");
		System.out.println("Operator Name: "+ms.getoperatorName());
		ms.setmobileNumber("6309126454");
		System.out.println("Mobile Number: "+ms.getmobileNumber());
		ms.setrechargeAmount(200);
		System.out.println("Recharge Amount: ₹"+ms.getrechargeAmount());
		
	}

}
