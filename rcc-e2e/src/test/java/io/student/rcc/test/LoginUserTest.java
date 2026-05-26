package io.student.rcc.test;

import com.codeborne.selenide.Selenide;
import io.student.rcc.config.Config;
import io.student.rcc.jupiter.annotation.User;
import io.student.rcc.jupiter.extension.SelenideExtension;
import io.student.rcc.model.UserJson;
import io.student.rcc.page.LoginPage;
import io.student.rcc.page.MainPage;
import io.student.rcc.page.PaintingsPage;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(SelenideExtension.class)
public class LoginUserTest {
  private static final Config CFG = Config.getInstance();

  @User
  @Test
  @DisplayName("Проверяем успешную авторизацию пользователя")
  public void shouldSuccessFullUserLogin(UserJson userJson) {
    PaintingsPage paintingsPage = Selenide.open(CFG.frontUrl(), MainPage.class)
        .clickLoginButton()
        .fillLoginForm(userJson.username(), userJson.password())
        .clickLoginButton()
        .clickPaintingsNavBar();
    assertTrue(
        paintingsPage.isAddPaintingBtnDisplayed(),
        "Авторизация не была совершена успешно"
    );
  }

  @User
  @Test
  @DisplayName("Проверяем отображение ошибки при авторизации с неверным паролем")
  public void validationErrorIsDisplayedAfterLoginWithBadCredentials(UserJson user) {
    Selenide.open(CFG.frontUrl(), MainPage.class)
        .clickLoginButton()
        .fillLoginForm(user.username(), user.password() + "_changed")
        .clickLoginButton();
    assertTrue(
        new LoginPage().isErrorDisplayedIfCredentialsNotEqual(),
        "В форме авторизации не отобразилась валидационная ошибка"
    );
  }
}
