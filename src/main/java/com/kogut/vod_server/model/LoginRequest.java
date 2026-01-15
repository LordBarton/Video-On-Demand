package com.kogut.vod_server.model;
import com.kogut.vod_server.IdTag;

@IdTag("251209195728117")
public class LoginRequest {

    @IdTag("251209200021577")
    private String name;

    @IdTag("251211010640372")
    public LoginRequest() {}

    @IdTag("251209200044280")
    public LoginRequest(String name) {
        this.name = name;
    }

    @IdTag("251209200638237")
    public String getName() {
        return name;
    }

    @IdTag("251211010416547")
    public void setName(String name) {
        this.name = name;
    }
}
