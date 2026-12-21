// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class ajt
extends ajr {
    private SFGUID dny = null;
    private float egc = 0.0f;
    private dod egd = null;
    private dod citx = null;
    private float ege = 0.0f;
    private float egf = 0.0f;
    private boolean egg = false;
    private SFGUID egh = null;
    private SFGUID citz = null;

    public SFGUID bel() {
        return this.dny;
    }

    public void aen(SFGUID sFGUID) {
        this.dny = sFGUID;
    }

    public float bem() {
        return this.egc;
    }

    public dod ben() {
        return this.egd;
    }

    public dod wkn() {
        return this.citx;
    }

    public float beo() {
        return this.ege;
    }

    public float bep() {
        return this.egf;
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
            case 11038: {
                this.aaa((gwy)sFMessageBase);
                break;
            }
            case 11030: {
                this.beq();
                break;
            }
            case 11028: {
                this.aaa((gvp)sFMessageBase);
                break;
            }
            case 13329: {
                this.aaa((elp)sFMessageBase);
                break;
            }
            case 6161: {
                this.aaa((gnu)sFMessageBase);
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
        super.bee();
        this.efz.gdz().bea(this.efz.getResourceType());
        this.ahn(1);
    }

    @Override
    protected void beg() {
        afu afu2 = (afu)this.efz.gvx().acx(10992);
        if (afu2 == null || Math.random() < (double)afu2.aom()) {
            gnt gnt2 = (gnt)this.MessageDelegator.aap(6160, this.GUID, net.bozr);
            gnt2.ajmc = this.bdu();
            gnt2.ResourceType = this.bdt();
            gnt2.ajmd = this.MessageDelegator.kbz().getTimeInMillis();
            gnt2.flz = SFDarkfallConfig.ajj(this.bdv());
            this.MessageDelegator.abd(gnt2);
        } else {
            assert (this.dny != null);
            super.beg();
            this.beq();
        }
    }

    public SFGUID wko() {
        SFGUID sFGUID = this.wkp();
        if (sFGUID == null) {
            return null;
        }
        int n = sFGUID.getObjectSpaceGUID();
        if (n < 50000 || n >= 0x100000) {
            return null;
        }
        int n2 = net.dwk(n);
        return net.acu(sFGUID, n2);
    }

    private SFGUID wkp() {
        return this.citz != null ? this.citz : this.egh;
    }

    static SFGUID awj(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        int n = sFGUID.getObjectSpaceGUID();
        if (n < 50000 || n >= 0x100000) {
            return null;
        }
        return net.acw(sFGUID, net.dwk(n));
    }

    private void aaa(gnu gnu2) {
        Object object;
        assert (this.dny != null);
        super.beg();
        if (this.egg) {
            this.beq();
            return;
        }
        SFVector3 sFVector3 = this.efz.gdz().gav();
        cxf cxf2 = this.ads(false);
        cxf2.axy(this.egh);
        cxf2.gdz().ado(sFVector3);
        cxf2.gdz().aag(new nir((float)(Math.random() - 0.5) * 0.1f, (float)(Math.PI * 2 * Math.random()), (float)(Math.random() - 0.5) * 0.1f));
        Object object2 = ((cec)this.efz.hag().fgb()).aai(true, false);
        Object object3 = this.aaa((ceo[])object2);
        Object object4 = ner.rzj();
        if (gnu2 != null && (object = gnu2.ajme) != null && ((dea[])object).length != 0) {
            for (Object object5 : object) {
                dds.aaa((dea)object5, (List)object4);
            }
            nhv.aav(3, "SFSessionObjectMonster", "handleCreateGlobalLootResponseMessage() global loot: " + ((Object)object).length + " info(s) -> " + object4.size() + " item(s) for '" + this.bdu() + "'");
        }
        if (object3 != null) {
            object4.addAll(Arrays.asList(object3));
        }
        if ((object = SFGamelogicInfo.vlv()) != null && ((SFPveMasteryConfig)object).isSystemEnabled()) {
            float f = SFResourceConstants.bry(this.efz.getResourceType());
            int n = ((SFPveMasteryConfig)object).getMonsterTier(this.efz.getResourceType(), f);
            this.aab((List)object4, SFResourceConstants.conk, ((SFPveMasteryConfig)object).getMasteryOrbDropChance(n, f));
            this.aab((List)object4, SFResourceConstants.conl, Math.max(((SFPveMasteryConfig)object).getAncientOrbDropChance(n, f), ((SFPveMasteryConfig)object).getAncientOrbDropChanceForMonster(this.efz.getResourceType())));
        }
        cxf2.aad(object4.toArray(new ddr[0]));
        if (SFDarkfallConfig.sah() && SFDarkfallConfig.bplb) {
            object2 = new dxg();
            ((dxg)object2).setActive(true);
            ((dxg)object2).cfu(0);
            object3 = ((dxg)this.MessageDelegator).kbs();
            object4 = ngb.sbn().sbp();
            ((SFObject)object2).setGUID(((nga)object4).kbu());
            ((SFObjectSpaceManager)object3).aac((dxg)object2);
            cxf2.setGUID(((dxg)object2).kbu());
            cxf2.gdz().setGUID(((dxg)object2).kbu());
            cxf2.hag().fgb().setGUID(((dxg)object2).kbu());
            ((dxg)object2).aaa(cxf2);
        } else {
            this.MessageDelegator.aaa(cxf2);
        }
        this.beq();
    }

    private void aab(List list, int n, float f) {
        if (n <= 0 || f <= 0.0f) {
            return;
        }
        if (!niu.six().agu(f)) {
            return;
        }
        ddr ddr2 = new ddr();
        ddr2.ResourceType = n;
        ddr2.gjm = 1;
        list.add(ddr2);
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
        if (ddr2.ResourceType == SFResourceConstants.ukv) {
            ddr2.gjm = dec.bqi(ddr2.gjm);
        }
        afm[] afmArray = cdi2.foe();
        if (SFResourceConstants.bqr(ddr2.ResourceType)) {
            int n = dec.ifx();
            if (dec.aon(ddr2.ResourceType, n)) {
                return;
            }
            afmArray = dec.aab(afmArray, n);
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

    private void aaa(elp elp2) {
        afu afu2;
        if ((elp2.afnn & 0x10) > 0) {
            this.egh = elp2.afnr;
            this.citz = elp2.cqqq;
        }
        if ((elp2.afnn & 1) > 0) {
            if (elp2.ege < 0.0f) {
                nhv.aav(5, "SFSessionObjectMonster", "handleAISessionUpdateMessage() MonsterTimerCharging is invalid.");
                return;
            }
            this.ege = elp2.ege;
            if (this.efz.isInitialized()) {
                afu2 = this.efz.gvx().adb(10512);
                if (afu2 == null) {
                    nhv.aav(5, "SFSessionObjectMonster", "handleAISessionUpdateMessage() Monster '" + this.efz.gwa() + "' is missing attribute 'Monster Timer Charging'");
                    return;
                }
                afu2.aak(this.ege);
            }
        }
        if ((elp2.afnn & 2) > 0) {
            if (elp2.egf < 0.0f) {
                nhv.aav(5, "SFSessionObjectMonster", "handleAISessionUpdateMessage() MonsterTimerCooldown is invalid.");
                return;
            }
            this.egf = elp2.egf;
            if (this.efz.isInitialized()) {
                afu2 = this.efz.gvx().adb(10528);
                if (afu2 == null) {
                    nhv.aav(5, "SFSessionObjectMonster", "handleAISessionUpdateMessage() Monster '" + this.efz.gwa() + "' is missing attribute 'Monster Timer Cooldown'");
                    return;
                }
                afu2.aak(this.egf);
            }
        }
        if ((elp2.afnn & 4) > 0) {
            if (elp2.afno > 0.0f) {
                this.citx = new dod();
                this.citx.hfj = dho.are("tg_Creatures");
                this.citx.Radius = elp2.afno;
                this.citx.nkn = false;
                this.egd = null;
            } else {
                this.citx = null;
                this.egd = null;
            }
        }
        if ((elp2.afnn & 8) > 0) {
            int n = elp2.AttributeType;
            String string = elp2.afnp;
            int n2 = elp2.afnq;
            Object object = null;
            if (this.efz.isInitialized()) {
                switch (n2) {
                    case 0: {
                        object = Boolean.valueOf(string);
                        break;
                    }
                    case 2: {
                        object = Float.valueOf(string);
                        break;
                    }
                    case 3: {
                        object = Integer.valueOf(string);
                        break;
                    }
                    case 6: {
                        object = SFVector3.fromString(string);
                        break;
                    }
                    case 7: {
                        object = string;
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFSessionObjectMonster", "handleAISessionUpdateMessage() Invalid attribute provided: '" + SFAttributeTypes.adx(n) + "'");
                        return;
                    }
                }
                afm afm2 = this.efz.gvx().acx(n);
                if (afm2 == null) {
                    return;
                }
                afm2.aae(object);
                if (afm2.getType() == 10960 && this.efz.gdz() != null) {
                    gdf gdf2 = (gdf)this.MessageDelegator.aap(1029, this.getGUID(), this.efz.gdz().getGUID());
                    gdf2.cqm(4);
                    gdf2.axt(Boolean.valueOf(string));
                    this.efz.gdz().receiveMessage(gdf2);
                }
            }
        }
    }

    private void wkq() {
        if (this.efz == null || this.efz.gvx() == null) {
            return;
        }
        int n = this.efz.getResourceType();
        if (SFResourceConstants.bsf(n) || SFResourceConstants.bsw(n)) {
            return;
        }
        for (int n2 : new int[]{5552, 10960}) {
            if (this.efz.gvx().acx(n2) != null) continue;
            afs afs2 = new afs();
            afs2.setType(n2);
            afs2.acc(true);
            this.efz.gvx().aab(afs2);
        }
    }

    private void aaa(gvp gvp2) {
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 1;
        gys2.akdc = false;
        gys2.akdd = true;
        gys2.del = this.asi();
        this.MessageDelegator.abd(gys2);
        this.wkq();
        this.MessageDelegator.aaa(this.efz);
        this.aag(this.efz.gdz().getGUID(), true);
        ddr[] ddrArray = dds.bpz(this.efz.getResourceType());
        if (ddrArray != null) {
            this.aaa(ddrArray);
        }
    }

    private void aaa(gwx gwx2) {
        if (gwx2.drp <= 0) {
            return;
        }
        if (gwx2.aai == null) {
            return;
        }
        if (gwx2.ajra == null) {
            return;
        }
        if (gwx2.akah == null) {
            return;
        }
        if (!gwx2.aej().equals(this.asi())) {
            return;
        }
        this.ahm(gwx2.drp);
        this.aax(gwx2.ajra);
        this.aaa(gwx2.akah);
        this.egg = gwx2.egg;
        this.egc = gwx2.egc;
        if (SFResourceConstants.egh(gwx2.drp)) {
            this.egc = 0.0f;
        }
        if (gwx2.afno > 0.0f) {
            this.citx = new dod();
            this.citx.hfj = dho.are("tg_Creatures");
            this.citx.Radius = gwx2.afno;
            this.citx.nkn = false;
            this.egd = null;
        }
        this.bef();
    }

    private void aaa(gwy gwy2) {
        assert (this.efz != null);
        if (gwy2.lop() == null || gwy2.lop().length == 0) {
            return;
        }
        int[] nArray = gwy2.lop();
        ddr[] ddrArray = new ddr[nArray.length];
        for (int i = 0; i < ddrArray.length; ++i) {
            ddrArray[i] = new ddr();
            ddrArray[i].ResourceType = nArray[i];
            ddrArray[i].twr = false;
        }
        this.aaa(ddrArray);
    }

    private void beq() {
        if (this.efz != null) {
            this.MessageDelegator.aoi(this.efz.getGUID());
        }
        this.MessageDelegator.aoi(this.GUID);
        this.ber();
        this.aaa(false, this.asi(), this.GUID.getOSGUID());
        gys gys2 = (gys)this.MessageDelegator.aap(11031, this.GUID, net.boyx);
        gys2.afnn = 2;
        gys2.akdc = false;
        gys2.akdd = true;
        gys2.del = this.asi();
        this.MessageDelegator.abd(gys2);
    }

    private void ber() {
        assert (this.dny != null);
        eld eld2 = (eld)this.MessageDelegator.aap(13315, this.GUID, this.dny);
        eld2.acom = true;
        this.MessageDelegator.abd(eld2);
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
}

