package com.awsmcoder.accounts.controller;

import com.awsmcoder.accounts.Constants.AccountsConstants;
import com.awsmcoder.accounts.Constants.ApiDefinitionConstants;
import com.awsmcoder.accounts.dto.AccountsContactInfoDto;
import com.awsmcoder.accounts.dto.CustomerDto;
import com.awsmcoder.accounts.dto.ErrorResponseDto;
import com.awsmcoder.accounts.dto.ResponseDto;
import com.awsmcoder.accounts.service.IAccountService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.TimeoutException;

@Tag(
        name = "CRUD REST API for Accounts service",
        description = "CRUD REST API in Bank to CREATE,UPDATE,FETCH,DELETE"
)
@Slf4j
@RestController
@RequestMapping(value = "/api")
@RequiredArgsConstructor
@Validated
public class AccountController {

    @Value("${build.version}")
    private String buildVersion;

    private final IAccountService iAccountsService;

    private final Environment environment;

    private final AccountsContactInfoDto accountsContactInfoDto;

    @Operation(
            summary = "Create Account REST API",
            description = "Create Account Rest API"
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
        iAccountsService.createAccount(customerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201));
    }

    @Operation(summary = "Fetch Accounts Details",description = "Fetch Accounts details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = ApiDefinitionConstants.HTTP_RESPONSE_SUCCESS_DESC,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = CustomerDto.class))
            }),
            @ApiResponse(responseCode = "400",description = ApiDefinitionConstants.HTTP_RESPONSE_BAD_REQUEST,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = String.class))
            }),
            @ApiResponse(responseCode = "500",description = ApiDefinitionConstants.INTERNAL_SERVER_ERROR,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = ErrorResponseDto.class))
            })
            //Here we can add for all response code like 401,403.500,
    })
    @GetMapping("/fetch")
    public ResponseEntity<CustomerDto> fetchAccountDetails(@RequestParam
                                                           @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                           String mobileNumber) {
        CustomerDto customerDto = iAccountsService.fetchAccount(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(customerDto);
    }
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody CustomerDto customerDto) {
        boolean isUpdated = iAccountsService.updateAccount(customerDto);
        if(isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.MESSAGE_200));
        }else{
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AccountsConstants.STATUS_417, AccountsConstants.MESSAGE_417_UPDATE));
        }
    }


    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteAccountDetails(@RequestParam
                                                            @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                            String mobileNumber) {
        boolean isDeleted = iAccountsService.deleteAccount(mobileNumber);
        if(isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.MESSAGE_200));
        }else{
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AccountsConstants.STATUS_417, AccountsConstants.MESSAGE_417_DELETE));
        }
    }
    @Operation(summary = "Get Build information",description = "Get Build information that is deployed into accounts microservice")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = ApiDefinitionConstants.HTTP_RESPONSE_SUCCESS_DESC,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = String.class))
            }),
            @ApiResponse(responseCode = "400",description = ApiDefinitionConstants.HTTP_RESPONSE_BAD_REQUEST,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = String.class))
            }),
            @ApiResponse(responseCode = "500",description = ApiDefinitionConstants.INTERNAL_SERVER_ERROR,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = ErrorResponseDto.class))
            })
            //Here we can add for all response code like 401,403.500,
    })
    @Retry(name = "getBuildInfo", fallbackMethod = "getBuildInfoFallback")
    @GetMapping("/build-info")
    public ResponseEntity<String> buildInfo() {
        log.info("Get Build Version{} method call", buildVersion);
       // throw new TimeoutException();
        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }

    @Operation(summary = "Get Build information",description = "Get Build information that is deployed into accounts microservice")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = ApiDefinitionConstants.HTTP_RESPONSE_SUCCESS_DESC,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = String.class))
            }),
            @ApiResponse(responseCode = "400",description = ApiDefinitionConstants.HTTP_RESPONSE_BAD_REQUEST,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = String.class))
            }),
            @ApiResponse(responseCode = "500",description = ApiDefinitionConstants.INTERNAL_SERVER_ERROR,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = ErrorResponseDto.class))
            })
            //Here we can add for all response code like 401,403.500,
    })
    @RateLimiter(name = "getJavaVersion",fallbackMethod = "getJavaVersionFallback")
    @GetMapping("/java-version")
    public ResponseEntity<String> javaVersion(){
        log.info("Get Java Version{}", environment.getProperty("java.version"));
        return ResponseEntity.status(HttpStatus.OK).body(environment.getProperty("java.version"));
    }

    public ResponseEntity<String> getJavaVersionFallback(Throwable throwable){
        log.info("Get Java Version{} getJavaVersionFallback", environment.getProperty("java.version"));
        return ResponseEntity.status(HttpStatus.OK).body("JAVA 11");
    }
    @Operation(summary = "Get contact info",description = "Get contact info microservice")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = ApiDefinitionConstants.HTTP_RESPONSE_SUCCESS_DESC,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = String.class))
            }),
            @ApiResponse(responseCode = "400",description = ApiDefinitionConstants.HTTP_RESPONSE_BAD_REQUEST,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = String.class))
            }),
            @ApiResponse(responseCode = "500",description = ApiDefinitionConstants.INTERNAL_SERVER_ERROR,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = ErrorResponseDto.class))
            })
            //Here we can add for all response code like 401,403.500,
    })
    @GetMapping("/contact-info")
    public ResponseEntity<AccountsContactInfoDto> contactInfo(){
        return ResponseEntity.status(HttpStatus.OK).body(accountsContactInfoDto);
    }
    public ResponseEntity<String> getBuildInfoFallback(Throwable throwable){
        log.debug("getBuildInfoFallback() Invoked");
        return ResponseEntity.status(HttpStatus.OK).body("0.9");
    }
}
