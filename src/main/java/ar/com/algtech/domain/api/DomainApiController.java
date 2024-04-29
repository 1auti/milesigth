package ar.com.algtech.domain.api;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ar.com.algtech.domain.dto.DominioDTO;
import ar.com.algtech.domain.services.DominioService;
import ar.com.algtech.dto.TypedReturnMessageApiDTO;
import io.swagger.annotations.ApiOperation;

@RestController
@RequestMapping(AbstractBaseController.DOMAIN_API_BASE_URL)
@CrossOrigin(origins = "*")
public class DomainApiController extends AbstractBaseController {

	private final Log log = LogFactory.getLog(getClass());

	@Autowired
	private DominioService dominioService;

	@ApiOperation(value = "Method to list active payments", notes = "Method to list active payments")
	@GetMapping("/domain/{value}")
	public ResponseEntity<TypedReturnMessageApiDTO<DominioDTO>> getDomain(@PathVariable("value") String value,HttpServletRequest request) throws Exception {
		DominioDTO dto = dominioService.getDominio(getUserLoggedFromToken(request), value);
		return ResponseEntity.ok().body(TypedReturnMessageApiDTO.Ok("Dominio", dto));
	}

}
