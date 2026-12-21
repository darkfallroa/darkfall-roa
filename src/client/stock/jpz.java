// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class jpz {
    public static final nhw avlg = hhq.akxy;
    private final njj avlh;
    private final nfo avli = new nfo();
    private List avlj = ner.rzj();
    private final ndf avlk = new jqa(this);

    public jpz(njj njj2) {
        this.avlh = njj2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    public nfo ong() {
        return this.avli;
    }

    public List onh() {
        return this.avlj;
    }

    public void dct(int n) {
        this.avlh.btqb.aah(gus.aai(this.avlh.btqa, net.dgh, n));
        Iterator iterator = this.avlj.iterator();
        while (iterator.hasNext()) {
            eag eag2 = (eag)iterator.next();
            if (eag2.aaut != n) continue;
            iterator.remove();
        }
        this.avli.say();
    }

    void aab(gut gut2) {
        this.avlj.clear();
        Collections.addAll(this.avlj, gut2.ajwz);
        this.avli.say();
    }

    private void bal(boolean bl) {
        this.avlh.btpz.aab(bl, gut.class, this.avlk);
    }
}

