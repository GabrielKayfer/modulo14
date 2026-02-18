package cadastrocliente.domain;

import java.util.Objects;

public class Cliente {

    private String nome;
    private final String cpf;
    private String tel;
    private String end;
    private Integer numero;
    private String cidade;
    private String estado;

    public Cliente(String nome,
                   String cpf,
                   String tel,
                   String end,
                   String num,
                   String cidade,
                   String estado) {

        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("CPF é obrigatório.");
        }

        this.nome = nome != null ? nome.trim() : null;
        this.cpf = cpf.trim();
        this.tel = tel != null ? tel.trim() : null;
        this.end = end != null ? end.trim() : null;
        this.numero = (num != null && !num.trim().isEmpty())
                ? Integer.valueOf(num.trim())
                : null;
        this.cidade = cidade != null ? cidade.trim() : null;
        this.estado = estado != null ? estado.trim() : null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome != null ? nome.trim() : null;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel != null ? tel.trim() : null;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end != null ? end.trim() : null;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade != null ? cidade.trim() : null;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado != null ? estado.trim() : null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente)) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(cpf, cliente.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}
