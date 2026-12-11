package ua.kpi.tzyapz.autorate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Юніт-тести для класу ModelSearch (вимоги BL-60, BL-65, BL-70 з SRS 1.1).
 * Автор: Дегтяр Дмитро (Скрам-майстер)
 * Рецензент: Московський Євгеній або Черкасова Вікторія (не автор)
 *
 * Тест sortByRatingDescending (дефект D8 / BUG-M-08) лежить у LeadReviewTest (автор Виженко Андрій),
 * тому тут не дублюється; тут перевіряються решта правил BL-70.
 */
@Tag("unit")
@DisplayName("ModelSearch — пошук і сортування моделей (BL-60, BL-65, BL-70)")
class ModelSearchTest {

    private ModelSearch search;

    @BeforeEach
    void setUp() {
        search = new ModelSearch();
    }

    // ==================== BL-60: пошук за префіксом ====================

    @ParameterizedTest(name = "BL-60: запит \"{0}\" знаходить обидві моделі Lamborghini")
    @ValueSource(strings = {"lam", "LAM", "Lam"})
    @DisplayName("BL-60: пошук за префіксом назви марки без урахування регістру")
    void searchByMakePrefixIgnoringCase(String query) {
        // Arrange
        List<CarModel> catalog = List.of(
                new CarModel("Lamborghini", "Diablo", 4.6, 12),
                new CarModel("Ferrari", "F40", 4.2, 8),
                new CarModel("Lamborghini", "Aventador", 4.8, 20));

        // Act
        List<CarModel> found = search.search(query, catalog);

        // Assert
        assertEquals(2, found.size(), "Очікуються дві моделі Lamborghini, отримано: " + found);
        assertAll("Пошук за префіксом марки: " + query,
                () -> assertEquals("Diablo", found.get(0).name()),
                () -> assertEquals("Aventador", found.get(1).name()));
    }

    @Test
    @DisplayName("BL-60: пошук за префіксом назви моделі")
    void searchByModelPrefix() {
        // Arrange
        List<CarModel> catalog = List.of(
                new CarModel("Lamborghini", "Diablo", 4.6, 12),
                new CarModel("Ferrari", "F40", 4.2, 8));

        // Act
        List<CarModel> found = search.search("dia", catalog);

        // Assert
        assertEquals(1, found.size(), "Очікується одна модель, отримано: " + found);
        assertEquals("Diablo", found.get(0).name());
    }

    // BUG-M-06
    @ParameterizedTest(name = "BL-60: порожній запит [{0}] дає порожній результат — D6")
    @NullSource
    @ValueSource(strings = {"", "   "})
    @DisplayName("BL-60: null, порожній і пробільний запит дають порожній результат — D6")
    void blankQueryReturnsEmpty(String blankQuery) {
        // Arrange
        List<CarModel> catalog = List.of(
                new CarModel("Lamborghini", "Diablo", 4.6, 12),
                new CarModel("Ferrari", "F40", 4.2, 8));

        // Act
        List<CarModel> found = search.search(blankQuery, catalog);

        // Assert
        // Дефект D6: код для порожнього запиту повертає копію всього каталогу замість порожнього списку
        assertTrue(found.isEmpty(),
                "Порожній запит має давати порожній результат, отримано " + found.size() + " моделей. Дефект BUG-M-06");
    }

    @Test
    @DisplayName("BL-60: порядок результатів збігається з порядком вхідного списку, а не алфавітом")
    void resultOrderMatchesInputOrder() {
        // Arrange: за алфавітом «Audi» мала б стояти першою, у вхідному списку вона друга
        List<CarModel> catalog = List.of(
                new CarModel("Lamborghini", "Aventador", 4.8, 20),
                new CarModel("Audi", "A4", 4.0, 15),
                new CarModel("Ferrari", "F40", 4.2, 8));

        // Act
        List<CarModel> found = search.search("a", catalog);

        // Assert
        assertEquals(2, found.size(), "Очікуються Aventador (за моделлю) і Audi (за маркою), отримано: " + found);
        assertAll("Порядок результатів збігається з вхідним",
                () -> assertEquals("Aventador", found.get(0).name()),
                () -> assertEquals("A4", found.get(1).name()));
    }

    @Test
    @DisplayName("BL-60: models = null — IllegalArgumentException")
    void searchNullModelsThrows() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> search.search("lam", null),
                "Очікується IllegalArgumentException при models = null");
    }

    // ==================== BL-65: нечіткий пошук (потребує підтвердження замовником) ====================

    // BUG-M-07
    @Test
    @Disabled("BL-65 потребує підтвердження замовником (SRS 1.1, BUG-M-07); увімкнути після підтвердження")
    @DisplayName("BL-65: запит із однією помилкою («lamborgini», 10 символів) знаходить Lamborghini — D7")
    void fuzzySearchLevenshteinOne() {
        // Arrange
        List<CarModel> catalog = List.of(
                new CarModel("Lamborghini", "Diablo", 4.6, 12),
                new CarModel("Ferrari", "F40", 4.2, 8));

        // Act
        List<CarModel> found = search.search("lamborgini", catalog);

        // Assert
        // Дефект D7: нечіткого пошуку в модулі v1 немає, результат порожній
        assertEquals(1, found.size(), "Запит із відстанню Левенштейна 1 має знаходити Lamborghini. Дефект BUG-M-07");
        assertEquals("Diablo", found.get(0).name(), "Має бути знайдена саме Lamborghini Diablo");
    }

    // BUG-M-07
    @Test
    @Disabled("BL-65 потребує підтвердження замовником (SRS 1.1, BUG-M-07); увімкнути після підтвердження")
    @DisplayName("BL-65: короткий запит (3 символи) з помилкою не знаходить нічого — лише точний префікс")
    void shortQueryRequiresExactPrefix() {
        // Arrange
        List<CarModel> catalog = List.of(new CarModel("Lamborghini", "Diablo", 4.6, 12));

        // Act
        List<CarModel> found = search.search("lxm", catalog);

        // Assert
        assertTrue(found.isEmpty(), "Для запиту коротшого за 4 символи діє лише точний префікс, отримано: " + found);
    }

    // ==================== BL-70: сортування за рейтингом ====================

    @Test
    @DisplayName("BL-70: рівні рейтинги упорядковуються за повною назвою без урахування регістру")
    void equalRatingsSortedByFullName() {
        // Arrange
        List<CarModel> models = List.of(
                new CarModel("Lamborghini", "Diablo", 4.0, 10),
                new CarModel("audi", "A4", 4.0, 10),
                new CarModel("Lamborghini", "Aventador", 4.0, 10));

        // Act
        List<CarModel> sorted = search.sortByRating(models);

        // Assert
        assertEquals(3, sorted.size(), "Усі три моделі мають лишитися у результаті");
        assertAll("Алфавітний порядок при рівних рейтингах",
                () -> assertEquals("audi A4", sorted.get(0).fullName()),
                () -> assertEquals("Lamborghini Aventador", sorted.get(1).fullName()),
                () -> assertEquals("Lamborghini Diablo", sorted.get(2).fullName()));
    }

    @Test
    @DisplayName("BL-70: sortByRating повертає новий список, вхідний не змінюється")
    void inputListNotMutated() {
        // Arrange
        List<CarModel> input = new ArrayList<>(List.of(
                new CarModel("A", "a", 3.0, 10),
                new CarModel("B", "b", 5.0, 10),
                new CarModel("C", "c", 4.0, 10)));
        List<CarModel> before = new ArrayList<>(input);

        // Act
        List<CarModel> sorted = search.sortByRating(input);

        // Assert
        assertAll("Вхідний список не змінюється",
                () -> assertEquals(before, input, "Вхідний список змінився після sortByRating"),
                () -> assertNotSame(input, sorted, "Має повертатися новий список"));
    }

    @Test
    @DisplayName("BL-70: models = null — IllegalArgumentException")
    void sortByRatingNullModelsThrows() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> search.sortByRating(null),
                "Очікується IllegalArgumentException при models = null");
    }
}
