package ua.kpi.tzyapz.autorate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Юніт-тести для класу VoteValidator (вимоги BL-30, BL-40, BL-50, BL-80 з SRS 1.1).
 * Автор: Черкасова Вікторія (Інженер з тестування)
 * Рецензент: Виженко Андрій
 */
@Tag("unit")
@DisplayName("VoteValidator — валідація голосу (BL-30, BL-40, BL-50, BL-80)")
class VoteValidatorTest {

    private VoteValidator validator;

    @BeforeEach
    void setUp() {
        validator = new VoteValidator();
    }

    // ==================== BL-30: Один голос на пару (userId, modelId) ====================

    @Test
    @DisplayName("BL-30: повторний голос того самого користувача за ту саму модель відхиляється")
    void duplicateVoteSameUserSameModelRejected() {
        // Arrange
        List<Vote> existingVotes = List.of(
                new Vote("u1", "m1", 5, 1, "Чудовий автомобіль")
        );

        // Act
        List<String> errors = validator.validate("u1", "m1", 4, "Ще один відгук", existingVotes);

        // Assert
        assertAll("Перевірка відхилення дубліката голосу за BL-30",
                () -> assertFalse(errors.isEmpty(), "Перелік повідомлень про помилки не повинен бути порожнім"),
                () -> assertTrue(errors.contains("повторний голос"),
                        "Очікується повідомлення «повторний голос», отримано: " + errors)
        );
    }

    // BUG-M-03
    @Test
    @DisplayName("BL-30: голос того самого користувача за іншу модель приймається — D3")
    void sameUserDifferentModelAccepted() {
        // Arrange
        List<Vote> existingVotes = List.of(
                new Vote("u1", "m1", 5, 1, "Перший голос за модель m1")
        );

        // Act
        List<String> errors = validator.validate("u1", "m2", 4, "Голос за іншу модель m2", existingVotes);

        // Assert
        // Дефект D3: код перевіряє лише vote.userId().equals(userId) без урахування modelId
        assertTrue(errors.isEmpty(),
                "Голос за іншу модель має прийматися (очікується порожній список), отримано: " + errors + ". Дефект BUG-M-03");
    }

    // ==================== BL-40: Оцінка rating в межах 1..5 ====================

    @ParameterizedTest(name = "BL-40: невалідна оцінка rating = {0} відхиляється")
    @ValueSource(ints = {-1, 0, 6})
    @DisplayName("BL-40: оцінка поза межами 1..5 відхиляється")
    void ratingOutOfBoundsRejected(int invalidRating) {
        // Arrange
        List<Vote> existingVotes = List.of();

        // Act
        List<String> errors = validator.validate("u1", "m1", invalidRating, "Коректний коментар", existingVotes);

        // Assert
        assertAll("Перевірка відхилення невалідної оцінки " + invalidRating,
                () -> assertFalse(errors.isEmpty(), "Має повернутися повідомлення про помилку"),
                () -> assertTrue(errors.contains("оцінка поза межами 1..5"),
                        "Очікується повідомлення «оцінка поза межами 1..5», отримано: " + errors)
        );
    }

    // BUG-M-04
    @ParameterizedTest(name = "BL-40: валідна оцінка rating = {0} приймається")
    @ValueSource(ints = {1, 2, 3, 4, 5})
    @DisplayName("BL-40: валідна оцінка 1..5 приймається — D4")
    void validRatingAccepted(int validRating) {
        // Arrange
        List<Vote> existingVotes = List.of();

        // Act
        List<String> errors = validator.validate("u1", "m1", validRating, "Коректний коментар", existingVotes);

        // Assert
        // Дефект D4: у коді умова rating >= 5 замість rating > 5, тому оцінка 5 відхиляється
        assertTrue(errors.isEmpty(),
                "Оцінка " + validRating + " входить у діапазон 1..5 і має прийматися, отримано: " + errors + ". Дефект BUG-M-04");
    }

    // ==================== BL-50: Довжина коментаря 1..200 символів ====================

    @Test
    @DisplayName("BL-50: граничні значення довжини коментаря — 200 символів приймається, 201 відхиляється")
    void commentLengthBoundaries() {
        // Arrange
        List<Vote> existingVotes = List.of();
        String comment200 = "a".repeat(200);
        String comment201 = "a".repeat(201);

        // Act
        List<String> errors200 = validator.validate("u1", "m1", 4, comment200, existingVotes);
        List<String> errors201 = validator.validate("u1", "m1", 4, comment201, existingVotes);

        // Assert
        assertAll("Перевірка верхньої межі довжини коментаря (200 та 201 символ)",
                () -> assertTrue(errors200.isEmpty(),
                        "Коментар із 200 символів має прийматися, отримано: " + errors200),
                () -> assertTrue(errors201.contains("коментар задовгий"),
                        "Коментар із 201 символу має відхилятися з повідомленням «коментар задовгий», отримано: " + errors201)
        );
    }

    @Test
    @DisplayName("BL-50: коментар довжиною 1 символ (нижня межа) приймається")
    void singleCharCommentAccepted() {
        // Arrange
        List<Vote> existingVotes = List.of();
        String singleCharComment = "О";

        // Act
        List<String> errors = validator.validate("u1", "m1", 4, singleCharComment, existingVotes);

        // Assert
        assertTrue(errors.isEmpty(),
                "Коментар довжиною 1 символ має прийматися, отримано: " + errors);
    }

    // ==================== BL-80: Стоп-слова, невалідні входи та null ====================

    @ParameterizedTest(name = "BL-80: стоп-слово у коментарі \"{0}\" відхиляється")
    @ValueSource(strings = {
            "Це справжній SPAM у коментарі!",
            "Обережно, це scam.",
            "Переходьте на сайт Casino, вигравайте!",
            "Найкраще КАЗИНО онлайн"
    })
    @DisplayName("BL-80: окремі слова зі стоп-списку за замовчуванням відхиляються без урахування регістру та пунктуації")
    void stopWordsRejectedIgnoringCaseAndPunctuation(String commentWithStopWord) {
        // Arrange
        List<Vote> existingVotes = List.of();

        // Act
        List<String> errors = validator.validate("u1", "m1", 3, commentWithStopWord, existingVotes);

        // Assert
        assertAll("Перевірка відхилення стоп-слова у фразі: " + commentWithStopWord,
                () -> assertFalse(errors.isEmpty()),
                () -> assertTrue(errors.contains("недопустиме слово"),
                        "Очікується повідомлення «недопустиме слово», отримано: " + errors)
        );
    }

    @Test
    @DisplayName("BL-80: слово «spammer» (де стоп-слово є лише частиною слова) не відхиляється")
    void stopWordAsSubstringNotRejected() {
        // Arrange
        List<Vote> existingVotes = List.of();
        String comment = "Цей автор відомий як spammer на форумах";

        // Act
        List<String> errors = validator.validate("u1", "m1", 4, comment, existingVotes);

        // Assert
        assertTrue(errors.isEmpty(),
                "Підрядок «spam» у слові «spammer» не повинен викликати відхилення, отримано: " + errors);
    }

    @Test
    @DisplayName("BL-80: власний стоп-список через конструктор VoteValidator відхиляє задані слова")
    void customStopWords() {
        // Arrange
        VoteValidator customValidator = new VoteValidator(Set.of("реклама", "фейк"));
        List<Vote> existingVotes = List.of();

        // Act
        List<String> errorsBlocked = customValidator.validate("u1", "m1", 4, "Суцільна РЕКЛАМА!", existingVotes);
        List<String> errorsAllowed = customValidator.validate("u1", "m1", 4, "Тут є слово casino", existingVotes);

        // Assert
        assertAll("Перевірка роботи власного стоп-списку",
                () -> assertTrue(errorsBlocked.contains("недопустиме слово"),
                        "Слово з власного стоп-списку має відхилятися, отримано: " + errorsBlocked),
                () -> assertTrue(errorsAllowed.isEmpty(),
                        "Слово зі стандартного списку не має відхилятися при заданні власного, отримано: " + errorsAllowed)
        );
    }

    @Test
    @DisplayName("BL-80: передача null замість existingVotes, userId або modelId викликає IllegalArgumentException")
    void nullExistingVotesThrows() {
        // Arrange
        List<Vote> validVotes = List.of();

        // Act & Assert
        assertAll("Перевірка винятків при null-аргументах",
                () -> assertThrows(IllegalArgumentException.class,
                        () -> validator.validate("u1", "m1", 5, "Нормальний коментар", null),
                        "Очікується IllegalArgumentException при existingVotes = null"),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> validator.validate(null, "m1", 5, "Нормальний коментар", validVotes),
                        "Очікується IllegalArgumentException при userId = null"),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> validator.validate("u1", null, 5, "Нормальний коментар", validVotes),
                        "Очікується IllegalArgumentException при modelId = null")
        );
    }

    @ParameterizedTest(name = "BL-80: коментар \"{0}\" обробляється без виняткової ситуації")
    @NullSource
    @ValueSource(strings = {"", "Чудове авто 🚗🔥💯"})
    @DisplayName("BL-80: коментар з емодзі, порожній або null повертає перелік повідомлень без винятку")
    void emojiCommentDoesNotThrow(String comment) {
        // Arrange
        List<Vote> existingVotes = List.of();

        // Act & Assert
        List<String> errors = assertDoesNotThrow(
                () -> validator.validate("u1", "m1", 4, comment, existingVotes),
                "Метод validate не повинен кидати виняток для будь-якого коментаря"
        );
        assertNotNull(errors, "Повернутий перелік повідомлень не може бути null");
        if ("Чудове авто 🚗🔥💯".equals(comment)) {
            assertTrue(errors.isEmpty(), "Коментар із емодзі та валідною довжиною має прийматися");
        }
    }
}