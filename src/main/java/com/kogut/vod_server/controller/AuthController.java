package com.kogut.vod_server.controller;
import com.kogut.vod_server.IdTag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.kogut.vod_server.model.LoginRequest;

@RestController
@IdTag("251209184731753")
public class AuthController {

    @IdTag("251209193428248")
    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginRequest request
    ) {
        if (request.getName() != null && !request.getName().isEmpty()) {
            return new ResponseEntity<>(request.getName(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
}
