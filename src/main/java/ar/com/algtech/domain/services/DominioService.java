package ar.com.algtech.domain.services;

import ar.com.algtech.domain.dto.DominioDTO;
import ar.com.algtech.dto.UserLoggedDTO;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
public interface DominioService {

	DominioDTO getDominio(UserLoggedDTO userLogged, String dominio);
}
