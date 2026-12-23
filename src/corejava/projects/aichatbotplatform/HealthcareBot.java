package corejava.projects.aichatbotplatform;

public class HealthcareBot extends Chatbot{
	public HealthcareBot(int botId,String botName,float version,String developerName,String apiKey) {
		super(botId ,botName, version,developerName,apiKey);
	}
	
	@Override
	public String generateResponse(String prompt) {
		System.out.println("Hi! I'm Healthcare Assistant ChatBot!");
		System.out.println("Your Query: "+prompt);
		String response="Sleep 8 hours to improve your sleep.";
		return response;
		}


}
