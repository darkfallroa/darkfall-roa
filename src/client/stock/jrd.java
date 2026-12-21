// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.admin.SFAdminCityStructureOperationType;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jrd {
    public static final nhw avqf = hhq.akxy;
    private final njj avqg;
    private SFGuiManagerDarkfall aujf;
    private final SFGUID avqh;
    int avqi = 0;
    final nfr avqj = new nfr();
    private final ndf avqk = new jre(this);
    int avql = 0;
    final nfr avqm = new nfr();
    private final ndf avqn = new jrf(this);

    public jrd(njj njj2, SFGuiManagerDarkfall sFGuiManagerDarkfall, int n) {
        this.avqg = njj2;
        this.aujf = sFGuiManagerDarkfall;
        this.avqh = net.dwn(n);
        this.bal(true);
    }

    public void aah(SFRaceAlliance sFRaceAlliance) {
        this.avqj.abt(new afg[0]);
        this.aaj(sFRaceAlliance);
        this.oqh();
    }

    public void oqg() {
        this.oqh();
    }

    private void oqh() {
        this.avqj.abt(null);
        ++this.avql;
    }

    public void bcn(String string) {
        this.aujf.mkz().mfz().aad("gm_quick_teleport_to_city \"" + string + "\"", null, "");
    }

    public void ahy(SFVector3 sFVector3) {
        this.aujf.mkz().mfz().aad("gm_quick_teleport_to_position \"" + sFVector3.toString() + "\"", null, "");
    }

    public void aaa(afg afg2) {
        this.oqj().abt(new exx[0]);
        if (afg2 != null) {
            this.bks(afg2.getGUID());
        }
    }

    private void aaj(SFRaceAlliance sFRaceAlliance) {
        ekt ekt2 = (ekt)this.chs(32769);
        ekt2.bfa(this.avqh);
        ekt2.blt(++this.avqi);
        ekt2.afmq = sFRaceAlliance.ordinal();
        this.acb(ekt2);
    }

    public void bks(SFGUID sFGUID) {
        ekq ekq2 = (ekq)this.chs(32771);
        ekq2.bfa(this.avqh);
        ekq2.blt(++this.avql);
        ekq2.lms = sFGUID;
        this.acb(ekq2);
    }

    public void aag(SFGUID sFGUID, int[] nArray) {
        this.acb(this.aaa(sFGUID, nArray, SFAdminCityStructureOperationType.BuildOrUpgrade));
    }

    public void bkt(SFGUID sFGUID) {
        this.acb(this.aaa(sFGUID, new int[0], SFAdminCityStructureOperationType.RazeCity));
    }

    private eks aaa(SFGUID sFGUID, int[] nArray, SFAdminCityStructureOperationType sFAdminCityStructureOperationType) {
        eks eks2 = (eks)this.chs(32773);
        eks2.bfa(this.avqh);
        eks2.lms = sFGUID;
        eks2.afmo = nArray;
        eks2.afmp = sFAdminCityStructureOperationType.ordinal();
        return eks2;
    }

    public void dispose() {
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.aaa(bl, eku.class, this.avqk);
        this.aaa(bl, ekr.class, this.avqn);
    }

    private void aaa(boolean bl, Class clazz, ndf ndf2) {
        this.avqg.btpz.aab(bl, clazz, ndf2);
    }

    public final void acb(SFMessageBase sFMessageBase) {
        this.avqg.btqb.aah(sFMessageBase);
    }

    private SFMessageBase chs(int n) {
        return (SFMessageBase)this.avqg.btqa.atl(n);
    }

    public nfr oqi() {
        return this.avqj;
    }

    public nfr oqj() {
        return this.avqm;
    }
}

