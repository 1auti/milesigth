package ar.com.algtech.domain.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import lombok.Data;


/**
 * The persistent class for the dominios database table.
 * 
 */
@Data
@Entity
@Table(name="dominios")
@NamedQuery(name="DominioEntity.findAll", query="SELECT d FROM DominioEntity d")
public class DominioEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name="DOMINIOS_ID_GENERATOR", sequenceName="SEQ_DOMINIO", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="DOMINIOS_ID_GENERATOR")
	private Integer id;

	private String dominio;

	private String marca;

	private String modelo;

	private String origen;
	
	
	//Column(name="tipo_automotor")
	@ManyToOne
	@JoinColumn(name="tipo_vehiculo")	
	private TipoVehiculoEntity tipoVehiculo;
	
	
	@Column(name="numero_registro")
	private String numeroRegistro;
	
	@Column(name="registro_automotor")
	private String registroAutomotor;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="fecha_alta")
	private Date fechaAlta;
	
	@Column(name="usuario_alta")
	private Integer usuarioAlta;
	
	@Column(name="usuario_mod")
	private Integer usuarioMod;
	
	@Column(name="fecha_mod")
	private Date fechaMod;
	
	@Column(name="is_manual")
	private Boolean manual;
	
	public DominioEntity() {
	}
	
	public DominioEntity(String param) {
		this.dominio = param;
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