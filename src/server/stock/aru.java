// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class aru
extends jac
implements hbm {
    private int bu = -1;
    private SFGUID L = null;
    private SFGUID kb = null;
    private boolean aYU = false;
    private int WH = -1;
    private String fG = null;
    private SFVector3 aHb = null;
    private float aHc = 0.0f;
    private int aYV;
    private int aYW;

    aru() {
        super(17416);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }

    public SFGUID nu() {
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
    }

    public boolean Cv() {
        return this.aYU;
    }

    public void bu(boolean bl2) {
        this.aYU = bl2;
    }

    public int pd() {
        return this.WH;
    }

    public void ct(int n2) {
        this.WH = n2;
    }

    public String pe() {
        return this.fG;
    }

    public void bp(String string) {
        this.fG = string;
    }

    public SFVector3 zl() {
        return this.aHb;
    }

    public void E(SFVector3 sFVector3) {
        this.aHb = sFVector3;
    }

    public final float zn() {
        return this.aHc;
    }

    public final void bp(float f2) {
        this.aHc = f2;
    }

    public final int Cw() {
        return this.aYV;
    }

    public final void fx(int n2) {
        this.aYV = n2;
    }

    public final int Cx() {
        return this.aYW;
    }

    public final void fy(int n2) {
        this.aYW = n2;
    }
}

