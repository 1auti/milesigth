/**
 * 
 */
package ar.com.milesight.dto;

import com.google.gson.annotations.SerializedName;

import lombok.Data;

/**
 * 
 */
@Data
public class ServiceData {
	private String context;
	private String description;
	@SerializedName("baseURL")
	private String baseUrl;
}
