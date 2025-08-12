package com.cc.controller;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.cc.bean.CurrencyConversionBean;
import com.cc.bean.CurrenyConversionHistory;

@RestController
public class CurrencyConversionController {

	@Autowired
	private RestTemplate restTemplate;

	@GetMapping("/currency-conversion/from/{from}/to/{to}/quantity/{quantity}")
	public CurrencyConversionBean calculateCurrencyConversion(@PathVariable String from, @PathVariable String to,
			@PathVariable BigDecimal quantity) {

		String url = "http://currency-exchange/currency-exchange/from/{from}/to/{to}";
		Map<String, String> uriVariables = new HashMap<>();
		uriVariables.put("from", from);
		uriVariables.put("to", to);
		ResponseEntity<CurrencyConversionBean> responseEntity = restTemplate.getForEntity(url,
				CurrencyConversionBean.class, uriVariables);
		CurrencyConversionBean currencyConversion = responseEntity.getBody();

		return new CurrencyConversionBean(from, to, currencyConversion.getExchangeRate(), quantity,
				quantity.multiply(currencyConversion.getExchangeRate()));
	}
	
	@GetMapping("/currency-conversion/history/from/{from}/to/{to}/quantity/{quantity}")
	public CurrenyConversionHistory calculateCurrencyConversionHistory(@PathVariable String from,
			@PathVariable String to, @PathVariable BigDecimal quantity) {

		String url = "http://currency-exchange/currency-exchange/history/from/{from}/to/{to}";

		Map<String, String> uriVariables = new HashMap<>();
		uriVariables.put("from", from);
		uriVariables.put("to", to);

		ResponseEntity<CurrenyConversionHistory> response = restTemplate.getForEntity(url,
				CurrenyConversionHistory.class, uriVariables);
		CurrenyConversionHistory history = response.getBody();

		if (history != null && history.getExchangeRateDetails() != null) {
			history.getExchangeRateDetails().forEach(
					detail -> detail.setConversionCalculatedValue(quantity.multiply(detail.getExchangeRate())));
		}
		return history;
	}

}
