// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import spenefett.util.SFPersistence;

public class nid
extends SFPersistence {
    private final nkg btjs;
    private final DecimalFormatSymbols btjt = new DecimalFormatSymbols(Locale.US);
    private final DecimalFormat btju = new DecimalFormat("0.0######", this.btjt);
    private final DecimalFormat btjv = new DecimalFormat("0.0###", this.btjt);

    public nid(nkg nkg2) {
        assert (nkg2 != null);
        this.btjs = nkg2;
    }

    @Override
    public Object onPersistObject(String string, Object object, Class clazz) {
        String string2;
        nkg nkg2;
        assert (nle.btf(string));
        assert (object == null || object.getClass().isAssignableFrom(clazz));
        assert (clazz == null || !clazz.isAssignableFrom(ndu.class));
        nkg nkg3 = this.bru(string);
        if (nkg3 == null) {
            nkg3 = new nkg(string);
            this.btjs.add(nkg3);
        }
        if (object == null) {
            this.btjs.remove(nkg3);
            return null;
        }
        assert (clazz != null);
        nkg nkg4 = nkg2 = nkg3.size() == 0 ? null : (nkg)nkg3.get(0);
        if (object instanceof ndu) {
            ndu ndu2 = (ndu)object;
            nid nid2 = new nid(nkg3);
            ndu2.persistentPersist(nid2);
            return object;
        }
        if (clazz.isArray()) {
            assert (false);
            if (nkg2 != null) {
                this.btjs.remove(nkg2);
            }
            Object[] objectArray = (Object[])object;
            int n = objectArray.length;
            SFPersistence sFPersistence = this.onNewScope(string);
            sFPersistence.persist("Count", n);
            for (int i = 0; i < n; ++i) {
                sFPersistence.persistObject("Element" + i, objectArray[i]);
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
            float f = ((Float)object).floatValue();
            string2 = this.btjv.format(f);
        } else if (object instanceof Double) {
            double d = (Double)object;
            string2 = this.btju.format(d);
        } else if (object instanceof Enum) {
            Enum enum_ = (Enum)object;
            string2 = enum_.name();
        } else {
            assert (false);
            string2 = "???";
        }
        nkg nkg5 = new nkg(string2);
        if (nkg2 == null) {
            nkg3.add(nkg5);
        } else {
            nkg3.set(0, nkg5);
        }
        return object;
    }

    @Override
    public SFPersistence onNewScope(String string) {
        assert (nle.btf(string));
        nkg nkg2 = this.bru(string);
        if (nkg2 == null) {
            nkg2 = new nkg(string);
            this.btjs.add(nkg2);
        }
        return new nid(nkg2);
    }

    @Override
    public boolean onIsReading() {
        return false;
    }

    public String toString() {
        return null;
    }

    private nkg bru(String string) {
        for (nkg nkg2 : this.btjs) {
            if (!nkg2.btxs.equals(string)) continue;
            return nkg2;
        }
        return null;
    }
}

