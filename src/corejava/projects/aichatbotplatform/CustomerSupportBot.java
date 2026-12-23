package corejava.projects.aichatbotplatform;

public class CustomerSupportBot extends Chatbot{
	public CustomerSupportBot(int botId,String botName,float version,String developerName,String apiKey) {
		super(botId ,botName, version,developerName,apiKey);
	}
	
	@Override
	public String generateResponse(String prompt) {
		System.out.println("Hi! I'm Customer Support ChatBot!");
		System.out.println("Your Query: "+prompt);
		String response="To track your order, Kindly check your Order Section.";
		return response;
		}
}
