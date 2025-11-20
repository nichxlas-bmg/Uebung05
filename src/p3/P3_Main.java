package p3;

public class P3_Main {

	public static void main(String[] args) {
		
int [][]matrix = {{1,2,3},{4,5,6},{7,8,9}};


//a
for (int i = 0; i<matrix.length; i++) {
	for (int j = 0; j < matrix[i].length; j++) {
		matrix[i][j] = matrix[i][j] + 1;
	System.out.print( matrix[i][j]  + "\t");
	}
	System.out.println();
}


//b
int a = 0;

for (int i = 0; i<matrix.length; i++) {
	for (int j = 0; j < matrix[i].length; j++) {
		 a =  matrix[i][j] + a;
	
	}
	
}
System.out.println(a);


//c
int [][] B = new int [matrix.length] [matrix[0].length];
for (int i = 0; i < matrix.length; i++) {
	for (int j = 0; j < matrix[i].length; j++) {
		B[j][2-i]= matrix [i][j];
	}
}
for (int i = 0; i < B.length; i++) {
	for (int j = 0; j < B[i].length; j++) {
		System.out.print(B[i][j] + " ");
	}
	System.out.println();
}



	}

}
