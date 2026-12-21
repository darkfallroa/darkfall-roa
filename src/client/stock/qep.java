// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class qep {
    public static final String ceez = "SFManagerForHousing";
    public final SFGUID cefa;
    public final int cefb;
    private final SFGUID cefc;
    private final njj cefd;
    private SFGuiManagerDarkfall auqq;

    public qep(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, SFGUID sFGUID, int n) {
        this.auqq = sFGuiManagerDarkfall;
        this.cefa = sFGUID;
        this.cefb = n;
        this.cefc = net.dwn(n);
        this.cefd = njj2;
    }

    public void dispose() {
    }

    public SFMessageBase chs(int n) {
        return (SFMessageBase)this.cefd.btqa.atl(n);
    }

    public final void acl(SFMessageBase sFMessageBase) {
        this.cefd.btqb.aah(sFMessageBase);
    }

    public boolean uvs() {
        frc frc2 = (frc)this.chs(23839);
        if (frc2 == null) {
            nhv.aav(5, ceez, "requestPlayerInfo() failed to create message.");
            return false;
        }
        frc2.acom = true;
        frc2.aal(net.cesc);
        frc2.bfa(this.cefc);
        this.acl(frc2);
        return true;
    }

    public boolean bpr(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        fsf fsf2 = (fsf)this.chs(23820);
        frx frx2 = (frx)this.chs(23829);
        frn frn2 = (frn)this.chs(23825);
        if (fsf2 == null || frx2 == null || frn2 == null) {
            nhv.aav(5, ceez, "requestDetails() failed to create message.");
            return false;
        }
        fsf2.aal(net.cesc);
        fsf2.bfa(sFGUID);
        this.acl(fsf2);
        frx2.aal(net.cesc);
        frx2.bfa(sFGUID);
        this.acl(frx2);
        frn2.aal(net.cesc);
        frn2.bfa(sFGUID);
        this.acl(frn2);
        return true;
    }

    public boolean adb(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return false;
        }
        frv frv2 = (frv)this.chs(23843);
        if (frv2 == null) {
            nhv.aav(5, ceez, "sendKick() failed to create message.");
            return false;
        }
        frv2.aias = sFGUID2;
        frv2.aiat = this.cefc;
        frv2.acom = true;
        frv2.aal(net.cesc);
        frv2.bfa(sFGUID);
        this.acl(frv2);
        return true;
    }

    public boolean aac(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        if (sFGUID == null) {
            return false;
        }
        frr frr2 = (frr)this.chs(23847);
        if (frr2 == null) {
            nhv.aav(5, ceez, "sendBankAccessSet() failed to create message.");
            return false;
        }
        frr2.aav(sFGUIDArray == null ? new SFGUID[]{} : sFGUIDArray);
        frr2.bhr(this.cefc);
        frr2.aal(net.cesc);
        frr2.bfa(sFGUID);
        this.acl(frr2);
        return true;
    }

    public boolean uvt() {
        fsb fsb2 = (fsb)this.chs(23835);
        if (fsb2 == null) {
            nhv.aav(5, ceez, "sendLeave() failed to create message.");
            return false;
        }
        fsb2.aias = this.cefc;
        fsb2.acom = true;
        fsb2.aal(net.cesc);
        fsb2.bfa(this.cefc);
        this.acl(fsb2);
        return true;
    }
}

