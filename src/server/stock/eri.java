// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class eri
extends kse {
    private SFGUID fye = null;

    public void gn(SFGUID sFGUID) {
        this.fye = sFGUID;
    }

    @Override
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
            case 11030: {
                this.aHy();
                break;
            }
            case 11028: {
                this.a((ffx)sFMessageBase);
                break;
            }
            case 6161: {
                this.a((cfm)sFMessageBase);
                break;
            }
            case 11036: {
                this.a((fxc)sFMessageBase);
                break;
            }
            case 11047: {
                this.a((eod)sFMessageBase);
                break;
            }
            case 11014: {
                this.a((hju)sFMessageBase);
                break;
            }
            case 11052: {
                this.a((bts)sFMessageBase);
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
        imz imz2 = (imz)this.aZn;
        beo beo2 = new beo();
        beo2.setGUID(imz2.getGUID());
        beo2.S(imz2.br());
        beo2.b(imz2.bu());
        beo2.a(imz2.baX().cmD());
        imz2.aup().b(beo2.aup());
        beo2.eR().setGUID(imz2.eR().getGUID());
        beo2.eR().a(imz2.eR().rK());
        for (kor kor2 : imz2.aty().bWP().values()) {
            kor kor3 = kor2.cdv();
            kor3.setGUID(kor2.getGUID());
            beo2.bi(kor3);
        }
        imz2.bKQ().b(beo2.cdd());
        this.aZn = beo2;
        super.CH();
        this.aZn.bu().S(this.aZn.br());
        this.aV(this.CA());
    }

    @Override
    protected void CJ() {
        efr efr2 = (efr)this.aZn.aup().js(10992);
        if (efr2 == null || Math.random() < (double)efr2.OX()) {
            awu awu2 = (awu)this.MessageDelegator.a(6160, this.GUID, bvd.cWq);
            awu2.bnj = this.Cz();
            awu2.bnk = this.MessageDelegator.aKo().getTimeInMillis();
            this.MessageDelegator.w(awu2);
        } else {
            this.aHy();
            this.HT(2);
            this.kg(this.kP());
        }
    }

    private void a(cfm cfm2) {
        imr[] imrArray;
        assert (this.fye != null);
        super.CJ();
        SFVector3 sFVector3 = this.aZn.bu().getPosition();
        duc duc2 = this.bw(false);
        duc2.bu().setPosition(sFVector3);
        duc2.bu().setRotation(new jei((float)(Math.random() - 0.5) * 0.1f, (float)(Math.PI * 2 * Math.random()), (float)(Math.random() - 0.5) * 0.1f));
        Object object = ((gxu)this.aZn.eR().rK()).kV(true);
        Object object2 = this.a((ng[])object);
        Object object3 = kvs.cgy();
        if (cfm2 != null && (imrArray = cfm2.dCm) != null && imrArray.length != 0) {
            for (imr imr2 : imrArray) {
                aph.a(imr2, (List)object3);
            }
        }
        if (object2 != null) {
            for (int i2 = 0; i2 < ((ft[])object2).length; ++i2) {
                ft ft2 = object2[i2];
                object3.add(ft2);
            }
        }
        duc2.b(object3.toArray(new ft[object3.size()]));
        if (hip.bqA() && hip.iei) {
            object = new guv();
            ((guv)object).setActive(true);
            ((guv)object).xF(0);
            object2 = ((guv)this.MessageDelegator).bkz();
            object3 = lp.hR().hT();
            ((kof)object).setGUID(((fro)object3).DT());
            ((SFObjectSpaceManager)object2).a((guv)object);
            duc2.setGUID(((guv)object).DT());
            duc2.bu().setGUID(((guv)object).DT());
            duc2.eR().rK().setGUID(((guv)object).DT());
            ((guv)object).a(duc2);
        } else {
            this.MessageDelegator.a(duc2);
        }
        this.aHy();
        this.HT(2);
        this.kg(this.kP());
    }

    private void a(bts bts2) {
        assert (this.fye != null);
        if (bts2.Position == null) {
            dkh.c(5, "SFSessionObjectPlayerMonster", "handleEnterLimboStateMessage() Position is null.");
            return;
        }
        if (bts2.Wh() != SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER_NO_MORE) {
            dkh.c(5, "SFSessionObjectPlayerMonster", "handleEnterLimboStateMessage() Invalid limbostate provided: " + (Object)((Object)bts2.Wh()));
            return;
        }
        bdf bdf2 = this.aZn.bu();
        this.MessageDelegator.bv(bdf2.getGUID());
        this.aHy();
        this.HT(2);
        this.kg(this.kP());
    }

    private void a(fxc fxc2) {
        assert (this.aZn != null);
        assert (!this.aZn.isInitialized());
        assert (this.aZn.bu() != null);
        this.fC(1);
    }

    private void a(eod eod2) {
        this.aHz();
        this.a(false, this.kP(), this.GUID.getOSGUID());
        this.aHA();
        this.MessageDelegator.bv(this.GUID);
    }

    private void a(hju hju2) {
        if (hju2.bvE == null) {
            return;
        }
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
            for (int i2 = 0; i2 < dsyArray.length; ++i2) {
                if (dsyArray[i2] == null || dsyArray[i2].getType() != 1232 || !(dsyArray[i2] instanceof efr)) continue;
                efr efr2 = (efr)dsyArray[i2];
                float f2 = lft.jU(efr2.OX());
                efr2.cL(f2);
            }
        }
        dsy[] dsyArray2 = null;
        if (dsyArray != null && dsyArray.length > 0) {
            dsyArray2 = new dsy[dsyArray.length];
            for (int i3 = 0; i3 < dsyArray.length; ++i3) {
                dsyArray2[i3] = dsyArray[i3];
            }
        }
        ft2.jZ = dsyArray2;
        list.add(ft2);
        if (ng2 instanceof fbe) {
            fbe fbe2 = (fbe)ng2;
            if (fbe2.fUk == null) {
                return;
            }
            int n2 = fbe2.fUk.length;
            for (int i4 = 0; i4 < n2; ++i4) {
                this.a(fbe2.fUk[i4], list);
            }
        }
    }

    private ft[] a(ng[] ngArray) {
        if (ngArray == null || ngArray.length == 0) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        int n2 = ngArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(ngArray[i2], arrayList);
        }
        ft[] ftArray = new ft[arrayList.size()];
        return arrayList.toArray(ftArray);
    }

    private void a(ffx ffx2) {
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 1;
        isb2.jfo = false;
        isb2.jfp = true;
        isb2.HV = this.kP();
        this.MessageDelegator.w(isb2);
        jnw jnw2 = (jnw)this.MessageDelegator.aKm().bkz().br(bvd.cVZ);
        cyl cyl2 = jnw2.ra.el(this.kP());
        jnw2.qZ.a(cyl2, this.GUID.getOSGUID(), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        this.MessageDelegator.a(this.aZn);
        this.e(this.aZn.bu().getGUID(), true);
        ft[] ftArray = aph.eJ(this.aZn.br());
        if (ftArray != null) {
            this.a(ftArray);
        }
        this.h(this.kP(), this.aZn.bu().getGUID(), this.aZn.bu().br());
    }

    private void a(cvq cvq2) {
        if (cvq2.rH == null) {
            return;
        }
        if (!cvq2.cC().equals(this.kP())) {
            return;
        }
        this.CI();
    }

    private void aHy() {
        if (this.aZn != null) {
            this.MessageDelegator.bv(this.aZn.getGUID());
        }
    }

    private void aV(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        ibs ibs2 = (ibs)this.MessageDelegator.a(11035, this.GUID, this.kP());
        ibs2.jse = true;
        ibs2.hbt = hip.idZ;
        ibs2.aCl = sFVector3;
        ibs2.iIT = true;
        ibs2.acH = this.GUID;
        ibs2.iIU = hip.ikn;
        ibs2.iIV = hip.iko;
        ibs2.iIW = hip.ikp;
        this.MessageDelegator.w(ibs2);
    }

    private void aHz() {
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 2;
        isb2.jfo = false;
        isb2.jfp = true;
        isb2.HV = this.kP();
        this.MessageDelegator.w(isb2);
    }

    private void a(boolean bl2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        ine ine2 = (ine)this.MessageDelegator.a(11049, this.GUID, bvd.cWm);
        ine2.RV = bl2 ? 4 : 5;
        ine2.mv = sFGUID;
        ine2.cKV = sFGUID2;
        this.MessageDelegator.w(ine2);
    }

    private void aHA() {
        assert (this.fye != null);
        bts bts2 = (bts)this.MessageDelegator.a(11052, this.GUID, this.fye);
        bts2.a(SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER_NO_MORE);
        bts2.Position = new SFVector3();
        this.MessageDelegator.w(bts2);
    }
}

