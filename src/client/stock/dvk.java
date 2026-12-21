// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;

public abstract class dvk
extends cgf {
    protected int znf;
    protected final boolean zpe = SFDarkfallConfig.sag() || SFDarkfallConfig.sah() || SFDarkfallConfig.bpli;
    protected SFEnvironmentObjectTypes zpf;
    protected static final long clql = -4000L;

    public abstract Object aqk(int var1);

    public abstract void aaa(int var1, Object var2);

    public void jtm() {
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() != 1792) {
            super.receiveResponse(sFResponseBase);
        }
    }

    public final SFEnvironmentObjectTypes jtn() {
        return this.zpf;
    }

    public void jto() {
    }

    protected static long bem(float f) {
        if (f <= 0.01f) {
            return -4000L;
        }
        long l = Math.round(2000.0 * Math.log10(f) / 50.0) * 50L;
        return Math.max(-4000L, l);
    }
}

