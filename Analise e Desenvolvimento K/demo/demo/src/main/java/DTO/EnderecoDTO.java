package DTO;

public class EnderecoDTO {

    private long id;
    private String cep;
    private String bairro;
    private String rua;
    private String cidade;
    private String estado;
    private int numero;

    public UserDTO(User entity) {
        this.id = entity.getid();
        this.cep = entity.getCep();
        this.bairro = entity.getBairro();
        this.rua = entity.getRua();
        this.cidade = entity.getCidade();
        this.estado = entity.getEstado();

    }

}
