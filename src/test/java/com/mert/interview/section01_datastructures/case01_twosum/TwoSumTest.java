package com.mert.interview.section01_datastructures.case01_twosum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TwoSumTest {

    private final TwoSum twoSum = new TwoSum();

    @Test
    @DisplayName("Mutlu yol: iki sayinin toplami hedefe esit ise indeksleri doner")
    void happyPath() {
        int[] nums = {2, 7, 11, 15};
        int[] result = twoSum.findIndices(nums, 9);

        assertThat(result).hasSize(2);
        assertThat(nums[result[0]] + nums[result[1]]).isEqualTo(9);
        assertThat(result[0]).isNotEqualTo(result[1]);
    }

    @Test
    @DisplayName("Hedef dizinin sonundaki iki eleman ile yakalanir")
    void targetAtEnd() {
        int[] nums = {1, 2, 3, 4, 5};
        int[] result = twoSum.findIndices(nums, 9);

        assertThat(result).hasSize(2);
        assertThat(nums[result[0]] + nums[result[1]]).isEqualTo(9);
    }

    @Test
    @DisplayName("Cozum yoksa bos dizi doner")
    void noSolutionReturnsEmpty() {
        int[] nums = {1, 2, 3};
        int[] result = twoSum.findIndices(nums, 100);

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Tekrar eden degerler ile iki farkli indeks dondurur")
    void duplicateValues() {
        int[] nums = {3, 3};
        int[] result = twoSum.findIndices(nums, 6);

        assertThat(result).hasSize(2);
        assertThat(result[0]).isNotEqualTo(result[1]);
        assertThat(nums[result[0]] + nums[result[1]]).isEqualTo(6);
    }

    @Test
    @DisplayName("Bos dizi girildiginde bos dizi doner")
    void emptyInput() {
        int[] result = twoSum.findIndices(new int[0], 5);

        assertThat(result).isEmpty();
    }
}
