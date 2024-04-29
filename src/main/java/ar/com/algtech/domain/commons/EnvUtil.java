package ar.com.algtech.domain.commons;

import org.apache.commons.lang3.StringUtils;

public class EnvUtil {

    private static final String LOCAL = "LOCAL";

    public static String getEnv(String key, String defaultValue){
        String data = System.getenv(key);
        if (StringUtils.isEmpty(data)) data = System.getProperty(key);
        return (data!=null && !data.isEmpty())?data:defaultValue;
    }

    private EnvUtil() {
    }

    public static boolean isLocalEnvironment() {
        String stage = System.getProperty("STAGE");
        boolean local = false;
        if("DESA".equalsIgnoreCase(stage)){
            local = true;
        }
        return local;
    }

    public static boolean isLocalFileNetEnvironment() {
        String stage = System.getProperty("FILENET");
        boolean local = false;
        if(LOCAL.equalsIgnoreCase(stage)){
            local = true;
        }
        return local;
    }

    public static boolean isLocalPermisosEnvironment() {
        String stage = System.getProperty("PERMISOS");
        boolean local = false;
        if(LOCAL.equalsIgnoreCase(stage)){
            local = true;
        }
        return local;
    }

    public static boolean isLocalWsClientesEnvironment() {
        String stage = System.getProperty("WSCUSTOMER");
        boolean local = false;
        if(LOCAL.equalsIgnoreCase(stage)){
            local = true;
        }
        return local;
    }

    public static boolean isLocalWsClientesProductoEnvironment() {
        String stage = System.getProperty("WSCUSTOMERPROD");
        boolean local = false;
        if(LOCAL.equalsIgnoreCase(stage)){
            local = true;
        }
        return local;
    }

    public static boolean isLocalGarantiasEnvironment() {
        String stage = System.getProperty("GARANTIAS");
        boolean local = false;
        if(LOCAL.equalsIgnoreCase(stage)){
            local = true;
        }
        return local;
    }
}
