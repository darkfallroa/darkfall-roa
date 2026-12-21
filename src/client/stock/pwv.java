// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

class pwv
implements ndk {
    static final /* synthetic */ boolean cbrq;
    final /* synthetic */ pwu cbrr;

    pwv(pwu pwu2) {
        this.cbrr = pwu2;
    }

    @Override
    public final void observeEvent() {
        SFRectangle sFRectangle;
        int n;
        int n2;
        if (!cbrq && !this.cbrr.Initialized) {
            throw new AssertionError();
        }
        SFPoint sFPoint = this.cbrr.aen.aai();
        if (this.cbrr.cywm) {
            this.cbrr.cywm = false;
            this.cbrr.yqa = sFPoint.X;
            this.cbrr.yqb = sFPoint.Y;
            return;
        }
        if (this.cbrr.cywn) {
            n2 = sFPoint.X - this.cbrr.cywo;
            n = sFPoint.Y - this.cbrr.cywp;
            long l = (long)n2 * (long)n2 + (long)n * (long)n;
            int n3 = sFPoint.X - this.cbrr.yqa;
            int n4 = sFPoint.Y - this.cbrr.yqb;
            long l2 = (long)n3 * (long)n3 + (long)n4 * (long)n4;
            if (l < l2) {
                if (this.cbrr.cyww < 200) {
                    ++this.cbrr.cyww;
                    nhv.aav(5, "FLICKDIAG", "WARPLAND waited=" + this.cbrr.cywq + " off=" + n2 + "," + n + " reported=" + n2 + "," + n + " notjump=" + n3 + "," + n4);
                }
                this.cbrr.cywn = false;
                this.cbrr.yqa = sFPoint.X;
                this.cbrr.yqb = sFPoint.Y;
                if (n2 != 0 || n != 0) {
                    this.cbrr.akm(n2, n);
                }
                return;
            }
            if (this.cbrr.cyww < 200) {
                ++this.cbrr.cyww;
                nhv.aav(5, "FLICKDIAG", "WARPWAIT n=" + this.cbrr.cywq + " pos=" + sFPoint.X + "," + sFPoint.Y + " tgt=" + this.cbrr.cywo + "," + this.cbrr.cywp + " off=" + n2 + "," + n + " origin=" + this.cbrr.yqa + "," + this.cbrr.yqb);
            }
            if (++this.cbrr.cywq > 5) {
                this.cbrr.cywn = false;
            }
        }
        n2 = sFPoint.X - this.cbrr.yqa;
        n = sFPoint.Y - this.cbrr.yqb;
        this.cbrr.yqa = sFPoint.X;
        this.cbrr.yqb = sFPoint.Y;
        if (this.cbrr.yuj() && (Math.abs(n2) > 60 || Math.abs(n) > 60) && this.cbrr.cywv < 120) {
            ++this.cbrr.cywv;
            nhv.aav(5, "FLICKDIAG", "BIGDELTA d=" + n2 + "," + n + " pos=" + sFPoint.X + "," + sFPoint.Y + " warpPending=" + this.cbrr.cywn + " lastWarpTgt=" + this.cbrr.cywo + "," + this.cbrr.cywp + " lastWarpOrigin=" + this.cbrr.cywx + "," + this.cbrr.cywy);
        }
        this.cbrr.akm(n2, n);
        if (this.cbrr.cywh) {
            this.cbrr.cywh = false;
            this.cbrr.cywi = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() - this.cbrr.cywi < 250L && (sFRectangle = this.cbrr.aen.aak()) != null && sFRectangle.W > 200 && sFRectangle.H > 200) {
            boolean bl;
            SFPoint sFPoint2 = sFRectangle.getCenterPoint();
            int n5 = sFRectangle.W / 4;
            int n6 = sFRectangle.H / 4;
            boolean bl2 = bl = Math.abs(sFPoint.X - sFPoint2.X) > n5 || Math.abs(sFPoint.Y - sFPoint2.Y) > n6 || sFPoint.X < sFRectangle.X + 100 || sFPoint.X > sFRectangle.X + sFRectangle.W - 100 || sFPoint.Y < sFRectangle.Y + 100 || sFPoint.Y > sFRectangle.Y + sFRectangle.H - 100;
            if (bl) {
                this.cbrr.aen.aaa(sFPoint2);
                this.cbrr.cywn = true;
                this.cbrr.cywo = sFPoint2.X;
                this.cbrr.cywp = sFPoint2.Y;
                this.cbrr.cywq = 0;
                this.cbrr.cywx = this.cbrr.yqa;
                this.cbrr.cywy = this.cbrr.yqb;
                if (this.cbrr.cyww < 200) {
                    ++this.cbrr.cyww;
                    nhv.aav(5, "FLICKDIAG", "WARPARM from=" + this.cbrr.yqa + "," + this.cbrr.yqb + " to=" + sFPoint2.X + "," + sFPoint2.Y + " seenat=" + sFPoint.X + "," + sFPoint.Y);
                }
            }
        }
    }

    static {
        cbrq = !pwu.class.desiredAssertionStatus();
    }
}

