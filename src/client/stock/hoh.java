// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class hoh
extends npb {
    private static final nqf amey = new nqf(0.0, 2000.0);
    public static final hoh amez = new hoh();

    public hoh() {
        super(hog.class, Arrays.asList(new npc(npx.bvgg, "CatchExceptions", new npw(false)), new npc(npx.bvgg, "FullGuiDebug", new npw(false)), new npc(npx.bvgg, "YieldEnabled", new npw(false)), new npc(amey, "YieldMillisecs", new nqe(20.0)), new npc(npx.bvgg, "Dump2DRequests", new npw(false)), new npc(npx.bvgg, "DisplayBandwidth", new npw(false)), new npc(npx.bvgg, "PrecreateBrowsers", new npw(false))));
    }

    @Override
    protected String mcv() {
        return "Debug Options";
    }
}

