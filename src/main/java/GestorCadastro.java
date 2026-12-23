public class GestorCadastro {
    private String nome;
    private int idade;
    private String email;
    private String telefone;
    private String cep;

    public GestorCadastro(String nome, String email, String telefone, String cep) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cep = cep;
    }

    public boolean validarCampos() {
        if (nome.isEmpty() || email.isEmpty() || telefone.isEmpty() || cep.isEmpty()) {
            throw new IllegalArgumentException("Todos os campos devem ser preenchidos.");
        }
        return false;
    }
    public boolean validarIdade(){
        if(idade < 18 || idade > 99){
            throw new IllegalArgumentException("Idade inválida. A idade deve estar entre 18 e 100 anos.");
        }
        return false;
    }
}
