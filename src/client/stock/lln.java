// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class lln
extends npb {
    private static final nqf bdhu = new nqf(1.0E-5, 0.01);
    private static final nqf bdhv = new nqf(1.0E-4, 0.2);
    private static final nqf bdhw = new nqf(1.0E-5, 0.01);
    public static final lln bdhx = new lln();

    public lln() {
        super(llm.class, Arrays.asList(new npc(bdhu, "MouseXSensitivity", new nqe(0.0025)), new npc(bdhu, "MouseYSensitivity", new nqe(0.0025)), new npc(npx.bvgg, "MouseYInvert", new npw(false)), new npc(npx.bvgg, "MouseSmoothingEnabled", new npw(false)), new npc(bdhv, "MouseSmoothingAmount", new nqe(0.05)), new npc(bdhw, "JoystickXSensitivity", new nqe(5.0E-5)), new npc(bdhw, "JoystickYSensitivity", new nqe(5.0E-5)), new npc(bdhw, "JoystickZSensitivity", new nqe(5.0E-5)), new npc(npx.bvgg, "MultipleSensitivitiesEnabled", new npw(false)), new npc(bdhu, "MeleeSensitivity", new nqe(0.0025)), new npc(bdhu, "FirstPersonSensitivity", new nqe(0.0025)), new npc(npx.bvgg, "SideStepDoubleTapEnabled", new npw(true))));
    }

    @Override
    protected String mcv() {
        return "Input Options";
    }
}

