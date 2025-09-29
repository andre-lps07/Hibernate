package com.example.demo;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Pessoa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @OneToOne
    @JoinColumn(name = "idDocumento", nullable = false)
    private Documento documento;
    
    @OneToMany(mappedBy = "pessoa", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Telefone> telefones;

    @ManyToMany
    @JoinTable(
        name = "pessoa_projeto",
        joinColumns = @JoinColumn(name = "idPessoa"),
        inverseJoinColumns = @JoinColumn(name = "idProjeto")
    )
    private Set<Projeto> projetos;

    public Pessoa() {
        //telefones = new LinkedList<Telefone>();
        //projetos = new HashSet<>();
    }

    public Pessoa(Long id, String nome, Documento documento, List<Telefone> telefones, Set<Projeto> projetos) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
        this.telefones = telefones;
        this.projetos = projetos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Documento getDocumento() {
        return documento;
    }

    public void setDocumento(Documento documento) {
        this.documento = documento;
    }

    public List<Telefone> getTelefones() {
        return telefones;
    }

    public void setTelefones(List<Telefone> telefones) {
        this.telefones = telefones;
    }

    public void addTelefone(Telefone telefone) {
        telefones.add(telefone);
    }

    public Set<Projeto> getProjetos() {
        return projetos;
    }

    public void setProjetos(Set<Projeto> projetos) {
        this.projetos = projetos;
    }

    public void addProjeto(Projeto projeto) {
        projetos.add(projeto);
    }

    @Override
    public String toString() {
        return "Pessoa [id=" + id + ", nome=" + nome + ", documento=" + documento + ", telefones=" + telefones
                + ", projetos=" + projetos + "]";
    }
    
    
}
