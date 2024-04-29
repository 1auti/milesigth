package ar.com.algtech.domain.commons;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Dario
 * @created 01/08/2023
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KeyValue {

    private String clave;

    private String valor;
}
