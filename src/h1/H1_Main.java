package h1;

public class H1_Main {

	public static void main(String[] args) {
int [] myArray = {10,20,30,31,1};
int [] hilfsarray = new int[myArray.length];


for (int i = 0; i < myArray.length; i++) {
	hilfsarray[i] = myArray[myArray.length-1-i];
 
}

for (int i = 0; i < hilfsarray.length; i++) {
	myArray[i] = hilfsarray[i];
	System.out.print(" "+myArray[i]);
}


	}
}

	


