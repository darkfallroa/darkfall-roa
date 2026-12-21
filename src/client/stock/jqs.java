// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGamelogicInfo$TileRating;

public class jqs {
    public static final nhw avof = hhq.akxy;
    private final njj avog;
    private final nfo avoh = new nfo();
    private final ndf avoi = new jqt(this);
    private final ndk avoj = new jqu(this);
    private final ndk avok = new jqv(this);
    private SFGuiManagerDarkfall auqq;
    private String rah = "";
    private int nxv = 0;
    private int afzr = 0;
    private boolean dlx = false;
    private int tbn = 0;
    private int sxg = 0;
    private int sxh = 0;
    private int afzt = 0;
    private float tbe = 0.0f;

    public jqs(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.auqq = sFGuiManagerDarkfall;
        this.avog = njj2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    public nfo opc() {
        return this.avoh;
    }

    public String gzm() {
        return this.rah;
    }

    public int getScore() {
        return this.nxv;
    }

    public int opd() {
        return this.afzr;
    }

    public boolean ehz() {
        return this.dlx;
    }

    void eeq() {
        if (!this.auqq.aogl.omu()) {
            this.mff();
            return;
        }
        if (!this.dlx) {
            this.mff();
            return;
        }
        this.mfe();
    }

    void aaa(eta eta2) {
        this.rah = eta2.rah;
        this.nxv = eta2.nxv;
        this.afzr = eta2.afzr;
        this.dlx = eta2.dlx;
        this.tbn = eta2.afzs;
        this.sxg = eta2.sxg;
        this.sxh = eta2.sxh;
        this.afzt = eta2.afzt;
        this.tbe = eta2.tbe;
        if (this.dlx) {
            this.mfe();
        } else {
            this.mff();
        }
        if (this.tbe >= 100.0f || this.afzt <= 0) {
            this.auqq.aofr.aac(0.0, 0.0, 0.0);
        } else {
            this.opf();
        }
        this.avoh.say();
        this.eeq();
    }

    public int ope() {
        return this.afzt;
    }

    public float hyo() {
        return this.tbe;
    }

    public boolean ddb(int n) {
        return (this.tbn & n) == n;
    }

    public boolean ddc(int n) {
        return (this.sxg & n) == n;
    }

    public boolean ddd(int n) {
        return (this.sxh & n) == n;
    }

    private void opf() {
        if (this.auqq.aofr.oaf().aljd) {
            this.auqq.aofr.atk(this.tbe);
        } else {
            this.auqq.aofr.aac(0.0, 100.0, 0.0);
        }
    }

    private void mff() {
        if (this.auqq.mkz() != null && this.auqq.mkz().antv != null && this.auqq.mkz().antv.mfc()) {
            this.auqq.mkz().antv.mff();
        }
        this.auqq.aofr.oad();
    }

    private void mfe() {
        if (!this.auqq.aogl.omu()) {
            return;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = this.auqq.aofz.oen();
        if (sFGamelogicInfo$TileRating == null) {
            return;
        }
        if (!sFGamelogicInfo$TileRating.equals((Object)SFGamelogicInfo$TileRating.LAWLESS_VILLAGE) && !sFGamelogicInfo$TileRating.equals((Object)SFGamelogicInfo$TileRating.LAWFUL_VILLAGE)) {
            return;
        }
        if (this.auqq.mkz() == null) {
            return;
        }
        if (!this.auqq.mkz().antv.mfc()) {
            this.auqq.mkz().antv.mfe();
        }
        this.avoh.say();
    }

    private void bal(boolean bl) {
        this.avog.btpz.aab(bl, eta.class, this.avoi);
        this.auqq.aofz.oeb().aaa(bl, this.avoj);
        this.auqq.aogl.omt().aaa(bl, this.avok);
    }
}

