// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public class fbq
extends fbh
implements ekp {
    private int nhn = -1;
    private SFGUID hnr;
    private SFGUID agqb;
    private int cdqu = SFRaceAlliance.UNKNOWN.ordinal();
    private String cdjh;
    private SFGUID[] cdhl = new SFGUID[0];

    fbq() {
        super(13952);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public SFGUID auz() {
        return this.hnr;
    }

    public void ahp(SFGUID sFGUID) {
        this.hnr = sFGUID;
    }

    public SFGUID kfp() {
        return this.agqb;
    }

    public void bgu(SFGUID sFGUID) {
        this.agqb = sFGUID;
    }

    public int usd() {
        return this.cdqu;
    }

    public void egv(int n) {
        this.cdqu = n;
    }

    public String use() {
        return this.cdjh;
    }

    public void cbh(String string) {
        this.cdjh = string;
    }

    public SFGUID[] usc() {
        return this.cdhl;
    }

    public void abf(SFGUID[] sFGUIDArray) {
        this.cdhl = sFGUIDArray == null ? new SFGUID[]{} : sFGUIDArray;
    }
}

