package corejava.oop.interfaces.cloudstorageprovider;

public class AzureBlobStorage implements Cloud{
	@Override
	public void storage() {
		System.out.println("Files are stored in GoogleCloudStorage.\n");		
	}

}
