package Guia2.Inventario.Modelo;

public class Usuario {
    private int id;
    private String username;
    private String password;

    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public int getId()                       { return id; }
    public void setId(int id)                { this.id = id; }

    public String getUsername()              { return username; }
    public void setUsername(String u)        { this.username = u; }

    public String getPassword()              { return password; }
    public void setPassword(String p)        { this.password = p; }
}