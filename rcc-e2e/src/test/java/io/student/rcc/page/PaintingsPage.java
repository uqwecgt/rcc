package io.student.rcc.page;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import com.codeborne.selenide.SelenideElement;

public class PaintingsPage {
  private final SelenideElement addPaintingBtn = $x("//button[contains(text(), 'Добавить картину')]");
  //на будущее оставил
  private final SelenideElement addArtist = $x("//button[contains(text(), 'Добавить картину')]");
  private final SelenideElement addMuseum = $x("//button[contains(text(), 'Добавить музей')]");
  private final SelenideElement searchPaintingsInput = $x("//input[contains(@placeholder, 'Искать картины...')]");
  private final SelenideElement searchPaintingsBtn = $x("//img[contains(@alt, 'Иконка поиска')]/ancestor::button");

  public boolean isAddPaintingBtnDisplayed() {
    return addPaintingBtn.shouldBe(visible).isDisplayed();
  }
}
