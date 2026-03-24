package DTO;

public class UserDTO {

    private long id;
    private String nome;
    private String email;
    private String senha;
    private String telefone;
    private String cpf;
    private int endereco;

    public UserDTO(User entity) {
        this.id = entity.getid();
        this.nome = entity.getNome();
        this.email = entity.getEmail();
        this.senha = entity.getSennha();
        this.telefone = entity.getTelefone();
        this.cpf = entity.getCpf();
        this.endereco = entity.getEndereco();
    }
}
