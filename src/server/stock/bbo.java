// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class bbo
implements Cloneable {
    private List bvz = kvs.cgy();

    public List HW() {
        return this.bvz;
    }

    public void b(bfq bfq2) {
        this.bvz.add(bfq2);
    }

    public String[] HX() {
        String[] stringArray = null;
        stringArray = new String[this.bvz.size()];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            stringArray[i2] = ((bfq)this.bvz.get(i2)).Lv();
        }
        return stringArray;
    }

    public int dr(String string) {
        String string2 = null;
        for (int i2 = 0; i2 < this.bvz.size(); ++i2) {
            string2 = ((bfq)this.bvz.get(i2)).Lv();
            if (!string2.equals(string)) continue;
            return i2;
        }
        return 0;
    }

    public bfq ds(String string) {
        bfq bfq2 = null;
        for (int i2 = 0; i2 < this.bvz.size(); ++i2) {
            bfq2 = (bfq)this.bvz.get(i2);
            if (!bfq2.Lv().equals(string)) continue;
            return bfq2;
        }
        return null;
    }

    public final Object clone() {
        bbo bbo2 = (bbo)super.clone();
        bbo2.bvz = this.n(this.bvz);
        return bbo2;
    }

    private List n(List list) {
        ArrayList arrayList = kvs.cgy();
        bfq bfq2 = null;
        for (bfq bfq3 : list) {
            try {
                bfq2 = (bfq)bfq3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + bfq3 + "]");
            }
            arrayList.add(bfq2);
        }
        return arrayList;
    }
}

