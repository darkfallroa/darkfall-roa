// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class cua
extends hhv {
    private static final imh dZX = new imh(0.0, 2000.0);
    public static final cua dZY = new cua();

    public cua() {
        super(kqn.class, Arrays.asList(new byl(cvd.eaF, "CatchExceptions", new dvq(false)), new byl(cvd.eaF, "FullGuiDebug", new dvq(false)), new byl(cvd.eaF, "YieldEnabled", new dvq(false)), new byl(dZX, "YieldMillisecs", new cgt(20.0)), new byl(cvd.eaF, "Dump2DRequests", new dvq(false)), new byl(cvd.eaF, "DisplayBandwidth", new dvq(false)), new byl(cvd.eaF, "PrecreateBrowsers", new dvq(false))));
    }

    @Override
    protected String BT() {
        return "Debug Options";
    }
}

