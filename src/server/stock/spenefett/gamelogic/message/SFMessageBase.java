// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message;

import spenefett.util.SFGUID;

public abstract class SFMessageBase
implements Cloneable {
    private final int krg;
    protected SFGUID gO = null;
    protected SFGUID vj = null;
    public boolean jse = false;
    protected SFGUID euc = null;

    @Deprecated
    private SFMessageBase() {
        this.krg = 0;
    }

    public SFMessageBase(int n2) {
        this.krg = n2;
    }

    public int caC() {
        return this.krg;
    }

    public void l(SFGUID sFGUID) {
        this.gO = sFGUID;
    }

    public SFGUID cC() {
        return this.gO;
    }

    public void hD(SFGUID sFGUID) {
        this.vj = sFGUID;
    }

    public SFGUID alC() {
        return this.vj;
    }

    public final boolean bMX() {
        return this.jse;
    }

    public final void mP(boolean bl2) {
        this.jse = bl2;
    }

    public SFGUID caD() {
        return this.euc;
    }

    public void lF(SFGUID sFGUID) {
        this.euc = sFGUID;
    }

    public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            dkh.log("SFMessageBase", cloneNotSupportedException);
            return null;
        }
    }

    public String caE() {
        return super.toString();
    }

    public final int caF() {
        return 0xFFF00 & this.krg;
    }

    public static final int Hi(int n2) {
        return 0xFFF00 & n2;
    }

    public String toString() {
        return super.toString() + ", MsgType=" + this.krg + ", FromGUID=" + this.gO + ", ToGUID=" + this.vj;
    }
}

