package io.student.rcc.jupiter.extension;

import com.codeborne.selenide.Selenide;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class SelenideExtension implements AfterEachCallback {

  @Override
  public void afterEach(@NotNull ExtensionContext context) {
    Selenide.closeWebDriver();
  }
}
