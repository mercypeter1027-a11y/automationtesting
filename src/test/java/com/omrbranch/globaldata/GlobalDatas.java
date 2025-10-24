package com.omrbranch.globaldata;

import lombok.Data;

@Data
public class GlobalDatas {
	private static GlobalDatas globalDatas;
	private int statusCode;
	private String logtoken;
	private int stateId;
	private String stateIdText;
	private int cityId;
	private String cityIdText;
	private String AddressId;
	private String categoryIdText;
	private int categoryId;
	private int productId;
	private String productIdText;
	private int variationId;
	private String variationIdText;
	private String specification;
	private String favouriteMessage;

	private GlobalDatas() {

	}

	public synchronized static GlobalDatas getGlobalDataInstance() {
		if (globalDatas == null) {
			globalDatas = new GlobalDatas();
		}
		return globalDatas;
	}
}
