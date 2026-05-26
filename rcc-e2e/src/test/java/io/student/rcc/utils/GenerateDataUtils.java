package io.student.rcc.utils;

import com.github.javafaker.Faker;

public class GenerateDataUtils {
  private static final Faker faker = new Faker();

  public static String generateRandomUsername() {
    return faker.name().username();
  }

  public static String generateRandomPassword() {
    return faker.internet().password(4, 6);
  }
}
