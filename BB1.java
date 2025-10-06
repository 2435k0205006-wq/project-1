public class BB1 {
	public static void main(String[]args) {
		int san = 2;
		int stepen = 4;
		int eshe = 1;

		if (stepen <= 10) {

			for ( int i = 1; i <= stepen; i = i+1 ) {
				eshe = eshe * san;
				if ( i == stepen) {
					System.out.println(" everything fine  " + stepen + " = " +eshe);
				}
			}
		} else {
			System.out.println(" not cool ");
		}
	}
}