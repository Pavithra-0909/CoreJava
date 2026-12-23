package corejava.fundamentals.operators.incrementanddecrement;

public class ProductStock {

	public static void main(String[] args) {
		int product_stock=30;
		System.out.println("Original Product Stock="+product_stock);
		--product_stock;
		System.out.println("Product Stock After Selling="+product_stock);
		product_stock--;
		System.out.println("Product Stock After Selling="+product_stock);

	}

}
