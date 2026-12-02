package br.com.yasuhei.miniecommerce.repository;

import br.com.yasuhei.miniecommerce.adapter.out.persistence.ProdutoEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from ProdutoEntity p where p.id = :id")
    Optional<ProdutoEntity> buscarParaAtualizar(@Param("id") Long id);
}