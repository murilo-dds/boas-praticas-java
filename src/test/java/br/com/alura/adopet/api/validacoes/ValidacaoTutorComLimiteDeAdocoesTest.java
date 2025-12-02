package br.com.alura.adopet.api.validacoes;

import br.com.alura.adopet.api.dto.SolicitacaoAdocaoDto;
import br.com.alura.adopet.api.exception.ValidacaoException;
import br.com.alura.adopet.api.model.StatusAdocao;
import br.com.alura.adopet.api.model.Tutor;
import br.com.alura.adopet.api.repository.AdocaoRepository;
import br.com.alura.adopet.api.repository.TutorRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ValidacaoTutorComLimiteDeAdocoesTest {

    @InjectMocks
    ValidacaoTutorComLimiteDeAdocoes validador;

    @Mock
    AdocaoRepository adocaoRepository;

    @Mock
    TutorRepository tutorRepository;

    @Mock
    SolicitacaoAdocaoDto dto;

    @Mock
    Tutor tutor;

    @Test
    void NaoDevePermitirTutorSolicitarAdocaoCasoTenhaCincoAdocoes(){
        //arrange
        BDDMockito.given(tutorRepository.getReferenceById(dto.idTutor())).willReturn(tutor);
        BDDMockito.given( adocaoRepository.countByTutorAndStatus(tutor, StatusAdocao.APROVADO)).willReturn(5);

        //act + assert
        Assertions.assertThrows(ValidacaoException.class, () -> validador.validar(dto));
    }

    @Test
    void devePermitirTutorSolicitarAdocaoCasoTenhaMenosDeCincoAdocoes(){
        //arrange
        BDDMockito.given(tutorRepository.getReferenceById(dto.idTutor())).willReturn(tutor);
        BDDMockito.given( adocaoRepository.countByTutorAndStatus(tutor, StatusAdocao.APROVADO)).willReturn(4);

        //act + assert
        Assertions.assertDoesNotThrow( () -> validador.validar(dto));
    }

}