package ar.com.algtech.domain.model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import lombok.Data;


/**
 * The persistent class for the tipo_vehiculo database table.
 * 
 */
@Data
@Entity
@Table(name="tipo_vehiculo")
@NamedQuery(name="TipoVehiculoEntity.findAll", query="SELECT t FROM TipoVehiculoEntity t")
public class TipoVehiculoEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private Integer id;

	private String descripcion;

	public TipoVehiculoEntity() {
	}
	
	public TipoVehiculoEntity(Integer idTipoVehiculo) {
		this.id = idTipoVehiculo;
	}
	
	public TipoVehiculoEntity(Integer idTipoVehiculo, String descripcion) {
		this.id = idTipoVehiculo;
		this.descripcion=descripcion;
	}
	

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TipoVehiculoEntity other = (TipoVehiculoEntity) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

}