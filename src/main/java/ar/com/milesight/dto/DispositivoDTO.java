package ar.com.milesight.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DispositivoDTO {
    public int id;
    public String contexto;
    public String nombre;
    public Integer tipoDeDispositivoId;
    public Integer marcaId;
    public Integer modeloId;
    public Integer municipioId;
    public String municipio;
    public Integer provinciaId;
    public Integer empresaId;
    public Integer leyId;
    public Integer juzgadoId;
    
    @JsonProperty("frecuencia_de_recoleccion")
    @SerializedName("frecuencia_de_recoleccion")
    public int frecuenciaDeRecoleccion;
    
    public String equipamiento;
    public boolean relay;
    public String localidad;
    public String ubicacion;
    public Object geolocalizacion;
    
    @JsonProperty("ejido_urbano")
    @SerializedName("ejido_urbano")
    public String ejidoUrbano;
    
    public String homologacion;
    public String sentido;
    public String mano;
    
    @JsonProperty("tiempo_luz_roja")
    @SerializedName("tiempo_luz_roja")
    public Integer tiempoLuzRoja;
    @JsonProperty("tiempo_luz_amarilla")
    @SerializedName("tiempo_luz_amarilla")
    public Integer tiempoLuzAmarilla;
    @JsonProperty("tiempo_luz_verde")
    @SerializedName("tiempo_luz_verde")    
    public Integer tiempoLuzVerde;
    @JsonProperty("cantidad_de_carriles")
    @SerializedName("cantidad_de_carriles")
    public Integer cantidadDeCarriles;
    
    //public Date createdTimestamp;
    
    @JsonProperty("fecha_emision_disposicion_provincial")    
    @SerializedName("fecha_emision_disposicion_provincial")    
    public String fechaEmisionDisposicionProvincial;
    @JsonProperty("fecha_emision_disposicion_nacional")
    @SerializedName("fecha_emision_disposicion_nacional")
    public String fechaEmisionDisposicionNacional;
    
    public String status;
    
    @JsonProperty("path_disposicion_provincial")
    @SerializedName("path_disposicion_provincial")
    public String pathDisposicionProvincial;
    @JsonProperty("path_disposicion_nacional")
    @SerializedName("path_disposicion_nacional")
    public String pathDisposicionNacional;

    public Object provincia;
    
    @SerializedName("fecha_comienzo_operacion")
    private String fechaComienzoOperacion;
 
    @SerializedName("velocidad_permitida")   
	private String velocidadPermitida;
    
    private String fechaVigenciaDesde;
    
    private String fechaVigenciaHasta;

    @SerializedName("porcentaje_velocidad")
	private Integer porcentajeVelocidad;
    
    private boolean manual;
    
    public String statusDescripcion;
    
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss.SSS", timezone = "America/Argentina/Buenos_Aires")
    public Date fechaBaja;
    public String motivoBaja;
    
    public boolean suspendido;
    public String motivoSuspendido;
    public Date fechaSuspencion;


    private Integer horaInicioConstatacion;

    private Integer horarFinConstatacion;

    

	@Override
	public String toString() {
		return "DispositivoDTO [id=" + id + ", contexto=" + contexto + ", nombre=" + nombre + ", tipoDeDispositivoId="
				+ tipoDeDispositivoId + ", marcaId=" + marcaId + ", modeloId=" + modeloId + ", municipioId="
				+ municipioId + ", municipio=" + municipio + ", provinciaId=" + provinciaId + ", empresaId=" + empresaId
				+ ", leyId=" + leyId + ", juzgadoId=" + juzgadoId + ", frecuenciaDeRecoleccion="
				+ frecuenciaDeRecoleccion + ", equipamiento=" + equipamiento + ", relay=" + relay + ", localidad="
				+ localidad + ", ubicacion=" + ubicacion + ", geolocalizacion=" + geolocalizacion + ", ejidoUrbano="
				+ ejidoUrbano + ", homologacion=" + homologacion + ", sentido=" + sentido + ", mano=" + mano
				+ ", tiempoLuzRoja=" + tiempoLuzRoja + ", tiempoLuzAmarilla=" + tiempoLuzAmarilla + ", tiempoLuzVerde="
				+ tiempoLuzVerde + ", cantidadDeCarriles=" + cantidadDeCarriles + ", fechaEmisionDisposicionProvincial="
				+ fechaEmisionDisposicionProvincial + ", fechaEmisionDisposicionNacional="
				+ fechaEmisionDisposicionNacional + ", status=" + status + ", pathDisposicionProvincial="
				+ pathDisposicionProvincial + ", pathDisposicionNacional=" + pathDisposicionNacional + ", provincia="
				+ provincia + ", fechaComienzoOperacion=" + fechaComienzoOperacion + ", velocidadPermitida="
				+ velocidadPermitida + ", fechaVigenciaDesde=" + fechaVigenciaDesde + ", fechaVigenciaHasta="
				+ fechaVigenciaHasta + ", porcentajeVelocidad=" + porcentajeVelocidad + ", manual=" + manual + "]";
	}
    
	public String toStringCSV() {
		String SEPARADOR=";";
		
		return id + SEPARADOR + contexto + SEPARADOR + nombre + SEPARADOR
				+ tipoDeDispositivoId + SEPARADOR + marcaId + SEPARADOR + modeloId + SEPARADOR
				+ municipioId + SEPARADOR + municipio + SEPARADOR + provinciaId + SEPARADOR + empresaId
				+ SEPARADOR + leyId + SEPARADOR + juzgadoId + SEPARADOR
				+ frecuenciaDeRecoleccion + SEPARADOR + equipamiento + SEPARADOR + relay + SEPARADOR
				+ localidad + SEPARADOR + ubicacion + SEPARADOR + geolocalizacion + SEPARADOR
				+ ejidoUrbano + SEPARADOR + homologacion + SEPARADOR + sentido + SEPARADOR + mano
				+ SEPARADOR + tiempoLuzRoja + SEPARADOR + tiempoLuzAmarilla + SEPARADOR
				+ tiempoLuzVerde + SEPARADOR + cantidadDeCarriles + SEPARADOR
				+ fechaEmisionDisposicionProvincial + SEPARADOR
				+ fechaEmisionDisposicionNacional + SEPARADOR
				+ pathDisposicionProvincial + SEPARADOR + pathDisposicionNacional + SEPARADOR
				+ provincia + SEPARADOR + fechaComienzoOperacion + SEPARADOR
				+ velocidadPermitida + SEPARADOR + fechaVigenciaDesde + SEPARADOR
				+ fechaVigenciaHasta + SEPARADOR + porcentajeVelocidad + SEPARADOR + manual + SEPARADOR 
				+ status + SEPARADOR + statusDescripcion + SEPARADOR + fechaBaja + SEPARADOR + motivoBaja + SEPARADOR + suspendido + SEPARADOR + fechaSuspencion + SEPARADOR + motivoSuspendido + SEPARADOR;
				//+ status + SEPARADOR + statusDescripcion  + SEPARADOR + motivoBaja + SEPARADOR + suspendido + SEPARADOR + fechaSuspencion + SEPARADOR + motivoSuspendido + SEPARADOR;
	}
    
    
}
