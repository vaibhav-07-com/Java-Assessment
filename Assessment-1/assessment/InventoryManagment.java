package assessment;
import java.util.*;
class InventoryManagment{
private static Inventory i1=new Inventory();
public static void main(String []args){
Scanner sc=new Scanner(System.in);

	while(true){
	System.out.println("1.Add Stock");
	System.out.println("2.View Stock");
	System.out.println("3.Search Stock");
	System.out.println("4.Edit Stock");
	System.out.println("5.Delete Stock");
	System.out.println("6.Exit");
	int option=sc.nextInt();

	switch(option){
	case 1:
		addStock(sc);
		break;
	case 2:
		i1.viewProducts();
		break;
	case 3:
		searchStock(sc);
		break;
	case 4:
		editStock(sc);
		break;
	case 5:
		deleteStock(sc);
		break;
	case 6:
		System.exit(0);
		break;
	default:
		System.out.println("Enter valid option");
	}
}
}

public static void addStock(Scanner sc){
System.out.println("Enter Product Id");
int pId=sc.nextInt();
if (i1.isProductIdExists(pId)) {
System.out.println("Product ID already exists. Try again.");
return;
}

System.out.println("Enter Product Name");
String pName=sc.next();
System.out.println("Enter Product Price");
double pPrice=sc.nextDouble();
System.out.println("Enter Product Quantity");
int pQunatity=sc.nextInt();
System.out.println("Enter Product Company");
String pCompany=sc.next();

Products p1 = new Products(pId,pName,pPrice,pQunatity,pCompany);
i1.addProduct(p1);

}


private static void searchStock(Scanner scanner) {
System.out.print("Enter Product Id to search: ");
int pId = scanner.nextInt();
Products p = i1.searchProductById(pId);
if (p != null) {
System.out.println("Product Found: " + p);
} else {
System.out.println("Product not found.");
}
}

private static void editStock(Scanner scanner) {
System.out.print("Enter Product Id to edit: ");
int pId = scanner.nextInt();
Products exist = i1.searchProductById(pId);
if (exist == null) {
System.out.println("Product not found.");
return;
}
System.out.print("Enter New Name: ");
String pName = scanner.next();
System.out.print("Enter New Price: ");
double pPrice = scanner.nextDouble();
System.out.print("Enter New Quantity: ");
int pQuantity = scanner.nextInt();
System.out.print("Enter New Company: ");
String pCompany = scanner.next();
boolean updated = i1.editProductById(pId, pName, pPrice, pQuantity, pCompany);
if (updated) {
System.out.println("Product updated successfully.");
} else {
System.out.println("Update failed.");
}
}

private static void deleteStock(Scanner scanner) {
System.out.print("Enter Product Id to delete: ");
int pId = scanner.nextInt();
boolean deleted = i1.deleteProductById(pId);
if(deleted){
System.out.println("Product deleted successfully.");
}else{
System.out.println("Product not found.");
}
}

}