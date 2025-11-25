package br.com.sosescolar.test;

public class Denuncia {
    private Long id;
    private String tipoDenuncia;
    private String localOcorrencia;
    private String descricaoOcorrencia;
    private boolean identificacao;
    private String nomeAluno;
    private boolean dataOcorrencia;
    private String situacao = "Recebida"; // Valor inicial
    private String protocolo;

    // Getters e Setters (simplificados para o teste)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTipoDenuncia() { return tipoDenuncia; }
    public void setTipoDenuncia(String tipoDenuncia) { this.tipoDenuncia = tipoDenuncia; }
    public String getLocalOcorrencia() { return localOcorrencia; }
    public void setLocalOcorrencia(String localOcorrencia) { this.localOcorrencia = localOcorrencia; }
    public String getDescricaoOcorrencia() { return descricaoOcorrencia; }
    public void setDescricaoOcorrencia(String descricaoOcorrencia) { this.descricaoOcorrencia = descricaoOcorrencia; }
    public boolean isIdentificacao() { return identificacao; }
    public void setIdentificacao(boolean identificacao) { this.identificacao = identificacao; }
    public String getNomeAluno() { return nomeAluno; }
    public void setNomeAluno(String nomeAluno) { this.nomeAluno = nomeAluno; }
    public boolean isDataOcorrencia() { return dataOcorrencia; }
    public void setDataOcorrencia(boolean dataOcorrencia) { this.dataOcorrencia = dataOcorrencia; }
    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }
    public String getProtocolo() { return protocolo; }
    public void setProtocolo(String protocolo) { this.protocolo = protocolo; }
}
