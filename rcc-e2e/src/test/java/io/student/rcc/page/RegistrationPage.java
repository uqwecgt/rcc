package io.student.rcc.page;

import com.codeborne.selenide.Condition;
import static com.codeborne.selenide.Selenide.$;
import com.codeborne.selenide.SelenideElement;

public class RegistrationPage {
  private final SelenideElement usernameInput = $("#username");
  private final SelenideElement passwordInput = $("#password");
  private final SelenideElement submitPasswordInput = $("#passwordSubmit");
  private final SelenideElement createUserBtn = $("button.form__submit");
  private final SelenideElement successfulRegistrationForm = $("p.form__subheader");
  private final SelenideElement validationUsernameError = $(".form__error");
  private final SelenideElement validationPasswordError = $("span.form__error");

  public RegistrationPage fillRegistrationForm(String userName, String password, String submitPassword) {
    usernameInput.setValue(userName);
    passwordInput.setValue(password);
    submitPasswordInput.setValue(submitPassword);
    return this;
  }

  public RegistrationPage clickRegisterButton() {
    createUserBtn.shouldBe(Condition.clickable).click();
    return this;
  }

  public boolean isSuccessfulRegistrationFormDisplayed() {
    return successfulRegistrationForm.text().contains("Добро пожаловать в Ro");
  }

  public boolean isErrorDisplayedIfUserExists(String userName) {
    return validationUsernameError.getText().equals(String.format("Username `%s` already exists", userName));
  }

  public boolean isErrorDisplayedIfPasswordsNotEqual() {
    return validationPasswordError.getText().trim().equals("Passwords should be equal");
  }
}
