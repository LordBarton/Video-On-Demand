package com.kogut.vod_client.model;
import com.kogut.vod_client.IdTag;

@IdTag("251209171725525")
public final class UserSession {

    @IdTag("251212210825895")
    private static UserSession INSTANCE = null;

    @IdTag("251212210833438")
    private String username;

    @IdTag("251209172747760")
    private UserSession() {
        this.username = null;
    }

    @IdTag("251209173148974")
    public static UserSession getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new UserSession();
        }
        return INSTANCE;
    }

    @IdTag("251209174127443")
    public String getUserName() {
        return this.username;
    }

    @IdTag("251209174234049")
    public void setUserName(String username) {
        this.username = username;
    }

    @IdTag("251209181055845")
    public boolean isLoggedIn() {
        return this.username != null;
    }

    @IdTag("251211004602884")
    public void logout() {
        this.username = null;
    }

}