package com.wipro.erms.entity;

public class PerformanceRecord {

    private String reviewId;
    private String employeeId;
    private String reviewPeriod;
    private double rating;
    private String remarks;

    public PerformanceRecord(String reviewId, String employeeId,String reviewPeriod, double rating,String remarks) {
        this.reviewId = reviewId;
        this.employeeId = employeeId;
        this.reviewPeriod = reviewPeriod;
        this.rating = rating;
        this.remarks = remarks;
    }

	public String getReviewId() {
		return reviewId;
	}

	public void setReviewId(String reviewId) {
		this.reviewId = reviewId;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getReviewPeriod() {
		return reviewPeriod;
	}

	public void setReviewPeriod(String reviewPeriod) {
		this.reviewPeriod = reviewPeriod;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String toString() {
		return "PerformanceRecord [reviewId=" + reviewId + ", employeeId=" + employeeId + ", reviewPeriod="
				+ reviewPeriod + ", rating=" + rating + ", remarks=" + remarks + "]";
	}
    

    
}
