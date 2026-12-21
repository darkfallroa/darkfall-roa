// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class aju
extends ajs {
    private SFGUID egw = null;

    public void aeo(SFGUID sFGUID) {
        this.egw = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aaa(true, this.asi(), this.GUID.getOSGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11015: {
                this.aaa((gwx)sFMessageBase);
                break;
            }
            case 11030: {
                this.bfk();
                break;
            }
            case 11028: {
                this.aaa((gvp)sFMessageBase);
                break;
            }
            case 6161: {
                this.aaa((gnu)sFMessageBase);
                break;
            }
            case 11036: {
                this.aaa((gxs)sFMessageBase);
                break;
            }
            case 11047: {
                this.aaa((gym)sFMessageBase);
                break;
            }
            case 11014: {
                this.aaa((gww)sFMessageBase);
                break;
            }
            case 11052: {
                this.aaa((gxm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void bee() {
        assert (this.efz != null);
        assert (this.efz.gdz() != null);
        ctm ctm2 = (ctm)this.efz;
        cux cux2 = new cux();
        cux2.setGUID(ctm2.getGUID());
        cux2.bhn(ctm2.getResourceType());
        cux2.aae(ctm2.gdz());
        cux2.aaa(ctm2.gvw().gvt());
        ctm2.gvx().aab(cux2.gvx());
        cux2.hag().setGUID(ctm2.hag().getGUID());
        cux2.hag().aab(ctm2.hag().fgb());
        for (dhf dhf2 : ctm2.had().itf().values()) {
            dhf dhf3 = dhf2.ion();
            dhf3.setGUID(dhf2.getGUID());
            cux2.aab(dhf3);
        }
        ctm2.hca().aab(cux2.hfk());
        this.efz = cux2;
        super.bee();
        this.efz.gdz().bea(this.efz.getResourceType());
        this.aay(this.bdv());
    }

    @Override
    protected void beg() {
        afu afu2 = (afu)this.efz.gvx().acx(10992);
        if (afu2 == null || Math.random() < (double)afu2.aom()) {
            gnt gnt2 = (gnt)this.MessageDelegator.aap(6160, this.GUID, net.bozr);
            gnt2.ajmc = this.bdu();
            gnt2.ResourceType = this.bdt();
            gnt2.ajmd = this.MessageDelegator.kbz().getTimeInMillis();
            this.MessageDelegator.abd(gnt2);
        } else {
            this.bfk();
            this.ahp(2);
            this.aem(this.asi());
        }
    }

    private void aaa(gnu gnu2) {
        dea[] deaArray;
        assert (this.egw != null);
        super.beg();
        SFVector3 sFVector3 = this.efz.gdz().gav();
        cxf cxf2 = this.ads(false);
        cxf2.gdz().ado(sFVector3);
        cxf2.gdz().aag(new nir((float)(Math.random() - 0.5) * 0.1f, (float)(Math.PI * 2 * Math.random()), (float)(Math.random() - 0.5) * 0.1f));
        Object object = ((cec)this.efz.hag().fgb()).aai(true, false);
        Object object2 = this.aaa((ceo[])object);
        Object object3 = ner.rzj();
        if (gnu2 != null && (deaArray = gnu2.ajme) != null && deaArray.length != 0) {
            for (dea dea2 : deaArray) {
                dds.aaa(dea2, (List)object3);
            }
        }
        if (object2 != null) {
            for (int i = 0; i < ((ddr[])object2).length; ++i) {
                ddr ddr2 = object2[i];
                object3.add(ddr2);
            }
        }
        cxf2.aad(object3.toArray(new ddr[object3.size()]));
        if (SFDarkfallConfig.sah() && SFDarkfallConfig.bplb) {
            object = new dxg();
            ((dxg)object).setActive(true);
            ((dxg)object).cfu(0);
            object2 = ((dxg)this.MessageDelegator).kbs();
            object3 = ngb.sbn().sbp();
            ((SFObject)object).setGUID(((nga)object3).kbu());
            ((SFObjectSpaceManager)object2).aac((dxg)object);
            cxf2.setGUID(((dxg)object).kbu());
            cxf2.gdz().setGUID(((dxg)object).kbu());
            cxf2.hag().fgb().setGUID(((dxg)object).kbu());
            ((dxg)object).aaa(cxf2);
        } else {
            this.MessageDelegator.aaa(cxf2);
        }
        this.bfk();
        this.ahp(2);
        this.aem(this.asi());
    }

    private void aaa(gxm gxm2) {
        assert (this.egw != null);
        if (gxm2.Position == null) {
            nhv.aav(5, "SFSessionObjectPlayerMonster", "handleEnterLimboStateMessage() Position is null.");
            return;
        }
        if (gxm2.lou() != SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER_NO_MORE) {
            nhv.aav(5, "SFSessionObjectPlayerMonster", "handleEnterLimboStateMessage() Invalid limbostate provided: " + String.valueOf((Object)gxm2.lou()));
            return;
        }
        cjc cjc2 = this.efz.gdz();
        this.MessageDelegator.aoi(cjc2.getGUID());
        this.bfk();
        this.ahp(2);
        this.aem(this.asi());
    }

    private void aaa(gxs gxs2) {
        assert (this.efz != null);
        assert (!this.efz.isInitialized());
        assert (this.efz.gdz() != null);
        this.ahn(1);
    }

    private void aaa(gym gym2) {
        this.bfl();
        this.aaa(false, this.asi(), this.GUID.getOSGUID());
        this.bfm();
        this.MessageDelegator.aoi(this.GUID);
    }

    private void aaa(gww gww2) {
        if (gww2.aals == null) {
            return;
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        switch (gxy2.akci) {
            case 13315: {
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(gxy2);
            }
        }
    }

    private void aaa(ceo ceo2, List list) {
        if (ceo2 == null) {
            return;
        }
        cdi cdi2 = (cdi)ceo2.orf;
        ddr ddr2 = new ddr();
        ddr2.ResourceType = cdi2.getResourceType();
        ddr2.gjm = cdi2.byd();
        afm[] afmArray = cdi2.foe();
        if (afmArray != null && afmArray.length > 0) {
            for (int i = 0; i < afmArray.length; ++i) {
                if (afmArray[i] == null || afmArray[i].getType() != 1232 || !(afmArray[i] instanceof afu)) continue;
                afu afu2 = (afu)afmArray[i];
                deo deo2 = SFResourceConstants.viu[1];
                float f = dec.aaa(afu2.aom(), deo2);
                afu2.aak(f);
            }
        }
        afm[] afmArray2 = null;
        if (afmArray != null && afmArray.length > 0) {
            afmArray2 = new afm[afmArray.length];
            for (int i = 0; i < afmArray.length; ++i) {
                afmArray2[i] = afmArray[i];
            }
        }
        ddr2.caq = afmArray2;
        list.add(ddr2);
        if (ceo2 instanceof ccp) {
            ccp ccp2 = (ccp)ceo2;
            if (ccp2.ogr == null) {
                return;
            }
            int n = ccp2.ogr.length;
            for (int i = 0; i < n; ++i) {
                this.aaa(ccp2.ogr[i], list);
            }
        }
    }

    private ddr[] aaa(ceo[] ceoArray) {
        if (ceoArray == null || ceoArray.length == 0) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        int n = ceoArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(ceoArray[i], arrayList);
        }
        ddr[] ddrArray = new ddr[arrayList.size()];
        return arrayList.toArray(ddrArray);
    }

    private void aaa(gvp gvp2) {
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 1;
        gys2.akdc = false;
        gys2.akdd = true;
        gys2.del = this.asi();
        this.MessageDelegator.abd(gys2);
        ako ako2 = (ako)this.MessageDelegator.kbw().kbs().aad(net.boyz);
        akh akh2 = ako2.ekv.afb(this.asi());
        ako2.ekw.aaa(akh2, this.GUID.getOSGUID(), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        this.MessageDelegator.aaa(this.efz);
        this.aag(this.efz.gdz().getGUID(), true);
        ddr[] ddrArray = dds.bpz(this.efz.getResourceType());
        if (ddrArray != null) {
            this.aaa(ddrArray);
        }
        this.aac(this.asi(), this.efz.gdz().getGUID(), this.efz.gdz().gba());
    }

    private void aaa(gwx gwx2) {
        if (gwx2.aai == null) {
            return;
        }
        if (!gwx2.aej().equals(this.asi())) {
            return;
        }
        this.bef();
    }

    private void bfk() {
        if (this.efz != null) {
            this.MessageDelegator.aoi(this.efz.getGUID());
        }
    }

    private void aay(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        gxr gxr2 = (gxr)this.MessageDelegator.aap(11035, this.GUID, this.asi());
        gxr2.acom = true;
        gxr2.ouz = SFDarkfallConfig.bpks;
        gxr2.mvz = sFVector3;
        gxr2.akbx = true;
        gxr2.dgi = this.GUID;
        gxr2.akby = SFDarkfallConfig.bpyq;
        gxr2.akbz = SFDarkfallConfig.bpyr;
        gxr2.akca = SFDarkfallConfig.bpys;
        this.MessageDelegator.abd(gxr2);
    }

    private void bfl() {
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 2;
        gys2.akdc = false;
        gys2.akdd = true;
        gys2.del = this.asi();
        this.MessageDelegator.abd(gys2);
    }

    private void aaa(boolean bl, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        gzd gzd2 = (gzd)this.MessageDelegator.aap(11049, this.GUID, net.bozn);
        gzd2.afnn = bl ? 4 : 5;
        gzd2.eeq = sFGUID;
        gzd2.pdx = sFGUID2;
        this.MessageDelegator.abd(gzd2);
    }

    private void bfm() {
        assert (this.egw != null);
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, this.egw);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER_NO_MORE);
        gxm2.Position = new SFVector3();
        this.MessageDelegator.abd(gxm2);
    }
}

