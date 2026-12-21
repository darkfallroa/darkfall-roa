// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGUID;

public class ezb
extends fbh
implements ekp {
    private int nhn = -1;
    private SFGUID lms = null;
    private SFGUID aglw = null;
    private SFGUID[] agev = null;
    private int[] agmf = null;
    private String agmg = null;
    private int agmh = SFClanAccessLevelType.NoMember.ordinal();

    ezb() {
        super(13904);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID ktz() {
        return this.aglw;
    }

    public void bgq(SFGUID sFGUID) {
        this.aglw = sFGUID;
    }

    public SFGUID[] kua() {
        return this.agev;
    }

    public void aaq(SFGUID[] sFGUIDArray) {
        this.agev = sFGUIDArray;
    }

    public String kub() {
        return this.agmg;
    }

    public void auq(String string) {
        this.agmg = string;
    }

    public int kuc() {
        return this.agmh;
    }

    public void ckr(int n) {
        this.agmh = n;
    }

    public int[] kud() {
        return this.agmf;
    }

    public void abn(int[] nArray) {
        this.agmf = nArray;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }
}

