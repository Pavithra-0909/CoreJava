package corejava.projects.aichatbotplatform;

public class AIChatbotPlatform {

	public static void main(String[] args) {
		
		Chatbot[] bots = new Chatbot[3];
		bots[0] = new CustomerSupportBot(101,"Customer Support Chatbot",1.0f,"Pavithra","1265AJFHYEGFDHBVHD54212");
		bots[1] = new CodeAssistantBot(202,"Code Assistant Chatbot",2.0f,"Avi","1265JFBDHHVB578450");
		bots[2] = new HealthcareBot(303,"HealthCare Chatbot",3.0f,"Arnavi","541821AJDF58541514");
		
		System.out.println(bots[0].generateResponse("How can I track my order?"));
		System.out.println("\n");

		System.out.println(bots[1].generateResponse("Explain Java inheritance"));
		System.out.println("\n");

		System.out.println(bots[2].generateResponse("How can I improve my sleep?"));
		System.out.println("\n");
	}

}
