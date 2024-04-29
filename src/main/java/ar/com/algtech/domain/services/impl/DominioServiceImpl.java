package ar.com.algtech.domain.services.impl;

import java.util.Optional;

import javax.annotation.PostConstruct;

import org.mapstruct.factory.Mappers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;

import ar.com.algtech.domain.dto.DominioDTO;
import ar.com.algtech.domain.mappers.DominioMapper;
import ar.com.algtech.domain.model.DominioEntity;
import ar.com.algtech.domain.repo.DomainRepo;
import ar.com.algtech.domain.services.DominioService;
import ar.com.algtech.dto.UserLoggedDTO;


/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
@Service
public class DominioServiceImpl implements DominioService{
	private static final Logger logger = LoggerFactory.getLogger(DominioServiceImpl.class);
	
	@Autowired
	private ApplicationContext applicationContext;
	
	@Autowired
	private DomainRepo domainRepo;
	
	private DominioMapper mapper = Mappers.getMapper(DominioMapper.class);
	
	private Gson gson = new Gson();
	
	@PostConstruct
	public void init(){
		logger.info("DominioService: init method.");
	}		

	@Override
	public DominioDTO getDominio(UserLoggedDTO userLogged, String dominio) {
		Optional<DominioEntity> dto=domainRepo.findByDominio(dominio);
		return dto.isPresent()? mapper.toDTO(dto.get()):null;
	}
}
