// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gui.darkfall.components.SFComponentVitalstats$NamePosition;
import spenefett.gui.darkfall.components.SFComponentVitalstats$TextType;

public class hoq
extends npb {
    public static final nqn amiy = new nqn(SFComponentVitalstats$TextType.class);
    public static final nqn amiz = new nqn(SFComponentVitalstats$TextType.class);
    public static final nqn amja = new nqn(SFComponentVitalstats$TextType.class);
    public static final nqn amjb = new nqn(SFComponentVitalstats$TextType.class);
    public static final nqn crgj = new nqn(SFComponentVitalstats$NamePosition.class);
    public static final nrd crgk = new nrd(10, 90, 1);
    public static final hoq amjc = new hoq();

    public hoq() {
        super(hop.class, Arrays.asList(new npc(npx.bvgg, "DisplayCharacterName", new npw(true)), new npc(crgj, "NamePosition", new nqm(crgj, SFComponentVitalstats$NamePosition.AboveBars)), new npc(npx.bvgg, "DisplayHealthBar", new npw(true)), new npc(npx.bvgg, "DisplayStaminaBar", new npw(true)), new npc(npx.bvgg, "DisplayManaBar", new npw(true)), new npc(npx.bvgg, "DisplayAlignmentBar", new npw(true)), new npc(npx.bvgg, "DisplayPortrait", new npw(true)), new npc(amiy, "TextTypeHealth", new nqm(amiy, SFComponentVitalstats$TextType.ValueOnly)), new npc(amiz, "TextTypeStamina", new nqm(amiz, SFComponentVitalstats$TextType.ValueOnly)), new npc(amja, "TextTypeMana", new nqm(amja, SFComponentVitalstats$TextType.ValueOnly)), new npc(amjb, "TextTypeAlignment", new nqm(amjb, SFComponentVitalstats$TextType.StateOnly)), new npc(npx.bvgg, "DisplayWaypointIcon", new npw(true)), new npc(npx.bvgg, "FlashLowHealth", new npw(true)), new npc(crgk, "LowHealthThreshold", new nrc(30)), new npc(npx.bvgg, "ShowLowHealthThresholdMarker", new npw(false))));
    }

    @Override
    protected String mcv() {
        return "VitalStats Window Options";
    }
}

