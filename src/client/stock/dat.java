// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFDarkfallConfig;

public class dat
extends dav {
    public dat(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, nfu nfu2, float f, float f2, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, nfu.class, nfu2, new nfu(f), new nfu(f2), nlg2);
    }

    @Override
    protected Object app(String string) {
        float f = Float.parseFloat(string);
        return new nfu(f);
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof nfu);
        return new nly(Float.toString(((nfu)object).sbe()));
    }

    @Override
    protected asq hzv() {
        return new ask();
    }

    @Override
    protected Object aas(Object object) {
        assert (object instanceof nfu);
        return new nfu(((nfu)object).sbe());
    }

    @Override
    protected boolean hzw() {
        return true;
    }

    @Override
    protected Object aad(Object object, Object object2) {
        nfu nfu2 = (nfu)object;
        nfu nfu3 = (nfu)object2;
        nfu nfu4 = new nfu(SFDarkfallConfig.abr(nfu2.sbe(), nfu3.sbe()));
        return nfu4;
    }

    @Override
    protected boolean hzy() {
        return true;
    }

    @Override
    protected Object aab(Object[] objectArray, float[] fArray) {
        float f = 0.0f;
        for (int i = 0; i < objectArray.length; ++i) {
            nfu nfu2 = (nfu)objectArray[i];
            if (nfu2 == null) {
                return null;
            }
            f += nfu2.sbe() * fArray[i];
        }
        return new nfu(f);
    }

    @Override
    protected boolean hzx() {
        return true;
    }

    @Override
    protected Object aac(Object object, Object object2, float f) {
        return this.aaa((nfu)object, (nfu)object2, f);
    }

    private final nfu aaa(nfu nfu2, nfu nfu3, float f) {
        float f2 = nfu2.sbe();
        float f3 = nfu3.sbe();
        nfu nfu4 = new nfu(f2 + (f3 - f2) * f);
        return nfu4;
    }
}

