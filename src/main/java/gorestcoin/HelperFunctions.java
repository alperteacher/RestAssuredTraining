package gorestcoin;

import net.datafaker.Faker;

import java.util.Locale;

public class HelperFunctions {
    public static String getFakeName(){
        Faker faker = new Faker(new Locale("tr"));

        String data = faker.name().fullName();
        return data;
    }

    public static String getFakeEmail(){
        Faker faker = new Faker(new Locale("tr"));

        String data = faker.internet().emailAddress();

        return data;
    }

}
