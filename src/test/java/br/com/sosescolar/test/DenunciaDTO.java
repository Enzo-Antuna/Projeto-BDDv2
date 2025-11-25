package br.com.sosescolar.test;

public class DenunciaDTO {
    private Long id;
    private String protocolo;
    private String situacao;
    private String tipoDenuncia; // Simplificado de TipoDeDenun para String
    private String localOcorrencia;
    private String descricaoOcorrencia;
    private boolean identificacao;
    private String nomeAluno;
    private boolean dataOcorrencia;

    // Getters e Setters (simplificados para o teste)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getProtocolo() { return protocolo; }
    public void setProtocolo(String protocolo) { this.protocolo = protocolo; }
    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }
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
}
