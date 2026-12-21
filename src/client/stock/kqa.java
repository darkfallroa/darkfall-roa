// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kqa
extends laz {
    private final kvo azpm;
    final kqf azpn;
    final nfo azpo = new nfo();
    private final List azpp;
    private final ndk azpq = new kqb(this);
    private final jzx azpr = new kqc(this);
    private boolean Initialized;
    kqe azps;
    private int azpt;

    public kqa(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kqf kqf2, List list) {
        super(kbr2, string, sFPoint, sFSize, kqf2.azqc);
        this.azpn = kqf2;
        this.azpp = list;
        this.azpm = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.azpn.azqg);
        this.aal(this.azpm);
        this.map();
    }

    public final jzx plj() {
        return this.azpr;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        this.map();
        super.lzv();
    }

    @Override
    public void lyq() {
        super.lyq();
        kqe kqe2 = (kqe)this.aaa(this.ovk(), kqe.class);
        if (kqe2 != null) {
            this.aaa(kqe2);
        } else {
            this.aaa((kqe)null);
        }
    }

    @Override
    protected int aaa(SFDimension sFDimension, int n) {
        assert (nfe.ahn(new Object[]{sFDimension}));
        assert (nfe.dwt(n));
        return 0;
    }

    @Override
    protected int aaa(SFDimension sFDimension) {
        switch (sFDimension) {
            case HORIZONTAL: {
                return 0;
            }
            case VERTICAL: {
                return 20;
            }
        }
        return 0;
    }

    private void aaa(kqe kqe2) {
        assert (kqe2 == null || this.oxp().contains(kqe2));
        if (kqe2 == this.azps) {
            return;
        }
        this.azps = kqe2;
        this.azpo.say();
        this.psm();
    }

    private kqe aaa(jzy jzy2) {
        for (kqe kqe2 : nle.aaa(this.oxp(), kqe.class)) {
            if (!kqe2.azqa.equals(jzy2)) continue;
            return kqe2;
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void map() {
        if (this.azpt > 0) {
            return;
        }
        ++this.azpt;
        try {
            ArrayList<kqe> arrayList = new ArrayList<kqe>();
            for (kqe object : nle.aaa(this.oxp(), kqe.class)) {
                if (this.azpp.contains(object.azqa)) continue;
                assert (!arrayList.contains(object));
                arrayList.add(object);
            }
            for (kqe kqe2 : arrayList) {
                if (this.azps == kqe2) {
                    this.aaa((kqe)null);
                }
                kqe2.ous();
            }
            for (jzy jzy2 : this.azpp) {
                kqe kqe3 = this.aaa(jzy2);
                if (kqe3 == null) {
                    kqe3 = new kqe(this, this.axfv, null, jzy2);
                    this.aal(kqe3);
                    continue;
                }
                kqe3.aab(jzy2);
            }
            Collection collection = nle.aaa(this.oxp(), kqe.class);
            int n = this.ovt();
            int n2 = 0;
            Iterator iterator = collection.iterator();
            while (iterator.hasNext()) {
                kqe kqe4 = (kqe)iterator.next();
                n2 = Math.max(n2, kqe4.ovt());
            }
            int n3 = Math.max(n, this.azpn.azqd.W + n2);
            int n4 = this.azpn.azqd.W;
            int n5 = this.azpn.azqd.H;
            int n6 = 0;
            Object object = collection.iterator();
            while (object.hasNext()) {
                kqe kqe5 = (kqe)object.next();
                if (n4 > this.azpn.azqd.W && n4 + kqe5.ovt() >= n3) {
                    n4 = this.azpn.azqd.W;
                    n5 += n6 + this.azpn.azqe.H;
                    n6 = 0;
                }
                kqe5.ahl(n4, n5);
                n4 += kqe5.ovt() + this.azpn.azqe.W;
                n6 = Math.max(n6, kqe5.ovu());
            }
            if (collection.size() > 0) {
                n5 -= this.azpn.azqe.H;
            }
            this.ahm(n3, n5 += n6 + this.azpn.azqd.H);
            object = this.azps == null ? new SFRectangle() : this.azps.ovv();
            this.azpm.aai((SFRectangle)object);
        }
        finally {
            --this.azpt;
        }
    }

    private void bal(boolean bl) {
        this.ovj().ouz().aaa(bl, this.azpq);
    }
}

