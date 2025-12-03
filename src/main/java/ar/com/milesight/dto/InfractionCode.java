package ar.com.milesight.dto;

import com.google.gson.annotations.SerializedName;

import lombok.Data;

/**
 * 
 * @autor Ing. Diego G. Farias
 */
@Data
public class InfractionCode {
	@SerializedName("code")	
	private String infractionCode;
	@SerializedName("alias")
	private String alias; 
	
	@SerializedName("vehicle_type_filter")
	private String filter;
}
