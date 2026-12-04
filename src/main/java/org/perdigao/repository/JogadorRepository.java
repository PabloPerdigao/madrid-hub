//JogadorRepository: executa as operações de acesso ao banco.
package org.perdigao.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.perdigao.entity.JogadorEntity;

@ApplicationScoped // uma única instânica compartilhada na aplicação
public class JogadorRepository implements PanacheRepository<JogadorEntity> {
}
