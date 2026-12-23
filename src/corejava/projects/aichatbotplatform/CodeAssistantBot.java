package corejava.projects.aichatbotplatform;

public class CodeAssistantBot extends Chatbot {
	public CodeAssistantBot(int botId,String botName,float version,String developerName,String apiKey) {
		super(botId ,botName, version,developerName,apiKey);
	}
	
	@Override
	public String generateResponse(String prompt) {
		System.out.println("Hi! I'm Code Assistant ChatBot!");
		System.out.println("Your Query: "+prompt);
		String response="Inheritance means Acquiring properties of one class to another class is called Inheritance.";
		return response;
		}

}
