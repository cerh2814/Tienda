package StepDefinition.login;

import io.cucumber.java.en.*;
import org.apache.commons.lang3.tuple.Pair;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
//import org.openqa.selenium.chrome.options.ChromeOptions;

public class LoginStep {
    WebDriver driver;
    WebDriverWait wait;

    @Given("el usuario ingresa a la plataforma de ebay.com")
    public void usuarioIngresaAEbay() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Configurar espera implícita
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.ebay.com");
        String titulo = driver.getTitle();
        System.out.println("Título de la página: " + titulo);
    }

    @Then("el título de la página debe ser {string}")
    public void validarTituloDeLaPagina(String tituloEsperado) {
        String tituloActual = driver.getTitle();
        tituloEsperado = "Artículos electrónicos, autos, ropa, objetos de colección, cupones y más | eBay";
        if (!tituloActual.equals(tituloEsperado)) {
            throw new AssertionError("El título de la página no coincide. Título actual: " + tituloActual);
        }
        System.out.println("Validación exitosa. Título de la página: " + tituloActual);
    }

    @When("el usuario busca {string}")
    public void buscarProducto(String producto) {
        driver.findElement(By.id("gh-ac")).sendKeys(producto);
        driver.findElement(By.id("gh-search-btn")).click();
    }

    @Then("se muestran los resultados de búsqueda para {string}")
    public void validarResultadosDeBusqueda(String producto) {
        // Usar espera explícita para asegurar que los resultados sean visibles
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> listaDeGorras = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@id=\"srp-river-results\"]")));
        System.out.println("Cantidad total de gorras: " + listaDeGorras.size());
    }

    @When("se selecciona el precio más alto y más bajo de las gorras")
    public void seleccionarEnvioMasAltoPrimero() {
        // Usar espera explícita para el menú desplegable
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement menuOrden = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"mainContent\"]/div[2]/div/div[2]/div[3]")));
        menuOrden.click();

        WebElement opcionEnvioMasAlto = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"s0-55-0-9-8-4-2-0-5[0]-72-50-1-@content-menu\"]/li[5]")));
        opcionEnvioMasAlto.click();
    }

    @Then("se muestra el precio de la primera posición de la gorra")
    public void mostrarPrecioPrimeraPosicion() {
        // Usar espera explícita para el primer precio
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement primerPrecioElemento = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"item4536c7e33a\"]/div/div[2]")));

        String precioTexto = primerPrecioElemento.getText();
        System.out.println("Precio de la primera gorra: " + precioTexto);
    }
}








