package melons.innocent.demos.buildings;

import com.example.fxsuite.bay.buildings.Refined;
import com.example.fxsuite.existence.Buildings;
import com.example.fxsuite.vulkan.bench.Asked;
import com.example.fxsuite.vulkan.bench.Roaming;
import com.example.fxsuite.vulkan.bench.Skies;
import com.example.fxsuite.vulkan.bench.play.Scripted;
import com.example.fxsuite.vulkan.flight.Flying;
import com.example.fxsuite.vulkan.onfoot.Doing;
import com.example.fxsuite.vulkan.onfoot.Engines;
import com.example.fxsuite.vulkan.onfoot.FourWalk;
import com.example.fxsuite.vulkan.onfoot.InScene;
import com.example.fxsuite.vulkan.onfoot.KeptOut;
import com.example.fxsuite.vulkan.onfoot.SurfaceWalk;
import melons.innocent.building.bench.Offered;
import melons.innocent.building.scenes.Explored;
import melons.innocent.core.scene.Laws;
import melons.innocent.testkit.umbrella.AtWork;
import melons.innocent.testkit.umbrella.Stand;
import melons.innocent.testkit.umbrella.Subject;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Every building there is, the older ones with the rest, gone about with no window as a bench's explorer has it:
 * each holds to the laws of an umbrella object and has something to be drawn as, and the bot and the robot dog, set
 * down before it, go up to it and are on their feet at the end.
 */
class BuildingsTest {

    /** How far before a thing a figure is set down, and how much further it has gone to be well within it. */
    private static final double BEFORE = 700;
    private static final double WITHIN = 200;

    private final List<Offered> offered = new AllBuildings().offered().offered();

    private Subject subject(final Offered one) {
        return new Explored().subject(one.name(), one.thing(), one.built(one.sample()), List.of());
    }

    private Offered named(final String name) {
        return offered.stream().filter(one -> one.name().equals(name)).findFirst().orElseThrow();
    }

    /** How far {@code figure}, 0 the bot and 1 the dog, has gone from before it, {@code script} done; on its feet. */
    private double gone(final Subject subject, final int figure, final String script) {
        final Stand stand = new Stand(subject);
        final InScene setting = new InScene(stand.scene());
        final Engines engines = new Engines(setting, List.of(new SurfaceWalk(setting), new FourWalk(setting)));
        engines.chosen(figure);
        final Roaming going = new AtWork(stand, setting, engines).told(new Flying((x, z) -> 0, String.format(
                Locale.ENGLISH, "%.2f,%.2f,180,0.3", stand.before().across() / 100, stand.before().along() / 100),
                new KeptOut(setting), engines)).roaming(new Scripted((figure == 0 ? "CONTROL:0.6" : "F;:0.8") + script),
                Optional.empty(), new Skies(new Asked(0)));
        while (!going.over()) {
            going.stepped(1.0 / 120);
        }
        assertEquals(Doing.ON_ITS_FEET, engines.doing(), subject.name() + ": " + engines.said());
        return going.motion().orElseThrow().at().minus(stand.before()).length();
    }

    @Test
    void eachIsCalledSomethingOfItsOwnAndAHouseIsOfferedInSeveralWays() {
        assertEquals(offered.size(), new HashSet<>(offered.stream().map(Offered::name).toList()).size());
        assertEquals(List.of("Generic House", "Container House", "Earth house", "Main office, a hut",
                "Body shop, a hut"), new AllBuildings().offered().ways(new Buildings.House()).stream()
                .map(Offered::name).toList());
    }

    @Test
    void whatIsSetOfEachCanBeReadAndMadeAgainByTheBench() {
        for (final Offered one : offered) {
            for (Class<?> set = one.sample().getClass(); set != null; set = set.getEnclosingClass()) {
                assertTrue(Modifier.isPublic(set.getModifiers()), set.getName());
            }
        }
    }

    @Test
    void eachHoldsToTheLawsAndIsGoneUpToByEitherFigure() {
        for (final Offered one : offered) {
            final Subject subject = subject(one);
            assertEquals(List.of(), new Laws(subject.umbrella(), 4).problems(), one.name());
            assertFalse(subject.worn().isEmpty(), one.name());
            assertTrue(gone(subject, 0, ";W:3;:1.5") > 250, one.name());
            assertTrue(gone(subject, 1, ";W:3;:1.5") > 250, one.name());
        }
    }

    @Test
    void everyTowerOfTheBayIsGoneIntoByItsLobby() {
        for (final Refined.Tower tower : Refined.TOWERS) {
            assertTrue(gone(subject(named(tower.name())), 0, ";W:3;:1") > BEFORE + WITHIN, tower.name());
        }
    }

    @Test
    void aHutIsGoneIntoOnceItsDoorIsOpened() {
        for (final String name : List.of("Earth house", "Main office, a hut", "Body shop, a hut")) {
            final Subject hut = subject(named(name));
            final double shut = gone(hut, 0, ";W:3;:1");
            final double open = gone(hut, 0, ";W:3;:0.3;T;:1.8;W:0.6;:0.5");
            assertTrue(open > shut + 100, name + ": " + shut + ", and opened " + open);
        }
    }
}
