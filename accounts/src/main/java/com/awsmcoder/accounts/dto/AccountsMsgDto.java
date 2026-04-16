package com.awsmcoder.accounts.dto;

/**
 * DTO for Accounts Message
 * @param accountNumber
 * @param name
 * @param email
 * @param mobileNumber
 */
public record AccountsMsgDto(Long accountNumber,String name,String email,String mobileNumber) {

}
