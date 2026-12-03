
public class StarShapes {
	public static void main(String[] args) {

		// Part A: Draw a triangle using nested loops
		for (int row = 1; row <= 5; row++) {
			for (int col = 1; col <= row; col++) {
				System.out.print("*");
			}
			System.out.println();
		}

		System.out.println();

		// Part B: Print a multiplication table
		for (int x = 1; x <= 5; x++) {
			for (int y = 1; y <= 5; y++) {
				System.out.printf("%4d", x * y);
			}
			System.out.println();
		}
	}
}
