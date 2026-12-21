// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public class cfe
extends cfd {
    public cfe(cdb cdb2) {
        super(cdb2);
    }

    @Override
    public void aae(BigDecimal bigDecimal) {
        super.aae(bigDecimal);
    }

    public String ftq() {
        return this.oso.toString();
    }

    public BigDecimal ftr() {
        return this.oso;
    }

    @Override
    public boolean bcz(int n) {
        return this.aly(Integer.toString(n));
    }

    @Override
    public boolean aly(String string) {
        BigDecimal bigDecimal = this.alz(string);
        return bigDecimal != null && this.aaf(bigDecimal);
    }

    @Override
    public boolean aaf(BigDecimal bigDecimal) {
        return this.oso.compareTo(bigDecimal) >= 0;
    }

    @Override
    protected boolean eyu(int n) {
        return this.bcz(n) || this.wwg() >= n;
    }

    private int wwg() {
        if (this.osn == null || this.osn.fmi() == null) {
            return 0;
        }
        long l = 0L;
        for (cem cem2 : this.osn.fmi().fqr().values()) {
            if (!(cem2.frw() instanceof cdi) || ((cdi)cem2.frw()).getResourceType() != SFResourceConstants.ukv) continue;
            l += (long)((cdi)cem2.frw()).byd();
        }
        return l > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l;
    }
}

