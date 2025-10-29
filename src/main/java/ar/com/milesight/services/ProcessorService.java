package ar.com.milesight.services;

import java.util.List;

import ar.com.algtech.dto.UserLoggedDTO;
import ar.com.milesight.dto.DispositivoDTO;
import ar.com.milesight.dto.MileSightDTO;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
public interface ProcessorService {

	List<DispositivoDTO> obtenerDatos(UserLoggedDTO userLogged, String contexto, String url) throws Exception;

	List<DispositivoDTO> getDispositivos(UserLoggedDTO userLogged, String contexto, boolean isRadar);

	DispositivoDTO obtenerDato(UserLoggedDTO userLogged, String contexto, String url) throws Exception;

	void processData(MileSightDTO dto) throws Exception;

	DispositivoDTO getDispositivoBySerieEquipo(UserLoggedDTO userLogged, String serieEquipo);

	void executeProcesoAutomaticosCortos();

}
