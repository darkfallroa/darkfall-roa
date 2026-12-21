// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;

public class daq
extends dao {
    public daq(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, SFColorRGBA sFColorRGBA, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, sFColorRGBA, SFColorRGBA.class, nlg2);
    }

    @Override
    protected Object app(String string) {
        return SFColorRGBA.parseColorRGBA(string);
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof SFColorRGBA);
        SFColorRGBA sFColorRGBA = (SFColorRGBA)object;
        return new nly(sFColorRGBA.r + "," + sFColorRGBA.g + "," + sFColorRGBA.b + "," + sFColorRGBA.a);
    }

    @Override
    protected asq hzv() {
        return new asi();
    }

    @Override
    protected Object aas(Object object) {
        return new SFColorRGBA((SFColorRGBA)object);
    }

    @Override
    protected boolean hzw() {
        return true;
    }

    @Override
    protected Object aad(Object object, Object object2) {
        SFColorRGBA sFColorRGBA = (SFColorRGBA)object;
        SFColorRGBA sFColorRGBA2 = (SFColorRGBA)object2;
        SFColorRGBA sFColorRGBA3 = new SFColorRGBA(SFDarkfallConfig.abr(sFColorRGBA.r, sFColorRGBA2.r), SFDarkfallConfig.abr(sFColorRGBA.g, sFColorRGBA2.g), SFDarkfallConfig.abr(sFColorRGBA.b, sFColorRGBA2.b), SFDarkfallConfig.abr(sFColorRGBA.a, sFColorRGBA2.a));
        sFColorRGBA3 = sFColorRGBA3.newValid();
        return sFColorRGBA3;
    }

    @Override
    protected boolean hzy() {
        return true;
    }

    @Override
    protected Object aab(Object[] objectArray, float[] fArray) {
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i = 0; i < objectArray.length; ++i) {
            SFColorRGBA sFColorRGBA = (SFColorRGBA)objectArray[i];
            f += sFColorRGBA.r * fArray[i];
            f2 += sFColorRGBA.g * fArray[i];
            f3 += sFColorRGBA.b * fArray[i];
            f4 += sFColorRGBA.a * fArray[i];
        }
        return new SFColorRGBA(f, f2, f3, f4).newValid();
    }

    @Override
    protected boolean hzz() {
        return true;
    }

    @Override
    protected Object ahe(Object[] objectArray) {
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[objectArray.length];
        for (int i = 0; i < objectArray.length; ++i) {
            sFColorRGBAArray[i] = (SFColorRGBA)objectArray[i];
        }
        SFColorRGBA sFColorRGBA = SFColorRGBA.newAverage(sFColorRGBAArray);
        return sFColorRGBA;
    }

    @Override
    protected boolean hzx() {
        return true;
    }

    @Override
    protected Object aac(Object object, Object object2, float f) {
        return SFColorRGBA.newLerp((SFColorRGBA)object, (SFColorRGBA)object2, f);
    }
}

