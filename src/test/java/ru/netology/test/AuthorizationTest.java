package ru.netology.test;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.*;
import ru.netology.data.DataHelper;
import ru.netology.page.LoginPage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static ru.netology.data.DataHelper.generateRandomUser;
import static ru.netology.data.DataHelper.generateRandomVerificationCode;
import static ru.netology.data.SQLHelper.*;

public class AuthorizationTest {
    LoginPage loginPage = new LoginPage();
    DataHelper.AuthInfo authInfo = DataHelper.getAuthInfo();

    @AfterAll
    static void cleaningAllTables(){
        cleanDatabase();
    }

    @AfterEach
    void cleaningAuthCode(){
        cleanAuthCode();
    }


    @BeforeEach
    void setup(){
        loginPage = open("http://localhost:9999", LoginPage.class);
    }

    @Test
    @DisplayName("Should successfully login with valid user and valid verification code")
    void shouldLoginWithValidLogin(){
        var verificationPage = loginPage.validLogin(authInfo);
        var verificationCode = getVerificationCode();
        verificationPage.validVerify(verificationCode.getCode());
    }

    @Test
    @DisplayName("Should not login with random user")
    void shouldNotLoginWithRandomUser(){
        var randomUser = generateRandomUser();
        loginPage.login(randomUser);
        loginPage.verifyErrorNotification("Ошибка! \nНеверно указан логин или пароль");
   }

    @Test
    @DisplayName("Should not login with valid user and random verification code")
    void shouldNotLoginWithValidUserAndRamdomVerificationCode(){
        var verificationPage = loginPage.validLogin(authInfo);
        var randomVerificationCode = generateRandomVerificationCode();
        verificationPage.verify(randomVerificationCode.getCode());
        verificationPage.verifyErrorNotification("Ошибка! \nНеверно указан код! Попробуйте ещё раз.");
    }
}
