package io.student.rcc.page;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import com.codeborne.selenide.SelenideElement;

public class MainPage {
  private final SelenideElement paintingsNavBar = $x("//a[contains(@href, 'painting')]");
  private final SelenideElement loginButton = $x("//button[contains(text(), 'Войти')]");

  public PaintingsPage clickPaintingsNavBar() {
    paintingsNavBar.shouldBe(visible).click();
    return new PaintingsPage();
  }

  public LoginPage clickLoginButton() {
    loginButton.shouldBe(visible).click();
    return new LoginPage();
  }
}
