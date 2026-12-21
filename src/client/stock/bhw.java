// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class bhw
extends bhr {
    private String joy;
    private int joz;
    private SFGUID jpa;
    private boolean jpb = false;

    public SFGUID dsc() {
        return this.jpa;
    }

    public String awc() {
        return this.joy;
    }

    public bhw(bho bho2, String string, SFGUID sFGUID) {
        super(bho2, 1);
        this.jpa = sFGUID;
        this.joy = string;
        this.joz = this.jpa.getObjectSpaceGUID();
    }

    @Override
    public void bmb() {
        if (!SFDarkfallConfig.bpln) {
            this.ate(0);
            return;
        }
        assert (this.joy != null);
        assert (this.joz > 0);
        assert (this.jpa != null);
        this.aaa(new bhx(this, this.joz, this.joy));
    }

    @Override
    protected void drz() {
        if (!this.jpb) {
            this.jpb = true;
        }
    }

    @Override
    protected void aaa(bhs bhs2, int n) {
        this.ate(n);
    }
}

