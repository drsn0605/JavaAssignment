package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum AddressType {

	HOME, OFFICE, BILLING, SHIPPING;

	@JsonCreator
	public static AddressType fromString(String value) {
		return AddressType.valueOf(value.toUpperCase());
	}
}
