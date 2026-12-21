// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class erz
extends erv
implements ekp {
    private String dqz = null;
    private String dra = null;
    private String fjk = null;
    private SFGUID esz = null;
    private int jtn = SFClanAccessLevelType.NoMember.ordinal();
    private int afxj = 0;
    private String drb = null;
    private String drl = null;
    private int dak = 0;
    private int afol = SFGamelogicInfo$TileRating.LAWLESS.ordinal();
    private boolean izm = false;
    private int drn = 0;
    private int drm = 0;
    private int dro = 0;
    private SFGUID jik = null;
    private int afxk = 0;
    private boolean afxl = false;
    private int dcl = -1;
    private SFGUID aom = null;
    private int afxm = SFPlayerAccessLevelType.PLAYER.ordinal();
    private boolean ezt = false;
    private boolean afxn = false;
    private int lgd = 0;
    private SFVector3 Position = null;
    private boolean drr = false;
    private int tbf = 0;
    public int drs = 0;
    private int afxo = -1;
    private float afxp = 0.0f;
    private boolean czj = true;
    private azk afom = null;
    private int nhn = -1;

    public boolean bxw() {
        return SFGamelogicInfo.sby().adz(this.afxo, SFResourceConstants.vfy);
    }

    public int kro() {
        return this.afxo;
    }

    public void cjo(int n) {
        this.afxo = n;
    }

    public int krp() {
        return this.afol;
    }

    public void cjp(int n) {
        this.afol = n;
    }

    public int azd() {
        return this.drs;
    }

    public void agr(int n) {
        this.drs = n;
    }

    public boolean krq() {
        return this.afxn;
    }

    public void avs(boolean bl) {
        this.afxn = bl;
    }

    public int ayu() {
        return this.lgd;
    }

    public void ave(int n) {
        this.lgd = n;
    }

    public final boolean krr() {
        return this.ezt;
    }

    public final void avt(boolean bl) {
        this.ezt = bl;
    }

    erz() {
        super(12813);
    }

    public String avw() {
        return this.dqz;
    }

    public void acw(String string) {
        this.dqz = string;
    }

    public String avy() {
        return this.dra;
    }

    public void acx(String string) {
        this.dra = string;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public String awt() {
        return this.drb;
    }

    public void ada(String string) {
        this.drb = string;
    }

    public String aws() {
        return this.drl;
    }

    public void acz(String string) {
        this.drl = string;
    }

    public int aqf() {
        return this.dak;
    }

    public void afb(int n) {
        this.dak = n;
    }

    public boolean ayv() {
        return this.izm;
    }

    public void avl(boolean bl) {
        this.izm = bl;
    }

    public int axu() {
        return this.drn;
    }

    public void agl(int n) {
        this.drn = n;
    }

    public int axh() {
        return this.drm;
    }

    public void agh(int n) {
        this.drm = n;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public int axw() {
        return this.dro;
    }

    public void agm(int n) {
        this.dro = n;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public SFGUID azj() {
        return this.jik;
    }

    public void azo(SFGUID sFGUID) {
        this.jik = sFGUID;
    }

    public int krs() {
        return this.afxk;
    }

    public void cjq(int n) {
        this.afxk = n;
    }

    public int ava() {
        return this.jtn;
    }

    public void cjr(int n) {
        this.jtn = n;
    }

    public int krt() {
        return this.afxj;
    }

    public void avd(int n) {
        this.afxj = n;
    }

    public boolean bla() {
        return this.afxl;
    }

    public void aid(boolean bl) {
        this.afxl = bl;
    }

    public int axt() {
        return this.dcl;
    }

    public void agk(int n) {
        this.dcl = n;
    }

    public SFGUID aek() {
        return this.aom;
    }

    public void aam(SFGUID sFGUID) {
        this.aom = sFGUID;
    }

    public int kru() {
        return this.afxm;
    }

    public void cjs(int n) {
        this.afxm = n;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public boolean bas() {
        return this.drr;
    }

    public void adc(boolean bl) {
        this.drr = bl;
    }

    public int axk() {
        return this.tbf;
    }

    public void bmn(int n) {
        this.tbf = n;
    }

    public float krv() {
        return this.afxp;
    }

    public void arl(float f) {
        this.afxp = f;
    }

    public boolean isLawful() {
        return this.czj;
    }

    public void avu(boolean bl) {
        this.czj = bl;
    }

    public int axs() {
        return SFDarkfallConstants.aag(this.drn, this.dro);
    }

    public azk bbf() {
        return this.afom;
    }

    public void aac(azk azk2) {
        this.afom = azk2;
    }
}

