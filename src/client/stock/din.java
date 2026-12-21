// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGameTime;

public abstract class din {
    Map xaz;
    ArrayList xba = new ArrayList();
    SFGameTime pdm;

    public void doTick(SFGameTime sFGameTime) {
        this.pdm = sFGameTime;
    }

    public int isn() {
        return this.xba.size();
    }

    public double iso() {
        double d = 0.0;
        for (dhn dhn2 : this.xba) {
            d += (double)dhn2.fns();
        }
        return d * 60.0;
    }

    public void aat(Map map2) {
        this.xaz = new HashMap(map2);
    }

    public Map axo() {
        return this.xaz;
    }

    public boolean aaa(dhn dhn2) {
        return this.xba.add(dhn2);
    }
}

