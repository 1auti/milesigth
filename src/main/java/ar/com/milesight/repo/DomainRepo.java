package ar.com.milesight.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ar.com.milesight.model.DominioEntity;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
public interface DomainRepo extends  JpaRepository<DominioEntity, String> {
	
}
