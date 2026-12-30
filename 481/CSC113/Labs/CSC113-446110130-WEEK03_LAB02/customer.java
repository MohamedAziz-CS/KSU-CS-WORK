
public class customer {

	public static void main(String[] args) {
		cart mall = new cart(50);

		product p1 = new product(1, "bread", 4);
		product p2 = new product(2, "water", 2);
		product p3 = new product(3, "granola", 30);

		mall.addProduct(p1);
		mall.addProduct(p2);
		mall.addProduct(p3);

		System.out.println("The products: ");
		System.out.println(p1.toString());
		System.out.println(p2.toString());
		System.out.println(p3.toString());
		System.out.println("The total of the shopping cart is: " + mall.generateBill());

	}

}
