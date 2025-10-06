package starter.com.mycompany.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import net.serenitybdd.core.pages.WebElementFacade;

public class DatepickerPage extends PageObject {

    
    // 1. SELECTORES (Los 'By' para encontrar elementos)
    
    public static final By IFRAME_DEMO = By.tagName("iframe");
    public static final By CAMPO_FECHA = By.id("datepicker");
    public static final By SIGUIENTE_MES = By.xpath("//a[@title='Next']");
    public static final By PREVIO_MES = By.xpath("//a[@title='Prev']");
    public static final By HEADER_MES_ANIO = By.xpath("//div[@class='ui-datepicker-title']");


    
    // 2. MÉTODOS DE ACCIÓN Y CONSULTA
    

    /**
     * Navega a la URL y cambia el foco al iframe que contiene el datepicker.
     * Esta es la configuración inicial del @Given.
     */
    public void abrirPaginaElegirFoco() {
        openUrl("https://jqueryui.com/datepicker/");
        
        // Espera a que el iframe sea visible y cambia el foco a él
        find(IFRAME_DEMO).waitUntilVisible();
        getDriver().switchTo().frame(0);
        
        // Espera a que el campo de fecha dentro del iframe esté visible
        find(CAMPO_FECHA).waitUntilVisible();
    }

    /**
     * Hace clic en el campo de fecha para abrir el datepicker.
     */
    public void abrirDatepicker() {
        find(CAMPO_FECHA).click();
    }

    /**
     * Selecciona un día específico en el calendario.
     */
    public void seleccionarDia(String dia) {
        // Selector usando un XPath que busca el texto del día
        find(By.xpath("//a[text()='" + dia + "']")).click();
    }
    
    /**
     * Intenta ingresar texto directamente en el campo de fecha.
     * Se incluye el re-enfoque para garantizar que la acción ocurra en el iframe.
     */
    public void intentarIngresarTexto(String texto) {
        // Vuelve al contenido principal y al iframe antes de interactuar
        getDriver().switchTo().defaultContent(); 
        getDriver().switchTo().frame(0);
        
        find(CAMPO_FECHA).sendKeys(texto);
    }
    
    /**
     * Navega al mes siguiente en el calendario.
     */
    public void irAlSiguienteMes() {
        find(SIGUIENTE_MES).click();
    }

    /**
     * Método de consulta (Getter): obtiene el valor actual del campo de fecha.
     */
    public String obtenerValorCampoFecha() {
        return find(CAMPO_FECHA).getAttribute("value");
    }
    
    /**
     * Método de consulta: obtiene el texto actual del encabezado del calendario (Mes y Año).
     */
    public String obtenerMesYAnioActual() {
        // Devuelve el texto del elemento que contiene el mes y el año
        return find(HEADER_MES_ANIO).getText();
    }
}