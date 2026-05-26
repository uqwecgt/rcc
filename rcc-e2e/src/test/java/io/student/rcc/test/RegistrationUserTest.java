package io.student.rcc.test;

import com.codeborne.selenide.Selenide;
import io.student.rcc.config.Config;
import io.student.rcc.jupiter.annotation.User;
import io.student.rcc.jupiter.extension.SelenideExtension;
import io.student.rcc.model.UserJson;
import io.student.rcc.page.MainPage;
import io.student.rcc.page.RegistrationPage;
import static io.student.rcc.utils.GenerateDataUtils.generateRandomPassword;
import static io.student.rcc.utils.GenerateDataUtils.generateRandomUsername;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(SelenideExtension.class)
public class RegistrationUserTest {
  private static final Config CFG = Config.getInstance();

  @Test
  @DisplayName("Проверяем успешную регистрацию нового пользователя")
  public void checkSuccessfulUserRegistration() {
    final String username = generateRandomUsername();
    final String password = generateRandomPassword();
    assertTrue(
        registerNewUser(username, password, password).isSuccessfulRegistrationFormDisplayed(),
        "Регистрация не была совершена успешно"
    );
  }

  @User
  @Test
  @DisplayName("Проверяем отображение ошибки при регистрации существующего пользователя")
  public void shouldNotRegisterNewUserWithExistingUsername(UserJson user) {
    final String username = user.username();
    assertTrue(
        registerNewUser(username, user.password(), user.password()).isErrorDisplayedIfUserExists(username),
        "Ошибка в форме регистрации не отображается или регистрация пройдена"
    );
  }

  @Test
  @DisplayName("Проверяем отображение ошибки, если пароли не совпадают")
  public void shouldShowErrorIfRegistrationPasswordAndConfirmPasswordAreNotEqual() {
    final String username = generateRandomUsername();
    final String password = generateRandomPassword();
    final String confirmPassword = password + "_changed";
    assertTrue(
        registerNewUser(username, password, confirmPassword).isErrorDisplayedIfPasswordsNotEqual(),
        () -> String.format("Ошибка в форме регистрации не отображается или пароли не совпадают: %s/%s", password, confirmPassword)
    );
  }

  private RegistrationPage registerNewUser(String username, String password, String confirmPassword) {
    return Selenide.open(CFG.frontUrl(), MainPage.class)
        .clickLoginButton()
        .openRegistrationPage()
        .fillRegistrationForm(username, password, confirmPassword)
        .clickRegisterButton();
  }
}
