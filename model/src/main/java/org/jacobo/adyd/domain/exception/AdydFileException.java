package org.jacobo.adyd.domain.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AdydFileException extends RuntimeException {

    private String detailedMessage;

    public AdydFileException(String detailedMessage, String message) {
        super(message);
        this.detailedMessage=detailedMessage;

    }
}
