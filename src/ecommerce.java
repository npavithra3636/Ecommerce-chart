import java.util.Scanner;
public class ecommerce {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choice;
		int sum=0;
		int p=0;
		int[] price=null;
		String[] name=null;
		
		do {
		System.out.println("---Ecommerce cart---");
		System.out.println("1.add product");
		System.out.println("2.view cart");
		System.out.println("3.display total");
		System.out.println("4.exit");
		System.out.println("Enter your choice");
		choice=sc.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("enter number of products to add:");
		p=sc.nextInt();
		 price=new int[p];
			name=new String[p];
			for(int i=0;i<p;i++) {
				System.out.println("Enter the product name");
				name[i]=sc.next();
				System.out.println("Enter the "+name[i]+" price");
				price[i]=sc.nextInt();
				sum=sum+price[i];
			}
			break;
		case 2:
			for(int k=0;k<p;k++) {
				System.out.println(name[k]+" price: "+price[k]);
			}
			break;

		case 3:
		System.out.println("Total amount:"+sum);
		break;
		default:
			System.out.println("Exiting.....");

	}
	}while(choice!=4);
}
}
