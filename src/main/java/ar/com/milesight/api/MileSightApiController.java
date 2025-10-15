package ar.com.milesight.api;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import ar.com.milesight.dto.MileSightDTO;
import ar.com.milesight.services.ProcessorService;
import lombok.AllArgsConstructor;
import lombok.Data;

@RestController
//@RequestMapping(AbstractBaseController.DOMAIN_API_BASE_URL)
@CrossOrigin(origins = "*")
public class MileSightApiController extends AbstractBaseController {

	private final Log log = LogFactory.getLog(getClass());

	@Autowired
	private ProcessorService dispositivoService;

	@Data
	@AllArgsConstructor
	private class HttpResult {
		private Integer statusCode;
		private String message;
		private String error;
	}
	
	@ResponseStatus(value=HttpStatus.NOT_FOUND)  // 404
    @ExceptionHandler({ Exception.class })
    public @ResponseBody HttpResult handleException(HttpServletRequest req, Exception ex) {
    	return new HttpResult(404, ex.getMessage(),"Not Found");
    }
	
	@RequestMapping(value="/ms/ingestation", method=RequestMethod.POST)
	public ResponseEntity<Void>  paymentv2EPagosTest(HttpServletRequest request,  HttpServletResponse response) throws Exception {		
		
		Gson gson = new GsonBuilder()
				 .setDateFormat("yyyy-MM-dd HH:mm:ss.SSS")
				 .create();
		
		System.out.println(String.format("RECEPCION MILESIGHT --> \n"));
		
		Map<String,String[]> data = request.getParameterMap();
		
		if (data!=null && !data.isEmpty()) {
			for (Map.Entry<String, String[]> entry: data.entrySet()) {
				System.out.println(String.format("Param (%s) --> %s", entry.getKey(), entry.getValue()[0]));
			}
		}
		
		System.out.println("\n\n");
		String body = IOUtils.toString(request.getReader());
		
		if (body!=null) {
			
			MileSightDTO mileSightDTO = gson.fromJson(body, MileSightDTO.class);
			
			System.out.println(String.format("BODY: \n%s",body));
		}
		
       	return new ResponseEntity(HttpStatus.OK);
	}
	
	
	
	@RequestMapping(value="/ms/ingesta", method=RequestMethod.POST, consumes = {"application/json;charset=UTF-8"})
	public ResponseEntity<String>  dataIngestion(@RequestBody MileSightDTO data,  HttpServletRequest request,  HttpServletResponse response) throws Exception {		
		
		System.out.println(String.format("MILESIGHT INGESTION --> \n"));
		
		try {
			dispositivoService.processData(data);
		} catch (Exception e) {
			return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
       	return new ResponseEntity(null,HttpStatus.OK);
	}

}
