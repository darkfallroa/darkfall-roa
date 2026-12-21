// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Date;

public class bkx {
    ggy cBp;

    public bkx(ggy ggy2) {
        this.cBp = ggy2;
    }

    public void k(int n2, boolean bl2) {
        int n3 = this.cBp.getRowCount();
        int[] nArray = this.cBp.beb();
        for (int i2 = 0; i2 < n3 - 1; ++i2) {
            int n4;
            int n5 = i2;
            for (n4 = i2 + 1; n4 < n3; ++n4) {
                if (bl2) {
                    if (this.i(n2, n4, n5) >= 0) continue;
                    n5 = n4;
                    continue;
                }
                if (this.i(n2, n4, n5) <= 0) continue;
                n5 = n4;
            }
            n4 = nArray[i2];
            nArray[i2] = nArray[n5];
            nArray[n5] = n4;
        }
    }

    public int i(int n2, int n3, int n4) {
        Object object = this.cBp.getValueAt(n3, n2);
        Object object2 = this.cBp.getValueAt(n4, n2);
        if (object == null && object2 == null) {
            return 0;
        }
        if (object == null) {
            return -1;
        }
        if (object2 == null) {
            return 1;
        }
        Class<?> clazz = this.cBp.getColumnClass(n2);
        if (clazz.getSuperclass() == Number.class) {
            return this.a((Number)object, (Number)object2);
        }
        if (clazz == String.class) {
            return ((String)object).compareTo((String)object2);
        }
        if (clazz == Date.class) {
            return this.a((Date)object, (Date)object2);
        }
        if (clazz == Boolean.class) {
            return this.compare((Boolean)object, (Boolean)object2);
        }
        return ((String)object).compareTo((String)object2);
    }

    public int a(Number number, Number number2) {
        double d2;
        double d3 = number.doubleValue();
        if (d3 < (d2 = number2.doubleValue())) {
            return -1;
        }
        if (d3 > d2) {
            return 1;
        }
        return 0;
    }

    public int a(Date date, Date date2) {
        long l2;
        long l3 = date.getTime();
        if (l3 < (l2 = date2.getTime())) {
            return -1;
        }
        if (l3 > l2) {
            return 1;
        }
        return 0;
    }

    public int compare(Boolean bl2, Boolean bl3) {
        boolean bl4;
        boolean bl5 = bl2;
        if (bl5 == (bl4 = bl3.booleanValue())) {
            return 0;
        }
        if (bl5) {
            return 1;
        }
        return -1;
    }
}

