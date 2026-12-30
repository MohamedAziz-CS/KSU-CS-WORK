//Mohamed Aziz Khelifi - 446110130 - lab6 - CSC113

public abstract class FoodSupplement {

	protected int strength, usage, expirationDate;

	public FoodSupplement(int str, int use, int expDate) {
		this.strength = str;
		this.usage = use;
		this.expirationDate = expDate;
	}

	public abstract boolean isExpired(int today);

	public void display() {

		System.out.println("FoodSupplement [strength=" + strength + ", usgae=" + usage + ", expirationDate="
				+ expirationDate + "]");

	}

	public int getStrength() {
		return strength;
	}

	public void setStrength(int strength) {
		this.strength = strength;
	}

	public int getUsage() {
		return usage;
	}

	public void setUsage(int usage) {
		this.usage = usage;
	}

	public int getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(int expirationDate) {
		this.expirationDate = expirationDate;
	}

}
