package assessment;
import java.util.*;
public class Inventory {
private List<Products> productList;
public Inventory() {
this.productList = new ArrayList<>(); 
}
public void addProduct(Products p) {
productList.add(p);
}

public boolean isProductIdExists(int pId) {
    for (Products p : productList) {
        if (p.getId()==(pId)) {
            return true;
        }
        }
    return false;
}

public void viewProducts() {
if (productList.isEmpty()) {
System.out.println("Inventory is empty.");
}else{
for (Products product : productList) {
System.out.println(product);
}
}
}

public Products searchProductById(int pId) {
for (Products p : productList) {
if (p.getId()==(pId)) {
return p;
}
}
return null;
}

public boolean editProductById(int id, String name, double price, int quantity, String company) {
Products product = searchProductById(id);
if (product != null) {
product.setName(name);
product.setPrice(price);
product.setQuantity(quantity);
product.setCompany(company);
return true;
}
return false;
}

public boolean deleteProductById(int pId) {
Products product = searchProductById(pId);
if (product != null) {
productList.remove(product);
return true;
}
return false;
}
}
