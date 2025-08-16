package com.springframework.lifecycle.xml;

public class Samosa {
	
	private double price;
	private boolean isPavAvailable;

	public boolean getIsPavAvailable() {
		return isPavAvailable;
	}

	public void setIsPavAvailable(boolean isPavAvailable) {
		System.out.println("Setting pav available");
		this.isPavAvailable = isPavAvailable;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		System.out.println("setting price");
		this.price = price;
	}

	public Samosa() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public void hi() {
		System.out.println("Initialized");
	}
	
	public void bye() {
		System.out.println("Destroyed");
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Price: " + this.price + " Is pav available: " + this.isPavAvailable;
	}

}
