package br.com.sosescolar.test;

import java.util.Optional;

public interface DenunciaRepository {
    Denuncia save(Denuncia denuncia);
    Optional<Denuncia> findByProtocolo(String protocolo);
}
