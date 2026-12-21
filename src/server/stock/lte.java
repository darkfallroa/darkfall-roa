// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import spenefett.util.SFPersistence;

public class lte
extends SFPersistence {
    private final lkq aOD;
    private final DecimalFormatSymbols brb = new DecimalFormatSymbols(Locale.US);
    private final DecimalFormat ltJ = new DecimalFormat("0.0######", this.brb);
    private final DecimalFormat ltK = new DecimalFormat("0.0###", this.brb);

    public lte(lkq lkq2) {
        assert (lkq2 != null);
        this.aOD = lkq2;
    }

    @Override
    protected Object onPersistObject(String string, Object object, Class clazz) {
        String string2;
        lkq lkq2;
        assert (eoq.ij(string));
        assert (object == null || object.getClass().isAssignableFrom(clazz));
        assert (clazz == null || !clazz.isAssignableFrom(djv.class));
        lkq lkq3 = this.cw(string);
        if (lkq3 == null) {
            lkq3 = new lkq(string);
            this.aOD.add(lkq3);
        }
        if (object == null) {
            this.aOD.remove(lkq3);
            return null;
        }
        assert (clazz != null);
        lkq lkq4 = lkq2 = lkq3.size() == 0 ? null : (lkq)lkq3.get(0);
        if (object instanceof djv) {
            djv djv2 = (djv)object;
            lte lte2 = new lte(lkq3);
            djv2.persistentPersist(lte2);
            return object;
        }
        if (clazz.isArray()) {
            assert (false);
            if (lkq2 != null) {
                this.aOD.remove(lkq2);
            }
            Object[] objectArray = (Object[])object;
            int n2 = objectArray.length;
            SFPersistence sFPersistence = this.onNewScope(string);
            sFPersistence.persist("Count", n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                sFPersistence.persistObject("Element" + i2, objectArray[i2]);
            }
            return object;
        }
        if (object instanceof String) {
            string2 = (String)object;
        } else if (object instanceof Boolean) {
            string2 = ((Boolean)object).toString();
        } else if (object instanceof Integer) {
            string2 = ((Integer)object).toString();
        } else if (object instanceof Long) {
            string2 = ((Long)object).toString();
        } else if (object instanceof Float) {
            float f2 = ((Float)object).floatValue();
            string2 = this.ltK.format(f2);
        } else if (object instanceof Double) {
            double d2 = (Double)object;
            string2 = this.ltJ.format(d2);
        } else if (object instanceof Enum) {
            Enum enum_ = (Enum)object;
            string2 = enum_.name();
        } else {
            assert (false);
            string2 = "???";
        }
        lkq lkq5 = new lkq(string2);
        if (lkq2 == null) {
            lkq3.add(lkq5);
        } else {
            lkq3.set(0, lkq5);
        }
        return object;
    }

    @Override
    protected SFPersistence onNewScope(String string) {
        assert (eoq.ij(string));
        lkq lkq2 = this.cw(string);
        if (lkq2 == null) {
            lkq2 = new lkq(string);
            this.aOD.add(lkq2);
        }
        return new lte(lkq2);
    }

    @Override
    protected boolean onIsReading() {
        return false;
    }

    public String toString() {
        return null;
    }

    private lkq cw(String string) {
        for (lkq lkq2 : this.aOD) {
            if (!lkq2.bD.equals(string)) continue;
            return lkq2;
        }
        return null;
    }
}

