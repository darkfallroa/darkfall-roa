// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.Calendar;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class alr {
    private final aiq euh;
    private String dqb;
    private String eui;
    private String euj;
    private int euk;
    private int dak;
    private boolean eul = false;
    protected static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public alr(aiq aiq2) {
        this.euh = aiq2;
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12813: {
                this.aab((erz)sFMessageBase);
                break;
            }
            case 6146: {
                this.aab((gny)sFMessageBase);
                break;
            }
        }
    }

    private void aab(erz erz2) {
        if (erz2 == null) {
            return;
        }
        this.dqb = erz2.avw() + " " + erz2.avy();
        this.eui = this.euh.awb();
        this.dak = erz2.aqf();
        this.euk = (int)(System.currentTimeMillis() / 1000L);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis((long)this.euk * 1000L);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd-yyyy hh:mm a");
        this.euj = simpleDateFormat.format(calendar.getTime());
        int n = -1;
        block0 : switch (erz2.axw()) {
            case 2: {
                switch (erz2.axu()) {
                    case 1: {
                        n = SFResourceConstants.uhu;
                        break;
                    }
                    case 2: {
                        n = SFResourceConstants.uhw;
                        break;
                    }
                    case 3: {
                        n = SFResourceConstants.uhy;
                        break;
                    }
                    case 4: {
                        n = SFResourceConstants.uia;
                        break;
                    }
                    case 5: {
                        n = SFResourceConstants.uic;
                        break;
                    }
                    case 6: {
                        n = SFResourceConstants.uie;
                    }
                }
                break;
            }
            case 1: {
                switch (erz2.axu()) {
                    case 1: {
                        n = SFResourceConstants.uhv;
                        break block0;
                    }
                    case 2: {
                        n = SFResourceConstants.uhx;
                        break block0;
                    }
                    case 3: {
                        n = SFResourceConstants.uhz;
                        break block0;
                    }
                    case 4: {
                        n = SFResourceConstants.uib;
                        break block0;
                    }
                    case 5: {
                        n = SFResourceConstants.uid;
                        break block0;
                    }
                    case 6: {
                        n = SFResourceConstants.uif;
                    }
                }
            }
        }
        gnx gnx2 = (gnx)this.euh.getMessageDelegator().aap(6145, this.euh.getGUID(), net.bpch);
        gnx2.ResourceType = n;
        gnx2.aino = 1;
        gnx2.dpj = this.euh.getGUID().getOSGUID();
        gnx2.gjm = 1;
        this.eul = true;
        this.euh.getMessageDelegator().abd(gnx2);
    }

    private void aab(gny gny2) {
        if (!this.eul) {
            return;
        }
        if (gny2 == null) {
            this.eul = false;
            return;
        }
        if (gny2.ajmn == null) {
            this.eul = false;
            return;
        }
        this.eul = false;
        SFPhysicalObject sFPhysicalObject = gny2.ajmn;
        this.euh.getMessageDelegator().aaa(sFPhysicalObject);
        afq afq2 = sFPhysicalObject.gvz();
        if (afq2 == null) {
            return;
        }
        agi agi2 = (agi)afq2.acx(1632);
        if (agi2 == null) {
            return;
        }
        agi agi3 = (agi)sFPhysicalObject.gvz().acx(2480);
        if (agi3 == null) {
            return;
        }
        afx afx2 = (afx)sFPhysicalObject.gvz().acx(1296);
        if (afx2 == null) {
            return;
        }
        afx afx3 = (afx)sFPhysicalObject.gvz().acx(2448);
        if (afx3 == null) {
            return;
        }
        agi agi4 = (agi)sFPhysicalObject.gvz().acx(2464);
        if (agi4 == null) {
            return;
        }
        agi2.ach(this.dqb);
        agi3.ach(this.eui);
        afx2.aet(this.dak);
        afx3.aet(this.euk);
        agi4.ach(this.euj);
        cdi cdi2 = this.aac(sFPhysicalObject);
        if (cdi2 == null) {
            return;
        }
        cux cux2 = (cux)this.euh.getMessageDelegator().aad(this.euh.aek());
        if (cux2 == null) {
            return;
        }
        cdl cdl2 = cux2.hag();
        if (cdl2 == null) {
            return;
        }
        cec cec2 = (cec)cdl2.fgb();
        if (cec2 == null) {
            return;
        }
        cec2.abg(cdi2);
    }

    private cdi aac(SFPhysicalObject sFPhysicalObject) {
        njb njb2 = (njb)ResourceTree.dxj(sFPhysicalObject.getResourceType());
        assert (njb2 != null);
        afm afm2 = sFPhysicalObject.gvx().acx(1104);
        if (afm2 == null) {
            return null;
        }
        cdi cdi2 = new cdi();
        cdi2.ath(sFPhysicalObject.getGUID());
        cdi2.aai(sFPhysicalObject.getResourceType());
        cdi2.akx(sFPhysicalObject.gvv());
        cdi2.aac(njb2.fnn());
        cdi2.aag(afm2.ank());
        return cdi2;
    }
}

