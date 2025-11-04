package br.com.fernanda.agenda.bean;

import java.util.Date;
import java.text.ParseException;
import com.agenda.dao.ContatoDao;
import com.agenda.model.ContatoModel;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@ManagedBean(name = "contatoBean")
@SessionScoped
public class ContatoBean implements Serializable {

    private String nome;
    private String email;
    private String endereco;
    private Date dataNascimento;
    private String mensagem;

    public String salvar() {

        try {
            if (dataNascimento == null) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro!", "A data de nascimento é obrigatória."));
                return null;
            }

            ContatoModel contato = new ContatoModel();
            contato.setNome(nome);
            contato.setEmail(email);
            contato.setEndereco(endereco);
            contato.setDataNascimento(dataNascimento);

            ContatoDao.contato.add(contato);

            FacesContext.getCurrentInstance().getExternalContext().getFlash().setKeepMessages(true);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso!", "Contato salvo: " + nome));

            limparFormulario();

            return "contato-salvo?faces-redirect=true";

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_FATAL, "Erro Inesperado!",
                            "Não foi possível salvar o contato. Detalhe: " + e.getMessage()));

            return null;
        }
    }

    public List<ContatoModel> getLista() {
        return ContatoDao.contato;
    }

    private void limparFormulario() {
        this.nome = null;
        this.email = null;
        this.endereco = null;
        this.dataNascimento = null;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
