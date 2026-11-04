public class User {
    private String cpf;
    private String name;
    private String email;

    public User(String cpf, String name, String email) {
        this.cpf = cpf;
        this.name = name;
        this.email = email;
    }

    public String getCpf() { return cpf; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s", cpf, name, email);
    }
}
