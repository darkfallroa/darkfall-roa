// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFVector3;

public class ini
extends ezp {
    public ini(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, kmz kmz2, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, kmz2, kmz.class, hbe2);
    }

    @Override
    protected Object ep(String string) {
        return kmz.qw(string);
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof kmz);
        kmz kmz2 = (kmz)object;
        return new lns(kmz2.x + "," + kmz2.y + "," + kmz2.z);
    }

    @Override
    protected enm VJ() {
        return null;
    }

    @Override
    protected Object B(Object object) {
        return new kmz((kmz)object);
    }

    @Override
    protected boolean VK() {
        return true;
    }

    @Override
    protected Object d(Object object, Object object2) {
        kmz kmz2 = (kmz)object;
        kmz kmz3 = (kmz)object2;
        SFVector3 sFVector3 = new SFVector3(hip.v(kmz2.x, kmz3.x), hip.v(kmz2.y, kmz3.y), hip.v(kmz2.z, kmz3.z));
        sFVector3.normalize();
        return new kmz(sFVector3);
    }

    @Override
    protected boolean aed() {
        return true;
    }

    @Override
    protected Object a(Object[] objectArray, float[] fArray) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            kmz kmz2 = (kmz)objectArray[i2];
            sFVector3.x += kmz2.x * fArray[i2];
            sFVector3.y += kmz2.y * fArray[i2];
            sFVector3.z += kmz2.z * fArray[i2];
        }
        sFVector3.normalize();
        return new kmz(sFVector3);
    }

    @Override
    protected boolean VL() {
        return true;
    }

    @Override
    protected Object a(Object object, Object object2, float f2) {
        return this.a((kmz)object, (kmz)object2, f2);
    }

    private kmz a(kmz kmz2, kmz kmz3, float f2) {
        float f3 = kmz3.x;
        if (f3 < kmz2.x) {
            f3 += (float)Math.PI * 2;
        }
        f3 = kmz2.x + (f3 - kmz2.x) * f2;
        float f4 = kmz3.y;
        if (f4 < kmz2.y) {
            f4 += (float)Math.PI * 2;
        }
        f4 = kmz2.y + (f4 - kmz2.y) * f2;
        float f5 = kmz3.z;
        if (f5 < kmz2.z) {
            f5 += (float)Math.PI * 2;
        }
        f5 = kmz2.z + (f5 - kmz2.z) * f2;
        return new kmz(f3, f4, f5);
    }
}

