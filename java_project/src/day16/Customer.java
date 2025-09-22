package day16;

public class Customer {
	private String name;
	private int age;
	private int price;
	
	public Customer(String name,int age) {
		this.name = name;
		this.age = age;
		this.price = age >= 15 ? 100 : 80;
		}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "이름 : " + name + "\t나이 : " + age + " \t가격 : " + price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
}
