package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AnimalTest {


    @Test
    @DisplayName("Хищники употребляют в пищу мясо \"Животных\", \"Птиц\" и \"Рыб\"")
    void getFoodEqualsСarnivores() throws Exception {
        Animal animal = new Animal();
        List<String> expected = List.of("Животные", "Птицы", "Рыбы");
        List<String> actual = animal.getFood("Хищник");
        assertEquals(expected,actual, "Неверный список еды для хищников");
    }

    @Test
    @DisplayName("Травоядные употребляют в пищу \"Траву\" и \"Различные растения\"")
    void getFoodNotEqualsHerbivores() throws Exception {
        Animal animal = new Animal();
        List<String> expected = List.of("Трава", "Различные растения");
        List<String> actual = animal.getFood("Травоядное");
        assertEquals(expected,actual, "Неверный список еды для травоядных");
    }

    @Test
    @DisplayName("Некорректный вид животного выбросит исключение")
    void getFoodThrowsException() throws Exception {
        Animal animal = new Animal();
        assertThrows(Exception.class ,() -> animal.getFood("Вегетарианцы"), "Должен быть выброшен Exception для типа, отличающегося от \"Травоядное\", \"Хищник\"");
    }

    @Test
    @DisplayName("Метод должен возвращать корректные наименования семейств")
    void getFamilyReturnCorrectFamily() {
        Animal animal = new Animal();
        String expected = "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи";
        String actual = animal.getFamily();
        assertEquals(expected,actual, "Вернулись некорректный семейства животных");
    }
}