// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Date;

public class olc {
    olb bxmw;

    public olc(olb olb2) {
        this.bxmw = olb2;
    }

    public void acd(int n, boolean bl) {
        int n2 = this.bxmw.getRowCount();
        int[] nArray = this.bxmw.tmo();
        for (int i = 0; i < n2 - 1; ++i) {
            int n3;
            int n4 = i;
            for (n3 = i + 1; n3 < n2; ++n3) {
                if (bl) {
                    if (this.abj(n, n3, n4) >= 0) continue;
                    n4 = n3;
                    continue;
                }
                if (this.abj(n, n3, n4) <= 0) continue;
                n4 = n3;
            }
            n3 = nArray[i];
            nArray[i] = nArray[n4];
            nArray[n4] = n3;
        }
    }

    public int abj(int n, int n2, int n3) {
        Object object = this.bxmw.getValueAt(n2, n);
        Object object2 = this.bxmw.getValueAt(n3, n);
        if (object == null && object2 == null) {
            return 0;
        }
        if (object == null) {
            return -1;
        }
        if (object2 == null) {
            return 1;
        }
        Class<?> clazz = this.bxmw.getColumnClass(n);
        if (clazz.getSuperclass() == Number.class) {
            return this.aaa((Number)object, (Number)object2);
        }
        if (clazz == String.class) {
            return ((String)object).compareTo((String)object2);
        }
        if (clazz == Date.class) {
            return this.aaa((Date)object, (Date)object2);
        }
        if (clazz == Boolean.class) {
            return this.aaa((Boolean)object, (Boolean)object2);
        }
        return ((String)object).compareTo((String)object2);
    }

    public int aaa(Number number, Number number2) {
        double d;
        double d2 = number.doubleValue();
        if (d2 < (d = number2.doubleValue())) {
            return -1;
        }
        if (d2 > d) {
            return 1;
        }
        return 0;
    }

    public int aaa(Date date, Date date2) {
        long l;
        long l2 = date.getTime();
        if (l2 < (l = date2.getTime())) {
            return -1;
        }
        if (l2 > l) {
            return 1;
        }
        return 0;
    }

    public int aaa(Boolean bl, Boolean bl2) {
        boolean bl3;
        boolean bl4 = bl;
        if (bl4 == (bl3 = bl2.booleanValue())) {
            return 0;
        }
        if (bl4) {
            return 1;
        }
        return -1;
    }
}

