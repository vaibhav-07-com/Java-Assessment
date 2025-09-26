package assessment;
class Products{
private int id,quantity;
private String name,company;
private double price;

public Products(int id, String name, double price, int quantity, String company){
this.id = id;
this.name = name;
this.price = price;
this.quantity = quantity;
this.company = company;
}

public int getId(){
return id;
}
public void setId(int id){
this.id=id;
}

public int getQuantity(){
return quantity;
}
public void setQuantity(int quantity){
this.quantity=quantity;
}

public String getName(){
return name;
}
public void setName(String name){
this.name=name;
}

public String getCompany(){
return company;
}
public void setCompany(String company){
this.company=company;
}

public double getPrice(){
return price;
}
public void setPrice(double price){
this.price=price;
}

@Override
public String toString(){
return "Product ID: " + id +", Name: " + name +", Price: " + price +", Quantity: " + quantity +", Company: " + company;
}

}