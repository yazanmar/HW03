public class Client {

    private String username;
    private String password;
    private String status;
    private int years;

    public Client(String username, String password, String status, int years) {
        this.username = username;
        this.password = password;
        this.status = status;
        this.years = years;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getStatus() { return status; }
    public int getYears() { return years; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setStatus(String status) { this.status = status; }
    public void setYears(int years) { this.years = years; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Client)) return false;
        Client other = (Client) obj;
        return username.equals(other.username);
    }
}
