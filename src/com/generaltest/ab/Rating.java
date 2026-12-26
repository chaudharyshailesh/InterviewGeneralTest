package com.generaltest.ab;

public enum Rating {
	
	NOT_STARTED("\u2606\u2606\u2606\u2606\u2606"),
	ONE_STAR("\u2605\u2606\u2606\u2606\u2606"),
	TWO_STAR("\u2605\u2605\u2606\u2606\u2606"),
	THREE_STAR("\u2605\u2605\u2605\u2606\u2606"),
	FOUR_STAR("\u2605\u2605\u2605\u2605\u2606"),
	FIVE_STAR("\u2605\u2605\u2605\u2605\u2605");
	
	private String star;

	public String getStar() {
		return star;
	}

	public void setStar(String star) {
		this.star = star;
	}

	Rating(String star) {
		this.star = star;
		
	}
	
	
	/*
	 * public static String generateUnicodeStars(int rating) { StringBuilder sb =
	 * new StringBuilder(); for (int i = 1; i <= 5; i++) { if (i <= rating) {
	 * sb.append("\u2605"); // ★ } else { sb.append("\u2606"); // ☆ } } return
	 * sb.toString(); }
	 */

}
