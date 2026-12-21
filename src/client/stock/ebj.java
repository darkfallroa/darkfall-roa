// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.warpgate.clan.SFWarpGateClanManager$ClanRequestType;
import spenefett.util.SFGUID;

public abstract class ebj
extends cgf {
    protected int abac = SFWarpGateClanManager$ClanRequestType.BrowseClan.ordinal();
    protected fcr abad;
    protected SFGUID[] abae = new SFGUID[0];
    protected String[] abaf = new String[0];
    protected String[] abag = new String[0];
    protected int[] abah = new int[0];
    protected int[] abai = new int[0];
    protected String[] abaj = new String[0];
    protected int[] abak = new int[0];
    protected int[] azgw = new int[0];
    protected int abal = 1;
    protected int[] abam = new int[0];
    protected int[] aban = new int[0];
    protected int abao = 2;

    public ebj(fcr fcr2) {
        this.abad = fcr2;
    }

    public abstract void eck();

    public void kjc() {
        fcs fcs2 = (fcs)this.MessageDelegator.aap(13950, this.GUID, this.abad.aej());
        fcs2.aau(this.abae);
        fcs2.abd(this.abaf);
        fcs2.abe(this.abag);
        fcs2.abs(this.abah);
        fcs2.abt(this.abai);
        fcs2.abf(this.abaj);
        fcs2.abu(this.abak);
        fcs2.adn(this.azgw);
        fcs2.clt(this.abac);
        fcs2.abv(this.abam);
        fcs2.abw(this.aban);
        fcs2.clu(this.abao);
        fcs2.clv(this.abal);
        this.MessageDelegator.abd(fcs2);
    }

    protected abstract void ecm();
}

