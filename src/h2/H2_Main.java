package h2;

public class H2_Main {

	public static void main(String[] args) {
int n = 299;
int digits = 2;
int a[] = new int [9];

for (int i =0; i < a.length; i++) {
	a[i] = 0;
}

//b
int n1;
 if (n >= 0) {
	 n1 = n;
 } else {
	 n1 = n*(-1);
 }
 digits = 0;
 if (n1 == 0) {
	 digits = 1;
 } else {
	 
	 while (n1 > 0) {
		 n1 = n1/10;
		 
		 digits++;
	 }
 }

 System.out.println("Anzahl der Ziffern " + digits);



//c

int rest = 0;
int n2 = n;
for (int i = a.length-1; i >= a.length-digits; i--) {
 rest =	n2 % 10; 
 n2 = n2 / 10;
 a[i] = rest;
 
}

for ( int i = 0; i < a.length; i++) {
	System.out.print(a[i]);
}


	}

}
