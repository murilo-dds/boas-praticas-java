package br.com.alura.adopet.api.repository;

import br.com.alura.adopet.api.model.Adocao;
import br.com.alura.adopet.api.model.StatusAdocao;
import br.com.alura.adopet.api.model.Tutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AdocaoRepository extends JpaRepository<Adocao, Long> {

    @Query("""
    SELECT COUNT(a) > 0
    FROM Adocao a
    WHERE a.tutor.id = :idTutor
      AND a.status = 'AGUARDANDO_AVALIACAO'
""")
    boolean existeAdocaoEmAvaliacaoPorTutor( Long idTutor);


    int countByTutorAndStatus(Tutor tutor, StatusAdocao statusAdocao);

}
