package melons.innocent.demos.buildings;

import com.example.fxsuite.building.Structure;
import com.example.fxsuite.building.WellHeld;
import com.example.fxsuite.bay.buildings.Refined;
import com.example.fxsuite.existence.Buildings;
import com.example.fxsuite.vulkan.bench.Asked;
import com.example.fxsuite.vulkan.bench.Roaming;
import com.example.fxsuite.vulkan.bench.Skies;
import com.example.fxsuite.vulkan.bench.play.Scripted;
import com.example.fxsuite.vulkan.flight.Flying;
import com.example.fxsuite.vulkan.onfoot.Engines;
import com.example.fxsuite.vulkan.onfoot.InScene;
import com.example.fxsuite.vulkan.onfoot.KeptOut;
import com.example.fxsuite.vulkan.onfoot.SurfaceWalk;
import melons.innocent.building.bench.Offered;
import melons.innocent.building.scenes.Explored;
import melons.innocent.core.motion.Spot;
import melons.innocent.core.scene.Frame;
import melons.innocent.lifts.spec.Well;
import melons.innocent.testkit.umbrella.AtWork;
import melons.innocent.testkit.umbrella.Stand;
import melons.innocent.testkit.umbrella.Subject;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The lifts in the towers of the bay: every tower keeps to what it says of its wells, which is all
 * that is asked of it, and in one of them a lift is ridden. */
class LiftsInTowersTest {

    private static final double TICK = 1.0 / 120;

    private final List<Offered> offered = new AllBuildings().offered().offered();

    private Offered named(final String name) {
        return offered.stream().filter(one -> one.name().equals(name)).findFirst().orElseThrow();
    }

    private List<Well> wells(final Offered one) {
        return one.built(one.sample()).wells();
    }

    private Subject subject(final Offered one) {
        return new Explored().subject(one.name(), one.thing(), one.built(one.sample()), List.of());
    }

    @Test
    void republicPlazaIsAKindByItselfWithFifteenLiftsInSixBanks() {
        final Offered plaza = named("Republic Plaza");
        assertEquals(new Buildings.RepublicPlaza(), plaza.thing());
        final List<Well> wells = wells(plaza);
        assertEquals(6, wells.size());
        assertEquals(15, wells.stream().mapToInt(well -> well.bank().cars()).sum());
        assertEquals("66", wells.getLast().bank().landings().getLast().name());
        assertEquals(26_290, wells.getLast().bank().landings().getLast().high(), 500);
    }

    @Test
    void everyTowerKeepsToWhatItSaysOfEachOfItsWells() {
        for (final Refined.Tower tower : Refined.TOWERS) {
            final Structure built = named(tower.name()).built(named(tower.name()).sample());
            assertTrue(!built.wells().isEmpty(), tower.name());
            for (final Well well : built.wells()) {
                assertEquals(List.of(), new WellHeld(well, built.solids()).problems(), tower.name());
            }
        }
    }

    @Test
    void calledInTheLobbyOfRepublicPlazaAndRiddenToTheSixtiethFloor() {
        final Offered plaza = named("Republic Plaza");
        final Subject subject = subject(plaza);
        final Well well = wells(plaza).getLast();
        // before its first lift, facing it
        final Frame stands = new Frame(new Spot(well.across(), 0, well.along()), well.turned());
        final double across = -(well.bank().cars() - 1) / 2.0 * 295;
        final Spot from = stands.outward(new Spot(across, 0, well.bank().shaft().deep() / 2 + well.wall() + 90));
        final Stand stand = new Stand(subject);
        final InScene setting = new InScene(stand.scene());
        final Engines engines = new Engines(setting, List.of(new SurfaceWalk(setting)));
        final Roaming going = new AtWork(stand, setting, engines).told(new Flying((x, z) -> 0, String.format(
                Locale.ENGLISH, "%.2f,%.2f,%.0f,0.1", from.across() / 100, from.along() / 100, well.turned() + 180),
                new KeptOut(setting), engines)).roaming(new Scripted("CONTROL:0.6;T;:2.5;SHIFT+W:0.8;:0.3;T;:0.2;SIX;"
                + ":0.1;ZERO;:0.2;T;@180:1;:7;W:50;:0.5"), Optional.empty(), new Skies(new Asked(0)));
        double highest = 0;
        while (!going.over()) {
            going.stepped(TICK);
            highest = Math.max(highest, going.motion().orElseThrow().at().up());
        }
        final double sixtieth = well.bank().landings().stream().filter(at -> at.name().equals("60")).findFirst()
                .orElseThrow().high();
        assertEquals(sixtieth, going.motion().orElseThrow().at().up(), 0.01, engines.said() + " " + highest);
        assertTrue(setting.scene().thing("the figure").attached().on().orElseThrow().thing().equals("Republic Plaza"),
                setting.scene().thing("the figure").attached() + "");
    }
}
