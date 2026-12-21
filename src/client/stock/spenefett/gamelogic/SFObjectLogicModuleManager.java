// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.executioncontrol.SFExecutionStub;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorManager;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForAlignment;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForAttribute;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForConquest;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForDuel;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForDynamicPortal;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForFriend;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForGamelogic;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForInventory;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForMiddleware;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForObeliskSystem;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForParty;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForServer;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForSkill;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForSubscription;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFGlobalLootManager;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFObjectLogicModuleManager
extends SFModuleBase {
    protected mee aia = null;
    protected int aib = -1;
    protected SFObjectSpaceManager aic = null;
    protected SFObjectSpaceManager aid = null;
    protected SFObjectSpaceManager aie = null;
    private abh aif;
    protected SFGameTime StartTime;
    protected mxo aig = null;
    private boolean aih = true;
    private int aii = 0;
    private final int aij = 300;
    private double aik = 0.0;
    private boolean ail = true;
    private final int aim = 20;
    private int ain = 0;

    public SFObjectLogicModuleManager(abh abh2) {
        this.aif = abh2;
    }

    public SFObjectLogicModuleManager() {
    }

    @Override
    public void aaa(List list, int n) {
        assert (this.StartTime != null) : "StartTime must have been set!";
        if (n == 1) {
            this.aaa(list);
        }
    }

    @Override
    public void cleanUp() {
        try {
            aku.bgw().wfp();
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFObjectLogicModuleManager", "cleanUp() voice shutdown failed: " + String.valueOf(throwable));
        }
        if (SFDarkfallConfig.bplm && this.aig != null) {
            this.aig.sgr();
        }
        if (this.aic != null) {
            this.aic.kcj();
        }
        if (this.aid != null) {
            this.aid.kcj();
        }
        if (this.aie != null) {
            this.aie.kcj();
        }
    }

    @Override
    public int aac(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        if (this.aic != null) {
            this.aic.aab(sFModuleBase$ModuleStates);
        }
        if (this.aid != null) {
            this.aid.aab(sFModuleBase$ModuleStates);
        }
        if (this.aie != null) {
            this.aie.aab(sFModuleBase$ModuleStates);
        }
        return super.aac(sFModuleBase$ModuleStates);
    }

    @Override
    public boolean aaa(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        boolean bl = true;
        if (this.aic != null && !this.aic.aaa(sFModuleBase$ModuleStates)) {
            bl = false;
        }
        if (this.aid != null && !this.aid.aaa(sFModuleBase$ModuleStates)) {
            bl = false;
        }
        if (this.aie != null && !this.aie.aaa(sFModuleBase$ModuleStates)) {
            bl = false;
        }
        if (!bl && sFModuleBase$ModuleStates == SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION) {
            ++this.ain;
            if (this.ain >= 20) {
                return true;
            }
        }
        if (bl) {
            this.aik = 0.0;
        } else if (this.aic.fcs().TotalTime - this.aik > 5.0) {
            this.aik = this.aic.fcs().TotalTime;
        }
        return bl;
    }

    @Override
    public void aae(SFGameTime sFGameTime) {
        if (SFExecutionStub.getNativeControllerState() < 4) {
            return;
        }
        if (this.ail) {
            this.aaa(this.aif);
            this.ail = false;
        }
        this.aic.doTick(sFGameTime);
        if (this.aih) {
            ++this.aii;
            if (this.aii > 300) {
                if (SFDarkfallConfig.bpkw) {
                    mer mer2 = new mer();
                    mer2.dmv(SFDarkfallConfig.bpja);
                    mer2.dmw(SFDarkfallConfig.bpjb);
                    mer2.blt(SFGUID.DUMMY_GUID);
                    mer2.blu(SFGUID.DUMMY_GUID);
                }
                this.aih = false;
            }
        }
        if (SFDarkfallConfig.sah() && SFDarkfallConfig.bpky) {
            if (SFDarkfallConfig.bpla) {
                this.aid.doTick(sFGameTime);
            }
            if (SFDarkfallConfig.bpkz) {
                this.aie.doTick(sFGameTime);
            }
        }
        if (SFDarkfallConfig.bplm && this.aig != null) {
            this.aig.rvv();
        }
    }

    @Override
    public void abj() {
        this.biyf = new maw();
        this.biyf.aji(0, 1);
        this.biyf.setName(this.getClass().getName());
        this.biyf.dmj(5);
        this.biyf.cga(0);
        mau mau2 = new mau();
        mau2.dmg(3);
        mau2.dmh(1);
        mau2.blj(max.bizf);
        nmk nmk2 = new nmk(0, 1);
        mau2.aaa(nmk2);
        mau2.dmi(2);
        this.biyf.aaa(1, mau2);
        if ((SFDarkfallConfig.sag() || SFDarkfallConfig.sah() || SFDarkfallConfig.bpmh == 3) && SFDarkfallConfig.bpye) {
            mau2 = new mau();
            mau2.dmg(3);
            mau2.dmh(1);
            mau2.blj(max.bizj);
            nmk2 = new nmk(0, 1);
            mau2.aaa(nmk2);
            mau2.dmi(2);
            this.biyf.aaa(1, mau2);
        }
        this.abt();
    }

    protected void abt() {
        this.biyf.ajj(1, 14);
        this.biyf.ajj(1, 7);
        this.biyf.ajj(1, 12);
        this.biyf.ajj(1, 21);
        this.biyf.ajj(1, 34);
        this.biyf.ajj(1, 22);
        this.biyf.ajj(1, 27);
        this.biyf.ajj(1, 30);
        this.biyf.ajj(1, 117);
        this.biyf.ajj(1, 118);
        this.biyf.ajj(1, 217);
        this.biyf.ajj(1, 219);
        this.biyf.ajj(1, 38);
        this.biyf.ajj(1, 39);
        this.biyf.ajj(1, 50);
        this.biyf.ajj(1, 51);
        this.biyf.ajj(1, 129);
        this.biyf.ajj(1, 224);
        this.biyf.ajj(1, 225);
        this.biyf.ajj(1, 116);
        this.biyf.ajj(1, 216);
        this.biyf.ajj(1, 123);
        this.biyf.ajj(1, 218);
        this.biyf.ajj(1, 125);
        this.biyf.ajj(1, 220);
    }

    protected void aaa(List list) {
        this.biyg.addAll(list);
        this.biyf.cga(1);
        this.biye = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
        if (SFDarkfallConfig.sah() && SFDarkfallConfig.bpky) {
            dxu dxu2;
            dxu dxu3 = new dxu(true, 3);
            nhs.aic = dxu3;
            dxu3.aaa(this);
            dxu3.ack(this.StartTime);
            dxu3.cfw(0);
            this.aic = dxu3;
            ArrayList arrayList = ner.dwb(2);
            if (SFDarkfallConfig.bpla) {
                dxu2 = new dxu(false, 1024);
                nhs.aic = dxu2;
                dxu2.aaa(dxu3);
                dxu2.aaa(this);
                dxu2.ack(this.StartTime);
                dxu2.cfw(1);
                this.aid = dxu2;
                arrayList.add(dxu2);
            }
            if (SFDarkfallConfig.bpkz) {
                dxu2 = new dxu(false, 7000);
                dxu2.aaa(dxu3);
                dxu2.aaa(this);
                dxu2.ack(this.StartTime);
                dxu2.cfw(1);
                this.aie = dxu2;
                arrayList.add(dxu2);
                if (!SFDarkfallConfig.bpla) {
                    this.aid = this.aie;
                }
            }
            dxu3.aaa(arrayList.toArray(new dxu[arrayList.size()]));
            if (SFDarkfallConfig.bplm) {
                int n = 1;
                this.aig = new mxo(31000, n, this.aic);
                this.aig.start();
            }
        } else {
            nhs.aic = this.aic = new SFObjectSpaceManager();
            this.aic.aaa(this);
            this.aic.ack(this.StartTime);
            this.aic.cfw(0);
            this.aid = this.aic;
            if (SFDarkfallConfig.sah() && SFDarkfallConfig.bplm) {
                int n = 1;
                this.aig = new mxo(31000, n, this.aic);
                this.aig.start();
            }
        }
    }

    private void aaa(abh abh2) {
        Object object2;
        cgf cgf2;
        if (SFDarkfallConfig.sah() && SFDarkfallConfig.bpky) {
            this.aaa(this.aic);
            if (SFDarkfallConfig.bpla) {
                this.aab(this.aid, abh2);
            }
            if (SFDarkfallConfig.bpkz) {
                this.aaa(this.aie, abh2);
            }
        } else if (SFDarkfallConfig.saf()) {
            this.aaa(this.aid, abh2);
        } else if (SFDarkfallConfig.sag()) {
            this.aab(this.aid, abh2);
        } else if (SFDarkfallConfig.sal()) {
            this.aaa(this.aic);
        } else if (SFDarkfallConfig.sah()) {
            this.aab(this.aid, abh2);
            this.aaa(this.aic);
        }
        if (net.bowp != null && net.bowp.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.bowp);
            cgf2 = new dzo();
            cgf2.setGUID(net.bpgk);
            this.aic.aaa(cgf2);
        }
        cgf2 = null;
        if (net.bowv != null && net.bowv.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.bowv);
            cgf2 = new ddl();
            cgf2.setGUID(net.bozo);
            this.aic.aaa(cgf2);
            object2 = new ahx();
            ((SFObject)object2).setGUID(net.bozp);
            this.aic.aaa((SFObject)object2);
            dew object3 = new dew();
            object3.setGUID(net.bozq);
            this.aic.aaa(object3);
        }
        if (net.boyb != null && net.boyb.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.boyb);
            object2 = new clx();
            ((SFObject)object2).setGUID(net.bpau);
            this.aic.aaa((SFObject)object2);
        }
        if (net.cjmb != null && net.cjmb.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.cjmb);
            object2 = new qvb((ddl)cgf2);
            ((SFObject)object2).setGUID(net.cjmc);
            this.aic.aaa((SFObject)object2);
            qwm qwm2 = new qwm();
            qwm2.setGUID(net.cjqd);
            this.aic.aaa(qwm2);
        }
        if (net.boym != null && net.boym.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.boym);
            for (Map.Entry entry : net.bpav.entrySet()) {
                SFRaceAlliance sFRaceAlliance = (SFRaceAlliance)((Object)entry.getKey());
                dbf dbf2 = new dbf(sFRaceAlliance);
                dbf2.setGUID((SFGUID)entry.getValue());
                this.aic.aaa(dbf2);
            }
        }
        if (net.boyc != null && net.boyc.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.boyc);
            object2 = new dqr();
            ((SFObject)object2).setGUID(net.bpax);
            this.aic.aaa((SFObject)object2);
        }
        if (net.boww != null && net.boww.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.boww);
            object2 = new SFGlobalLootManager();
            ((SFObject)object2).setGUID(net.bozr);
            this.aic.aaa((SFObject)object2);
        }
        if (net.bowx != null && net.bowx.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.bowx);
            object2 = new bsq();
            ((SFObject)object2).setGUID(net.bozs);
            this.aic.aaa((SFObject)object2);
        }
        if (net.bows != null && net.bows.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.bows);
            object2 = new ebb();
            ((SFObject)object2).setGUID(net.bpgo);
            this.aic.aaa((SFObject)object2);
            ebs ebs2 = new ebs();
            ebs2.setGUID(net.bpgn);
            this.aic.aaa(ebs2);
        }
        if (net.bowq != null && net.bowq.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.bowq);
            object2 = new bzi();
            ((SFObject)object2).setGUID(net.bpgl);
            this.aic.aaa((SFObject)object2);
        }
        if (net.boxc != null && net.boxc.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.boxc);
            object2 = new bhi();
            ((SFObject)object2).setGUID(net.bpgq);
            this.aic.aaa((SFObject)object2);
        }
        if (net.boyi != null && net.boyi.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.boyi);
            object2 = new dop();
            ((SFObject)object2).setGUID(net.bpgs);
            this.aic.aaa((SFObject)object2);
        }
        if (net.boyj != null && net.boyj.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.boyj);
            object2 = new bqw();
            ((SFObject)object2).setGUID(net.bpgt);
            this.aic.aaa((SFObject)object2);
        }
        if (net.boyl != null && net.boyl.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.boyl);
            object2 = new dzl();
            ((SFObject)object2).setGUID(net.bpbe);
            this.aic.aaa((SFObject)object2);
        }
        if (net.cdvm != null && net.cdvm.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.cdvm);
            object2 = new qbz();
            ((SFObject)object2).setGUID(net.cdvn);
            this.aic.aaa((SFObject)object2);
        }
        if (net.boxq != null && net.boxq.getNodeID() == ngb.sbn().sbr()) {
            this.aic.aaa(net.boxq);
            object2 = new dfg();
            ((SFObject)object2).setGUID(net.bpgr);
            this.aic.aaa((SFObject)object2);
        }
    }

    private SFGUID aaa(int n, SFGUID sFGUID) {
        if (SFDarkfallConfig.sah()) {
            return net.acu(sFGUID, n);
        }
        return sFGUID;
    }

    private void aaa(SFObjectSpaceManager sFObjectSpaceManager, abh abh2) {
        SFObject sFObject;
        SFObject sFObject2;
        sFObjectSpaceManager.aaa(net.boxm);
        int n = 1;
        sFObjectSpaceManager.cfw(n);
        int n2 = ngb.sbn().sbr();
        if (SFDarkfallConfig.sah()) {
            n2 = 7000;
        }
        net.bowe = this.aaa(n2, net.bowd);
        dxv dxv2 = new dxv(abh2);
        dxv2.setGUID(this.aaa(n2, net.bowe));
        dxv2.setActive(true);
        sFObjectSpaceManager.aac(dxv2);
        cht cht2 = new cht();
        cht2.setGUID(this.aaa(n2, net.bpbm));
        dxv2.aaa(cht2);
        dxv2.aab(cht2);
        if (!SFDarkfallConfig.bpla) {
            sFObject2 = new SFGamelogicActionHandler();
            sFObject2.setGUID(net.bpbg);
            dxv2.aaa(sFObject2);
            dxv2.aaa((SFGamelogicActionHandler)sFObject2);
        }
        sFObjectSpaceManager.aaa(this.aaa(n2, net.bowm));
        sFObject2 = new dxg();
        sFObject2.setGUID(this.aaa(n2, net.bowk));
        ((dxg)sFObject2).cfu(7);
        sFObjectSpaceManager.aac((dxg)sFObject2);
        doy doy2 = new doy();
        doy2.setGUID(this.aaa(n2, net.bpfw));
        sFObjectSpaceManager.aaa(doy2);
        dix dix2 = new dix();
        dix2.setGUID(this.aaa(n2, net.bpcl));
        sFObjectSpaceManager.aaa(dix2);
        dou dou2 = new dou();
        dou2.setGUID(((dxg)sFObject2).kbu());
        sFObjectSpaceManager.aaa(dou2);
        if (SFDarkfallConfig.bpkq) {
            sFObject = new dxg();
            sFObject.setGUID(this.aaa(n2, net.bowr));
            ((dxg)sFObject).cfu(2);
            sFObjectSpaceManager.aac((dxg)sFObject);
        }
        sFObject = new cgt();
        sFObject.setGUID(net.ozp);
        ((cgt)sFObject).fvu();
        sFObjectSpaceManager.aaa(sFObject);
    }

    private void aab(SFObjectSpaceManager sFObjectSpaceManager, abh abh2) {
        cgf cgf2;
        cgf cgf3;
        Object object;
        int n = 1;
        sFObjectSpaceManager.cfw(n);
        dxx dxx2 = new dxx(abh2);
        dxx2.setGUID(net.bowd);
        dxx2.setActive(true);
        sFObjectSpaceManager.aac(dxx2);
        sFObjectSpaceManager.aaa(net.boxm);
        sFObjectSpaceManager.aaa(net.boxu);
        SFGamelogicActionHandler sFGamelogicActionHandler = new SFGamelogicActionHandler();
        sFGamelogicActionHandler.setGUID(net.bpbg);
        dxx2.aaa((SFObject)sFGamelogicActionHandler);
        akm akm2 = new akm();
        akm2.setGUID(net.bpbk);
        dxx2.aaa(akm2);
        chf chf2 = new chf();
        chf2.setGUID(net.bpbn);
        dxx2.aaa((SFObject)chf2);
        cgq cgq2 = new cgq();
        cgq2.setGUID(net.bpbo);
        sFObjectSpaceManager.aaa(cgq2);
        chi chi2 = new chi();
        chi2.setGUID(net.bpbp);
        sFObjectSpaceManager.aaa(chi2);
        cht cht2 = new cht();
        cht2.setGUID(net.bpbm);
        dxx2.aaa(cht2);
        cho cho2 = new cho(sFGamelogicActionHandler);
        cho2.setGUID(net.bpbf);
        dxx2.aaa(cho2);
        cgu cgu2 = new cgu();
        cgu2.setGUID(net.ozp);
        dxx2.aaa(cgu2);
        cgk cgk2 = new cgk();
        cgk2.setGUID(net.bpbq);
        dxx2.aaa((SFObject)cgk2);
        chu chu2 = new chu();
        chu2.setGUID(net.bpbr);
        dxx2.aaa((SFObject)chu2);
        cha cha2 = new cha();
        cha2.setGUID(net.bpbs);
        dxx2.aaa((SFObject)cha2);
        cgz cgz2 = new cgz();
        cgz2.setGUID(net.bpcb);
        dxx2.aaa(cgz2);
        che che2 = new che();
        che2.setGUID(net.bpbz);
        dxx2.aaa(che2);
        bbc bbc2 = new bbc(null);
        bbc2.setGUID(dxx2.kbu());
        dxx2.aaa(bbc2);
        cgo cgo2 = new cgo();
        cgo2.setGUID(net.bpbt);
        dxx2.aaa((SFObject)cgo2);
        dbn dbn2 = new dbn();
        dbn2.setGUID(net.bpbw);
        dxx2.aaa(dbn2);
        dbo dbo2 = new dbo();
        dbo2.setGUID(net.bpbx);
        dxx2.aaa(dbo2);
        bha bha2 = new bha();
        bha2.setGUID(net.bpby);
        dxx2.aaa(bha2);
        clg clg2 = new clg();
        clg2.setGUID(net.bpca);
        dxx2.aaa(clg2);
        dxx2.aaa(sFGamelogicActionHandler);
        dxx2.aaa(cgk2);
        dxx2.aaa(chu2);
        dxx2.aaa(chf2);
        dxx2.aab(chi2);
        dxx2.aab(cht2);
        dxx2.aaa(cha2);
        sFGamelogicActionHandler.aaa(cho2);
        cgu2.aaa(cho2);
        chi2.aaa(cgq2);
        chi2.aaa(cht2);
        chi2.aaa(che2);
        cht2.aaa(chi2);
        cht2.aaa(cho2);
        cht2.aaa(cgq2);
        cht2.aab(che2);
        if (SFDarkfallConfig.sag()) {
            object = net.acu(net.bowc, net.bpct.getNodeID());
            sFObjectSpaceManager.aaa((SFGUID)object);
            cgf3 = new der();
            cgf3.setGUID(net.bpch);
            sFObjectSpaceManager.aaa(cgf3);
            cgf2 = new agp();
            cgf2.setGUID(net.bpbl);
            dxx2.aaa(cgf2);
        }
        sFObjectSpaceManager.aaa(net.boxr);
        object = new cif();
        ((SFObject)object).setGUID(net.bper);
        sFObjectSpaceManager.aaa((SFObject)object);
        cgf3 = new chv();
        cgf3.setGUID(net.bpes);
        sFObjectSpaceManager.aaa(cgf3);
        cgf2 = new chw();
        cgf2.setGUID(net.bpet);
        sFObjectSpaceManager.aaa(cgf2);
        cis cis2 = new cis();
        cis2.setGUID(net.bpev);
        sFObjectSpaceManager.aaa(cis2);
        chx chx2 = new chx();
        chx2.setGUID(net.bpew);
        sFObjectSpaceManager.aaa(chx2);
        cij cij2 = new cij();
        cij2.setGUID(net.bpex);
        sFObjectSpaceManager.aaa(cij2);
        cin cin2 = new cin();
        cin2.setGUID(net.bpey);
        sFObjectSpaceManager.aaa(cin2);
        qdt qdt2 = new qdt();
        qdt2.setGUID(net.cesb);
        sFObjectSpaceManager.aaa(qdt2);
        qdw qdw2 = new qdw();
        qdw2.setGUID(net.cesc);
        sFObjectSpaceManager.aaa(qdw2);
        qdz qdz2 = new qdz();
        qdz2.setGUID(net.cesd);
        sFObjectSpaceManager.aaa(qdz2);
        ciq ciq2 = new ciq();
        ciq2.setGUID(net.bpfb);
        sFObjectSpaceManager.aaa(ciq2);
        cio cio2 = new cio();
        cio2.setGUID(net.bpfc);
        sFObjectSpaceManager.aaa(cio2);
        sFObjectSpaceManager.aaa(net.boyp);
        ean ean2 = new ean();
        ean2.setGUID(net.bpez);
        sFObjectSpaceManager.aaa(ean2);
        sFObjectSpaceManager.aaa(net.boyq);
        eah eah2 = new eah();
        eah2.setGUID(net.bpfa);
        sFObjectSpaceManager.aaa(eah2);
        sFObjectSpaceManager.aaa(net.boyo);
        ciy ciy2 = new ciy();
        ciy2.setGUID(net.bpeu);
        sFObjectSpaceManager.aaa(ciy2);
        sFObjectSpaceManager.aaa(net.bowm);
        SFObject sFObject = new bim();
        sFObject.setGUID(net.bpda);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new biw();
        sFObject.setGUID(net.bpdb);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new akx();
        sFObject.setGUID(net.bozd);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjk();
        sFObject.setGUID(net.bpdc);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bju();
        sFObject.setGUID(net.bpdd);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bji();
        sFObject.setGUID(net.bpde);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForServer();
        sFObject.setGUID(net.bpdf);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bkh();
        sFObject.setGUID(net.bpdh);
        sFObjectSpaceManager.aaa(sFObject);
        if (SFDarkfallConfig.sah() || SFDarkfallConfig.sag()) {
            sFObject = new bjr();
            sFObject.setGUID(net.bpeg);
            sFObjectSpaceManager.aaa(sFObject);
        }
        sFObject = new bje();
        sFObject.setGUID(net.bpdg);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjq();
        sFObject.setGUID(net.bpdk);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new rgs();
        sFObject.setGUID(net.cxhy);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjv();
        sFObject.setGUID(net.bpdl);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForParty();
        sFObject.setGUID(net.bpdm);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjo();
        sFObject.setGUID(net.bpdn);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjn();
        sFObject.setGUID(net.bpdo);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bkd();
        sFObject.setGUID(net.bpeh);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bkc();
        sFObject.setGUID(net.bpdp);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bke();
        sFObject.setGUID(net.bpdq);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bkj();
        sFObject.setGUID(net.bpdr);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjf();
        sFObject.setGUID(net.bpds);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjg();
        sFObject.setGUID(net.bpdt);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjh();
        sFObject.setGUID(net.bpdu);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjs();
        sFObject.setGUID(net.bpdv);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bkf();
        sFObject.setGUID(net.bpdw);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bkg();
        sFObject.setGUID(net.bpdx);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForAlignment();
        sFObject.setGUID(net.bpdy);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForAttribute();
        sFObject.setGUID(net.bpdz);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForGamelogic();
        sFObject.setGUID(net.bpea);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForInventory();
        sFObject.setGUID(net.bpeb);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForSkill();
        sFObject.setGUID(net.bpec);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForSubscription();
        sFObject.setGUID(net.bped);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjy();
        sFObject.setGUID(net.bpee);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForMiddleware();
        sFObject.setGUID(net.bpef);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjt();
        sFObject.setGUID(net.bpei);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForObeliskSystem();
        sFObject.setGUID(net.bpej);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForDynamicPortal();
        sFObject.setGUID(net.bpek);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bkk();
        sFObject.setGUID(net.bpel);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjz();
        sFObject.setGUID(net.bpem);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bki();
        sFObject.setGUID(net.bpen);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForConquest();
        sFObject.setGUID(net.bpeo);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForFriend();
        sFObject.setGUID(net.bpep);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new SFChatProxyForDuel();
        sFObject.setGUID(net.bpeq);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new dxg();
        ((dxg)sFObject).cfu(7);
        sFObject.setGUID(net.bowk);
        sFObjectSpaceManager.aac((dxg)sFObject);
        doy doy2 = new doy();
        doy2.setGUID(net.bpfw);
        sFObjectSpaceManager.aaa(doy2);
        sFGamelogicActionHandler.aaa(doy2);
        dou dou2 = new dou();
        dou2.setGUID(((dxg)sFObject).kbu());
        sFObjectSpaceManager.aaa(dou2);
        dix dix2 = new dix();
        dix2.setGUID(net.bpcl);
        sFObjectSpaceManager.aaa(dix2);
        rio rio2 = new rio();
        rio2.setGUID(net.cxhx);
        sFObjectSpaceManager.aaa(rio2);
        dxg dxg2 = new dxg();
        dxg2.setObjectType(2);
        dxg2.setGUID(net.bowi);
        sFObjectSpaceManager.aac(dxg2);
        SFObject sFObject2 = new brm();
        sFObject2.setGUID(net.bpfd);
        sFObjectSpaceManager.aaa(sFObject2);
        if (SFDarkfallConfig.bpkq) {
            dxg2 = new dxg();
            dxg2.setGUID(net.bowr);
            dxg2.cfu(2);
            sFObjectSpaceManager.aac(dxg2);
        }
        if (SFDarkfallConfig.aat) {
            dxg2 = new dxg();
            dxg2.setGUID(net.bowt);
            dxg2.cfu(2);
            sFObjectSpaceManager.aac(dxg2);
            sFObject2 = new SFCharacterCreatorManager();
            sFObject2.setGUID(net.bpgp);
            sFObjectSpaceManager.aaa(sFObject2);
        }
        dxg2 = new dxg();
        dxg2.setGUID(net.acv(net.bowy, net.bowd.getNodeID()));
        dxg2.cfu(10);
        sFObjectSpaceManager.aac(dxg2);
        sFObject2 = new dxg();
        sFObject2.setGUID(net.acv(net.bowz, net.bowd.getNodeID()));
        ((dxg)sFObject2).cfu(11);
        sFObjectSpaceManager.aac((dxg)sFObject2);
        bqc bqc2 = new bqc();
        dxx2.aaa(bqc2);
        if (SFDarkfallConfig.bpyd) {
            dxg dxg3 = new dxg();
            dxg3.setGUID(net.bpcp);
            sFObjectSpaceManager.aac(dxg3);
            lio lio2 = new lio();
            lio2.setGUID(net.bpcq);
            dxg3.aaa(lio2);
        }
    }

    private void aaa(SFObjectSpaceManager sFObjectSpaceManager) {
        SFObject sFObject;
        cgf cgf2;
        Object object;
        SFObject sFObject2;
        SFObject sFObject3;
        cgf cgf3;
        cgf cgf4;
        cgf cgf5;
        cgf cgf6;
        Object object3;
        cgf cgf7;
        cgf cgf8;
        SFObject sFObject4;
        cgf cgf9;
        cgf cgf10;
        cgf cgf11;
        sFObjectSpaceManager.aaa(net.bowb);
        if (SFDarkfallConfig.bplj) {
            cgf11 = new bho();
            cgf11.setGUID(net.bozk);
            this.aic.aaa(cgf11);
            cgf10 = new ciz();
            cgf10.setGUID(net.bozl);
            this.aic.aaa(cgf10);
            cgf9 = new ahn();
            cgf9.setGUID(net.aagg);
            sFObjectSpaceManager.aaa(cgf9);
            sFObject4 = new bri();
            ((bri)sFObject4).aab((ahn)cgf9);
            sFObjectSpaceManager.aaa(sFObject4);
            cgf8 = new aik();
            cgf8.setGUID(net.bozf);
            sFObjectSpaceManager.aaa(cgf8);
            cgf7 = new aha();
            cgf7.setGUID(net.bozh);
            sFObjectSpaceManager.aaa(cgf7);
            object3 = new agq();
            ((SFObject)object3).setGUID(net.bozb);
            sFObjectSpaceManager.aaa((SFObject)object3);
            ((agq)object3).asa();
            ((agq)object3).asb();
            ((agq)object3).gva();
            cgf6 = new akz();
            cgf6.setGUID(net.bozc);
            sFObjectSpaceManager.aaa(cgf6);
            cgf5 = new kgg();
            cgf5.setGUID(net.cxhv);
            sFObjectSpaceManager.aaa(cgf5);
            sFObjectSpaceManager.aaa(net.boxp);
            cgf4 = new SFExternalCommandManager();
            cgf4.setGUID(net.bpcm);
            sFObjectSpaceManager.aaa(cgf4);
            cgf3 = new aib();
            cgf3.setGUID(net.bpgu);
            this.aic.aaa(cgf3);
        } else if (SFDarkfallConfig.sai() || SFDarkfallConfig.sah()) {
            cgf11 = new ahz();
            cgf11.setGUID(net.dlr);
            cgf10 = new ajq();
            cgf10.setGUID(net.boyx);
            ((ajq)cgf10).aaa((ahz)cgf11);
            ((ajq)cgf10).aab(sFObjectSpaceManager);
            cgf9 = new alg();
            cgf9.setGUID(net.boyy);
            sFObject4 = new ako();
            sFObject4.setGUID(net.boyz);
            cgf8 = new agy();
            cgf8.setGUID(net.bozg);
            cgf7 = new ajp();
            cgf7.setGUID(net.dob);
            ((ahz)cgf11).aaa((ajq)cgf10);
            ((ahz)cgf11).aaa((ako)sFObject4);
            ((alg)cgf9).aab((ako)sFObject4);
            ((ako)sFObject4).aaa((alg)cgf9);
            object3 = new dyf();
            cgf6 = new chq();
            cgf6.setGUID(net.bozj);
            int n = 7;
            sFObjectSpaceManager.cfw(n);
            sFObjectSpaceManager.aaa((dyf)object3);
            sFObjectSpaceManager.aaa((alg)cgf9);
            sFObjectSpaceManager.aaa(cgf11);
            sFObjectSpaceManager.aaa(cgf9);
            sFObjectSpaceManager.aaa(cgf10);
            sFObjectSpaceManager.aaa(sFObject4);
            sFObjectSpaceManager.aaa(cgf8);
            sFObjectSpaceManager.aaa(cgf7);
            sFObjectSpaceManager.aaa(cgf6);
            cgf4 = new amp();
            cgf4.setGUID(net.tzr);
            sFObjectSpaceManager.aaa(cgf4);
        }
        if (SFDarkfallConfig.sak()) {
            cgf11 = new ana();
            cgf11.setGUID(net.bovu);
            sFObjectSpaceManager.aaa(cgf11);
        }
        if (SFDarkfallConfig.sah()) {
            cgf11 = new agq();
            cgf11.setGUID(net.bozb);
            sFObjectSpaceManager.aaa(cgf11);
            cgf10 = new akz();
            cgf10.setGUID(net.bozc);
            sFObjectSpaceManager.aaa(cgf10);
            cgf9 = new kgg();
            cgf9.setGUID(net.cxhv);
            sFObjectSpaceManager.aaa(cgf9);
        }
        sFObjectSpaceManager.aaa(net.bowc);
        cgf11 = new der();
        cgf11.setGUID(net.bpch);
        sFObjectSpaceManager.aaa(cgf11);
        cgf10 = new bgv();
        cgf10.setGUID(net.bpcj);
        sFObjectSpaceManager.aaa(cgf10);
        sFObjectSpaceManager.aaa(net.bown);
        cgf9 = new drh();
        cgf9.setGUID(net.bpgi);
        sFObjectSpaceManager.aaa(cgf9);
        sFObject4 = new dxg();
        ((dxg)sFObject4).cfu(7);
        sFObject4.setGUID(net.bowl);
        sFObjectSpaceManager.aac((dxg)sFObject4);
        cgf8 = new doz();
        cgf8.setGUID(net.bpfx);
        sFObjectSpaceManager.aaa(cgf8);
        cgf7 = new diy();
        cgf7.setGUID(net.bpck);
        sFObjectSpaceManager.aaa(cgf7);
        object3 = new dxg();
        ((dxg)object3).cfu(6);
        ((SFObject)object3).setGUID(net.bovy);
        sFObjectSpaceManager.aac((dxg)object3);
        cgf6 = new bnu();
        cgf6.setGUID(net.bpfz);
        sFObjectSpaceManager.aaa(cgf6);
        cgf5 = new baw();
        cgf5.setGUID(net.bpga);
        sFObjectSpaceManager.aaa(cgf5);
        cgf4 = new bpc();
        cgf4.setGUID(net.bpgb);
        sFObjectSpaceManager.aaa(cgf4);
        cgf3 = new dhi();
        cgf3.setGUID(net.bpfy);
        sFObjectSpaceManager.aaa(cgf3);
        dxg dxg2 = new dxg();
        dxg2.cfu(17);
        dxg2.setGUID(net.bovz);
        sFObjectSpaceManager.aac(dxg2);
        cqh cqh2 = new cqh();
        cqh2.setGUID(net.avjk);
        sFObjectSpaceManager.aaa(cqh2);
        dxg dxg3 = new dxg();
        dxg3.setGUID(net.boyr);
        sFObjectSpaceManager.aac(dxg3);
        bra bra2 = new bra();
        bra2.setGUID(net.bpgv);
        dxg3.aaa(bra2);
        dxg dxg4 = new dxg();
        dxg4.setObjectType(2);
        dxg4.setGUID(net.bowj);
        sFObjectSpaceManager.aac(dxg4);
        if (SFDarkfallConfig.sah()) {
            sFObject3 = new bri();
            ((bri)sFObject3).aab(null);
            sFObjectSpaceManager.aaa(sFObject3);
        }
        if (SFDarkfallConfig.sai() || SFDarkfallConfig.sah()) {
            sFObject3 = new brn();
            sFObject3.setGUID(net.bpfe);
            sFObjectSpaceManager.aaa(sFObject3);
            sFObject2 = new dxg();
            sFObject2.setGUID(net.boyn);
            sFObjectSpaceManager.aac((dxg)sFObject2);
            for (Map.Entry object22 : net.bpaw.entrySet()) {
                object = (SFRaceAlliance)((Object)object22.getKey());
                cgf2 = new dbb((SFRaceAlliance)((Object)object));
                cgf2.setGUID((SFGUID)object22.getValue());
                sFObjectSpaceManager.aaa(cgf2);
            }
        }
        if (SFDarkfallConfig.bpkq) {
            sFObject3 = new dxg();
            if (SFDarkfallConfig.sah()) {
                sFObject3.setGUID(net.acu(net.bowr, 3));
            } else {
                sFObject3.setGUID(net.bowr);
            }
            ((dxg)sFObject3).cfu(2);
            sFObjectSpaceManager.aac((dxg)sFObject3);
        }
        sFObject3 = new dxg();
        sFObject3.setGUID(net.bowo);
        ((dxg)sFObject3).cfu(0);
        sFObjectSpaceManager.aac((dxg)sFObject3);
        sFObject2 = new SFPhysicalObject(true);
        sFObject2.setGUID(net.bpgj);
        ((SFPhysicalObject)sFObject2).bhn(SFResourceConstants.ulj);
        sFObjectSpaceManager.aaa(sFObject2);
        dxg dxg5 = new dxg();
        dxg5.setGUID(net.bowy);
        dxg5.cfu(10);
        sFObjectSpaceManager.aac(dxg5);
        bie bie2 = new bie();
        bie2.setGUID(net.bozu);
        sFObjectSpaceManager.aaa(bie2);
        object = new dxg();
        ((SFObject)object).setGUID(net.bowz);
        ((dxg)object).cfu(11);
        sFObjectSpaceManager.aac((dxg)object);
        cgf2 = new bze();
        cgf2.setGUID(net.bozw);
        sFObjectSpaceManager.aaa(cgf2);
        dxg dxg6 = new dxg();
        dxg6.setGUID(net.boxa);
        dxg6.cfu(12);
        sFObjectSpaceManager.aac(dxg6);
        cll cll2 = new cll();
        cll2.setGUID(net.bozz);
        sFObjectSpaceManager.aaa(cll2);
        dxg dxg7 = new dxg();
        dxg7.setGUID(net.boxd);
        dxg7.cfu(16);
        sFObjectSpaceManager.aac(dxg7);
        dqq dqq2 = new dqq();
        dqq2.setGUID(net.bozy);
        sFObjectSpaceManager.aaa(dqq2);
        dxg dxg8 = new dxg();
        dxg8.setGUID(net.boxe);
        dxg8.cfu(18);
        sFObjectSpaceManager.aac(dxg8);
        bhm bhm2 = new bhm();
        bhm2.setGUID(net.bpaa);
        sFObjectSpaceManager.aaa(bhm2);
        dxg dxg9 = new dxg();
        dxg9.setGUID(net.boxf);
        dxg9.cfu(40);
        sFObjectSpaceManager.aac(dxg9);
        czi czi2 = new czi();
        czi2.setGUID(net.bpac);
        sFObjectSpaceManager.aaa(czi2);
        dxg dxg10 = new dxg();
        dxg10.setGUID(net.boxg);
        dxg10.cfu(39);
        sFObjectSpaceManager.aac(dxg10);
        clq clq2 = new clq();
        clq2.setGUID(net.bpai);
        sFObjectSpaceManager.aaa(clq2);
        dxg dxg11 = new dxg();
        dxg11.setGUID(net.cxhu);
        dxg11.cfu(42);
        sFObjectSpaceManager.aac(dxg11);
        rrw rrw2 = new rrw();
        rrw2.setGUID(net.cxhw);
        sFObjectSpaceManager.aaa(rrw2);
        dxg dxg12 = new dxg();
        dxg12.setGUID(net.boxh);
        dxg12.cfu(19);
        sFObjectSpaceManager.aac(dxg12);
        bih bih2 = new bih();
        bih2.setGUID(net.bpae);
        sFObjectSpaceManager.aaa(bih2);
        dxg dxg13 = new dxg();
        dxg13.setGUID(net.boxi);
        dxg13.cfu(20);
        sFObjectSpaceManager.aac(dxg13);
        cgf cgf12 = new byw();
        cgf12.setGUID(net.bpag);
        sFObjectSpaceManager.aaa(cgf12);
        dxg13 = new dxg();
        dxg13.setGUID(net.boxj);
        dxg13.cfu(21);
        sFObjectSpaceManager.aac(dxg13);
        cgf12 = new bmo();
        cgf12.setGUID(net.bpcc);
        sFObjectSpaceManager.aaa(cgf12);
        bmr bmr2 = new bmr();
        bmr2.setGUID(net.bpce);
        sFObjectSpaceManager.aaa(bmr2);
        bmv bmv2 = new bmv();
        bmv2.setGUID(net.bpcd);
        sFObjectSpaceManager.aaa(bmv2);
        dxg dxg14 = new dxg();
        dxg14.setGUID(net.boxk);
        dxg14.cfu(22);
        sFObjectSpaceManager.aac(dxg14);
        dul dul2 = new dul();
        dul2.setGUID(net.bpak);
        sFObjectSpaceManager.aaa(dul2);
        dxg dxg15 = new dxg();
        dxg15.setGUID(net.boxl);
        dxg15.cfu(23);
        sFObjectSpaceManager.aac(dxg15);
        dxg dxg16 = new dxg();
        dxg16.setGUID(net.boxn);
        dxg16.cfu(25);
        sFObjectSpaceManager.aac(dxg16);
        dan dan2 = new dan();
        dan2.setGUID(net.bpam);
        sFObjectSpaceManager.aaa(dan2);
        dxg dxg17 = new dxg();
        dxg17.setGUID(net.boxv);
        dxg17.cfu(28);
        sFObjectSpaceManager.aac(dxg17);
        bzh bzh2 = new bzh();
        bzh2.setGUID(net.bpao);
        sFObjectSpaceManager.aaa(bzh2);
        dxg dxg18 = new dxg();
        dxg18.setGUID(net.boxw);
        dxg18.cfu(29);
        sFObjectSpaceManager.aac(dxg18);
        bqv bqv2 = new bqv();
        bqv2.setGUID(net.bpap);
        sFObjectSpaceManager.aaa(bqv2);
        dxg dxg19 = new dxg();
        dxg19.setGUID(net.boxx);
        dxg19.cfu(41);
        sFObjectSpaceManager.aac(dxg19);
        bqs bqs2 = new bqs();
        bqs2.setGUID(net.bpaq);
        sFObjectSpaceManager.aaa(bqs2);
        dxg dxg20 = new dxg();
        dxg20.setGUID(net.boxy);
        dxg20.cfu(30);
        sFObjectSpaceManager.aac(dxg20);
        czw czw2 = new czw();
        czw2.setGUID(net.bpar);
        sFObjectSpaceManager.aaa(czw2);
        dxg dxg21 = new dxg();
        dxg21.setGUID(net.boxz);
        dxg21.cfu(31);
        sFObjectSpaceManager.aac(dxg21);
        dqv dqv2 = new dqv();
        dqv2.setGUID(net.bpas);
        sFObjectSpaceManager.aaa(dqv2);
        dxg dxg22 = new dxg();
        dxg22.setGUID(net.boya);
        dxg22.cfu(32);
        sFObjectSpaceManager.aac(dxg22);
        bvq bvq2 = new bvq();
        bvq2.setGUID(net.bpat);
        sFObjectSpaceManager.aaa(bvq2);
        pzz pzz2 = new pzz();
        pzz2.setGUID(net.ccta);
        sFObjectSpaceManager.aaa(pzz2);
        pzk pzk2 = new pzk();
        pzk2.setGUID(net.cdax);
        sFObjectSpaceManager.aaa(pzk2);
        if (SFDarkfallConfig.sai() || SFDarkfallConfig.sah()) {
            sFObject = new pzo();
            sFObject.setGUID(net.cday);
            sFObjectSpaceManager.aaa(sFObject);
        }
        sFObject = new dxg();
        sFObject.setGUID(net.boyd);
        ((dxg)sFObject).cfu(33);
        sFObjectSpaceManager.aac((dxg)sFObject);
        dpz dpz2 = new dpz();
        dpz2.setGUID(net.bpay);
        sFObjectSpaceManager.aaa(dpz2);
        dxg dxg23 = new dxg();
        dxg23.setGUID(net.boye);
        dxg23.cfu(34);
        sFObjectSpaceManager.aac(dxg23);
        byt byt2 = new byt();
        byt2.setGUID(net.bpaz);
        sFObjectSpaceManager.aaa(byt2);
        dxg dxg24 = new dxg();
        dxg24.setGUID(net.boyf);
        dxg24.cfu(35);
        sFObjectSpaceManager.aac(dxg24);
        drc drc2 = new drc();
        drc2.setGUID(net.bpba);
        sFObjectSpaceManager.aaa(drc2);
        dxg dxg25 = new dxg();
        dxg25.setGUID(net.boyg);
        dxg25.cfu(36);
        sFObjectSpaceManager.aac(dxg25);
        cge cge2 = new cge();
        cge2.setGUID(net.bpbb);
        sFObjectSpaceManager.aaa(cge2);
        dxg dxg26 = new dxg();
        dxg26.setGUID(net.boyh);
        dxg26.cfu(37);
        sFObjectSpaceManager.aac(dxg26);
        dor dor2 = new dor();
        dor2.setGUID(net.bpbc);
        sFObjectSpaceManager.aaa(dor2);
        dxg dxg27 = new dxg();
        dxg27.setGUID(net.boyk);
        dxg27.cfu(38);
        sFObjectSpaceManager.aac(dxg27);
        dqx dqx2 = new dqx();
        dqx2.setGUID(net.bpbd);
        sFObjectSpaceManager.aaa(dqx2);
        dxg dxg28 = new dxg();
        dxg28.setGUID(net.boxo);
        dxg28.cfu(26);
        sFObjectSpaceManager.aac(dxg28);
        dxg dxg29 = new dxg();
        dxg29.setGUID(net.boxs);
        dxg29.cfu(27);
        sFObjectSpaceManager.aac(dxg29);
        ntx ntx2 = new ntx();
        ntx2.setGUID(net.bpcn);
        sFObjectSpaceManager.aaa(ntx2);
        dxg dxg30 = new dxg();
        dxg30.setGUID(net.boxt);
        dxg30.cfu(28);
        sFObjectSpaceManager.aac(dxg30);
        nsd nsd2 = new nsd();
        nsd2.setGUID(net.bpco);
        sFObjectSpaceManager.aaa(nsd2);
    }

    private void aac(SFObjectSpaceManager sFObjectSpaceManager, abh abh2) {
        sFObjectSpaceManager.cfw(0);
        bza bza2 = new bza(abh2);
        bza2.setGUID(net.bowd);
        bza2.setActive(true);
        sFObjectSpaceManager.aac(bza2);
        sFObjectSpaceManager.aaa(net.bowm);
        SFObject sFObject = new bim();
        sFObject.setGUID(net.bpda);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new biw();
        sFObject.setGUID(net.bpdb);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new akx();
        sFObject.setGUID(net.bozd);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjk();
        sFObject.setGUID(net.bpdc);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bju();
        sFObject.setGUID(net.bpdd);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bkh();
        sFObject.setGUID(net.bpdh);
        sFObjectSpaceManager.aaa(sFObject);
        sFObject = new bjv();
        sFObject.setGUID(net.bpdl);
        sFObjectSpaceManager.aaa(sFObject);
        if (SFDarkfallConfig.aat) {
            sFObject = new dxg();
            sFObject.setGUID(net.bowt);
            ((dxg)sFObject).cfu(2);
            sFObjectSpaceManager.aac((dxg)sFObject);
            SFCharacterCreatorManager sFCharacterCreatorManager = new SFCharacterCreatorManager();
            sFCharacterCreatorManager.setGUID(net.bpgp);
            sFObjectSpaceManager.aaa(sFCharacterCreatorManager);
        }
    }

    @Override
    public void aaa(mcz mcz2, int n) {
        if (mcz2.qtc() == 21 && mcz2.qtf().equals(max.bizg) && mcz2.qtg().equals(max.bize)) {
            assert (SFDarkfallConfig.bpye);
            this.aid.aaa(mcz2);
        } else if (mcz2.qtc() == 34 && mcz2.qtf().equals(max.bize) && mcz2.qtg().equals(max.bizg)) {
            assert (SFDarkfallConfig.bpye);
            this.aid.aab(mcz2);
        } else if (mcz2.qtc() == 116 && mcz2.qtf().equals(max.bize)) {
            this.aic.aab(mcz2);
        } else if (mcz2.qtc() == 50 && mcz2.qtf().equals(max.bize)) {
            assert (SFDarkfallConfig.bpky);
            assert (SFDarkfallConfig.bpla);
            this.aic.aab(mcz2);
            this.aid.aaa(mcz2);
        } else if (mcz2.qtc() == 50 && mcz2.qtg().equals(max.bize)) {
            assert (SFDarkfallConfig.bpky);
            assert (SFDarkfallConfig.bpla);
            this.aid.aab(mcz2);
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 51 && mcz2.qtf().equals(max.bize)) {
            assert (SFDarkfallConfig.bpky);
            assert (SFDarkfallConfig.bpkz);
            this.aic.aab(mcz2);
            this.aie.aaa(mcz2);
        } else if (mcz2.qtc() == 51 && mcz2.qtg().equals(max.bize)) {
            assert (SFDarkfallConfig.bpky);
            assert (SFDarkfallConfig.bpkz);
            this.aie.aab(mcz2);
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 22 && mcz2.qtg().equals(max.bize)) {
            this.aid.aaa(mcz2);
        } else if (mcz2.qtc() == 22 && mcz2.qtf().equals(max.bize)) {
            this.aid.aab(mcz2);
        } else if (mcz2.qtc() == 12 && mcz2.qtf().equals(max.bize) && mcz2.qtg().equals(max.bizg)) {
            this.aid.aab(mcz2);
        } else if (mcz2.qtc() == 12 && mcz2.qtf().equals(max.bizg) && mcz2.qtg().equals(max.bize)) {
            assert (SFDarkfallConfig.bpye);
            this.aid.aaa(mcz2);
        }
        if (mcz2.qtc() == 216 && mcz2.qtg().equals(max.bize)) {
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 12 && mcz2.qtf().equals(max.bizf) && mcz2.qtg().equals(max.bize)) {
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 217 && !mcz2.qtf().equals(max.bize)) {
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 219 && !mcz2.qtf().equals(max.bize)) {
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 117 && mcz2.qtf().equals(max.bize)) {
            this.aic.aab(mcz2);
        } else if (mcz2.qtc() == 118 && mcz2.qtf().equals(max.bize)) {
            this.aic.aab(mcz2);
        } else if (mcz2.qtc() == 30 && mcz2.qtf().equals(max.bize)) {
            this.aia = (mee)mcz2;
            this.aic.aab(mcz2);
        } else if (mcz2.qtc() == 7 && !mcz2.qtf().equals(max.bize)) {
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 27 && !mcz2.qtf().equals(max.bize)) {
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 2) {
            this.biyg.add(mcz2);
        } else if (mcz2.qtc() == 123 && mcz2.qtf().equals(max.bize)) {
            this.aic.aab(mcz2);
        } else if (mcz2.qtc() == 218 && !mcz2.qtf().equals(max.bize)) {
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 125 && mcz2.qtf().equals(max.bize)) {
            this.aic.aab(mcz2);
        } else if (mcz2.qtc() == 220 && !mcz2.qtf().equals(max.bize)) {
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 38 && mcz2.qtf().equals(max.bizg) && mcz2.qtg().equals(max.bize)) {
            assert (SFDarkfallConfig.bpye);
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 39 && mcz2.qtf().equals(max.bize) && mcz2.qtg().equals(max.bizg)) {
            assert (SFDarkfallConfig.bpye);
            this.aic.aab(mcz2);
        } else if (mcz2.qtc() == 129 && mcz2.qtf().equals(max.bize)) {
            this.aic.aab(mcz2);
        } else if (mcz2.qtc() == 224 && mcz2.qtg().equals(max.bize)) {
            this.aic.aaa(mcz2);
        } else if (mcz2.qtc() == 225 && !mcz2.qtf().equals(max.bize)) {
            this.aic.aaa(mcz2);
        }
        this.biya.put(mcz2.qte(), mcz2);
    }

    public mfr aae(int n) {
        return this.aic.aae(n);
    }

    public SFMessageBase aac(int n) {
        return this.aic.aar(n, null, null);
    }

    public SFMiddlewareMessage aaf(int n) {
        return this.aic.aas(n, null, null);
    }

    public void aab(SFMessageBase sFMessageBase) {
        this.aic.abo(sFMessageBase);
    }

    public void aaa(hge hge2) {
    }

    public void aaf(SFGameTime sFGameTime) {
        if (this.StartTime == null) {
            this.StartTime = sFGameTime;
        } else {
            System.out.println("ERROR:  SFObjectLogicModuleManager: setStartTime() Can't set StartTime more than once.");
            assert (false);
        }
    }
}

