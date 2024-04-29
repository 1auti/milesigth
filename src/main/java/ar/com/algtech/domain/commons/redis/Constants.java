/**
 * 
 */
package ar.com.algtech.domain.commons.redis;

import ar.com.algtech.commons.env.EnvUtil;

/**
 * @author Ing. Diego G. Farias
 *
 */
public final class Constants {
	private final String ACCOUNT_SERVER_URL= EnvUtil.getEnv("ACCOUNT_SERVER_URL", "http://localhost:9080/v1/account");
}
