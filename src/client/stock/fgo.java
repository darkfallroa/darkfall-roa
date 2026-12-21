// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public class fgo
extends fgl
implements ekp {
    private int nhn = -1;
    private SFGUID jmw = null;
    private SFGUID mvx = null;
    private SFGUID dqd = null;
    private SFGUID pda = null;
    private String dqb = null;
    private int cdqz = SFRaceAlliance.UNKNOWN.ordinal();

    fgo() {
        super(19969);
    }

    public SFGUID ehs() {
        return this.jmw;
    }

    public void alr(SFGUID sFGUID) {
        this.jmw = sFGUID;
    }

    public SFGUID eyp() {
        return this.mvx;
    }

    public void aot(SFGUID sFGUID) {
        this.mvx = sFGUID;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID fkx() {
        return this.dqd;
    }

    public void aru(SFGUID sFGUID) {
        this.dqd = sFGUID;
    }

    public SFGUID kzf() {
        return this.pda;
    }

    public void auu(SFGUID sFGUID) {
        this.pda = sFGUID;
    }

    public String awb() {
        return this.dqb;
    }

    public void akn(String string) {
        this.dqb = string;
    }

    public int usd() {
        return this.cdqz;
    }

    public void egv(int n) {
        this.cdqz = n;
    }
}

