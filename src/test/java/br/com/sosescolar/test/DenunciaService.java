package br.com.sosescolar.test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

// As classes Denuncia, DenunciaDTO e DenunciaRepository foram movidas para DenunciaSteps.java

public class DenunciaService {

    private final DenunciaRepository denunciaRepository;

    // Construtor para injeção de dependência (Mock)
    public DenunciaService(DenunciaRepository denunciaRepository) {
        this.denunciaRepository = denunciaRepository;
    }

    public DenunciaDTO criarDenuncia(DenunciaDTO dto) {
        Denuncia denuncia = new Denuncia();

        // Mapeamento simplificado
        denuncia.setTipoDenuncia(dto.getTipoDenuncia());
        denuncia.setLocalOcorrencia(dto.getLocalOcorrencia());
        denuncia.setDescricaoOcorrencia(dto.getDescricaoOcorrencia());
        denuncia.setIdentificacao(dto.isIdentificacao());
        denuncia.setDataOcorrencia(dto.isDataOcorrencia());

        // REGRA DE NEGÓCIO PRINCIPAL: Validação de identificação
        if (dto.isIdentificacao()) {
            if (dto.getNomeAluno() == null || dto.getNomeAluno().trim().isEmpty()) {
                throw new IllegalArgumentException("O nome do aluno é obrigatório para denúncias identificadas.");
            }
            denuncia.setNomeAluno(dto.getNomeAluno());
        }

        denuncia.setProtocolo(gerarProtocolo());
        // A situacao inicial "Recebida" é definida no mock Denuncia

        Denuncia denunciaSalva = denunciaRepository.save(denuncia);
        return toDTO(denunciaSalva);
    }

    private String gerarProtocolo() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String uuid = UUID.randomUUID().toString().toUpperCase().substring(0, 8);
        return timestamp + "-" + uuid;
    }

    private DenunciaDTO toDTO(Denuncia denuncia) {
        DenunciaDTO dto = new DenunciaDTO();
        dto.setId(denuncia.getId());
        dto.setTipoDenuncia(denuncia.getTipoDenuncia());
        dto.setLocalOcorrencia(denuncia.getLocalOcorrencia());
        dto.setDescricaoOcorrencia(denuncia.getDescricaoOcorrencia());
        dto.setIdentificacao(denuncia.isIdentificacao());
        dto.setNomeAluno(denuncia.getNomeAluno());
        dto.setDataOcorrencia(denuncia.isDataOcorrencia());
        dto.setSituacao(denuncia.getSituacao());
        dto.setProtocolo(denuncia.getProtocolo());
        return dto;
    }
}
