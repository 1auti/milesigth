/**
 * 
 */
package ar.com.algtech.domain.commons.redis;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

/**
 * @author Ing. Diego G. Farias
 *
 */
@Service
public class RedisUtil  {
	private Logger log = LoggerFactory.getLogger(getClass());
	public static String PREFIX_COMPANY = "iutrack.snapshot.%s";
    
	@Autowired
	private RedisTemplate<String, Object> redisTemplate;	
	
	@Autowired
	private StringRedisTemplate redisRepository;
	
	
	public void pushSnapshot(String key, Object value) {
		redisTemplate.delete(String.format(PREFIX_COMPANY, key));
		redisTemplate.opsForValue().set(String.format(PREFIX_COMPANY, key), value);
		//redisTemplate.opsForSet().add(String.format(PREFIX_COMPANY, key), value);
	}
	
	public Object getSnapshot(String key) {
		Object objs = redisTemplate.opsForValue().get(key);
		return objs;
	}
}
