package ar.com.algtech.domain.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.apache.commons.lang3.StringUtils;

import lombok.Data;


/**
 * The persistent class for the dominio_titulares database table.
 * 
 */
@Data
@Entity
@Table(name="dominio_titulares")
@NamedQuery(name="DominioTitularEntity.findAll", query="SELECT d FROM DominioTitularEntity d")
public class DominioTitularEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name="DOMINIO_TITULARES_ID_GENERATOR", sequenceName="SEQ_DOMINIO_TITULAR", allocationSize=1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="DOMINIO_TITULARES_ID_GENERATOR")
	private Integer id;

	private String cp;

	private String domicilio;

	private String dominio;

	private String dpto;

	@Temporal(TemporalType.DATE)
	@Column(name="fecha_titularidad")
	private Date fechaTitularidad;

	private String localidad;
	
	private String partido;

	private String numero;

	@Column(name="numero_documento")
	private String numeroDocumento;

	private String piso;

	@Column(name="porcentaje_titularidad")
	private double porcentajeTitularidad;
	
	@Column(name="razon_social")
	private String razonSocial;

	private String sexo;

	private String propietario;

	private String provincia;

	@Column(name="tipo_documento")
	private String tipoDocumento;
	
	@Column(name="cuit")
	private String cuit;
	
	@Column(name="origen")
	private String origen;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="fecha_alta")
	private Date fechaAlta;
	
	@Column(name="usuario_alta")
	private Integer usuarioAlta;
	
	@Column(name="usuario_mod")
	private Integer usuarioMod;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="fecha_mod")
	private Date fechaMod;
	
	@Transient
	private Boolean sinDomicilioEnBase;

	@Column(name="nombre")
	private String nombre;
	
	@Column(name="apellido")
	private String apellido;
	
	@Column(name="telefono")
	private String telefono;

	@Column(name="celular")
	private String celular;
	
	@Column(name="email")
	private String email;

	@Column(name="is_manual")
	private Boolean manual;

	public DominioTitularEntity() {
	}


	public void setCp(String cp) {
		this.cp = toUpper(cp);
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = toUpper(domicilio);
	}

	public void setDominio(String dominio) {
		this.dominio = toUpper(dominio);
	}

	public void setDpto(String dpto) {
		this.dpto = toUpper(dpto);
	}

	public void setLocalidad(String localidad) {
		this.localidad = toUpper(localidad);
	}

	public void setNumero(String numero) {
		this.numero = toUpper(numero);
	}

	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = toUpper(numeroDocumento);
	}

	public void setPropietario(String propietario) {
		this.propietario = toUpper(propietario);
	}

	public void setProvincia(String provincia) {
		this.provincia = toUpper(provincia);
	}

	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = toUpper(tipoDocumento);
	}

	public void setCuit(String cuit) {
		if (cuit!=null && !StringUtils.isEmpty(cuit)) {
			//20, 23, 24 y 27 para Personas Físicas
			//30, 33 y 34 para Empresas.
			if ("30,33,34".contains(cuit.substring(0, 2))) {
				this.sexo="J";
			} else {
				if (cuit.startsWith("20") || cuit.startsWith("23")) this.sexo="M";
				if (cuit.startsWith("27")) this.sexo="F";
			}
			
		}
		this.cuit = cuit;
	}

	@Override
	public String toString() {
		return "DominioTitular [id=" + id + ", cp=" + cp + ", domicilio=" + domicilio + ", dominio=" + dominio + ", dpto=" + dpto + ", fechaTitularidad="
				+ fechaTitularidad + ", localidad=" + localidad + ", numero=" + numero + ", numeroDocumento=" + numeroDocumento + ", piso=" + piso
				+ ", porcentajeTitularidad=" + porcentajeTitularidad + ", propietario=" + propietario + ", provincia=" + provincia + ", tipoDocumento="
				+ tipoDocumento + ", cuit=" + cuit + "]";
	}

	public void setOrigen(String origen) {
		this.origen = toUpper(origen);
	}

	public void setNombre(String nombre) {
		this.nombre = toUpper(nombre);
	}

	public void setApellido(String apellido) {
		this.apellido = toUpper(apellido);
	}
	
	/**
	 * @param razonSocial the razonSocial to set
	 */
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = toUpper(razonSocial);
	}

	/**
	 * @param sexo the sexo to set
	 */
	public void setSexo(String sexo) {
		this.sexo = toUpper(sexo);
	}
	
	/**
	 * @param partido the partido to set
	 */
	public void setPartido(String partido) {
		this.partido = toUpper(partido);
	}

	public String getFullDomicilio(){
		StringBuffer buff = new StringBuffer();
		buff.append(StringUtils.isNotEmpty(this.domicilio)?this.domicilio:"");
		if(StringUtils.isNotEmpty(this.getNumero())){
			buff.append(" " + this.getNumero());
		}
		if(StringUtils.isNotEmpty(this.getPiso())){
			buff.append(String.format(" Piso %s", this.getPiso()));
		}
		if(StringUtils.isNotEmpty(this.getDpto())){
			buff.append(String.format(" Dpto %s", this.getDpto()));
		}
		return buff.toString();
	}

	public String getFullDomicilioWithLocalidadPartidoProvincia(){
		StringBuffer buff = new StringBuffer();
		buff.append(this.getFullDomicilio());
		if(StringUtils.isNotEmpty(this.getCp())) {
			buff.append(String.format(" (CP: %s)", this.getCp()));
		}
		if(StringUtils.isNotEmpty(this.getLocalidad())){
			buff.append("." + this.getLocalidad());
		}
		if(StringUtils.isNotEmpty(this.getPartido())){
			buff.append("." + this.getPartido());
		}
		if(StringUtils.isNotEmpty(this.getProvincia())){
			buff.append("." + this.getProvincia());
		}
		return buff.toString();
	}
	
	public String getNombreCompleto() {
		if ("J".equals(getSexo())) {
			return getPropietario();
		} else {
			return getNombre()+" "+getApellido();
		}
	}
	
	public String getNombreCompletoWithDocument() {
		if ("J".equals(getSexo())) {
			if (StringUtils.isNotEmpty(getPropietario())) {
				return String.format("%s (cuit: %s)",getString(getPropietario()),getString(getCuit()));
			}
		} else {
			if (StringUtils.isNotEmpty(getNombre()) || StringUtils.isNotEmpty(getApellido())) {
				return String.format("%s %s (dni: %s)",getString(getNombre()),getString(getApellido()),getString(getNumeroDocumento()));
			}
		}
		return "";
	}

	@Transient
	private String getString(String data) {
		return StringUtils.isNotEmpty(data)?data:"";
	}

	@Transient
	private String toUpper(String param) {
		return param!=null?param.toUpperCase():param;
	}
	
}