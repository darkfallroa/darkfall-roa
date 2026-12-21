// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFColorRGBA;

public class its
extends ezp {
    public its(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, SFColorRGBA sFColorRGBA, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, sFColorRGBA, SFColorRGBA.class, hbe2);
    }

    @Override
    protected Object ep(String string) {
        return SFColorRGBA.parseColorRGBA(string);
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof SFColorRGBA);
        SFColorRGBA sFColorRGBA = (SFColorRGBA)object;
        return new lns(sFColorRGBA.r + "," + sFColorRGBA.g + "," + sFColorRGBA.b + "," + sFColorRGBA.a);
    }

    @Override
    protected enm VJ() {
        return new vk();
    }

    @Override
    protected Object B(Object object) {
        return new SFColorRGBA((SFColorRGBA)object);
    }

    @Override
    protected boolean VK() {
        return true;
    }

    @Override
    protected Object d(Object object, Object object2) {
        SFColorRGBA sFColorRGBA = (SFColorRGBA)object;
        SFColorRGBA sFColorRGBA2 = (SFColorRGBA)object2;
        SFColorRGBA sFColorRGBA3 = new SFColorRGBA(hip.v(sFColorRGBA.r, sFColorRGBA2.r), hip.v(sFColorRGBA.g, sFColorRGBA2.g), hip.v(sFColorRGBA.b, sFColorRGBA2.b), hip.v(sFColorRGBA.a, sFColorRGBA2.a));
        sFColorRGBA3 = sFColorRGBA3.newValid();
        return sFColorRGBA3;
    }

    @Override
    protected boolean aed() {
        return true;
    }

    @Override
    protected Object a(Object[] objectArray, float[] fArray) {
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            SFColorRGBA sFColorRGBA = (SFColorRGBA)objectArray[i2];
            f2 += sFColorRGBA.r * fArray[i2];
            f3 += sFColorRGBA.g * fArray[i2];
            f4 += sFColorRGBA.b * fArray[i2];
            f5 += sFColorRGBA.a * fArray[i2];
        }
        return new SFColorRGBA(f2, f3, f4, f5).newValid();
    }

    @Override
    protected boolean aLk() {
        return true;
    }

    @Override
    protected Object Y(Object[] objectArray) {
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            sFColorRGBAArray[i2] = (SFColorRGBA)objectArray[i2];
        }
        SFColorRGBA sFColorRGBA = SFColorRGBA.newAverage(sFColorRGBAArray);
        return sFColorRGBA;
    }

    @Override
    protected boolean VL() {
        return true;
    }

    @Override
    protected Object a(Object object, Object object2, float f2) {
        return SFColorRGBA.newLerp((SFColorRGBA)object, (SFColorRGBA)object2, f2);
    }
}

