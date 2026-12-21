// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.services.MonsterLootGround;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kls
extends arw {
    private SFGUID dD = null;
    private float ecZ = 0.0f;
    private fjj kzL = null;
    private float aKX = 0.0f;
    private float aKY = 0.0f;

    public SFGUID bb() {
        return this.dD;
    }

    public void g(SFGUID sFGUID) {
        this.dD = sFGUID;
    }

    public float adT() {
        return this.ecZ;
    }

    public final drx dfMonster() {
        return this.aZn;
    }

    public fjj ccC() {
        return this.kzL;
    }

    public float ccD() {
        return this.aKX;
    }

    public float ccE() {
        return this.aKY;
    }

    public void initialize() {
        super.initialize();
        this.a(true, this.kP(), this.GUID.getOSGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11015: {
                this.a((cvq)sFMessageBase);
                break;
            }
            case 11038: {
                this.a((eyd)sFMessageBase);
                break;
            }
            case 11030: {
                this.ccF();
                break;
            }
            case 11028: {
                this.a((ffx)sFMessageBase);
                break;
            }
            case 13329: {
                this.a((ans)sFMessageBase);
                break;
            }
            case 6161: {
                this.a((cfm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void CH() {
        assert (this.aZn != null);
        assert (this.aZn.bu() != null);
        super.CH();
        this.aZn.bu().S(this.aZn.br());
        this.fC(1);
    }

    @Override
    protected void CJ() {
        efr efr2 = (efr)this.aZn.aup().js(10992);
        if (DfExperience.loot(this.dD, this.aZn.br()) != null || DfPirateShips.alwaysCorpse(this) || efr2 == null || Math.random() < (double)efr2.OX()) {
            awu awu2 = (awu)this.MessageDelegator.a(6160, this.GUID, bvd.cWq);
            awu2.bnj = this.Cz();
            awu2.bnk = this.MessageDelegator.aKo().getTimeInMillis();
            this.MessageDelegator.w((SFMessageBase)awu2);
        } else {
            assert (this.dD != null);
            super.CJ();
            this.ccF();
        }
    }

    private void a(cfm cfm2) {
        assert (this.dD != null);
        super.CJ();
        SFVector3 sFVector3 = this.aZn.bu().getPosition();
        if ("roa64".equals(System.getProperty("dfhost.clientProfile")) && hsj.bvJ().isDescendant(this.aZn.br(), lft.kXX)) {
            sFVector3 = MonsterLootGround.below(sFVector3);
        }
        duc duc2 = this.bw(false);
        duc2.bu().setPosition(sFVector3);
        duc2.bu().setRotation(new jei((float)(Math.random() - 0.5) * 0.1f, (float)(Math.PI * 2 * Math.random()), (float)(Math.random() - 0.5) * 0.1f));
        guv guv2 = ((gxu)this.aZn.eR().rK()).kV(true);
        SFObjectSpaceManager sFObjectSpaceManager = this.a((ng[])guv2);
        ArrayList arrayList = kvs.cgy();
        String string = DfExperience.loot(this.dD, this.aZn.br());
        if (string != null) {
            DfWorldGeneratorLoot.roll(string, arrayList);
        } else if (cfm2 != null) {
            imr[] imrArray = cfm2.dCm;
            if (cfm2.dCm != null && imrArray.length != 0) {
                for (imr imr2 : imrArray) {
                    aph.a((imr)imr2, (List)arrayList);
                }
            }
        }
        if (string == null && sFObjectSpaceManager != null) {
            for (int i = 0; i < ((ft[])sFObjectSpaceManager).length; ++i) {
                ft ft2 = sFObjectSpaceManager[i];
                ((List)arrayList).add(ft2);
            }
        }
        DfPirateShips.addLoot(this, arrayList);
        duc2.b(((List)arrayList).toArray(new ft[((List)arrayList).size()]));
        if (hip.bqA() && hip.iei) {
            guv2 = new guv();
            guv2.setActive(true);
            guv2.xF(0);
            sFObjectSpaceManager = ((guv)this.MessageDelegator).bkz();
            arrayList = lp.hR().hT();
            ((kof)guv2).setGUID(((fro)arrayList).DT());
            sFObjectSpaceManager.a(guv2);
            duc2.setGUID(guv2.DT());
            duc2.bu().setGUID(guv2.DT());
            duc2.eR().rK().setGUID(guv2.DT());
            guv2.a((kof)duc2);
        } else {
            this.MessageDelegator.a((kof)duc2);
        }
        this.ccF();
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        switch (lpv2.lqO) {
            case 13315: {
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(lpv2);
            }
        }
    }

    private void a(ng ng2, List list) {
        if (ng2 == null) {
            return;
        }
        buk buk2 = (buk)ng2.GT;
        ft ft2 = new ft();
        ft2.ResourceType = buk2.br();
        ft2.jW = buk2.eo();
        dsy[] dsyArray = buk2.Xg();
        if (dsyArray != null && dsyArray.length > 0) {
            for (int i = 0; i < dsyArray.length; ++i) {
                if (dsyArray[i] == null || dsyArray[i].getType() != 1232 || !(dsyArray[i] instanceof efr)) continue;
                efr efr2 = (efr)dsyArray[i];
                float f = lft.jU(efr2.OX());
                efr2.cL(f);
            }
        }
        dsy[] dsyArray2 = null;
        if (dsyArray != null && dsyArray.length > 0) {
            dsyArray2 = new dsy[dsyArray.length];
            for (int i = 0; i < dsyArray.length; ++i) {
                dsyArray2[i] = dsyArray[i];
            }
        }
        ft2.jZ = dsyArray2;
        list.add(ft2);
        if (ng2 instanceof fbe) {
            fbe fbe2 = (fbe)ng2;
            if (fbe2.fUk == null) {
                return;
            }
            int n = fbe2.fUk.length;
            for (int i = 0; i < n; ++i) {
                this.a(fbe2.fUk[i], list);
            }
        }
    }

    private ft[] a(ng[] ngArray) {
        if (ngArray == null || ngArray.length == 0) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        int n = ngArray.length;
        for (int i = 0; i < n; ++i) {
            this.a(ngArray[i], arrayList);
        }
        ft[] ftArray = new ft[arrayList.size()];
        return arrayList.toArray(ftArray);
    }

    private void a(ans ans2) {
        efr efr2;
        if ((ans2.RV & 1) > 0) {
            if (ans2.aKX < 0.0f) {
                dkh.c((int)5, (String)"SFSessionObjectMonster", (String)"handleAISessionUpdateMessage() MonsterTimerCharging is invalid.");
                return;
            }
            this.aKX = ans2.aKX;
            if (this.aZn.isInitialized()) {
                efr2 = this.aZn.aup().jt(10512);
                if (efr2 == null) {
                    dkh.c((int)5, (String)"SFSessionObjectMonster", (String)("handleAISessionUpdateMessage() Monster '" + this.aZn.getResourceName() + "' is missing attribute 'Monster Timer Charging'"));
                    return;
                }
                efr2.cL(this.aKX);
            }
        }
        if ((ans2.RV & 2) > 0) {
            if (ans2.aKY < 0.0f) {
                dkh.c((int)5, (String)"SFSessionObjectMonster", (String)"handleAISessionUpdateMessage() MonsterTimerCooldown is invalid.");
                return;
            }
            this.aKY = ans2.aKY;
            if (this.aZn.isInitialized()) {
                efr2 = this.aZn.aup().jt(10528);
                if (efr2 == null) {
                    dkh.c((int)5, (String)"SFSessionObjectMonster", (String)("handleAISessionUpdateMessage() Monster '" + this.aZn.getResourceName() + "' is missing attribute 'Monster Timer Cooldown'"));
                    return;
                }
                efr2.cL(this.aKY);
            }
        }
        if ((ans2.RV & 4) > 0) {
            if (ans2.aKZ > 0.0f) {
                this.kzL = new fjj();
                this.kzL.duZ = lji.rL((String)"tg_Creatures");
                this.kzL.Radius = ans2.aKZ;
                this.kzL.dzf = false;
            } else {
                this.kzL = null;
            }
        }
        if ((ans2.RV & 8) > 0) {
            int n = ans2.AttributeType;
            String string = ans2.aLa;
            int n2 = ans2.aLb;
            Object object = null;
            if (this.aZn.isInitialized()) {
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
                        object = SFVector3.fromString((String)string);
                        break;
                    }
                    case 7: {
                        object = string;
                        break;
                    }
                    default: {
                        dkh.c((int)5, (String)"SFSessionObjectMonster", (String)("handleAISessionUpdateMessage() Invalid attribute provided: '" + nc.bg(n) + "'"));
                        return;
                    }
                }
                dsy dsy2 = this.aZn.aup().js(n);
                if (dsy2 == null) {
                    return;
                }
                dsy2.setValue(object);
                if (dsy2.getType() == 10960 && this.aZn.bu() != null) {
                    jjx jjx2 = (jjx)this.MessageDelegator.a(1029, this.getGUID(), this.aZn.bu().getGUID());
                    jjx2.Fs(4);
                    jjx2.setCollider(Boolean.valueOf(string).booleanValue());
                    this.aZn.bu().receiveMessage((SFMessageBase)jjx2);
                }
            }
        }
    }

    private void a(ffx ffx2) {
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 1;
        isb2.jfo = false;
        isb2.jfp = true;
        isb2.HV = this.kP();
        this.MessageDelegator.w((SFMessageBase)isb2);
        this.MessageDelegator.a((kof)this.aZn);
        this.e(this.aZn.bu().getGUID(), true);
        ft[] ftArray = aph.eJ((int)this.aZn.br());
        if (ftArray != null) {
            this.a(ftArray);
        }
    }

    private void a(cvq cvq2) {
        if (cvq2.ecW <= 0) {
            return;
        }
        if (cvq2.rH == null) {
            return;
        }
        if (cvq2.ecX == null) {
            return;
        }
        if (cvq2.ecY == null) {
            return;
        }
        if (!cvq2.cC().equals((Object)this.kP())) {
            return;
        }
        this.fB(cvq2.ecW);
        this.L(cvq2.ecX);
        this.h(cvq2.ecY);
        this.ecZ = cvq2.ecZ;
        if (cvq2.aKZ > 0.0f) {
            this.kzL = new fjj();
            this.kzL.duZ = lji.rL((String)"tg_Creatures");
            this.kzL.Radius = cvq2.aKZ;
            this.kzL.dzf = false;
        }
        this.CI();
    }

    private void a(eyd eyd2) {
        assert (this.aZn != null);
        if (eyd2.aKs() == null || eyd2.aKs().length == 0) {
            return;
        }
        int[] nArray = eyd2.aKs();
        ft[] ftArray = new ft[nArray.length];
        for (int i = 0; i < ftArray.length; ++i) {
            ftArray[i] = new ft();
            ftArray[i].ResourceType = nArray[i];
            ftArray[i].jX = false;
        }
        this.a(ftArray);
    }

    private void ccF() {
        if (this.aZn != null) {
            this.MessageDelegator.bv(this.aZn.getGUID());
        }
        this.MessageDelegator.bv(this.GUID);
        this.ang();
        this.a(false, this.kP(), this.GUID.getOSGUID());
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 2;
        isb2.jfo = false;
        isb2.jfp = true;
        isb2.HV = this.kP();
        this.MessageDelegator.w((SFMessageBase)isb2);
    }

    private void ang() {
        assert (this.dD != null);
        cvy cvy2 = (cvy)this.MessageDelegator.a(13315, this.GUID, this.dD);
        cvy2.jse = true;
        this.MessageDelegator.w((SFMessageBase)cvy2);
    }

    private void a(boolean bl, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        ine ine2 = (ine)this.MessageDelegator.a(11049, this.GUID, bvd.cWm);
        ine2.RV = bl ? 4 : 5;
        ine2.mv = sFGUID;
        ine2.cKV = sFGUID2;
        this.MessageDelegator.w((SFMessageBase)ine2);
    }
}

