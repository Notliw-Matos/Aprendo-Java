package Mod02.ex01;

import java.util.Locale;
import java.util.regex.Pattern;

public class Email {
    private String email;
    private static final Pattern PADRAO = Pattern.compile("^[^@\\\\s]+@[^@\\\\s]+$");


    public Email(){
    }

    public Email(String email){
        if(email == null || email.trim().isEmpty())
            throw new IllegalArgumentException("O email não pode ser nulo.");
        String normalizar = email.trim().toLowerCase(Locale.ROOT);
        if(!PADRAO.matcher(normalizar).matches())
            throw new IllegalArgumentException("Endereço de email invalido.");
        this.email = normalizar;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "EMAIL: " + email;
    }
}
