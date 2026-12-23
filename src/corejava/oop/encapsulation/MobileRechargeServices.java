package corejava.oop.encapsulation;

public class MobileRechargeServices {
       private String mobileNumber;
       private String operatorName;
       private double rechargeAmount;
       
      
       public String getmobileNumber() {
    	   
    		   return mobileNumber;
       }
       
       public void setmobileNumber(String mobileNumber) {
    	   if(mobileNumber.length()==10) {
    		   this.mobileNumber=mobileNumber;	   
    	   }
    	   else {
    		  System.out.println("Invalid Mobile Number...Mobile Number must contain exactly 10 digits!"); 
    	   }
       }
       
       public String getoperatorName( ) {
    	   return operatorName;
       } 
      public void setoperatorName(String operatorName) {
    	  this.operatorName=operatorName;
      }
      
      public void setrechargeAmount(double rechargeAmount) {
    	  if(rechargeAmount>=10 ) {
    		  this.rechargeAmount=rechargeAmount;
    	  }
    	  else {
    		  System.out.println("Minimum Rechage amount must be atleast ₹10!");
    	  }
      }
      public double getrechargeAmount() {
    	  return rechargeAmount;
      }
       
       
}
