package corejava.oop.interfaces.cloudstorageprovider;

public class AwsS3 implements Cloud{

	@Override
	public void storage() {
		System.out.println("Files are stored in AWS S3.\n");
		
	}
	

}
