package ar.com.algtech.domain.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.repository.query.Param;

import ar.com.algtech.domain.model.DominioEntity;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
public interface DomainRepo extends  JpaRepository<DominioEntity, String> {
	@Query("select p from Dominio p where p.dominio=:dominio")
	public Optional<DominioEntity> findByDominio(@Param("dominio") String dominio);
	
	
}
