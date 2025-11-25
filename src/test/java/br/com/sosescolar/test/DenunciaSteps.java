package br.com.sosescolar.test;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

// Importando as classes auxiliares que agora estão em arquivos separados no mesmo pacote
import br.com.sosescolar.test.DenunciaService;
import br.com.sosescolar.test.DenunciaDTO;
import br.com.sosescolar.test.Denuncia;
import br.com.sosescolar.test.DenunciaRepository;
import br.com.sosescolar.test.MockDenunciaRepository;


public class DenunciaSteps {

    private DenunciaService denunciaService;
    private DenunciaDTO denunciaDTO;
    private Exception exception;
    private DenunciaDTO resultadoDenuncia;

    @Given("I am a user of the S.O.S. School system")
    public void i_am_a_user_of_the_s_o_s_school_system() {
        // Inicializa o serviço com o mock do repositório
        denunciaService = new DenunciaService(new MockDenunciaRepository());
        denunciaDTO = new DenunciaDTO();
        // Valores padrão para campos não essenciais para o cenário
        denunciaDTO.setDataOcorrencia(true);
        denunciaDTO.setTipoDenuncia("Outros");
    }

    // --- Cenário: Tentativa de Denúncia Identificada sem Nome ---

    @When("I fill out the complaint form with the identification option")
    public void i_fill_out_the_complaint_form_with_the_identification_option() {
        denunciaDTO.setIdentificacao(true);
    }

    @When("I DO NOT inform my name")
    public void i_do_not_inform_my_name() {
        denunciaDTO.setNomeAluno(null); // Ou ""
    }

    @When("I inform the complaint type as {string}")
    public void i_inform_the_complaint_type_as(String tipo) {
        denunciaDTO.setTipoDenuncia(tipo);
    }

    @When("I inform the location as {string}")
    public void i_inform_the_location_as(String local) {
        denunciaDTO.setLocalOcorrencia(local);
    }

    @When("I inform the occurrence description as {string}")
    public void i_inform_the_occurrence_description_as(String descricao) {
        denunciaDTO.setDescricaoOcorrencia(descricao);
    }

    @Then("the system should return an error message")
    public void the_system_should_return_an_error_message() {
        // Este passo é apenas para o fluxo, o teste de exceção real está no passo seguinte
    }

    @Then("the error message should be {string}")
    public void the_error_message_should_be(String mensagemEsperada) {
        try {
            denunciaService.criarDenuncia(denunciaDTO);
            fail("Deveria ter lançado uma exceção.");
        } catch (IllegalArgumentException e) {
            exception = e;
            assertEquals(mensagemEsperada, exception.getMessage());
        }
    }

    // --- Cenário: Denúncia Identificada com Sucesso ---

    @When("I inform my name as {string}")
    public void i_inform_my_name_as(String nome) {
        denunciaDTO.setNomeAluno(nome);
    }

    @Then("the complaint should be created successfully")
    public void the_complaint_should_be_created_successfully() {
        try {
            resultadoDenuncia = denunciaService.criarDenuncia(denunciaDTO);
            assertNotNull(resultadoDenuncia);
        } catch (Exception e) {
            fail("Não deveria ter lançado exceção: " + e.getMessage());
        }
    }

    @Then("the protocol should be generated")
    public void the_protocol_should_be_generated() {
        assertNotNull(resultadoDenuncia.getProtocolo());
        assertTrue(resultadoDenuncia.getProtocolo().matches("\\d{8}-[A-Z0-9]{8}"));
    }

    @Then("the nameAluno field should contain {string}")
    public void the_name_aluno_field_should_contain(String nomeEsperado) {
        assertEquals(nomeEsperado, resultadoDenuncia.getNomeAluno());
    }

    // --- Cenário: Denúncia Anônima com Sucesso ---

    @When("I fill out the complaint form without the identification option")
    public void i_fill_out_the_complaint_form_without_the_identification_option() {
        denunciaDTO.setIdentificacao(false);
    }

    @Then("the nameAluno field should be empty")
    public void the_name_aluno_field_should_be_empty() {
        assertNull(resultadoDenuncia.getNomeAluno());
    }
}
