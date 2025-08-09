package StepDefinations;

public class LeastNumber {

	public static void main(String[] args) {

int []a= {12,111,34,5,6,7,9,5,67,89,9,12};

int min=a[0];
int second=a[1];


for(int i=1; i<=a.length-1; i++) {
	if(a[i]<=min) {
		min=a[i];
	}	
	
}
System.out.println(second);

	}

}
