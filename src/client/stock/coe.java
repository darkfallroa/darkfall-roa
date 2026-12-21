// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class coe {
    private static final boolean qkp = false;
    private static final double qkq = 0.06;
    private final cnx qkr;
    private cod qks = null;
    private cod qkt = null;
    private boolean qku = false;

    public coe(cnx cnx2) {
        assert (cnx2 != null);
        assert (!cnx2.ano());
        this.qkr = cnx2;
    }

    public boolean gpn() {
        return this.qku;
    }

    public void anu(boolean bl) {
        this.qku = bl;
    }

    public void abj(SFGameTime sFGameTime) {
        if (this.qks != null && this.qks.dbh <= sFGameTime.TotalTime) {
            this.qkr.aab(this.qks);
            this.qks = null;
        }
    }

    public void aaa(cod cod2) {
        if (this.qku) {
            this.qku = false;
        } else if (this.qkt != null && this.qkt.equals(cod2)) {
            return;
        }
        this.qkt = cod2.gpk();
        if (this.qks == null) {
            if (cod2.qkh) {
                assert (cod2.qkn != null);
                assert (cod2.qkn.length > 0);
                this.qkr.aab(cod2);
            } else {
                this.qks = cod2.gpk();
                this.qks.dbh = this.gpo() + 0.06;
                cod2.qkh = true;
                this.qkr.aab(cod2);
            }
        } else {
            assert (!this.qks.qkh);
            if (cod2.qkh) {
                assert (cod2.qkn != null);
                assert (cod2.qkn.length > 0);
                this.qks = null;
                this.qkr.aab(cod2);
            } else {
                this.qks = cod2.gpk();
                this.qks.dbh = this.gpo() + 0.06;
                cod2.qkh = true;
                this.qkr.aab(cod2);
            }
        }
    }

    private double gpo() {
        return this.qkr.gmj().getMessageDelegator().fcs().TotalTime;
    }
}

