package guru.qa.countries.exception;

public class CountryNotFoundException extends RuntimeException{

    public CountryNotFoundException(String code) {
        super("Страна с кодом: " + code + " не найдена");
    }
}
