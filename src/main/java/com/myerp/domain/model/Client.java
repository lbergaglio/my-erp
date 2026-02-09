package com.myerp.domain.model;
import java.util.UUID;

public class Client {
    private final UUID id;
    private final String name;
    private final String cuitCuil;
    private final String email;
    private boolean active;

    public Client(UUID id, String name, String cuitCuil, String email) {
        this.id = id;
        this.name = name;
        this.cuitCuil = cuitCuil;
        this.email = email;
        this.active = true;
    }

    public UUID getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }

    public String getCuitCuil() {
        return cuitCuil;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }


    
    private void setActive(boolean active) {
        this.active = active;
    }
    public void activate() {
        setActive(true);
    }

    public void deactivate() {
        setActive(false);
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", cuitCuil='" + cuitCuil + '\'' +
                ", email='" + email + '\'' +
                ", active=" + active +
                '}';
    }
}
