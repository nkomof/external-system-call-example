package com.mercedes_benz.alice.controller;

import com.mercedes_benz.alice.dto.ListResponseDto;
import com.mercedes_benz.alice.service.AliceUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.ws.rs.Produces;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user-details")
@Tag(name = "Search Corporate Directory")
public class AliceAccessTokenManagement {

    private final AliceUserService aliceUserService;


    @GetMapping("/alice-user")
    @Produces(MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get Alice User Details")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Successfully retrieved information", content = { @Content(mediaType = "application/json",
            schema = @Schema(implementation = ListResponseDto.class)) }),
            @ApiResponse(responseCode = "400", description = "Invalid api url supplied", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "401", description = "You are not authorized to view the resource", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "403", description = "Accessing the resource you were trying to reach is forbidden", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "404", description = "The resource you were trying to reach is not found", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "500", description = "Application failed to process the request", content = @Content(mediaType = "application/json")) })
    public ResponseEntity<ListResponseDto> getAliceUser(@RequestParam String userIdentity, @RequestParam String identityType) throws Exception {

        return new ResponseEntity<>(aliceUserService.findUser(userIdentity, identityType), HttpStatus.OK);
    }

}
