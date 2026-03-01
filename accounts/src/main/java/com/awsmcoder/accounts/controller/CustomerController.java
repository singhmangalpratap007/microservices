package com.awsmcoder.accounts.controller;

import com.awsmcoder.accounts.Constants.ApiDefinitionConstants;
import com.awsmcoder.accounts.dto.CustomerDetailsDto;
import com.awsmcoder.accounts.dto.CustomerDto;
import com.awsmcoder.accounts.dto.ErrorResponseDto;
import com.awsmcoder.accounts.service.ICustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@Tag(
        name = "REST API for Customers for Bank service",
        description = "REST API in Bank to CREATE,UPDATE,FETCH,DELETE"
)
@Slf4j
@RestController
@RequestMapping(value = "/api")
@Validated
public class CustomerController {

    private final ICustomerService customerService;

    public CustomerController(ICustomerService customerService) {
        this.customerService = customerService;
    }

    @Operation(summary = "Fetch Customers Details",description = "Fetch Customers details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = ApiDefinitionConstants.HTTP_RESPONSE_SUCCESS_DESC,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = CustomerDetailsDto.class))
            }),
            @ApiResponse(responseCode = "400",description = ApiDefinitionConstants.HTTP_RESPONSE_BAD_REQUEST,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = String.class))
            }),
            @ApiResponse(responseCode = "500",description = ApiDefinitionConstants.INTERNAL_SERVER_ERROR,content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,schema = @Schema(implementation = ErrorResponseDto.class))
            })
            //Here we can add for all response code like 401,403.500,
    })
    @GetMapping("/fetchCustomerDetails")
    public ResponseEntity<CustomerDetailsDto> fetchCustomerDetails(@RequestParam
                                                                   @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                                   String mobileNumber) {
   CustomerDetailsDto customerDetailsDto =  customerService.fetchCustomerDetails(mobileNumber);

       return   ResponseEntity.status(HttpStatus.OK).body(customerDetailsDto);
    }
}
