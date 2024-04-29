package ar.com.algtech.domain.dto;

import java.io.Serializable;
import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.data.annotation.Transient;

import ar.com.algtech.domain.model.DominioEntity;
import ar.com.algtech.domain.model.TipoVehiculoEntity;
import lombok.Data;


/**
 * The persistent class for the dominios database table.
 * 
 */
@Data
public class DominioDTO implements Serializable {
	private Integer id;
	private String dominio;
	private String marca;
	private String modelo;
	private String origen;
	private TipoVehiculoEntity tipoVehiculo;
	private String numeroRegistro;
	private String registroAutomotor;
	private Date fechaAlta;
	private Integer usuarioAlta;
	private Integer usuarioMod;
	private Date fechaMod;
	private Boolean manual;
	
	public DominioDTO() {
	}
	
	public DominioDTO(String param) {
		this.dominio = param;
	}
	
	public DominioDTO(DominioEntity entity) {
		BeanUtils.copyProperties(entity, this);
	}

	@Override
	public String toString() {
		return "Dominio [id=" + id + ", dominio=" + dominio + ", marca=" + marca + ", modelo=" + modelo + ", origen=" + origen + ", tipoVehiculo="
				+ tipoVehiculo + ", numeroRegistro=" + numeroRegistro + ", registroAutomotor=" + registroAutomotor + "]";
	}
	
	@Transient
	private String toUpper(String param) {
		return param!=null?param.toUpperCase():param;
	}

}