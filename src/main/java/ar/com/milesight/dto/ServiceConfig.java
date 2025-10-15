package ar.com.milesight.dto;

import java.util.List;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Component
@AllArgsConstructor
@NoArgsConstructor
public class ServiceConfig {
	private String devicesApi;
	private List<InfractionCode> codes;
	private List<ServiceData> services;
}
