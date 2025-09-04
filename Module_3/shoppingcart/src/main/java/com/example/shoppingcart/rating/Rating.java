package com.example.shoppingcart.rating;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Rating {

	@Column(name="rating_rate")
	private double rate;

	@Column(name="rating_count")
	private int count;

	public Rating() {}

	public Rating(double rate, int count) {
		this.rate = rate;
		this.count = count;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}
}
