package br.com.alura.adopet.api.validacoes;

import br.com.alura.adopet.api.dto.SolicitacaoAdocaoDto;
import br.com.alura.adopet.api.exception.ValidacaoException;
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
class ValidacaoTutorComAdocaoEmAndamentoTest {
    @InjectMocks
    ValidacaoTutorComAdocaoEmAndamento validacao;

    @Mock
    SolicitacaoAdocaoDto dto;

    @Mock
    TutorRepository repository;

    @Mock
    AdocaoRepository adocaoRepository;

    @Mock
    Tutor tutor;


    @Test
    void naoDevePerimirSolicitacaoDeAdocaoCasoTutorTenhaOutraSolicitacaoEmAndamento(){
        //arrange
        BDDMockito.given(repository.getReferenceById(dto.idTutor())).willReturn(tutor);
        BDDMockito.given(adocaoRepository.existeAdocaoEmAvaliacaoPorTutor(tutor.getId())).willReturn(true);



        //assert + act

        Assertions.assertThrows(ValidacaoException.class, () -> validacao.validar(dto));
    }
    @Test
    void devePerimirSolicitacaoDeAdocaoCasoTutorNaoTenhaOutraSolicitacaoEmAndamento(){
        //arrange
        BDDMockito.given(repository.getReferenceById(dto.idTutor())).willReturn(tutor);
        BDDMockito.given(adocaoRepository.existeAdocaoEmAvaliacaoPorTutor(tutor.getId())).willReturn(false);



        //assert + act

        Assertions.assertDoesNotThrow( () -> validacao.validar(dto));
    }
}