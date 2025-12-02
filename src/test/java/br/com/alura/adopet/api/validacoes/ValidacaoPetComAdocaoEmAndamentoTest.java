package br.com.alura.adopet.api.validacoes;

import br.com.alura.adopet.api.dto.SolicitacaoAdocaoDto;
import br.com.alura.adopet.api.exception.ValidacaoException;
import br.com.alura.adopet.api.repository.AdocaoRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ValidacaoPetComAdocaoEmAndamentoTest {


    @InjectMocks
    ValidacaoPetComAdocaoEmAndamento validador;
    @Mock
    AdocaoRepository repository;

    @Mock
    SolicitacaoAdocaoDto dto;

    @Test
    void naoDevePermitirSolicitarAdocaoCasoPetJaTenhaSolicitacaoEmAndamento(){
        //arrange
        BDDMockito.given(repository
                .existeAdocaoEmAvaliacaoPorTutor(dto.idPet())).willReturn(true);

        //act + assert

        Assertions.assertThrows(ValidacaoException.class, () -> validador.validar(dto));

    }
    @Test
    void devePermitirSolicitarAdocaoCasoPetNaoSolicitacaoEmAndamento(){
        //arrange
        BDDMockito.given(repository
                .existeAdocaoEmAvaliacaoPorTutor(dto.idPet())).willReturn(false);

        //act + assert

        Assertions.assertDoesNotThrow(() -> validador.validar(dto));

    }

}