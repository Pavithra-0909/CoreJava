package corejava.oop.interfaces.cloudstorageprovider;

public class CloudMain {
	public static void main(String[] args) {
	Cloud aws = new AwsS3();
	Cloud google = new GoogleCloudStorage();
	Cloud azure = new AzureBlobStorage();
	
	aws.storage();
	google.storage();
	azure.storage();
	
	}

}
