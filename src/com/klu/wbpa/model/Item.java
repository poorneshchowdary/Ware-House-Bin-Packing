package com.klu.wbpa.model;

public class Item {
	private String itemid;
	private double weight;
	
	public Item() {}
	public Item(String itemid,double weight) {
		this.itemid=itemid;
		this.weight=weight;
	}
	public String getItemid() {
		return itemid;
	}
	public double getWeight() {
		return weight;
	}
}
