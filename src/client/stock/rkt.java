// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class rkt {
    public static final double cnnc = 60.0;
    private static final float cnnd = 0.05f;
    private final rkv cnne;
    private final int cnnf;
    private final Map cnng = ner.rzk();
    private final Map cnnh = ner.rzk();
    private int nhc = 1;

    public rkt(rkv rkv2, int n) {
        this.cnne = rkv2;
        this.cnnf = n;
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, double d) {
        if (sFGUID == null || sFGUID2 == null || sFVector3 == null) {
            return;
        }
        this.aag(sFGUID, d);
        rku rku2 = new rku(sFGUID2, new SFVector3(sFVector3));
        this.cnng.put(sFGUID, rku2);
        this.cnne.aaq(sFGUID2, rku2.cnnj);
    }

    public void aag(SFGUID sFGUID, double d) {
        if (sFGUID == null) {
            return;
        }
        rku rku2 = (rku)this.cnng.remove(sFGUID);
        if (rku2 == null) {
            return;
        }
        int n = this.nhc++;
        if (this.nhc <= 0) {
            this.nhc = 1;
        }
        rku2.cnnk = d;
        this.cnnh.put(n, rku2);
        this.cnne.ado(rku2.cnni, n);
    }

    public boolean aaa(int n, bgw[] bgwArray) {
        rku rku2 = (rku)this.cnnh.remove(n);
        if (rku2 == null) {
            return false;
        }
        if (bgwArray == null) {
            return true;
        }
        for (int i = 0; i < bgwArray.length; ++i) {
            bgw bgw2 = bgwArray[i];
            if (bgw2 == null || bgw2.ResourceType != this.cnnf || bgw2.Position == null || bgw2.Position.distanceLength(rku2.cnnj) > 0.05f) continue;
            this.cnne.adp(rku2.cnni, bgw2.ID);
            break;
        }
        return true;
    }

    public void ame(double d) {
        Iterator iterator = this.cnnh.values().iterator();
        while (iterator.hasNext()) {
            if (!(d - ((rku)iterator.next()).cnnk > 60.0)) continue;
            iterator.remove();
        }
    }

    public boolean bvk(SFGUID sFGUID) {
        return this.cnng.containsKey(sFGUID);
    }

    public int wxh() {
        return this.cnnh.size();
    }
}

