package h3;

public class H3_Main {

	public static void main(String[] args) {
int einheit[][] = {
		{50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
		{0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},	
};

int input = 6279;

	for (int j = 0; j < einheit[0].length; j++) {
		int a = einheit [0][j];
		
		while (input >= a) {
			einheit[1][j]++;
			input = input -a;
		}
	}
	
	for (int i = 0; i<einheit.length; i++) {
		for (int j = 0; j < einheit[i].length; j++) {
			
		System.out.print( einheit[i][j]  + "\t");
		}
		System.out.println();
	}
}


	}


