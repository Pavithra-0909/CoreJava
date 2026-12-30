package corejava.collections;

import java.util.Comparator;

public class PriceComparator implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2) {

        if (p1.price == p2.price) {
            return p1.productName.compareTo(p2.productName);
        }

        return Double.compare(p1.price, p2.price);
    }
}