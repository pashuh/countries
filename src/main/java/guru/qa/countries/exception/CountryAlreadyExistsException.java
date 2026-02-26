package guru.qa.countries.exception;

public class CountryAlreadyExistsException extends RuntimeException{

    public CountryAlreadyExistsException(String code) {
        super("Страна с кодом: " + code + " уже существует");
    }
}
