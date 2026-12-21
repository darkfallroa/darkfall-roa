// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;

public abstract class gzz
extends haf {
    protected SFColor zvz = null;
    protected SFColor zwa = null;
    protected SFColor zwb = null;
    protected boolean zwc = true;
    protected boolean zwd = true;
    protected boolean zwe = false;

    gzz() {
        super(8975);
    }

    gzz(int n) {
        super(n);
    }

    public SFColor jwn() {
        return this.zvz;
    }

    public void aaa(SFColor sFColor) {
        this.zvz = sFColor;
    }

    public SFColor jwj() {
        return this.zwa;
    }

    public void aab(SFColor sFColor) {
        this.zwa = sFColor;
    }

    public SFColor jwk() {
        return this.zwb;
    }

    public void aac(SFColor sFColor) {
        this.zwb = sFColor;
    }

    public boolean jwl() {
        return this.zwc;
    }

    public void atz(boolean bl) {
        this.zwc = bl;
    }

    public boolean isOn() {
        return this.zwd;
    }

    public void setOn(boolean bl) {
        this.zwd = bl;
    }

    public boolean jwm() {
        return this.zwe;
    }

    public void aua(boolean bl) {
        this.zwe = bl;
    }
}

