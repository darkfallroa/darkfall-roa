// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;

public class cpq
extends cpo {
    private int hat = 0;

    public int fkf() {
        return this.hat;
    }

    public void anf(int n) {
        this.hat = n;
    }

    public String dyz() {
        return SFInventoryConstants.bbx(this.hat);
    }

    @Override
    public String gsi() {
        String string = this.dyz();
        return super.gsi() + " " + string.substring(4, string.length());
    }

    @Override
    protected void aaa(cpo cpo2) {
        super.aaa(cpo2);
        cpq cpq2 = (cpq)cpo2;
        cpq2.anf(this.hat);
    }

    @Override
    protected final cpp gsm() {
        return new cpr(this.getResourceType(), this.hat);
    }
}

