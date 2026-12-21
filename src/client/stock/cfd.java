// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public abstract class cfd
extends cgf {
    protected cdb osn;
    protected BigDecimal oso = new BigDecimal("0");

    public cfd(cdb cdb2) {
        this.osn = cdb2;
    }

    public void aae(BigDecimal bigDecimal) {
        this.aag(bigDecimal);
    }

    public cej bcy(int n) {
        if (!this.eyu(n)) {
            nhv.aav(5, "SFWalletManagerServer", "getItemInfo() Not enough money to cover cost! returning null");
            return null;
        }
        cej cej2 = new cej();
        cej2.ResourceType = SFResourceConstants.ukv;
        cej2.gjm = n;
        return cej2;
    }

    protected boolean eyu(int n) {
        return this.bcz(n);
    }

    protected void aat(SFMessageBase sFMessageBase) {
        nhv.aav(5, "SFWalletManager", "handleWalletMessages() unhandled message type: " + sFMessageBase.kou());
    }

    public boolean bcz(int n) {
        return this.aly(Integer.toString(n));
    }

    public boolean aly(String string) {
        BigDecimal bigDecimal = this.alz(string);
        return bigDecimal != null && this.aaf(bigDecimal);
    }

    public void aac(agi agi2) {
        String string = agi2.aqc();
        if (string == null) {
            return;
        }
        BigDecimal bigDecimal = this.alz(string);
        if (bigDecimal != null) {
            this.aag(bigDecimal);
        }
    }

    public boolean aaf(BigDecimal bigDecimal) {
        if (bigDecimal == null || bigDecimal.signum() < 0) {
            return false;
        }
        return this.oso.compareTo(bigDecimal) >= 0;
    }

    protected BigDecimal alz(String string) {
        try {
            return new BigDecimal(string);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    protected void aag(BigDecimal bigDecimal) {
        this.oso = bigDecimal;
    }
}

