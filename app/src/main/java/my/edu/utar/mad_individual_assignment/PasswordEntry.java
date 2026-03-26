package my.edu.utar.mad_individual_assignment;

import java.io.Serializable;

public class PasswordEntry implements Serializable {
    private final int id;
    private final String siteName;
    private final String username;
    private final String password;
    private final String extraInfo;

    public PasswordEntry(int id, String siteName, String username, String password, String extraInfo) {
        this.id = id;
        this.siteName = siteName;
        this.username = username;
        this.password = password;
        this.extraInfo = extraInfo;
    }

    public int getId() { return id; }
    public String getSiteName() { return siteName; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getExtraInfo() { return extraInfo; }
}