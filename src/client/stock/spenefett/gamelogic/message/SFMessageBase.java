// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message;

import spenefett.util.SFGUID;

public abstract class SFMessageBase
implements Cloneable {
    private final int acol;
    public SFGUID aok = null;
    public SFGUID ssa = null;
    public boolean acom = false;
    protected SFGUID acon = null;

    @Deprecated
    private SFMessageBase() {
        this.acol = 0;
    }

    public SFMessageBase(int n) {
        this.acol = n;
    }

    public int kor() {
        return this.acol;
    }

    public void aal(SFGUID sFGUID) {
        this.aok = sFGUID;
    }

    public SFGUID aej() {
        return this.aok;
    }

    public void bfa(SFGUID sFGUID) {
        this.ssa = sFGUID;
    }

    public SFGUID ess() {
        return this.ssa;
    }

    public final boolean kos() {
        return this.acom;
    }

    public final void avf(boolean bl) {
        this.acom = bl;
    }

    public SFGUID kot() {
        return this.acon;
    }

    public void bga(SFGUID sFGUID) {
        this.acon = sFGUID;
    }

    public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            nhv.aad("SFMessageBase", cloneNotSupportedException);
            return null;
        }
    }

    public String kou() {
        return super.toString();
    }

    public final int kov() {
        return 0xFFF00 & this.acol;
    }

    public static final int chr(int n) {
        return 0xFFF00 & n;
    }

    public String toString() {
        return super.toString() + ", MsgType=" + this.acol + ", FromGUID=" + String.valueOf(this.aok) + ", ToGUID=" + String.valueOf(this.ssa);
    }
}

