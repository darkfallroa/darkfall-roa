// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public abstract class hup
extends ezp {
    public static final int iAf = 3;
    public static final int iAg = 4;
    public static final int fSV = 5;
    private Object iAh;
    private Object iAi;

    public hup(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, Class clazz, Object object, Object object2, Object object3, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, object, clazz, hbe2);
        assert (bl2 || object != null);
        assert (object2 != null);
        assert (object3 != null);
        assert (object2.getClass() == object3.getClass());
        if (object != null) {
            assert (object.getClass() == object2.getClass());
            assert (object instanceof Comparable);
            assert (((Comparable)object2).compareTo(object) <= 0);
            assert (((Comparable)object).compareTo(object3) <= 0);
        }
        this.iAh = object2;
        this.iAi = object3;
    }

    public final Object bxu() {
        return this.iAh;
    }

    public final Object bxv() {
        return this.iAi;
    }

    @Override
    protected int Y(Object object) {
        int n2 = super.Y(object);
        if (n2 != 0) {
            return n2;
        }
        if (object != null) {
            if (((Comparable)this.iAh).compareTo(object) > 0) {
                return 3;
            }
            if (((Comparable)object).compareTo(this.iAi) > 0) {
                return 4;
            }
        }
        return 0;
    }

    @Override
    protected String sf(int n2) {
        switch (n2) {
            case 3: {
                return "VALIDITY_BELOW_MIN";
            }
            case 4: {
                return "VALIDITY_ABOVE_MAX";
            }
        }
        return super.sf(n2);
    }
}

