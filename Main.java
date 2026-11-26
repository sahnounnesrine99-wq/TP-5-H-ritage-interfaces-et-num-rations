package TechStore;

public class Main {
	public static void main(String[] args) {
		Mobile m = new Mobile(1, "Galaxy", "M-01", 1500, 6.5, "Snapdragon", 8,
				SystemeExploitation.Android, 48, 12, 2, 5000);
		OrdinateurPortable p = new OrdinateurPortable(2, "ThinkPad", "P-02", 2200, 15.6,
				"i7", 16, SystemeExploitation.Windows, 512, "Intel Iris", 4500);
		OrdinateurDeBureau d = new OrdinateurDeBureau(3, "Tour", "D-03", 1800, 24,
				"Ryzen 7", 32, SystemeExploitation.Ubuntu, 1000, "RTX", "650W");
		ComposantStockage c = new ComposantStockage(4, "SSD", "S-04", 150, 1000);
		Peripheriques pe = new Peripheriques(5, "Souris", "PE-05", 40, "Bluetooth", "sans fil");

		Garantissable[] garantis = { m, p, d, c };
		for (Garantissable g : garantis) {
			System.out.println(g + " -> garantie : " + g.garantirAppareil() + " an(s)");
		}
		System.out.println(pe);
	}
}