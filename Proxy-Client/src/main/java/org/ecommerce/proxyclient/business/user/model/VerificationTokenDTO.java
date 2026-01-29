package org.ecommerce.proxyclient.business.user.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.ecommerce.proxyclient.business.constant.AppConstant;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class VerificationTokenDTO {
    private Integer verificationTokenId;
    private String token;

    @JsonFormat(pattern = AppConstant.LOCAL_DATE_FORMAT,shape = JsonFormat.Shape.STRING)
    @DateTimeFormat(pattern = AppConstant.LOCAL_DATE_FORMAT)
    private LocalDate expireDate;

    @JsonProperty("credential")
    @JsonInclude(value =JsonInclude.Include.NON_NULL)
    private CredentialDTO credentialDTO;
}
