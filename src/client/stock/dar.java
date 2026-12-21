// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class dar
extends dao {
    public dar(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, nff nff2, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, nff2, nff.class, nlg2);
    }

    @Override
    protected Object app(String string) {
        return nff.bqu(string);
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof nff);
        nff nff2 = (nff)object;
        return new nly(nff2.x + "," + nff2.y + "," + nff2.z);
    }

    @Override
    protected asq hzv() {
        return null;
    }

    @Override
    protected Object aas(Object object) {
        return new nff((nff)object);
    }

    @Override
    protected boolean hzw() {
        return true;
    }

    @Override
    protected Object aad(Object object, Object object2) {
        nff nff2 = (nff)object;
        nff nff3 = (nff)object2;
        SFVector3 sFVector3 = new SFVector3(SFDarkfallConfig.abr(nff2.x, nff3.x), SFDarkfallConfig.abr(nff2.y, nff3.y), SFDarkfallConfig.abr(nff2.z, nff3.z));
        sFVector3.normalize();
        return new nff(sFVector3);
    }

    @Override
    protected boolean hzy() {
        return true;
    }

    @Override
    protected Object aab(Object[] objectArray, float[] fArray) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        for (int i = 0; i < objectArray.length; ++i) {
            nff nff2 = (nff)objectArray[i];
            sFVector3.x += nff2.x * fArray[i];
            sFVector3.y += nff2.y * fArray[i];
            sFVector3.z += nff2.z * fArray[i];
        }
        sFVector3.normalize();
        return new nff(sFVector3);
    }

    @Override
    protected boolean hzx() {
        return true;
    }

    @Override
    protected Object aac(Object object, Object object2, float f) {
        return this.aaa((nff)object, (nff)object2, f);
    }

    private nff aaa(nff nff2, nff nff3, float f) {
        float f2 = nff3.x;
        if (f2 < nff2.x) {
            f2 += (float)Math.PI * 2;
        }
        f2 = nff2.x + (f2 - nff2.x) * f;
        float f3 = nff3.y;
        if (f3 < nff2.y) {
            f3 += (float)Math.PI * 2;
        }
        f3 = nff2.y + (f3 - nff2.y) * f;
        float f4 = nff3.z;
        if (f4 < nff2.z) {
            f4 += (float)Math.PI * 2;
        }
        f4 = nff2.z + (f4 - nff2.z) * f;
        return new nff(f2, f3, f4);
    }
}

