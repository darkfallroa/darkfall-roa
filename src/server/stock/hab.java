// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.components.SFComponentTextScroller$VerticalOrdering;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hab
extends alc {
    private final hcz hz = new doo(this);
    private final bcs aK;
    private SFComponentTextScroller$VerticalOrdering hPO = SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP;
    private final List hPP = kvs.cgy();
    private final List hPQ = kvs.cgy();
    private final djx hPR;
    private boolean hPS;
    private float hPT = 0.5f;
    private float hPU = 0.6f;
    private int hFm = 300;
    private int hPV = 5;
    private int hPW = 1000;
    private int hPX = 5000;
    private int hPY = 250;
    private int hPZ = 250;
    private int hQa = 2;
    private int hQb = 10;

    public hab(bcs bcs2, String string, djx djx2) {
        super(bcs2, string, SFPoint.ZERO, SFSize.llm);
        this.hPR = djx2;
        this.aK = bcs2;
        this.aK.cN().JP.aun().a(true, this.hz);
        this.bmO();
    }

    @Override
    protected void B() {
        this.aK.cN().JP.aun().a(false, this.hz);
        super.B();
    }

    private void bmO() {
        this.hPS = true;
    }

    private void hF() {
        block7: {
            int n2;
            block6: {
                int n3 = this.aK.bAF.Se().W;
                int n4 = this.aK.bAF.Se().H;
                if (n3 < 10 || n4 < 10) {
                    return;
                }
                this.hPS = false;
                n2 = 0;
                for (juu juu2 : this.hPQ) {
                    juu2.aoR.aC(this.hFm, this.hFm / 2);
                    n2 += juu2.aoR.aAJ();
                }
                int n5 = n4 - n2;
                assert (n5 > 0);
                int n6 = (int)(this.hPU * (float)n5);
                int n7 = n3 - this.hFm;
                if (n7 <= 0) {
                    n7 = 1;
                }
                int n8 = (int)(this.hPT * (float)n7);
                this.f(n8, n6, this.hFm, n2);
                if (this.hPO != SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_BOTTOM) break block6;
                int n9 = 0;
                for (juu juu3 : this.hPQ) {
                    juu3.iZs.f(0, n9, this.hFm, juu3.aoR.aAJ());
                    juu3.Y = n9;
                    n9 += juu3.aoR.aAJ();
                }
                break block7;
            }
            if (this.hPO != SFComponentTextScroller$VerticalOrdering.ORDERING_INSERT_TOP) break block7;
            int n10 = 0;
            for (juu juu4 : this.hPQ) {
                juu4.iZs.f(0, n2 - n10 - juu4.aoR.aAJ(), this.hFm, juu4.aoR.aAJ());
                juu4.Y = n10;
                n10 += juu4.aoR.aAJ();
            }
        }
    }

    public void ll(String string) {
        juu juu2 = new juu(this, null);
        juu2.aoR = new ecv(this.aK.bAB.aoQ, "", this.hPR.eqb.axJ, this.hPR.eqb.Color, false, 0L);
        juu2.aoR.l(string, this.hFm, this.hFm / 2);
        this.hPP.add(juu2);
        this.bmO();
    }

    private void a(juu juu2) {
        assert (juu2.iZs == null);
        juu2.iZs = new afe(this.aK, "OnScreen Text", SFPoint.ZERO, SFSize.llm, juu2.aoR, true);
        juu2.jRH = System.currentTimeMillis();
        juu2.jRJ = 1;
        juu2.jRI = 0;
        this.c(juu2.iZs);
        juu2.iZs.c(new SFColorRGBA(0.0f, 0.0f, 0.0f, (float)juu2.jRI / 255.0f));
    }

    private void b(juu juu2) {
        assert (juu2.iZs != null);
        assert (juu2.jRH == 0L);
        juu2.jRH = System.currentTimeMillis();
        juu2.jRJ = -1;
        juu2.jRI = 255;
        juu2.iZs.c(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)juu2.jRI / 256.0f));
    }

    private void c(juu juu2) {
        if (juu2.iZs == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        long l3 = l2 - juu2.jRH;
        float f2 = (float)l3 / (float)(juu2.jRJ > 0 ? this.hPY : this.hPZ);
        int n2 = (int)(f2 * 255.0f);
        if (n2 >= 255) {
            n2 = 255;
            if (juu2.jRJ < 0) {
                juu2.iZs.remove();
                juu2.iZs = null;
            } else {
                juu2.jRG = l2;
                juu2.jRJ = 0;
                juu2.jRH = 0L;
                juu2.jRI = n2;
                juu2.iZs.c(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)juu2.jRI / 256.0f));
            }
        } else {
            if (juu2.jRJ < 0) {
                n2 = 255 - n2;
            }
            if (n2 != juu2.jRI) {
                juu2.jRI = n2;
                juu2.iZs.c(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)juu2.jRI / 256.0f));
            }
        }
    }

    private void d(juu juu2) {
        if (juu2.iZs != null) {
            juu2.iZs.remove();
            juu2.iZs = null;
        }
    }

    private int bmP() {
        int n2 = this.hPP.size();
        if (n2 <= this.hQa) {
            return this.hPX;
        }
        if (n2 >= this.hQb) {
            return this.hPW;
        }
        int n3 = this.hPX - this.hPW;
        int n4 = this.hQb - this.hQa;
        int n5 = n2 - this.hQa;
        return this.hPX - n5 * n3 / n4;
    }

    private void cY() {
        long l2 = System.currentTimeMillis();
        if (this.hPS) {
            this.hF();
        }
        boolean bl2 = false;
        boolean bl3 = false;
        for (juu juu2 : this.hPQ) {
            if (juu2.jRJ > 0) {
                bl2 = true;
            } else if (juu2.jRJ < 0) {
                bl3 = true;
            }
            if (juu2.jRH != 0L) {
                this.c(juu2);
                continue;
            }
            if (l2 - juu2.jRG <= (long)this.bmP() || bl3) continue;
            this.b(juu2);
        }
        while (!this.hPQ.isEmpty() && ((juu)this.hPQ.get((int)0)).iZs == null) {
            this.hPQ.remove(0);
            this.bmO();
        }
        int n2 = 0;
        if (!this.hPQ.isEmpty()) {
            n2 = ((juu)this.hPQ.get((int)(this.hPQ.size() - 1))).Y + ((juu)this.hPQ.get((int)(this.hPQ.size() - 1))).aoR.aAJ();
        }
        while (!bl2 && !this.hPP.isEmpty() && this.hPQ.size() < this.hPV) {
            juu juu2;
            juu2 = (juu)this.hPP.get(0);
            juu2.aoR.aC(this.hFm, this.hFm / 2);
            this.a(juu2);
            bl2 = true;
            this.hPP.remove(0);
            this.hPQ.add(juu2);
            this.bmO();
        }
    }

    public SFComponentTextScroller$VerticalOrdering bmQ() {
        return this.hPO;
    }

    public void a(SFComponentTextScroller$VerticalOrdering sFComponentTextScroller$VerticalOrdering) {
        if (sFComponentTextScroller$VerticalOrdering != this.hPO) {
            this.hPO = sFComponentTextScroller$VerticalOrdering;
            this.bmO();
        }
    }

    public float bmR() {
        return this.hPT;
    }

    public void gX(float f2) {
        if (!izc.s(f2, this.hPT, 0.005f)) {
            this.hPT = f2;
            this.bmO();
        }
    }

    public float bmS() {
        return this.hPU;
    }

    public void gY(float f2) {
        if (!izc.s(f2, this.hPU, 0.005f)) {
            this.hPU = f2;
            this.bmO();
        }
    }

    public int bmT() {
        return this.hFm;
    }

    public void yo(int n2) {
        if (n2 != this.hFm) {
            this.hFm = n2;
            this.bmO();
        }
    }

    public int bmU() {
        return this.hPV;
    }

    public void yp(int n2) {
        if (this.hPV != n2) {
            this.hPV = n2;
            this.bmO();
        }
    }

    public int bmV() {
        return this.hPW;
    }

    public void yq(int n2) {
        this.hPW = n2;
    }

    public int bmW() {
        return this.hPX;
    }

    public void yr(int n2) {
        this.hPX = n2;
    }

    public int bmX() {
        return this.hPY;
    }

    public void ys(int n2) {
        this.hPY = n2;
    }

    public int bmY() {
        return this.hPZ;
    }

    public void yt(int n2) {
        this.hPZ = n2;
    }

    public int bmZ() {
        return this.hQa;
    }

    public void yu(int n2) {
        this.hQa = n2;
    }

    public int bna() {
        return this.hQb;
    }

    public void yv(int n2) {
        this.hQb = n2;
    }

    static /* synthetic */ void a(hab hab2) {
        hab2.cY();
    }
}

