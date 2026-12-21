// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFPersistence;

public class hjy
implements ndu {
    private final int alkn;
    private int imn;
    private final List alko = new ArrayList();

    public hjy(int n) {
        this.alkn = n;
        this.imn = 0;
        this.alko.add(new hjz(this, ""));
    }

    public void clear() {
        this.alko.clear();
        this.imn = 0;
        this.alko.add(new hjz(this, ""));
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            this.imn = 0;
            this.alko.clear();
            this.alko.add(new hjz(this, ""));
            int n = sFPersistence.persist("Length", 0);
            for (int i = 0; i < n; ++i) {
                String string = sFPersistence.persist("Item" + i, "");
                if (string.isEmpty()) continue;
                this.alko.add(new hjz(this, string));
            }
            return true;
        }
        sFPersistence.persist("Length", this.alko.size() - 1);
        for (int i = 1; i < this.alko.size(); ++i) {
            sFPersistence.persist("Item" + (i - 1), ((hjz)this.alko.get((int)i)).alkp);
        }
        return false;
    }

    public void ayo(String string) {
        ((hjz)this.alko.get(this.imn)).ayp(string);
    }

    public void lzn() {
        String string = ((hjz)this.alko.get(this.imn)).lzo();
        if (!string.equals(((hjz)this.alko.get((int)this.imn)).alkp) || this.imn != this.alko.size() - 1) {
            this.alko.add(new hjz(this, string));
        }
        while (this.alko.size() > this.alkn) {
            this.alko.remove(1);
        }
        this.imn = 0;
    }

    public String cwt(int n) {
        this.imn += n;
        while (this.imn < 0) {
            this.imn += this.alko.size();
        }
        while (this.imn >= this.alko.size()) {
            this.imn -= this.alko.size();
        }
        return ((hjz)this.alko.get((int)this.imn)).alkq;
    }
}

