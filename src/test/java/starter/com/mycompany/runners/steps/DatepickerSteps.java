package starter.com.mycompany.runners.steps;

import starter.com.mycompany.pages.DatepickerPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static org.assertj.core.api.Assertions.assertThat;
import org.openqa.selenium.WebElement;

/* * Esta clase es el 'director' de la prueba. 
 * Contiene los pasos de Cucumber (@Given, @When, @Then) y delega las interacciones
 * a la clase DatepickerPage (Page Object Model - POM).
 */

public class DatepickerSteps {

    // Serenity inyecta automáticamente la instancia de DatepickerPage aquí.
    // Así no tenemos que preocuparnos por inicializarla, ¡serenity se encarga!

    private DatepickerPage datepickerPage; 

    
    // ESCENARIO 1: Selección de una fecha válida
    
    
    @Given("el usuario abre la aplicación")
    public void abrirPaginaDatepicker() {
        datepickerPage.abrirPaginaElegirFoco();
    }

    @When("el usuario selecciona el día {string}")
    public void elUsuarioSeleccionaElDia(String dia) {
        datepickerPage.abrirDatepicker();
        datepickerPage.seleccionarDia(dia);
    }

    @Then("la fecha debería mostrarse como {string}")
    public void validarFechaSeleccionada(String fechaEsperada) {
        String valorActual = datepickerPage.obtenerValorCampoFecha();
        assertThat(valorActual)
            .as("La fecha seleccionada no coincide con la esperada")
            .isEqualTo(fechaEsperada);
    }

    
    // ESCENARIO 2: Selección de fecha en mes diferente
    

    @When("el usuario navega hasta {string} y selecciona el día {string}")
    public void elUsuarioNavegaYSeleccionaElDia(String mesAnioEsperado, String dia) {
        datepickerPage.abrirDatepicker();

        // Navegación (si el mes no es el actual, navega con las flechas)
        while (!datepickerPage.obtenerMesYAnioActual().equalsIgnoreCase(mesAnioEsperado)) {
            datepickerPage.irAlSiguienteMes();
        }

        // Una vez en el mes correcto, selecciona el día
        datepickerPage.seleccionarDia(dia);
    }

    
    // ESCENARIO 3: Validación de campo bloqueado
    

    @When("el usuario intenta ingresar texto en el campo de fecha")
    public void elUsuarioIntentaIngresarTextoEnElCampoDeFecha() {
        datepickerPage.intentarIngresarTexto("intento de texto"); 
    }

    @Then("el campo de fecha debe estar bloqueado para edición manual")
    public void elCampoDeFechaDebeEstarBloqueadoParaEdicionManual() {
        String currentValue = datepickerPage.obtenerValorCampoFecha();

        assertThat(currentValue)
            .as("El campo debería estar bloqueado, pero contiene el texto ingresado.")
            .doesNotContain("intento de texto");

        assertThat(currentValue)
            .as("El campo debería estar vacío después de intentar ingresar texto, indicando que está bloqueado.")
            .isEqualTo("");
    }
}