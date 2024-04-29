/**
 *
 */
package ar.com.algtech.domain.commons;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Optional;
import java.util.Properties;
import java.util.function.Function;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.Validate;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemReader;
import org.springframework.beans.factory.annotation.Value;

import ar.com.algtech.domain.commons.exceptions.BackendException;
import ar.com.algtech.domain.commons.exceptions.BusinessException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Ing. Diego G. Farias
 */
@Slf4j
public class JwtTools {

    protected static String tokenSignedKey;

    @Value("#{systemProperties['PROPERTY_DIR'] ?: '/appvol/APP/DESEMBOLSOS'}")
    private String PROPERTIES_DIRECTORY;

    public String getTokenSignedKey() {

        if (tokenSignedKey == null) {
            Properties appProperties = this.loadAppProperties();
            String urlPublicKey = appProperties.getProperty("SEGURIDAD.TOKEN_PUBLIC_KEY");
            tokenSignedKey = "file://" + urlPublicKey;
        }

        return tokenSignedKey;

    }


    private String loadContentByClassPath(String path) {
        String dataContent = null;
        InputStream is = null;
        try {
            is = JwtTools.class.getResourceAsStream(path);
            if (is == null) is = JwtTools.class.getClassLoader().getResourceAsStream(path);
            dataContent = IOUtils.toString(is, Charset.defaultCharset());
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (is != null) {
                try {
                    is.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        return dataContent;
    }


//    public <T> T getPrivateKey(boolean rawbytes) throws BackendException {
//        byte[] bytesKey = null;
//
//        try {
//            if (tokenSigningKey.contains("://")) {
//                String protocol = "";
//                String path = "";
//
//                protocol = tokenSigningKey.substring(0, tokenSigningKey.indexOf("://"));
//                path = tokenSigningKey.substring(protocol.length() + 2);
//
//                String dataContent = null;
//
//                if (protocol.equalsIgnoreCase("classpath")) {
//                    dataContent = loadContentByClassPath(path);
//                } else {
//                    dataContent = IOUtils.toString(new URI(tokenSigningKey), Charset.defaultCharset());
//                }
//
//
//                if (dataContent != null) {
//                    PrivateKey pk = readPrivateKey(dataContent);
//                    return (T) pk;
//                }
//            }
//
//            bytesKey = Base64.getDecoder().decode(tokenSigningKey);
//        } catch (Exception e) {
//            log.error(e.getMessage());
//            throw new BackendException(e);
//        }
//
//
//        if (!rawbytes && bytesKey != null) {
//            KeyFactory kf;
//            try {
//                kf = KeyFactory.getInstance("RSA");
//                return (T) kf.generatePrivate(new PKCS8EncodedKeySpec(bytesKey));
//            } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
//                log.error(e.getMessage());
//                throw new BackendException(e);
//            }
//        }
//
//
//        return (T) bytesKey;
//    }

    private <T> T getPublicKey() throws BackendException {
        byte[] bytesKey = null;

        String protocol = "";
        String path = "";

        try {
            bytesKey = Base64.getDecoder().decode(getTokenSignedKey());
        } catch (IllegalArgumentException e) {
        }


        try {
            if (getTokenSignedKey().contains("://")) {
                protocol = getTokenSignedKey().substring(0, getTokenSignedKey().indexOf("://"));
                path = getTokenSignedKey().substring(protocol.length() + 2);

                String dataContent = null;

                if (protocol.equalsIgnoreCase("classpath")) {
                    dataContent = loadContentByClassPath(path);
                } else {
                    dataContent = IOUtils.toString(new URI(getTokenSignedKey()), Charset.defaultCharset());
                }

                if (dataContent != null) {
                    PublicKey pk = readPublicKey(dataContent);
                    return (T) pk;
                }

            }
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new BackendException(e);
        }

//		}

        if (bytesKey != null) {
            InputStream certstream = new ByteArrayInputStream(bytesKey);
            Certificate cert;
            try {
                cert = CertificateFactory.getInstance("X.509").generateCertificate(certstream);
                return (T) cert.getPublicKey();
            } catch (CertificateException e) {
                e.printStackTrace();
            }
        }

        return null;
    }


    public PrivateKey readPrivateKey(final String dataContent) throws NoSuchAlgorithmException, IOException, InvalidKeySpecException, NoSuchProviderException {
        Validate.notNull(dataContent);
        if (Security.getProvider("BC") == null) {
            Security.addProvider(new BouncyCastleProvider());
        }

        KeyFactory factory = KeyFactory.getInstance("RSA", "BC");
        return readPrivateKeyFromInputStream(factory, dataContent);
    }

    private PrivateKey readPrivateKeyFromInputStream(final KeyFactory factory, final String dataContent) throws InvalidKeySpecException, IOException {
        Validate.notNull(factory);
        Validate.notNull(dataContent);

        PemObject pemObject = null;
        try (PemReader pemReader = new PemReader(new StringReader(dataContent));) {
            pemObject = pemReader.readPemObject();
            byte[] content = pemObject.getContent();
            PKCS8EncodedKeySpec privKeySpec = new PKCS8EncodedKeySpec(content);
            return factory.generatePrivate(privKeySpec);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return null;
    }

    public RSAPublicKey readPublicKey(String dataContent) throws InvalidKeySpecException, IOException, NoSuchAlgorithmException, NoSuchProviderException {
        if (Security.getProvider("BC") == null) {
            Security.addProvider(new BouncyCastleProvider());
        }

        //KeyFactory factory = KeyFactory.getInstance("RSA","BC");
        try (PemReader pemReader = new PemReader(new StringReader(dataContent))) {
            CertificateFactory factory = CertificateFactory.getInstance("X.509", "BC");
            PemObject pemObject = pemReader.readPemObject();
            byte[] content = pemObject.getContent();
            X509EncodedKeySpec pubKeySpec = new X509EncodedKeySpec(content);
            Certificate cert = factory.generateCertificate(new ByteArrayInputStream(content));
            return (RSAPublicKey) cert.getPublicKey();
        } catch (CertificateException e) {
            log.error(e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    private byte[] loadFromFile(String filename) {
        try {
            String data = IOUtils.toString(new FileInputStream(filename), Charset.defaultCharset());
            data = replaceArmored(data);
            return Base64.getDecoder().decode(data);
        } catch (IOException e) {
            log.error(e.getMessage());
        }

        return new byte[]{};
    }

    private byte[] loadFromClasspath(String path) {
        InputStream is = JwtTools.class.getResourceAsStream(path);
        if (is == null) is = JwtTools.class.getClassLoader().getResourceAsStream(path);
        byte[] decoded = new byte[]{};
        try {
            decoded = Base64.getDecoder().decode(replaceArmored(IOUtils.toByteArray(is)));
        } catch (IOException e) {
            log.error(e.getMessage());
        }
        return decoded;
    }


    private String replaceArmored(String data) {
//        data = data.replace("-----BEGIN PUBLIC KEY-----", "");
//        data = data.replace("-----END PUBLIC KEY-----", "");
//
//        data = data.replace("-----BEGIN CERTIFICATE-----", "");
//        data = data.replace("-----END CERTIFICATE-----", "");
//
//        data = data.replace("-----BEGIN RSA PRIVATE KEY-----", "");
//        data = data.replace("-----END RSA PRIVATE KEY-----", "");

        data = data.replace("\r\n", "");

        return data;
    }

    private String replaceArmored(byte[] data) {
        return replaceArmored(new String(data));
    }


    public void validateAccessToken(String token) throws BusinessException {
        decodeToken(token);
    }

    public String getSubject(String token) {
        Optional<Claims> claims = parseClaims(token);
        return claims.isPresent() ? claims.get().getSubject() : "";
    }

    private Optional<Claims> parseClaims(String token) {
        String errorMsg = "";

        try {
            return Optional.ofNullable(Jwts.parserBuilder()
                    .setSigningKey((RSAPublicKey) getPublicKey()).build()
                    .parseClaimsJws(token)
                    .getBody());
        } catch (ExpiredJwtException ex) {
            errorMsg = "JWT was expired";
            log.error(errorMsg, ex.getMessage());
            throw new BusinessException(errorMsg);
        } catch (IllegalArgumentException ex) {
            errorMsg = "Token is null, empty or only whitespace";
            log.error(errorMsg, ex.getMessage());
            throw new BusinessException(errorMsg);
        } catch (MalformedJwtException ex) {
            errorMsg = "JWT is invalid";
            log.error(errorMsg, ex.getMessage());
            throw new BusinessException(errorMsg);
        } catch (UnsupportedJwtException ex) {
            errorMsg = "JWT is not supported";
            log.error(errorMsg, ex.getMessage());
            throw new BusinessException(errorMsg);
        } catch (SignatureException ex) {
            errorMsg = "JWT signature exception";
            log.error(errorMsg, ex.getMessage());
            throw new BusinessException(errorMsg);
        } catch (Exception ex) {
            errorMsg = "JWT general error";
            log.error(errorMsg, ex.getMessage());
            throw new BusinessException(errorMsg);
        }
    }

    public <T> T extractClaims(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = decodeToken(token);
        return claimsResolver.apply(claims);
    }


    public Claims decodeToken(String token) {
        Optional<Claims> claims = Optional.empty();
        try {
            claims = parseClaims(token);
        } catch (Exception e) {

        }
        return claims.get();
    }


    private Properties loadAppProperties() throws BusinessException {
        Properties props = new Properties();

        String pathProperties = String.format("%s/app.properties", PROPERTIES_DIRECTORY);
        URI uri = null;
        try {
            uri = new URI("file://" + pathProperties);
        } catch (URISyntaxException e) {
            throw new BusinessException(e.getMessage());
        }

        try (FileInputStream fis = new FileInputStream(new File(uri))) {
            props.load(fis);
        } catch (IOException e) {
            throw new BusinessException(e.getMessage());
        }

        return props;
    }

}
