// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mpd
extends mpu {
    public static final int bmrm = 1;
    public static final int bmrn = 2;
    public static final int bmro = 1;
    public static final int bmrp = 2;
    public static final int bmrq = 4;
    public static final int bmrr = 8;
    public static final int bmrs = 16;
    public static final int bmrt = 32;
    public static final int bmru = 64;
    public static final int bmrv = 128;
    protected int bmrw = 0;
    protected int bmrx = 0;
    protected boolean bmry;
    protected SFGUID eer = null;
    protected String bmrz = null;
    protected String bmsa = null;
    protected String bmsb = null;
    protected SFVector3 Position = null;
    protected nir Rotation = null;
    protected int ObjectType = 0;
    protected SFGUID saj = null;
    protected boolean Visible = true;

    mpd() {
        this.bmvd = 1;
    }

    public int rmk() {
        return this.bmrw;
    }

    public void dtz(int n) {
        this.bmrw = n;
    }

    public int rml() {
        return this.bmrx;
    }

    public void dua(int n) {
        this.bmrx = n;
    }

    public boolean rmm() {
        return this.bmry;
    }

    public void bnr(boolean bl) {
        this.bmry = bl;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public String rmn() {
        return this.bmrz;
    }

    public void bmk(String string) {
        this.bmrz = string;
    }

    public String rmo() {
        return this.bmsa;
    }

    public void bml(String string) {
        this.bmsa = string;
    }

    public String rmp() {
        return this.bmsb;
    }

    public void bmm(String string) {
        this.bmsb = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public int ccj() {
        return this.ObjectType;
    }

    public void amu(int n) {
        this.ObjectType = n;
    }

    public SFGUID hlg() {
        return this.saj;
    }

    @Override
    public void blu(SFGUID sFGUID) {
        super.blu(sFGUID);
        this.saj = this.afs;
    }

    public void axp(SFGUID sFGUID) {
        this.saj = sFGUID;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl) {
        this.Visible = bl;
    }
}

