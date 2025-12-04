package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class LionTest {

    @Mock
    Feline feline;

    @Test
    @DisplayName("Метод getKittens() без параметров возвращает значение из класса feline")
    void getKittensFromFeline() throws Exception {
        Mockito.when(feline.getKittens()).thenReturn(3);
        Lion lion = new Lion(feline,"Самец");
        int expected = 3;
        int actual = lion.getKittens();
        assertEquals(expected,actual,"Количество котят " + expected + " не совпадает с результатом " + actual);
        Mockito.verify(feline).getKittens();
    }

    @Test
    @DisplayName("Должна быть грива у самца льва")
    void doesHaveManeForMaleLion() throws Exception {
        Lion lion = new Lion(feline,"Самец");
        boolean actual = lion.doesHaveMane();
        assertTrue(actual,"Должна быть грива у самца льва");
    }

    @Test
    @DisplayName("Не должно быть гривы у самки льва")
    void doesNotHaveManeForFemaleLion() throws Exception {
        Lion lion = new Lion(feline,"Самка");
        boolean actual = lion.doesHaveMane();
        assertFalse(actual,"Не должно быть гривы у самки льва");
    }

    @Test
    @DisplayName("Некорректный вид животного выбросит исключение")
    void doesHaveManeThrowsException() throws Exception {
        assertThrows(Exception.class ,() -> new Lion(feline,"Гибрид"), "Должен быть выброшен Exception для недопустимого значения пола");
    }

    @Test
    @DisplayName("Львы употребляют в пищу мясо как \"Животные\", \"Птицы\", \"Рыбы\"")
    void getFoodEqualsLion() throws Exception {
        List<String> expected = List.of("Животные", "Птицы", "Рыбы");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expected);
        Lion lion = new Lion(feline,"Самец");
        List<String> actual = lion.getFood();
        assertEquals(expected,actual, "Неверный список еды для льва");
        Mockito.verify(feline).getFood("Хищник");
    }


}