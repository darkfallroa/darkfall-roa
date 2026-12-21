// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.util.SFGUID;

public class bnv {
    private SFGUID ljp = null;
    private SFClanAccessLevelType ljq = null;
    private EnumSet ljr = EnumSet.noneOf(SFClanRole.class);
    private int dak = 0;
    private int lgd = 0;
    private String dqz = null;
    private String dra = null;
    private String ljs = null;
    private int drn = 0;
    private int dro = 0;
    private boolean ljt = false;
    private long lju = -1L;
    private int dcl = -1;
    private boolean ljv = false;
    private nmc ljw = null;
    private nmc ljx = null;
    private nmc ljy = null;

    public SFGUID ego() {
        return this.ljp;
    }

    public void ali(SFGUID sFGUID) {
        this.ljp = sFGUID;
    }

    public SFClanAccessLevelType egp() {
        return this.ljq;
    }

    public nmc egq() {
        return new nmc(this.ljq.toString());
    }

    public void aab(SFClanAccessLevelType sFClanAccessLevelType) {
        this.ljq = sFClanAccessLevelType;
        if (this.ljq.equals((Object)SFClanAccessLevelType.SupremeGeneral) || this.ljq.equals((Object)SFClanAccessLevelType.General)) {
            this.ljr = EnumSet.allOf(SFClanRole.class);
        }
    }

    public EnumSet ayk() {
        return this.ljr;
    }

    public int egr() {
        return SFClanRole.encode(this.ljr);
    }

    public nmc egs() {
        return new nmc("TODO :D");
    }

    public boolean aaa(SFClanRole sFClanRole) {
        return this.ljr.add(sFClanRole);
    }

    public boolean aab(SFClanRole sFClanRole) {
        return this.ljr.remove((Object)sFClanRole);
    }

    void avd(int n) {
        this.ljr = SFClanRole.decode(n, SFClanRole.class);
    }

    void aaa(EnumSet enumSet) {
        this.ljr = enumSet;
    }

    public int aqf() {
        return this.dak;
    }

    public void afb(int n) {
        this.dak = n;
    }

    public int ayu() {
        return this.lgd;
    }

    public void ave(int n) {
        this.lgd = n;
    }

    public int axu() {
        return this.drn;
    }

    public void agl(int n) {
        this.drn = n;
    }

    public int axw() {
        return this.dro;
    }

    public void agm(int n) {
        this.dro = n;
    }

    public String avw() {
        return this.dqz;
    }

    public void acw(String string) {
        this.dqz = string;
        if (this.dqz != null && this.dra != null) {
            this.ljs = this.dqz + " " + this.dra;
            this.ljy = new nmc(this.ljs);
        }
        if (this.dqz != null) {
            this.ljw = new nmc(this.dqz);
        }
    }

    public String egt() {
        return this.ljs;
    }

    public String avy() {
        return this.dra;
    }

    public void acx(String string) {
        this.dra = string;
        if (this.dqz != null && this.dra != null) {
            this.ljs = this.dqz + " " + this.dra;
            this.ljy = new nmc(this.ljs);
        }
        if (this.dra != null) {
            this.ljx = new nmc(this.dra);
        }
    }

    public boolean bla() {
        return this.ljt;
    }

    public void aid(boolean bl) {
        this.ljt = bl;
    }

    public int axt() {
        return this.dcl;
    }

    public void agk(int n) {
        this.dcl = n;
    }

    public nmc egu() {
        return this.ljw;
    }

    public nmc egv() {
        return this.ljx;
    }

    public nmc egw() {
        return this.ljy;
    }

    public long egx() {
        return this.lju;
    }

    public void aax(long l) {
        this.lju = l;
    }

    public void aie(boolean bl) {
        this.ljv = bl;
    }

    public boolean bas() {
        return this.ljv;
    }
}

