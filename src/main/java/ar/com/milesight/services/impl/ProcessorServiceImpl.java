package ar.com.milesight.services.impl;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import ar.com.algtech.commons.api.helper.ApiHelper;
import ar.com.algtech.commons.date.DateHelper;
import ar.com.algtech.dto.UserLoggedDTO;
import ar.com.milesight.commons.AppConfiguration;
import ar.com.milesight.dto.DispositivoDTO;
import ar.com.milesight.dto.InfractionCode;
import ar.com.milesight.dto.MileSightDTO;
import ar.com.milesight.dto.ServiceData;
import ar.com.milesight.services.ProcessorService;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
@Component
public class ProcessorServiceImpl implements ProcessorService {
	private static final Logger logger = LoggerFactory.getLogger(ProcessorServiceImpl.class);

//	@Autowired
//	private ApplicationContext applicationContext;

	@Autowired
	private ApiHelper apiHelper;

	private Gson gson = new Gson();

	private AppConfiguration serviceConfig = AppConfiguration.getInstance();

	private List<DispositivoDTO> radarDevices;
	private List<DispositivoDTO> vlrDevices;

	@PostConstruct
	public void init() {
		logger.info("Processor Service: init method.");

	}

	@EventListener(ContextRefreshedEvent.class)
	public void contextRefreshedEvent() {
		System.out.println("ProcessorServiceImpl.contextRefreshedEvent()");
		
		getRadarDevices();
		getVlrDevices();
	}

	public List<DispositivoDTO> getRadarDevices() {
		if (radarDevices == null) {
			radarDevices = getDispositivos(null, null, true);
		}
		return radarDevices;
	}

	public List<DispositivoDTO> getVlrDevices() {
		if (vlrDevices == null) {
			vlrDevices = getDispositivos(null, null, false);
		}
		return vlrDevices;
	}
	
	
	@Scheduled(fixedRate= 1000 * 60 * 30) // cada 30 minutos
	@Override
	public void executeProcesoAutomaticosCortos() {
		logger.info("#####################################");
		logger.info("####### CARGANDO DISPOSITIVOS #######");
		logger.info("#####################################");
		this.radarDevices=null;
		this.vlrDevices=null;

		getRadarDevices();
		getVlrDevices();
	}


	@Override
	public List<DispositivoDTO> obtenerDatos(UserLoggedDTO userLogged, String contexto, String url) throws Exception {
		ResponseEntity<String> response = null;
		try {
			response = apiHelper.GET(url, null, null, null, new ParameterizedTypeReference<String>() {
			});
		} catch (Exception e) {
			logger.error("Error: {}", e);
		}

		if (response != null) {
			if (!response.getStatusCode().is2xxSuccessful()) {
				System.out.println(response.getBody());
				throw new Exception(response.getStatusCode().getReasonPhrase());
			}

			String body = response.getBody();
			if (body != null) {
				Type listOfDispositivos = new TypeToken<ArrayList<DispositivoDTO>>() {
				}.getType();
				
				System.out.println(">> "+body);

				List<DispositivoDTO> result = gson.fromJson(body, listOfDispositivos);

				result.stream().forEach(x -> x.setContexto(contexto));

				return result;
			}
		}

		return null;
	}

	@Override
	public DispositivoDTO obtenerDato(UserLoggedDTO userLogged, String contexto, String url) throws Exception {
		ResponseEntity<String> response = null;
		try {
			response = apiHelper.GET(url, null, null, null, new ParameterizedTypeReference<String>() {
			});
		} catch (Exception e) {
			logger.error("Error: {}", e);
		}

		if (response != null) {
			if (!response.getStatusCode().is2xxSuccessful()) {
				System.out.println(response.getBody());
				throw new Exception(response.getStatusCode().getReasonPhrase());
			}

			String body = response.getBody();
			if (body != null) {
				DispositivoDTO result = gson.fromJson(body, DispositivoDTO.class);

				return result;
			}
		}

		return null;
	}

	@Override
	public DispositivoDTO getDispositivoBySerieEquipo(UserLoggedDTO userLogged, String serieEquipo) {
		if (serviceConfig != null && !serviceConfig.getConfig().getServices().isEmpty()) {
			List<DispositivoDTO> lst =  getVlrDevices().stream().filter(x -> x.getNombre().equalsIgnoreCase(serieEquipo))
					.collect(Collectors.toList());

			if (!CollectionUtils.isEmpty(lst)) return lst.get(0);
		}

		return null;
	}

	@Override
	public List<DispositivoDTO> getDispositivos(UserLoggedDTO userLogged, String contexto, boolean isRadar) {
		if (serviceConfig != null && !serviceConfig.getConfig().getServices().isEmpty()) {

			System.out.println(String.format("Leyendo %s", isRadar ? "radares" : "vlr"));

			List<DispositivoDTO> result = new ArrayList<DispositivoDTO>();

			List<ServiceData> filtrado = serviceConfig.getConfig().getServices();

			if (contexto != null) {
				filtrado = filtrado.stream().filter(x -> x.getContext().equalsIgnoreCase(contexto))
						.collect(Collectors.toList());
			}

			if (filtrado != null && !CollectionUtils.isEmpty(filtrado)) {
				for (ServiceData data : filtrado) {
					String url = String.format("%s%s", data.getBaseUrl(), "/public/vlr");

					try {
						System.out.println("Calling to ##-> " + url);
						List<DispositivoDTO> dto = obtenerDatos(userLogged, data.getContext(), url);

						if (!CollectionUtils.isEmpty(dto)) {
							if (isRadar) {
								dto = dto.stream().filter(
										x -> (x.getTipoDeDispositivoId() == 1 || x.getTipoDeDispositivoId() == 2))
										.collect(Collectors.toList());
							} else {
								dto = dto.stream().filter(
										x -> (x.getTipoDeDispositivoId() != 1 && x.getTipoDeDispositivoId() != 2))
										.collect(Collectors.toList());
							}

							result.addAll(dto);
						}
					} catch (Exception e) {
						e.printStackTrace();
					}

				}
			}

			return result;
		}

		return null;
	}

	@Override
	public void processData(MileSightDTO dto) throws Exception {

		// 1. Extraer hora del evento
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dto.getTime());
		int horaEvento = calendar.get(Calendar.HOUR_OF_DAY);

		logger.info("Hora detectada: {}", horaEvento);

		// 2. Buscar dispositivo (solo una vez, no dos veces como lo tenías)
		DispositivoDTO dispositivoDTO = getDispositivoBySerieEquipo(null, dto.getDeviceSerialNumber());

		if (dispositivoDTO == null) {
			throw new Exception(String.format("El Dispositivo ('%s') no encontrado", dto.getDeviceSerialNumber()));
		}

		if (!dispositivoDTO.getStatus().equalsIgnoreCase("HABILITADO")) {
			throw new Exception(String.format("El Dispositivo ('%s') no está habilitado", dto.getDeviceSerialNumber()));
		}

		// 3. Validar configuración de horarios
		Integer horaInicio = dispositivoDTO.getHoraInicioConstatacion();
		Integer horaFin = dispositivoDTO.getHorarFinConstatacion();

		if (horaInicio == null || horaFin == null) {
			throw new Exception(String.format("El Dispositivo ('%s') no tiene configurado hora de constatación", dto.getDeviceSerialNumber()));
		}

		// 4. Validar horario de constatación
		boolean fueraDeHorario = false;

		// Si horaInicio == horaFin significa 24/7 (sin restricción)
		if (horaInicio.equals(horaFin)) {
			logger.info("Dispositivo configurado 24/7 - sin restricción horaria");
			fueraDeHorario = false;
		}
		// Horario diurno normal: ej 5-22 (5 AM a 10 PM)
		else if (horaInicio < horaFin) {
			if (horaEvento < horaInicio || horaEvento >= horaFin) {
				logger.info("Evento fuera de horario diurno: {} no está entre {} y {}",
						horaEvento, horaInicio, horaFin);
				fueraDeHorario = true;
			}
		}
		// Horario nocturno (cruza medianoche): ej 22-5 (10 PM a 5 AM)
		else if (horaInicio > horaFin) {
			// En horario nocturno, el evento está DENTRO si es >= horaInicio O < horaFin
			// Está FUERA si es >= horaFin Y < horaInicio
			if (horaEvento >= horaFin && horaEvento < horaInicio) {
				logger.info("Evento fuera de horario nocturno: {} no está entre {} y {}",
						horaEvento, horaInicio, horaFin);
				fueraDeHorario = true;
			}
		}

		// Si está fuera de horario, terminar aquí
		if (fueraDeHorario) {
			return;
		}

		logger.info("Buscando dispositivo: {}", dto.getDeviceSerialNumber());

		// 5. Validar código de infracción
		Optional<InfractionCode> icode = serviceConfig.getConfig().getCodes()
				.stream()
				.filter(x -> x.getAlias().equalsIgnoreCase(dto.getEventType()))
				.findFirst();

		if (!icode.isPresent()) {
			logger.error("Evento no identificado: '{}'", dto.getEventType());
			throw new Exception(String.format("Error: evento ('%s') no configurado", dto.getEventType()));
		}

		dto.setInfractionCode(icode.get().getInfractionCode());

		// 6. Validar filtro de tipo de vehículo
		if (icode.get().getFilter() != null) {
			String filter = icode.get().getFilter();
			if (dto.getVehicleType() != null && !dto.getVehicleType().equalsIgnoreCase(filter)) {
				logger.info("Tipo vehículo filtrado: esperado '{}' recibido '{}'", filter, dto.getVehicleType());
				return;
			}
		}

		// 7. Obtener contexto y enviar a SAIJz
		String contexto = dispositivoDTO.getContexto();
		logger.info("Dispositivo encontrado en contexto: {}", contexto);

		List<ServiceData> filtrado = serviceConfig.getConfig().getServices();

		if (contexto != null) {
			filtrado = filtrado.stream()
					.filter(x -> x.getContext().equalsIgnoreCase(contexto))
					.collect(Collectors.toList());
		}

		if (filtrado == null || CollectionUtils.isEmpty(filtrado)) {
			throw new Exception(String.format("No se encontró configuración de servicio para el contexto '%s'", contexto));
		}

		// 8. Enviar a cada servicio configurado
		for (ServiceData data : filtrado) {
			logger.info("Procesando infracción - Dominio: {} - Fecha: {}",
					dto.getLicensePlate(),
					DateHelper.dateToString(dto.getTime(), "dd/MM/yyyy HH:mm:ss"));

			String url = String.format("%s%s", data.getBaseUrl(), "/public/ms/ingesta");
			logger.info("Enviando a SAIJz: {}", url);

			ResponseEntity<String> response = apiHelper.POST(
					url, null, dto, null,
					new ParameterizedTypeReference<String>() {}
			);

			if (response != null && !response.getStatusCode().is2xxSuccessful()) {
				throw new Exception(String.format("Error en respuesta de SAIJz: %s", response.getStatusCode().getReasonPhrase()));
			}

			logger.info("Infracción enviada exitosamente");
		}
	}
	
}
