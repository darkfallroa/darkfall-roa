// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFVector3;

public class chf
extends ezp {
    public chf(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, SFVector3 sFVector3, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, sFVector3, SFVector3.class, hbe2);
    }

    @Override
    protected Object ep(String string) {
        return SFVector3.parseVector3(string);
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof SFVector3);
        SFVector3 sFVector3 = (SFVector3)object;
        return new lns(sFVector3.x + "," + sFVector3.y + "," + sFVector3.z);
    }

    @Override
    protected enm VJ() {
        return new gne();
    }

    @Override
    protected Object B(Object object) {
        return new SFVector3((SFVector3)object);
    }

    @Override
    protected boolean VK() {
        return true;
    }

    @Override
    protected Object d(Object object, Object object2) {
        SFVector3 sFVector3 = (SFVector3)object;
        SFVector3 sFVector32 = (SFVector3)object2;
        SFVector3 sFVector33 = new SFVector3(hip.v(sFVector3.x, sFVector32.x), hip.v(sFVector3.y, sFVector32.y), hip.v(sFVector3.z, sFVector32.z));
        return sFVector33;
    }

    @Override
    protected boolean aed() {
        return true;
    }

    @Override
    protected Object a(Object[] objectArray, float[] fArray) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            SFVector3 sFVector32 = (SFVector3)objectArray[i2];
            sFVector3.x += sFVector32.x * fArray[i2];
            sFVector3.y += sFVector32.y * fArray[i2];
            sFVector3.z += sFVector32.z * fArray[i2];
        }
        return sFVector3;
    }

    @Override
    protected boolean VL() {
        return true;
    }

    @Override
    protected Object a(Object object, Object object2, float f2) {
        return this.lerp((SFVector3)object, (SFVector3)object2, f2);
    }

    private SFVector3 lerp(SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        float f3 = sFVector32.x;
        if (f3 < sFVector3.x) {
            f3 += (float)Math.PI * 2;
        }
        f3 = sFVector3.x + (f3 - sFVector3.x) * f2;
        float f4 = sFVector32.y;
        if (f4 < sFVector3.y) {
            f4 += (float)Math.PI * 2;
        }
        f4 = sFVector3.y + (f4 - sFVector3.y) * f2;
        float f5 = sFVector32.z;
        if (f5 < sFVector3.z) {
            f5 += (float)Math.PI * 2;
        }
        f5 = sFVector3.z + (f5 - sFVector3.z) * f2;
        return new SFVector3(f3, f4, f5);
    }
}

