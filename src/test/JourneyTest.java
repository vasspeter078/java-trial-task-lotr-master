package test;

import main.Journey;
import main.entity.Encounter;
import main.entity.Enemy;
import main.entity.Hero;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class JourneyTest {

    private Journey journey;
    private Journey journey2;

    @Before
    public void setup() {
        List<Hero> heroes = new ArrayList<>(Arrays.asList(
                new Hero("Legolas", 50),
                new Hero("Gimli", 50),
                new Hero("Aragorn", 105),
                new Hero("Gandalf", 120),
                new Hero("Boromir", 20),
                new Hero("Trufa", 2),
                new Hero("Pippin", 2),
                new Hero("Samu", 1),
                new Hero("Frodó", 5)
        ));

        List<Encounter> encounters = new ArrayList<>(Arrays.asList(
                new Encounter(new Enemy("Goblin", 5), 20),
                new Encounter(new Enemy("Ork", 35), 10),
                new Encounter(new Enemy("Troll", 45), 2)
        ));

        journey = new Journey(heroes, encounters);

        List<Hero> heroes2 = new ArrayList<>(Arrays.asList(
                new Hero("Gandalf", 100),
                new Hero("Nori", 39),
                new Hero("Fili", 37),
                new Hero("Dori", 30),
                new Hero("Bofur", 31),
                new Hero("Gloin", 33),
                new Hero("Dwalin", 46),
                new Hero("Thorin", 49),
                new Hero("Balin", 31),
                new Hero("Oin", 32),
                new Hero("Bombur", 33),
                new Hero("Bifur", 34),
                new Hero("Ori", 31),
                new Hero("Kili", 30),
                new Hero("Bilbo", 2)
        ));

        List<Encounter> encounters2 = new ArrayList<>(Arrays.asList(
                new Encounter(new Enemy("Goblin", 5), 50),
                new Encounter(new Enemy("Troll", 45), 2),
                new Encounter(new Enemy("Ork", 35), 10)
        ));

        journey2 = new Journey(heroes2, encounters2);
    }

    @Test
    public void journey() {
        assertTrue(journey.startJourney());
        assertTrue(journey2.startJourney());
    }


}