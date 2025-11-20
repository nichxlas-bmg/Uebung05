package p2;

public class P2_Main {

	public static void main(String[] args) {
		
int [] numbers = {1,-8000,5};
int max = 1;
int minIndex = 4;


max = numbers[0];
minIndex = 0;
for (int i = 0; i < numbers.length; i++) {
	if(numbers[i]>max) {
		max = numbers[i];
		minIndex = i;
		
	}
}

System.out.println("Die maximale Zahl ist "  + max +  " und der minIndex beträgt " +minIndex+ "." );

}
	
}

