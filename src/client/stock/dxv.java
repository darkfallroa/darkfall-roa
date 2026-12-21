// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterAttackSpeed;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dxv
extends SFSystemObjectSpace
implements qbp {
    private final Map aaln = ner.rzk();
    private final Map aalo = ner.rzk();
    private final Map aalp = ner.rzk();
    private final Map cdqe = ner.rzk();
    private boolean aalq = false;
    private int dpu = 5;

    public dxv(abh abh2) {
        super(abh2);
    }

    public final Map kdp() {
        return this.aalp;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        super.doTick(sFGameTime);
        if (SFDarkfallConfig.sah() && this.aaku == SFSystemObjectSpace$States.STATE_IDLE && !this.aalq) {
            if (SFDarkfallConfig.bplb && this.dpu > 0) {
                --this.dpu;
                return;
            }
            this.kdq();
            this.aalq = true;
        }
    }

    @Override
    public void aaa(geq geq2) {
        switch (geq2.kor()) {
            case 12294: {
                this.handleObserverObserveStatusMessage((get)geq2);
                break;
            }
            default: {
                super.aaa(geq2);
            }
        }
    }

    @Override
    public void aaa(dxa dxa2) {
        Object object;
        assert (dxa2 != null);
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.aic.aad(dxa2.ejf);
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "notifyCharacterAssembled() Could not find physicalobject " + String.valueOf(dxa2.ejf));
            assert (false);
            return;
        }
        if (sFPhysicalObject instanceof ctn) {
            object = (ctn)this.aic.aad(dxa2.ejf);
            ((ctn)object).awt(dxa2.dny);
        } else {
            object = (cze)this.aic.aad(dxa2.ejf);
            ((cze)object).ayz(dxa2.dny);
        }
        object = (elb)this.aap(13314, this.GUID, dxa2.dny);
        if (sFPhysicalObject instanceof bfx) {
            ((elb)object).afmv = (bfx)((Object)sFPhysicalObject);
        } else {
            ((elb)object).afmw = (cze)sFPhysicalObject;
        }
        this.aalo.put(dxa2.dho, object);
        this.sendAddStatusObserverMessage(dxa2.dho);
        SFGUID sFGUID = dxa2.ejf.getOSGUID();
        if (this.aalp.containsKey(sFGUID)) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "notifyCharacterAssembled() COI for " + String.valueOf(dxa2.ejf) + " already exists");
        } else {
            this.aalp.put(sFGUID, dxa2);
        }
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11019: {
                this.aaa((gxg)sFMessageBase);
                break;
            }
            case 11014: {
                this.aaa((gww)sFMessageBase);
                break;
            }
            case 11096: {
                this.aaa((gzn)sFMessageBase);
                break;
            }
            case 11015: {
                this.aaa((gwx)sFMessageBase);
                break;
            }
            case 11017: {
                this.aaa((gxc)sFMessageBase);
                break;
            }
            case 11027: {
                this.aaa((gvo)sFMessageBase);
                break;
            }
            case 11044: {
                this.aaa((gyp)sFMessageBase);
                break;
            }
            case 13318: {
                this.aaa((elq)sFMessageBase);
                break;
            }
            case 13336: {
                this.aaa((elu)sFMessageBase);
                break;
            }
            case 13330: {
                this.aaa((elv)sFMessageBase);
                break;
            }
            case 13320: {
                this.aaa((els)sFMessageBase);
                break;
            }
            case 13322: {
                this.aaa((ele)sFMessageBase);
                break;
            }
            case 13326: {
                this.aaa((ell)sFMessageBase);
                break;
            }
            case 13337: {
                this.aaa((qcj)sFMessageBase);
                break;
            }
            case 13338: {
                this.aaa((qck)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void adf(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        dpv dpv2 = this.kdh();
        dpv2.setGUID(net.bbr);
        dpv2.setPosition(sFVector3);
        dpv2.aab(new SFVector3());
        this.aaa(dpv2);
        dpw dpw2 = this.kdi();
        dpw2.setGUID(net.bpbj);
        dpw2.setPosition(dpv2.getPosition());
        dpw2.setRotation(dpv2.getRotation());
        this.aaa(dpw2);
        this.aakv.qht();
    }

    private void kdq() {
        assert (SFDarkfallConfig.sah()) : "Not standalone";
        agw agw2 = new agw(SFPlayerAccessLevelType.PLAYER);
        agw2.NodeID = 7000;
        agw2.aol = 0;
        agw2.dfe = 0;
        agw2.aoo = "AI";
        agw2.dfh = "";
        gwe gwe2 = (gwe)this.aic.aar(11059, this.GUID, net.dlr);
        gwe2.ajzi = true;
        gwe2.ajzh = agw2;
        this.aic.abc(gwe2);
    }

    private void aaa(gxg gxg2) {
        if (gxg2.akau) {
            Object object;
            this.aaku = SFSystemObjectSpace$States.STATE_SYNCHRONIZING;
            if (!this.aaln.isEmpty()) {
                for (dxw dxw2 : this.aaln.values()) {
                    this.aaa(dxw2.ivp, dxw2.Position, dxw2.dnw);
                }
            }
            if (SFDarkfallConfig.sah() && !SFDarkfallConfig.bpla) {
                object = new SFVector3(0.0f, 0.0f, 0.0f);
                this.adf((SFVector3)object);
            }
            if (!SFDarkfallConfig.bpku) {
                object = (fxx)this.aap(11521, this.GUID, net.bowh);
                ((fya)object).avo("xml-files/worlddata/" + SFDarkfallConfig.bpmj);
                ((fxx)object).axg(false);
                this.abd((SFMessageBase)object);
            } else {
                object = (fyq)this.aap(3845, this.GUID, net.bpgm);
                this.abd((SFMessageBase)object);
            }
        } else {
            this.aakw.abb();
        }
    }

    private void aaa(ele ele2) {
        if (ele2.ConfigType <= 0) {
            return;
        }
        String string = null;
        switch (ele2.ConfigType) {
            case 36: {
                string = "ATTACK SPEED: VERY FAST";
                SFAIConstants.jai = SFAIConstants$SFAIMonsterAttackSpeed.VERY_FAST;
                break;
            }
            case 37: {
                string = "ATTACK SPEED: FAST";
                SFAIConstants.jai = SFAIConstants$SFAIMonsterAttackSpeed.FAST;
                break;
            }
            case 38: {
                string = "ATTACK SPEED: NORMAL";
                SFAIConstants.jai = SFAIConstants$SFAIMonsterAttackSpeed.NORMAL;
                break;
            }
            case 39: {
                string = "ATTACK SPEED: SLOW";
                SFAIConstants.jai = SFAIConstants$SFAIMonsterAttackSpeed.SLOW;
                break;
            }
            case 40: {
                string = "ATTACK SPEED: VERY SLOW";
                SFAIConstants.jai = SFAIConstants$SFAIMonsterAttackSpeed.VERY_SLOW;
                break;
            }
            case 33: {
                string = "ENABLE_IDLE";
                SFAIConstants.jac = ele2.afmx;
                break;
            }
            case 30: {
                string = "ENABLE_BATTLE_ROYAL";
                SFAIConstants.izz = ele2.afmx;
                break;
            }
            case 32: {
                string = "ENABLE_GLOBAL_SPAWNING";
                SFAIConstants.jab = ele2.afmx;
                if (!SFAIConstants.jab) break;
                SFAIConstants.jaa = false;
                break;
            }
            case 31: {
                string = "ENABLE_GLOBAL_DESPAWNING";
                SFAIConstants.jaa = ele2.afmx;
                if (!SFAIConstants.jaa) break;
                SFAIConstants.jab = false;
                break;
            }
            case 34: {
                string = "ENABLE_MONSTERS_CHATTER";
                SFAIConstants.jad = ele2.afmx;
                break;
            }
            case 42: {
                string = "ENABLE_THREAT_TABLE";
                SFAIConstants.cdyo = ele2.afmx;
                break;
            }
            case 43: {
                string = "ENABLE_GROUP_STRATEGY";
                SFAIConstants.cdyx = ele2.afmx;
                break;
            }
            case 44: {
                string = "ENABLE_MOB_FEAR";
                SFAIConstants.cdyy = ele2.afmx;
                break;
            }
            case 45: {
                string = "ENABLE_ANTI_CIRCLE_TURN";
                SFAIConstants.cdzd = ele2.afmx;
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(ell ell2) {
        if (ell2.pti <= 0) {
            return;
        }
        String string = null;
        switch (ell2.pti) {
            case 1: {
                string = "AI_GLOBAL_RESPAWN_DELAY";
                SFAIConstants.izv = ell2.afnf;
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(elu elu2) {
        gxd gxd2 = (gxd)this.aap(11116, this.GUID, net.boyz);
        gxd2.ivp = elu2.ivp;
        gxd2.Position = elu2.Position;
        gxd2.dnw = elu2.dnw;
        gxd2.afnu = elu2.afnu;
        gxd2.afnv = elu2.afnv;
        gxd2.dnv = elu2.dnv;
        gxd2.pkk = elu2.pkk;
        this.abc(gxd2);
    }

    private void aaa(elq elq2) {
        assert (this.aaku != SFSystemObjectSpace$States.STATE_IDLE);
        if (elq2.ivp == null) {
            return;
        }
        if (elq2.Position == null) {
            return;
        }
        dxw dxw2 = (dxw)this.aaln.get(elq2.ivp);
        if (dxw2 != null) {
            elr elr2 = (elr)this.aap(13319, this.GUID, elq2.aej());
            elr2.afns = false;
            this.abd(elr2);
            return;
        }
        dxw2 = new dxw(this);
        dxw2.ivp = elq2.ivp;
        dxw2.Position = elq2.Position;
        dxw2.dnw = elq2.dnw;
        this.aaln.put(elq2.ivp, dxw2);
        this.aaa(dxw2.ivp, dxw2.Position, dxw2.dnw);
        elr elr3 = (elr)this.aap(13319, this.GUID, elq2.aej());
        elr3.afns = true;
        this.abd(elr3);
    }

    private void aaa(qcj qcj2) {
        if (qcj2.aial == null) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "handleAIPetCreateMessage() OwnerPSOGUID is null.");
            return;
        }
        if (qcj2.cdga == null || qcj2.cdga.isEmpty()) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "handleAIPetCreateMessage() PetResourceName is null.");
            return;
        }
        if (qcj2.Position == null) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "handleAIPetCreateMessage() Position is null.");
            return;
        }
        if (rlp.clc(qcj2.cdwt)) {
            this.aab(qcj2);
            return;
        }
        boolean bl = SFResourceConstants.ems(SFResourceConstants.apv(qcj2.cdga));
        if (bl) {
            this.abn(qcj2.aial, qcj2.cdga);
        } else {
            this.bra(qcj2.aial);
        }
        dxg dxg2 = this.kbs().beo(net.boxm);
        if (dxg2 == null) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "handleAIPetCreateMessage() SPAWNPOINTS_OS " + String.valueOf(net.boxm) + " not found on this AI node; cannot create a pet spawnpoint.");
            return;
        }
        qbo qbo2 = new qbo(qcj2.cdga, qcj2.aial, qcj2.Position, qcj2.cdwt, this);
        qbo2.setGUID(dxg2.kbu());
        dxg2.aaa(qbo2);
        Map map2 = (Map)this.cdqe.get(qcj2.aial);
        if (map2 == null) {
            map2 = ner.rzk();
            this.cdqe.put(qcj2.aial, map2);
        }
        map2.put(qcj2.cdga, qbo2.getGUID());
        nhv.aav(3, "SFSystemObjectSpaceAI", "handleAIPetCreateMessage() Created pet spawnpoint " + String.valueOf(qbo2.getGUID()) + " [" + qcj2.cdga + "] for owner " + String.valueOf(qcj2.aial) + " in OS " + String.valueOf(dxg2.getGUID()));
    }

    private void aaa(qck qck2) {
        if (qck2.aial == null) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "handleAIPetRemoveMessage() OwnerPSOGUID is null.");
            return;
        }
        this.bpo(qck2.aial);
    }

    private void bpo(SFGUID sFGUID) {
        Map map2 = (Map)this.cdqe.remove(sFGUID);
        if (map2 == null) {
            return;
        }
        for (SFGUID sFGUID2 : map2.values()) {
            this.brb(sFGUID2);
        }
    }

    private void abn(SFGUID sFGUID, String string) {
        Map map2 = (Map)this.cdqe.get(sFGUID);
        if (map2 == null) {
            return;
        }
        SFGUID sFGUID2 = (SFGUID)map2.remove(string);
        if (sFGUID2 != null) {
            this.brb(sFGUID2);
        }
        if (map2.isEmpty()) {
            this.cdqe.remove(sFGUID);
        }
    }

    private void bra(SFGUID sFGUID) {
        Map map2 = (Map)this.cdqe.get(sFGUID);
        if (map2 == null) {
            return;
        }
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        Iterator iterator = map2.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (SFResourceConstants.ems(SFResourceConstants.apv((String)entry.getKey()))) continue;
            arrayList.add((SFGUID)entry.getValue());
            iterator.remove();
        }
        if (map2.isEmpty()) {
            this.cdqe.remove(sFGUID);
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            this.brb((SFGUID)arrayList.get(i));
        }
    }

    private void aab(qcj qcj2) {
        int n = rlp.cld(qcj2.cdwt);
        Map map2 = (Map)this.cdqe.get(qcj2.aial);
        if (n < 0 || map2 == null) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            SFAIMonster sFAIMonster;
            SFObject sFObject;
            if (!rlp.clb((String)entry.getKey()) || !((sFObject = this.kbs().aad((SFGUID)entry.getValue())) instanceof qbo) || (sFAIMonster = ((qbo)sFObject).unf()) == null || sFAIMonster.cro()) continue;
            if (n == 0) {
                sFAIMonster.wnx();
                continue;
            }
            sFAIMonster.aal(n, qcj2.Position);
        }
    }

    private void brb(SFGUID sFGUID) {
        SFObject sFObject = this.kbs().aad(sFGUID);
        if (sFObject instanceof qbo) {
            ((qbo)sFObject).ung();
        } else {
            nhv.aav(3, "SFSystemObjectSpaceAI", "removePetSpawnpoint() Pet spawnpoint " + String.valueOf(sFGUID) + " is already gone.");
        }
    }

    @Override
    public void acz(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        Map map2 = (Map)this.cdqe.get(sFGUID);
        if (map2 == null) {
            return;
        }
        String string = null;
        for (Map.Entry entry : map2.entrySet()) {
            if (!sFGUID2.equals(entry.getValue())) continue;
            string = (String)entry.getKey();
            break;
        }
        if (string != null) {
            map2.remove(string);
            if (map2.isEmpty()) {
                this.cdqe.remove(sFGUID);
            }
        }
    }

    private void aaa(elv elv2) {
        if (elv2.ivp == null) {
            return;
        }
        if (elv2.Position == null) {
            return;
        }
        this.aab(elv2.ivp, elv2.Position, elv2.dnw);
    }

    private void aaa(els els2) {
        assert (this.aaku != SFSystemObjectSpace$States.STATE_IDLE);
        if (els2.ivp == null) {
            return;
        }
        dxw dxw2 = (dxw)this.aaln.remove(els2.ivp);
        if (dxw2 == null) {
            elt elt2 = (elt)this.aap(13321, this.GUID, els2.aej());
            elt2.afnt = false;
            this.abd(elt2);
            this.aaln.put(els2.ivp, dxw2);
            return;
        }
        if (dxw2.aals == null) {
            assert (dxw2.aalt == null) : dxw2;
            dxw2.aalt = els2;
            return;
        }
        this.aem(dxw2.aals);
        elt elt3 = (elt)this.aap(13321, this.GUID, els2.aej());
        elt3.afnt = true;
        this.abd(elt3);
    }

    private void aaa(gww gww2) {
        if (gww2.aals == null) {
            return;
        }
        if (gww2.ivp == null) {
            return;
        }
        dxw dxw2 = (dxw)this.aaln.get(gww2.ivp);
        if (dxw2 == null) {
            return;
        }
        dxw2.aals = gww2.aals;
        SFObject sFObject = this.kbs().aad(gww2.ivp);
        if (sFObject instanceof qbo) {
            ((qbo)sFObject).viq();
        } else if (sFObject instanceof rfd) {
            ((rfd)sFObject).viq();
        }
        if (dxw2.aalt != null) {
            this.aaa(dxw2.aalt);
        }
    }

    private void aaa(gzn gzn2) {
    }

    private void aaa(gwx gwx2) {
        if (gwx2.dny == null) {
            return;
        }
        dxa dxa2 = new dxa();
        dxa2.dny = gwx2.dny;
        dxa2.aadf = gwx2;
        this.aab(dxa2);
        gxb gxb2 = (gxb)this.aap(11016, this.GUID, net.boyx);
        gxb2.akas = this.GUID;
        gxb2.dny = dxa2.dny;
        gxb2.akar = SFResourceConstants.bvf(gwx2.drp) ? 3 : 1;
        this.abc(gxb2);
    }

    private void aaa(gxc gxc2) {
        dxa dxa2;
        if (gxc2.airk) {
            assert (gxc2.dgi != null);
            assert (gxc2.dny != null);
            dxa2 = this.abg(gxc2.dny, true);
            if (dxa2 == null) {
                return;
            }
            if (dxa2.aadf == null) {
                return;
            }
        } else {
            return;
        }
        dxa2.dgi = gxc2.dgi;
        gwx gwx2 = dxa2.aadf;
        gwx2.aal(this.GUID);
        gwx2.bfa(dxa2.dgi);
        this.abd(gwx2);
        dxa2.aadf = null;
    }

    private void handleObserverObserveStatusMessage(get get2) {
        if (get2.aixj == null) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "handleObserverObserveStatusMessage() ObservedObjectGUID is null.");
            return;
        }
        elb elb2 = (elb)this.aalo.remove(get2.aixj);
        if (elb2 == null) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "handleObserverObserveStatusMessage() No AIMessage mapped to GUID " + String.valueOf(get2.aixj));
            assert (false);
            return;
        }
        this.abd(elb2);
    }

    private void aaa(gvo gvo2) {
        switch (gvo2.aftq) {
            case 1: {
                assert (gvo2.eft > 0);
                assert (gvo2.ajyq != null);
                assert (gvo2.gft != null);
                assert (gvo2.ajyr != null);
                assert (gvo2.ajys != null);
                assert (gvo2.aadh > 0);
                dxa dxa2 = this.abg(gvo2.aej(), false);
                if (dxa2 == null) {
                    nhv.aav(5, "SFSystemObjectSpaceAI", "handleCharacterInfoNotificationMessage() Could not find a characterobjectinfo with SessionObjectGUID=" + String.valueOf(gvo2.aej()));
                    return;
                }
                dxa2.ejf = this.bev(gvo2.ajyq);
                dxa2.dho = this.bev(gvo2.gft);
                dxa2.aadg = this.bev(gvo2.ajyr);
                dxa2.odg = this.bev(gvo2.ajys);
                dxa2.aadh = gvo2.aadh;
                dxa2.dpj = dxa2.ejf.getOSGUID();
                dxa2.aadi = false;
                dxa2.aadj = false;
                dxa2.aadk = false;
                dxa2.aadl = false;
                dxa2.aadm = false;
                dxa2.aadn = false;
                dxa2.aado = false;
                dxa2.aadp = false;
                dxa2.aadq = 0;
                elc elc2 = (elc)this.aap(13317, this.GUID, dxa2.dny);
                elc2.dgi = dxa2.dgi;
                elc2.den = dxa2.ejf;
                elc2.dho = dxa2.dho;
                elc2.odg = dxa2.odg;
                elc2.gft = gvo2.gft;
                this.abd(elc2);
                break;
            }
            case 4: {
                nhv.aav(5, "SFSystemObjectSpaceAI", "handleCharacterInfoNotificationMessage() MonsterObject could not be created.");
                assert (false);
                return;
            }
            case 8: {
                assert (gvo2.eft > 0);
                assert (gvo2.ajyq != null);
                assert (gvo2.gft != null);
                dxa dxa3 = this.abg(gvo2.aej(), false);
                if (dxa3 == null) {
                    nhv.aav(5, "SFSystemObjectSpaceAI", "handleCharacterInfoNotificationMessage() Could not find a characterobjectinfo with SessionObjectGUID=" + String.valueOf(gvo2.aej()));
                    return;
                }
                dxa3.ejf = this.bev(gvo2.ajyq);
                dxa3.dho = this.bev(gvo2.gft);
                dxa3.dpj = dxa3.ejf.getOSGUID();
                dxa3.aadi = false;
                dxa3.aadj = false;
                dxa3.aadk = false;
                dxa3.aadl = true;
                dxa3.aadm = true;
                dxa3.aadn = false;
                dxa3.aado = true;
                dxa3.aadp = true;
                dxa3.aadq = 0;
                elc elc3 = (elc)this.aap(13317, this.GUID, dxa3.dny);
                elc3.dgi = dxa3.dgi;
                elc3.den = dxa3.ejf;
                elc3.dho = dxa3.dho;
                elc3.odg = null;
                elc3.gft = gvo2.gft;
                this.abd(elc3);
                break;
            }
            default: {
                nhv.aav(5, "SFSystemObjectSpaceAI", "handleCharacterInfoNotificationMessage() InfoType is invalid: " + gvo2.aftq);
                assert (false);
                return;
            }
        }
        this.bex(gvo2.aej());
    }

    private void aaa(gyp gyp2) {
        if (gyp2.dho == null) {
            return;
        }
        int n = net.dlr.getNodeID();
        gyq gyq2 = (gyq)this.aap(11045, this.GUID, gyp2.aej());
        this.aab(gyp2, gyq2);
        gyq2.dho = gyp2.dho;
        gyq2.adp = n;
        this.abd(gyq2);
    }

    private void sendAddStatusObserverMessage(SFGUID sFGUID) {
        assert (sFGUID != null);
        gep gep2 = (gep)this.aap(12292, this.GUID, this.GUID);
        gep2.aake = 2;
        gep2.aakf = sFGUID;
        this.aaa(gep2);
    }

    private void aaa(SFGUID sFGUID, SFVector3 sFVector3, float f) {
        assert (sFGUID != null);
        assert (sFVector3 != null);
        gwv gwv2 = (gwv)this.aap(11013, this.GUID, net.boyz);
        gwv2.del = this.GUID;
        gwv2.akaf = false;
        gwv2.ivp = sFGUID;
        gwv2.Position = sFVector3;
        gwv2.dnw = f;
        this.abc(gwv2);
    }

    private void aab(SFGUID sFGUID, SFVector3 sFVector3, float f) {
        assert (sFGUID != null);
        dxw dxw2 = (dxw)this.aaln.get(sFGUID);
        if (dxw2 == null) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "sendSystemUpdateAOIRequest(): Could not find SFSpawnPointInfo for " + String.valueOf(sFGUID));
            return;
        }
        if (dxw2.aals == null) {
            nhv.aav(5, "SFSystemObjectSpaceAI", "sendSystemUpdateAOIRequest(): AOIGUID is null for " + String.valueOf(sFGUID));
            return;
        }
        gzm gzm2 = (gzm)this.aap(11095, this.GUID, net.boyz);
        gzm2.del = this.GUID;
        gzm2.aals = dxw2.aals;
        gzm2.Position = sFVector3;
        gzm2.dnw = f;
        this.abc(gzm2);
    }

    private void aem(SFGUID sFGUID) {
        assert (sFGUID != null);
        gyl gyl2 = (gyl)this.aap(11046, this.GUID, net.boyz);
        gyl2.del = this.GUID;
        gyl2.aals = sFGUID;
        this.abc(gyl2);
    }
}

