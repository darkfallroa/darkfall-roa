// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFPersistence;

public class irm
implements djv {
    private final int jeO;
    private int gjG;
    private final List q = new ArrayList();

    public irm(int n2) {
        this.jeO = n2;
        this.gjG = 0;
        this.q.add(new jri(this, ""));
    }

    public void clear() {
        this.q.clear();
        this.gjG = 0;
        this.q.add(new jri(this, ""));
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            this.gjG = 0;
            this.q.clear();
            this.q.add(new jri(this, ""));
            int n2 = sFPersistence.persist("Length", 0);
            for (int i2 = 0; i2 < n2; ++i2) {
                String string = sFPersistence.persist("Item" + i2, "");
                if (string.isEmpty()) continue;
                this.q.add(new jri(this, string));
            }
            return true;
        }
        sFPersistence.persist("Length", this.q.size() - 1);
        for (int i3 = 1; i3 < this.q.size(); ++i3) {
            sFPersistence.persist("Item" + (i3 - 1), ((jri)this.q.get((int)i3)).jOw);
        }
        return false;
    }

    public void oi(String string) {
        ((jri)this.q.get(this.gjG)).pN(string);
    }

    public void bIE() {
        String string = ((jri)this.q.get(this.gjG)).bTM();
        if (!string.equals(((jri)this.q.get((int)this.gjG)).jOw) || this.gjG != this.q.size() - 1) {
            this.q.add(new jri(this, string));
        }
        while (this.q.size() > this.jeO) {
            this.q.remove(1);
        }
        this.gjG = 0;
    }

    public String DH(int n2) {
        this.gjG += n2;
        while (this.gjG < 0) {
            this.gjG += this.q.size();
        }
        while (this.gjG >= this.q.size()) {
            this.gjG -= this.q.size();
        }
        return ((jri)this.q.get((int)this.gjG)).jOx;
    }
}

