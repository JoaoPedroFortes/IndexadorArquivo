package com.fortes.archive.repository;

import com.fortes.archive.entity.Arquivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArquivoRepository extends JpaRepository<Arquivo, Long> {

    @Query(value = """
                SELECT *
                FROM arquivo
                WHERE conteudo_tsv @@ to_tsquery('portuguese', :plainText || ':*') """, nativeQuery = true)
    List<Arquivo> getAllByPlainText(@Param("plainText") String plainText);
}
