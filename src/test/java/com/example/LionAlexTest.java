package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LionAlexTest {

    @Mock
    Feline feline;

    @Test
    @DisplayName("Возвращается список имён друзей льва Алекса")
    void getFriendsEqualsAlex() throws Exception {
        LionAlex alex = new LionAlex(feline);
        List<String> expected = List.of("Зебра Марти", "бегемот Глория", "жираф Мелман");
        List<String> actual = alex.getFriends();
        assertEquals(expected,actual,"Список друзей не льва Алекса");
    }

    @Test
    @DisplayName("Возвращается возвращает место, где живёт лев Алекс")
    void getPlaceOfLivingEqualsAlex() throws Exception {
        LionAlex alex = new LionAlex(feline);
        String expected = "Нью-Йоркский зоопарк";
        String actual = alex.getPlaceOfLiving();
        assertEquals(expected,actual,"В этом месте не живёт лев Алекс");
    }

    @Test
    @DisplayName("Возвращается 0 львят так как Алекс - самец")
    void getKittensReturnMaleLionAlex() throws Exception {
        LionAlex alex = new LionAlex(feline);
        int expected = 0;
        int actual = alex.getKittens();
        assertEquals(expected,actual,"Вернулись львята? Но ведь.... Алекс не мог..");
    }
}