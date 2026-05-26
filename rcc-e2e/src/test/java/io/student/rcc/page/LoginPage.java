package io.student.rcc.page;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import com.codeborne.selenide.SelenideElement;

public class LoginPage {
  private final SelenideElement usernameInput = $x("//input[contains(@name, 'username')]");
  private final SelenideElement passwordInput = $x("//input[contains(@name, 'password')]");
  private final SelenideElement loginButton = $x("//button[contains(text(), 'Войти')]");
  private final SelenideElement registerBtn = $x("//a[contains(@href, 'register')]");
  private final SelenideElement validationLoginError = $("p.login__error");

  public LoginPage fillLoginForm(String username, String password) {
    usernameInput.setValue(username);
    passwordInput.setValue(password);
    return this;
  }

  public MainPage clickLoginButton() {
    loginButton.click();
    return new MainPage();
  }

  public RegistrationPage openRegistrationPage() {
    registerBtn.click();
    return new RegistrationPage();
  }

  public boolean isErrorDisplayedIfCredentialsNotEqual() {
    return validationLoginError.getText().trim().equals("Неверные учетные данные пользователя");
  }
}
