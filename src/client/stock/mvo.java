// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class mvo {
    private mvq bnoo = null;
    private Map bnrw = ner.rzk();

    public mvo(mvq mvq2) {
        this.bnoo = mvq2;
    }

    public boolean aaa(mvu mvu2) {
        assert (mvu2 != null);
        return this.bnrw.containsKey(new Integer(mvu2.rsz()));
    }

    public void aab(mvu mvu2) {
        assert (mvu2 != null);
        Integer n = new Integer(mvu2.rsz());
        if (this.bnrw.containsKey(n)) {
            this.abw(5, "createSocket() A socket is already bound to port " + mvu2.rsz());
            return;
        }
        mvn mvn2 = new mvn(mvu2, mvu2.rsz());
        mvn2.start();
        this.bnrw.put(n, mvn2);
    }

    public void rru() {
        if (this.bnrw.isEmpty()) {
            return;
        }
        for (mvn mvn2 : this.bnrw.values()) {
            mvn2.sgr();
        }
    }

    public void dvg(int n) {
        Integer n2 = new Integer(n);
        mvn mvn2 = (mvn)this.bnrw.get(n2);
        if (mvn2 == null) {
            this.abw(5, "removeSocket() No socket was bound to port " + n);
            return;
        }
        this.bnrw.remove(n2);
        mvn2.sgr();
    }

    private void abw(int n, String string) {
        System.out.println("SFLogViewSocketManager: " + string);
    }
}

