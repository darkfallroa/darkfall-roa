// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class jez
extends hup {
    public jez(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, koz koz2, float f2, float f3, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, koz.class, koz2, new koz(f2), new koz(f3), hbe2);
    }

    @Override
    protected Object ep(String string) {
        float f2 = Float.parseFloat(string);
        return new koz(f2);
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof koz);
        return new lns(Float.toString(((koz)object).floatValue()));
    }

    @Override
    protected enm VJ() {
        return new fmq();
    }

    @Override
    protected Object B(Object object) {
        assert (object instanceof koz);
        return new koz(((koz)object).floatValue());
    }

    @Override
    protected boolean VK() {
        return true;
    }

    @Override
    protected Object d(Object object, Object object2) {
        koz koz2 = (koz)object;
        koz koz3 = (koz)object2;
        koz koz4 = new koz(hip.v(koz2.floatValue(), koz3.floatValue()));
        return koz4;
    }

    @Override
    protected boolean aed() {
        return true;
    }

    @Override
    protected Object a(Object[] objectArray, float[] fArray) {
        float f2 = 0.0f;
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            koz koz2 = (koz)objectArray[i2];
            if (koz2 == null) {
                return null;
            }
            f2 += koz2.floatValue() * fArray[i2];
        }
        return new koz(f2);
    }

    @Override
    protected boolean VL() {
        return true;
    }

    @Override
    protected Object a(Object object, Object object2, float f2) {
        return this.a((koz)object, (koz)object2, f2);
    }

    private final koz a(koz koz2, koz koz3, float f2) {
        float f3 = koz2.floatValue();
        float f4 = koz3.floatValue();
        koz koz4 = new koz(f3 + (f4 - f3) * f2);
        return koz4;
    }
}

