package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class FelineTest {


    @Test
    @DisplayName("Кошачьи употребляют в пищу мясо \"Животных\", \"Птиц\" и \"Рыб\"")
    void eatMeatEqualsFeline() throws Exception {
        Feline feline = new Feline();
        List<String> expected = List.of("Животные", "Птицы", "Рыбы");
        List<String> actual = feline.eatMeat();
        assertEquals(expected,actual, "Неверный список еды для cемейства кошачьих");
    }


    @Test
    @DisplayName("Корректное возвращение названия семейства \"Кошачьи\"")
    void getFamilyNameEqualsFeline() {
        Feline feline = new Feline();
        String expected = "Кошачьи";
        String actual = feline.getFamily();
        assertEquals(expected, actual, "Семейство " + expected + " должно совпадать с " + actual);
    }


    @Test
    @DisplayName("Семейство не равно другому значению \"Мышиные\"")
    void getFamilyNotEqualsFeline() {
        Feline feline = new Feline();
        String expected = "Мышиные";
        String actual = feline.getFamily();
        assertNotEquals(expected, actual, "Семейство " + expected + " не должно совпадать с " + actual);
    }


    @Test
    @DisplayName("Работа метода getKittens() без параметров возвращает 1")
    void getKittensWithoutParameters() {
        Feline feline = new Feline();
        int expected = 1;
        int actual = feline.getKittens();
        assertEquals(expected,actual,"Количество котят " + expected + " не совпадает с результатом " + actual);
    }


    @ParameterizedTest
    @ValueSource(ints = {1, 20, 100})
    @DisplayName("Работа метода getKittens() с положительными числами")
    void testGetKittensWithPlusNumbers(int kittensCount) {
        Feline feline = new Feline();
        int actual = feline.getKittens(kittensCount);
        assertEquals(kittensCount,actual,"Количество котят " + kittensCount + " не совпадает с результатом " + actual);
    }


    @ParameterizedTest
    @ValueSource(ints = {-5, -33, -215})
    @DisplayName("Работа метода getKittens() с отрицательными числами")
    void testGetKittensWithMinusNumbers(int kittensCount) {
        Feline feline = new Feline();
        int actual = feline.getKittens(kittensCount);
        assertEquals(kittensCount,actual,"Отрицательное количество котят " + kittensCount + " не обрабатывается методом ");
    }


    @ParameterizedTest
    @ValueSource(ints = {0, Integer.MAX_VALUE, Integer.MIN_VALUE})
    @DisplayName("Работа метода на граничных значениях")
    void testGetKittensWithBoundaryNumbers(int kittensCount) {
        Feline feline = new Feline();
        int actual = feline.getKittens(kittensCount);
        assertEquals(kittensCount,actual,"Количество котят " + kittensCount + " не совпадает с результатом " + actual);
    }
}