package exampleTest.chapter06;

import java.util.Objects;

public class Product implements Comparable<Product> {
	//인멤 : 가격, 브랜드, 상품명,상품번호
	private int price;
	private String brand;
	private String productName;
	private int productNo;
	
	//생성자
	public Product() {
		this(0, null, null, 0);
	}
	

	public Product(int price, String brand, String productName, int productNo) {
		super();
		this.price = price;
		this.brand = brand;
		this.productName = productName;
		this.productNo = productNo;
	}


	//get,set,오버라이딩
	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getProductNo() {
		return productNo;
	}

	public void setProductNo(int productNo) {
		this.productNo = productNo;
	}
	@Override
	public int hashCode() {
		return Objects.hash(productNo);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Product) {
			return false;
		}
		Product product = (Product) obj;
		return this.productNo == product.productNo;
	}

	@Override
	public String toString() {
		
		return "Product [price=" + price + ", brand=" + brand + ", productName=" + productName + ", productNo=" + productNo
		    + "]";
	}
	public void information() {
		System.out.printf("%s\n",this.toString());
	}

	@Override
	public int compareTo(Product product) {
		
		return this.productNo - product.productNo;
	}
	
	
	
	
}
