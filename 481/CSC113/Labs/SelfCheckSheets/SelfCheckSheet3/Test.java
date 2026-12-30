
public class Test {

	public static void main(String[] args) {
		Garden g1 = new Garden(6);
		Crop c1 = new Crop("12C", "corn", 4, 80);
		Crop c2 = new Crop("20C", "potatoes", 10, 100);
		Decorative d1 = new Decorative("33D", "tulip", 1, "purple");
		Decorative d2 = new Decorative("45D", "Begonia", 1, "red");
		g1.add(c1);
		g1.add(c2);
		g1.add(d1);
		g1.add(d2);
		g1.remove(1);
		// how to do that?
		System.out.println(g1.HarvestAllCrops(30));
		System.out.println(g1.report());
	}

}
