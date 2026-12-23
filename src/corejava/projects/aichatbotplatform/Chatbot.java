package corejava.projects.aichatbotplatform;

public class Chatbot {
	int botId;
	String botName;
	float version;
	String developerName;
	private String apiKey;
	
	public Chatbot(int botId,String botName,float version,String developerName,String apiKey) {
		this.botId=botId;
		this.botName=botName;
		this.version=version;
		this.developerName=developerName;
		this.apiKey=apiKey;
	}
	public String getApiKey() {
		return apiKey;
	}
	
	public void setApiKey(String apiKey) {
		this.apiKey=apiKey;
	}
	
	public String getBotName() {
		return botName;
	}
	public void setBotName(String botName) {
		this.botName = botName;
	}
	
	public String generateResponse(String prompt) {
		String response="------Welcome to AI ChatBot Platform------\n";
		return response;
		}
	}
