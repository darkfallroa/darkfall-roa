// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gaq
extends lxm
implements hbm {
    private int bu = -1;
    private SFGUID L = null;
    private String K = null;
    private boolean hbY = false;
    private boolean hbZ = false;
    private boolean hca = true;
    private SFGUID kb = null;
    private boolean hcb = false;

    gaq() {
        super(18696);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public boolean bac() {
        return this.hbY;
    }

    public void jT(boolean bl2) {
        this.hbY = bl2;
    }

    public SFGUID nu() {
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
    }

    public String oP() {
        return this.K;
    }

    public void bM(String string) {
        this.K = string;
    }

    public boolean bad() {
        return this.hbZ;
    }

    public void jU(boolean bl2) {
        this.hbZ = bl2;
    }

    public final boolean bae() {
        return this.hca;
    }

    public final void jV(boolean bl2) {
        this.hca = bl2;
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }

    public boolean baf() {
        return this.hcb;
    }

    public void jW(boolean bl2) {
        this.hcb = bl2;
    }
}

