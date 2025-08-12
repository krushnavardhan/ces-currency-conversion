package com.cc.bean;

import java.math.BigDecimal;

public class CurrencyConversionBean {

	private String baseCurrency;
	private String targetCurrency;
	private BigDecimal exchangeRate;
	private BigDecimal quantity;
	private BigDecimal totalCalculatedAmount;

	public CurrencyConversionBean() {

	}

	public CurrencyConversionBean(String baseCurrency, String targetCurrency, BigDecimal exchangeRate, BigDecimal quantity,
			BigDecimal totalCalculatedAmount) {
		super();
		this.baseCurrency = baseCurrency;
		this.targetCurrency = targetCurrency;
		this.exchangeRate = exchangeRate;
		this.quantity = quantity;
		this.totalCalculatedAmount = totalCalculatedAmount;
	}

	public String getBaseCurrency() {
		return baseCurrency;
	}

	public void setBaseCurrency(String baseCurrency) {
		this.baseCurrency = baseCurrency;
	}

	public String getTargetCurrency() {
		return targetCurrency;
	}

	public void setTargetCurrency(String targetCurrency) {
		this.targetCurrency = targetCurrency;
	}

	public BigDecimal getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(BigDecimal exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getTotalCalculatedAmount() {
		return totalCalculatedAmount;
	}

	public void setTotalCalculatedAmount(BigDecimal totalCalculatedAmount) {
		this.totalCalculatedAmount = totalCalculatedAmount;
	}

}
