// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.util.SFGUID;

public class brb {
    private int goe = 0;
    private SFGUID hfu;
    private SFGUID miz;
    private String edl;
    private String edm;
    private int mja = 0;
    private int mjb = 0;
    private int mjc = 0;
    private int gof;
    private SFDuelMemberStatus dxl = SFDuelMemberStatus.NOT_READY;

    public int cau() {
        return this.goe;
    }

    public void als(int n) {
        this.goe = n;
    }

    public SFGUID eut() {
        return this.hfu;
    }

    public void aol(SFGUID sFGUID) {
        this.hfu = sFGUID;
    }

    public String getFirstName() {
        return this.edl;
    }

    public void setFirstName(String string) {
        this.edl = string;
    }

    public String getLastName() {
        return this.edm;
    }

    public void setLastName(String string) {
        this.edm = string;
    }

    public int euu() {
        return this.mja;
    }

    public void axh(int n) {
        this.mja = n;
    }

    public int getRace() {
        return this.mjb;
    }

    public void setRace(int n) {
        this.mjb = n;
    }

    public int euv() {
        return this.mjc;
    }

    public void axi(int n) {
        this.mjc = n;
    }

    public SFGUID euw() {
        return this.miz;
    }

    public void aom(SFGUID sFGUID) {
        this.miz = sFGUID;
    }

    public int cav() {
        return this.gof;
    }

    public void alt(int n) {
        this.gof = n;
    }

    public SFGUID eux() {
        return net.aal(net.bowd, this.mja, this.miz.getObjectSpaceGUID());
    }

    public brb(SFGUID sFGUID, SFGUID sFGUID2, String string, String string2, int n, int n2, int n3, SFDuelMemberStatus sFDuelMemberStatus) {
        this.goe = sFGUID2.getObjectSpaceGUID();
        this.hfu = sFGUID;
        this.miz = sFGUID2;
        this.edl = string;
        this.edm = string2;
        this.mja = n;
        this.mjb = n2;
        this.mjc = n3;
        this.gof = 1;
        this.dxl = sFDuelMemberStatus;
    }

    public int getResourceType() {
        return SFDarkfallConstants.aag(this.mjb, this.mjc);
    }

    public String euy() {
        return String.format("%s %s", this.edl, this.edm);
    }

    public SFDuelMemberStatus euz() {
        return this.dxl;
    }

    public void aaa(SFDuelMemberStatus sFDuelMemberStatus) {
        this.dxl = sFDuelMemberStatus;
    }

    public boolean chd() {
        return this.dxl == SFDuelMemberStatus.FIGHTING;
    }

    public boolean eva() {
        return this.dxl == SFDuelMemberStatus.KNOCKED_OUT;
    }

    public boolean cqx() {
        return this.dxl == SFDuelMemberStatus.READY;
    }

    public void evb() {
        this.dxl = SFDuelMemberStatus.KNOCKED_OUT;
    }
}

