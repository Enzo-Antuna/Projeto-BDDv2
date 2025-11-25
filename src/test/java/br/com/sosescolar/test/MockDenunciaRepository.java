package br.com.sosescolar.test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class MockDenunciaRepository implements DenunciaRepository {
    private final Map<String, Denuncia> storage = new HashMap<>();
    private long nextId = 1;

    @Override
    public Denuncia save(Denuncia denuncia) {
        if (denuncia.getId() == null) {
            denuncia.setId(nextId++);
        }
        storage.put(denuncia.getProtocolo(), denuncia);
        return denuncia;
    }

    @Override
    public Optional<Denuncia> findByProtocolo(String protocolo) {
        return Optional.ofNullable(storage.get(protocolo));
    }
}
