package ua.kpi.tzyapz.autorate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести керівника тестування: наскрізні тести, що фіксують дефекти модуля v1.
 * Автор: Керівник тестування (Андрій).
 */
@Tag("unit")
@DisplayName("LeadReviewTest — тести керівника (D2, D5, D8)")
class LeadReviewTest {

    private RatingAggregator aggregator;
    private VoteValidator validator;
    private ModelSearch search;

    @BeforeEach
    void setUp() {
        aggregator = new RatingAggregator();
        validator = new VoteValidator();
        search = new ModelSearch();
    }

    // ===== D2 / BUG-M-02: BL-20 — модель із 4 голосами не потрапляє в Top-N =====

    @Test
    @DisplayName("BL-20: модель із 4 голосами НЕ потрапляє (поріг ≥5) — D2")
    void modelWithFourVotesExcluded() {
        // arrange
        CarModel fourVotes = new CarModel("A", "B", 4.5, 4);

        // act
        List<CarModel> top = aggregator.topN(List.of(fourVotes), 10);

        // assert
        // Дефект D2: код має MIN_VOTES=3 і фільтр >3, тому модель із 4 голосами потрапить
        assertTrue(top.isEmpty(),
                "Модель із 4 голосами не має рангу (F-130: ≥5). Дефект BUG-M-02");
    }

    // ===== D5 / BUG-M-05: BL-50 — порожній коментар відхиляється =====

    @ParameterizedTest(name = "BL-50: коментар [{0}] відхиляється — D5")
    @NullSource
    @ValueSource(strings = {"", "   "})
    @DisplayName("BL-50: null, порожній або пробільний коментар → «коментар порожній» — D5")
    void emptyCommentRejected(String comment) {
        // act
        List<String> errors = validator.validate("u1", "m1", 5, comment, List.of());

        // assert
        // Дефект D5: код не перевіряє порожнечу
        assertTrue(errors.contains("коментар порожній"),
                "Коментар [" + comment + "] має бути відхилений. Дефект BUG-M-05");
    }

    // ===== D8 / BUG-M-08: BL-70 — сортування за спаданням =====

    @Test
    @DisplayName("BL-70: sortByRating — за спаданням — D8")
    void sortByRatingDescending() {
        // arrange
        List<CarModel> models = List.of(
                new CarModel("A", "a", 4.0, 10),
                new CarModel("B", "b", 5.0, 10),
                new CarModel("C", "c", 3.0, 10),
                new CarModel("D", "d", 4.5, 10)
        );

        // act
        List<CarModel> sorted = search.sortByRating(models);

        // assert
        assertEquals(4, sorted.size(), "У списку мають залишитися всі 4 моделі");
        
        assertEquals(5.0, sorted.get(0).rating(), 1e-9, "Перший — найвищий рейтинг (5.0)");
        assertEquals(4.5, sorted.get(1).rating(), 1e-9);
        assertEquals(4.0, sorted.get(2).rating(), 1e-9);
        assertEquals(3.0, sorted.get(3).rating(), 1e-9);
    }
}