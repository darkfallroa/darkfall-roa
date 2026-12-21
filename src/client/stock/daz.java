// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class daz
extends dao {
    public daz(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, SFVector3 sFVector3, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, sFVector3, SFVector3.class, nlg2);
    }

    @Override
    protected Object app(String string) {
        return SFVector3.parseVector3(string);
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof SFVector3);
        SFVector3 sFVector3 = (SFVector3)object;
        return new nly(sFVector3.x + "," + sFVector3.y + "," + sFVector3.z);
    }

    @Override
    protected asq hzv() {
        return new asw();
    }

    @Override
    protected Object aas(Object object) {
        return new SFVector3((SFVector3)object);
    }

    @Override
    protected boolean hzw() {
        return true;
    }

    @Override
    protected Object aad(Object object, Object object2) {
        SFVector3 sFVector3 = (SFVector3)object;
        SFVector3 sFVector32 = (SFVector3)object2;
        SFVector3 sFVector33 = new SFVector3(SFDarkfallConfig.abr(sFVector3.x, sFVector32.x), SFDarkfallConfig.abr(sFVector3.y, sFVector32.y), SFDarkfallConfig.abr(sFVector3.z, sFVector32.z));
        return sFVector33;
    }

    @Override
    protected boolean hzy() {
        return true;
    }

    @Override
    protected Object aab(Object[] objectArray, float[] fArray) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        for (int i = 0; i < objectArray.length; ++i) {
            SFVector3 sFVector32 = (SFVector3)objectArray[i];
            sFVector3.x += sFVector32.x * fArray[i];
            sFVector3.y += sFVector32.y * fArray[i];
            sFVector3.z += sFVector32.z * fArray[i];
        }
        return sFVector3;
    }

    @Override
    protected boolean hzx() {
        return true;
    }

    @Override
    protected Object aac(Object object, Object object2, float f) {
        return this.lerp((SFVector3)object, (SFVector3)object2, f);
    }

    private SFVector3 lerp(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        float f2 = sFVector32.x;
        if (f2 < sFVector3.x) {
            f2 += (float)Math.PI * 2;
        }
        f2 = sFVector3.x + (f2 - sFVector3.x) * f;
        float f3 = sFVector32.y;
        if (f3 < sFVector3.y) {
            f3 += (float)Math.PI * 2;
        }
        f3 = sFVector3.y + (f3 - sFVector3.y) * f;
        float f4 = sFVector32.z;
        if (f4 < sFVector3.z) {
            f4 += (float)Math.PI * 2;
        }
        f4 = sFVector3.z + (f4 - sFVector3.z) * f;
        return new SFVector3(f2, f3, f4);
    }
}

