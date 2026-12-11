package ua.kpi.tzyapz.autorate;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@Tag("unit")
@DisplayName("RatingAggregator — BL-10, BL-20")
class RatingAggregatorTest {
    private RatingAggregator aggregator;
    @BeforeEach
    void setUp() { aggregator = new RatingAggregator(); }

    // Допоміжний метод створення голосу для тестів BL-10.
    private Vote vote(int rating, int reputation) {
        return new Vote("u1", "m1", rating, reputation, "Good car");
    }
    @Test
    @DisplayName("BL-10: зважене середнє")
    void weightedAverage() {
        var votes = List.of(vote(2, 1), vote(4, 3));
        assertEquals(3.5, aggregator.average(votes), 1e-9);
    }
    @Test
    @DisplayName("BL-10: порожній список")
    void emptyVotesReturnsZero() {
        assertEquals(0.0, aggregator.average(List.of()), 1e-9);
    }
    @Test
    @DisplayName("BL-10: один голос")
    void singleVoteReturnsItsRating() {
        assertEquals(5.0, aggregator.average(List.of(vote(5, 3))), 1e-9);
    }
    @Test
    @DisplayName("BL-10: HALF_UP — BUG-M-01")
    void weightedAverageRoundedHalfUp() {
        var votes = List.of(vote(5, 1), vote(5, 1), vote(5, 1), vote(4, 1));
        assertEquals(4.8, aggregator.average(votes), 1e-9, "BUG-M-01: 4.75 має округлюватися до 4.8");
    }
    @ParameterizedTest
    @ValueSource(ints = {0, 6})
    @DisplayName("BL-10: rating поза 1..5")
    void invalidRatingThrows(int rating) {
        assertThrows(IllegalArgumentException.class, () -> aggregator.average(List.of(vote(rating, 1))));
    }
    @ParameterizedTest
    @ValueSource(ints = {0, 4})
    @DisplayName("BL-10: reputation поза 1..3")
    void invalidReputationThrows(int reputation) {
        assertThrows(IllegalArgumentException.class, () -> aggregator.average(List.of(vote(3, reputation))));
    }
    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    @DisplayName("BL-20: n <= 0")
    void nonPositiveNReturnsEmpty(int n) {
        assertTrue(aggregator.topN(List.of(new CarModel("Audi", "A4", 4.0, 5)), n).isEmpty());
    }
    @Test
    @DisplayName("BL-20: п'ять голосів достатньо")
    void modelWithFiveVotesIncluded() {
        var model = new CarModel("Audi", "A4", 4.0, 5);
        assertEquals(List.of(model), aggregator.topN(List.of(model), 1));
    }
    @Test
    @DisplayName("BL-20: рівні рейтинги — за повною назвою без регістру")
    void equalRatingsSortedByFullNameIgnoringCase() {
        var a = new CarModel("audi", "A4", 4.0, 5);
        var b = new CarModel("BMW", "X5", 4.0, 5);
        var c = new CarModel("BMW", "X3", 4.0, 5);
        assertEquals(List.of(a, c, b), aggregator.topN(List.of(b, a, c), 3));
    }
    @Test
    @DisplayName("BL-20: null models")
    void nullModelsThrows() {
        assertThrows(IllegalArgumentException.class, () -> aggregator.topN(null, 1));
    }

    @Test
    @DisplayName("BL-20: Top-N упорядковано за рейтингом за спаданням")
    void topNOrdersByRatingDescending() {
        // arrange
        var low = new CarModel("Audi", "A4", 3.0, 5);
        var high = new CarModel("BMW", "X5", 5.0, 5);
        var mid = new CarModel("Ford", "Focus", 4.0, 5);

        // act
        var top = aggregator.topN(List.of(low, high, mid), 3);

        // assert
        assertEquals(List.of(high, mid, low), top);
    }

    @Test
    @DisplayName("BL-20: Top-N повертає не більше n моделей — найкращих за рейтингом")
    void topNReturnsAtMostNBestModels() {
        // arrange
        var m3 = new CarModel("Audi", "A4", 3.0, 5);
        var m5 = new CarModel("BMW", "X5", 5.0, 5);
        var m4 = new CarModel("Ford", "Focus", 4.0, 5);
        var m45 = new CarModel("Kia", "Ceed", 4.5, 5);

        // act
        var top = aggregator.topN(List.of(m3, m5, m4, m45), 2);

        // assert
        assertEquals(List.of(m5, m45), top);
    }
}
