// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public abstract class dav
extends dao {
    public static final int tdb = 3;
    public static final int tdc = 4;
    public static final int tdd = 5;
    private Object tde;
    private Object tdf;

    public dav(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, Class clazz, Object object, Object object2, Object object3, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, object, clazz, nlg2);
        assert (bl || object != null);
        assert (object2 != null);
        assert (object3 != null);
        assert (object2.getClass() == object3.getClass());
        if (object != null) {
            assert (object.getClass() == object2.getClass());
            assert (object instanceof Comparable);
            assert (((Comparable)object2).compareTo(object) <= 0);
            assert (((Comparable)object).compareTo(object3) <= 0);
        }
        this.tde = object2;
        this.tdf = object3;
    }

    public final Object iaa() {
        return this.tde;
    }

    public final Object iab() {
        return this.tdf;
    }

    @Override
    protected int aaq(Object object) {
        int n = super.aaq(object);
        if (n != 0) {
            return n;
        }
        if (object != null) {
            if (((Comparable)this.tde).compareTo(object) > 0) {
                return 3;
            }
            if (((Comparable)object).compareTo(this.tdf) > 0) {
                return 4;
            }
        }
        return 0;
    }

    @Override
    protected String bms(int n) {
        switch (n) {
            case 3: {
                return "VALIDITY_BELOW_MIN";
            }
            case 4: {
                return "VALIDITY_ABOVE_MAX";
            }
        }
        return super.bms(n);
    }
}

