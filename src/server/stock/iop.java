// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class iop
extends esw {
    private luj jaO = null;
    private Map jaP = kvs.cgz();
    private int aPE = 1;

    public iop(luj luj2) {
        this.jaO = luj2;
    }

    public luj bHW() {
        return this.jaO;
    }

    @Override
    public void cleanUp() {
        if (this.jaP.isEmpty()) {
            return;
        }
        dkh.c(5, "SFTransactionSessionManager", "cleanUp() TransactionSessionMap is not empty for " + this.GUID);
        for (cwv cwv2 : this.jaP.values()) {
            dkh.c(5, "SFTransactionSessionManager", "cleanUp() " + cwv2);
        }
    }

    public void a(cb cb2) {
        assert (this.jaO != null);
        assert (cb2 != null);
        assert (cb2.aO() != null);
        this.b(cb2.aO().efw);
    }

    public void b(cb cb2) {
        assert (this.jaO != null);
        assert (cb2 != null);
        assert (cb2.aO() != null);
        SFMessageBase sFMessageBase = cb2.a(false);
        if (sFMessageBase == null) {
            dkh.c(5, "SFTransactionSessionManager", "notifyInfoAssemblerFailed() ResponseMessage is null.");
            dkh.c(5, "SFTransactionSessionManager", "notifyInfoAssemblerFailed() InfoAssembler: " + cb2.getClass().getName());
        } else {
            this.MessageDelegator.w(sFMessageBase);
        }
        cb2.aP();
        this.MessageDelegator.bv(cb2.getGUID());
        this.jaP.remove(cb2.aO().hQ);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11266: {
                this.a((irc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void a(SFGUID sFGUID, ggz ggz2) {
        Object object;
        if (sFGUID == null) {
            dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() RequestorClientGUID is null.");
            return;
        }
        if (ggz2 == null) {
            dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        assert (ggz2.gce != null);
        Object object2 = null;
        cb cb2 = null;
        switch (ggz2.hnB) {
            case 1: {
                object = new bkl();
                ((bkl)object).hqx = this.jaO.rK().aKg().br();
                ((bkl)object).aNO = ggz2.gce;
                ((bkl)object).Mc = ggz2.gce;
                ((bkl)object).GU = ggz2.GU;
                ((bkl)object).cxE = ggz2.cxE;
                ((bkl)object).cxF = ggz2.hnE;
                object2 = object;
                cb2 = new eln();
                break;
            }
            case 2: {
                object = new igw();
                ((igw)object).hqx = this.jaO.rK().aKg().br();
                ((igw)object).aNO = ggz2.gce;
                ((igw)object).Mc = ggz2.gce;
                ((igw)object).GU = ggz2.GU;
                ((igw)object).hnF = ggz2.hnF;
                ((igw)object).cxE = ggz2.cxE;
                ((igw)object).cxF = ggz2.hnE;
                object2 = object;
                cb2 = new nw();
                break;
            }
            case 3: {
                assert (ggz2.Mb != null);
                object = new bio();
                ((bio)object).GUID = ggz2.Mb;
                ((bio)object).ResourceType = ggz2.ahJ;
                ((bio)object).jW = ggz2.hnD;
                ((bio)object).oM = ggz2.hnE * (float)ggz2.hnD;
                assert (this.jaO.rK() instanceof hzz);
                hzz hzz2 = (hzz)this.jaO.rK();
                ifq ifq2 = hzz2.bAe();
                lm lm2 = new lm();
                lm2.GUID = ifq2.getGUID();
                igz igz2 = new igz();
                igz2.hqx = this.jaO.rK().aKg().br();
                igz2.cRI = this.jaO.rK().getGUID();
                igz2.cRJ = this.jaO.rK().getGUID();
                igz2.iSb = object;
                igz2.iSc = lm2;
                igz2.cRL = ggz2.gce;
                igz2.cRM = ggz2.gce;
                object2 = igz2;
                cb2 = new lot();
                break;
            }
            default: {
                dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() Invalid transactiontype provided: " + ggz2.hnB);
                return;
            }
        }
        ((gkl)object2).hqw = this.MessageDelegator.DT();
        ((gkl)object2).ada = this.GUID;
        object = new cwv();
        ((cwv)object).hQ = this.bHX();
        ((cwv)object).efv = sFGUID;
        ((cwv)object).bu = ggz2.ac();
        ((cwv)object).efw = object2;
        ((cwv)object).efx = cb2;
        this.jaP.put(((cwv)object).hQ, object);
        cb2.setGUID(this.MessageDelegator.DT());
        cb2.a(this);
        cb2.a((cwv)object);
        this.MessageDelegator.a(cb2);
    }

    public void a(SFGUID sFGUID, isl isl2) {
        if (sFGUID == null) {
            dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() RequestorClientGUID is null.");
            return;
        }
        if (isl2 == null) {
            dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        assert (isl2.Mb != null);
        assert (isl2.GU >= 0);
        hnk hnk2 = new hnk();
        hnk2.GUID = isl2.Mb;
        hnk2.GU = isl2.GU;
        dev dev2 = new dev();
        dev2.hqy = this.jaO.rK().aKg().br();
        dev2.aNO = this.jaO.rK().getGUID();
        dev2.epJ = hnk2;
        cde cde2 = new cde();
        dev2.hqw = this.MessageDelegator.DT();
        dev2.ada = this.GUID;
        dev2.hqx = this.jaO.rK().aKg().br();
        cwv cwv2 = new cwv();
        cwv2.hQ = this.bHX();
        cwv2.efv = sFGUID;
        cwv2.bu = isl2.ac();
        cwv2.efw = dev2;
        cwv2.efx = cde2;
        this.jaP.put(cwv2.hQ, cwv2);
        cde2.setGUID(this.MessageDelegator.DT());
        cde2.a(this);
        cde2.a(cwv2);
        this.MessageDelegator.a(cde2);
    }

    public void a(SFGUID sFGUID, ctc ctc2) {
        Object object;
        if (sFGUID == null) {
            dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() RequestorClientGUID is null.");
            return;
        }
        if (ctc2 == null) {
            dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        assert (ctc2.dZf != null);
        assert (ctc2.dZg != null);
        gkl gkl2 = null;
        cb cb2 = null;
        if (ctc2.dZh == null) {
            object = new lm();
            ((lm)object).GUID = ctc2.dZg;
            bos bos2 = new bos();
            bos2.hqy = this.jaO.rK().aKg().br();
            bos2.aNO = this.jaO.rK().getGUID();
            bos2.Mc = ctc2.dZf;
            bos2.cJf = object;
            bos2.my = ctc2.my;
            bos2.aid = true;
            gkl2 = bos2;
            cb2 = new lru();
        } else if (this.jaO.rK().getGUID().equals(ctc2.dZh)) {
            assert (ctc2.dZi != null);
            object = new hnk();
            ((hnk)object).GUID = ctc2.dZg;
            ((hnk)object).GU = ctc2.GU;
            lbz lbz2 = new lbz();
            lbz2.hqy = this.jaO.rK().aKg().br();
            lbz2.aNO = this.jaO.rK().getGUID();
            lbz2.dZf = ctc2.dZf;
            lbz2.epJ = object;
            lbz2.dZi = ctc2.dZi;
            gxu gxu2 = (gxu)this.jaO.rK();
            buk buk2 = gxu2.e(ctc2.dZg);
            ((hnk)object).ahJ = buk2.br();
            lbz2.jNm = buk2.zu();
            if (ctc2.dZj != null) {
                lbz2.dZi = ctc2.dZj;
                lnh lnh2 = gxu2.ccW().ape();
                if (lnh2 != null && lbz2.dZi.equals(lnh2.getGUID())) {
                    lbz2.jNm = false;
                }
            }
            gkl2 = lbz2;
            cb2 = new dif();
        } else {
            assert (ctc2.dZi != null);
            object = new hnk();
            ((hnk)object).GUID = ctc2.dZg;
            ((hnk)object).GU = ctc2.GU;
            jpl jpl2 = new jpl();
            jpl2.cRI = this.jaO.rK().getGUID();
            jpl2.cRJ = ctc2.dZf;
            jpl2.jNl = object;
            jpl2.cRL = ctc2.dZh;
            jpl2.cRM = ctc2.dZi;
            gxu gxu3 = (gxu)this.jaO.rK();
            buk buk3 = gxu3.e(ctc2.dZg);
            ((hnk)object).ahH = buk3.bVU().xF();
            ((hnk)object).ahI = buk3.bVU().xG();
            ((hnk)object).ahJ = buk3.br();
            if (ctc2.dZj != null) {
                jpl2.cRM = ctc2.dZj;
                jpl2.jNm = buk3.zu();
            }
            gkl2 = jpl2;
            cb2 = new cid();
        }
        gkl2.hqw = this.MessageDelegator.DT();
        gkl2.ada = this.GUID;
        gkl2.hqx = this.jaO.rK().aKg().br();
        object = new cwv();
        ((cwv)object).hQ = this.bHX();
        ((cwv)object).efv = sFGUID;
        ((cwv)object).bu = ctc2.ac();
        ((cwv)object).efw = gkl2;
        ((cwv)object).efx = cb2;
        this.jaP.put(((cwv)object).hQ, object);
        cb2.setGUID(this.MessageDelegator.DT());
        cb2.a(this);
        cb2.a((cwv)object);
        this.MessageDelegator.a(cb2);
    }

    public void a(SFGUID sFGUID, ivt ivt2) {
        Object object;
        if (sFGUID == null) {
            dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() RequestorClientGUID is null.");
            return;
        }
        if (ivt2 == null) {
            dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        assert (ivt2.dZf != null);
        assert (ivt2.dZg != null);
        gkl gkl2 = null;
        cb cb2 = null;
        switch (ivt2.FO) {
            case 1: {
                object = new lm();
                ((lm)object).GUID = ivt2.dZg;
                lm lm2 = new lm();
                lm2.GUID = ivt2.jjm;
                int n2 = 3;
                if (this.jaO.rK().getGUID().equals(ivt2.dZh)) {
                    n2 = 4;
                }
                dby dby2 = new dby(n2);
                dby2.cRI = this.jaO.rK().getGUID();
                dby2.cRJ = ivt2.dZf;
                dby2.emV = object;
                dby2.cRL = ivt2.dZh;
                dby2.cRM = ivt2.dZi;
                dby2.cRN = lm2;
                gkl2 = dby2;
                cb2 = new beg();
                break;
            }
            case 2: {
                object = (gxu)this.jaO.rK();
                buk buk2 = ((gxu)object).e(ivt2.dZg);
                lrw lrw2 = new lrw();
                lrw2.GUID = ivt2.dZg;
                lrw2.eKN = ivt2.jjl;
                lrw2.eKO = ivt2.eKO;
                lrw2.GU = ivt2.GU;
                lrw2.ahJ = buk2.br();
                int n3 = 7;
                if (this.jaO.rK().getGUID().equals(ivt2.dZh)) {
                    n3 = 11;
                }
                dnd dnd2 = new dnd(n3);
                dnd2.cRI = this.jaO.rK().getGUID();
                dnd2.cRJ = ivt2.dZf;
                dnd2.ewM = lrw2;
                dnd2.cRL = ivt2.dZh;
                dnd2.cRM = ivt2.dZi;
                dnd2.ewN = this.MessageDelegator.DT();
                lrw2.ahH = buk2.bVU().xF();
                lrw2.ahI = buk2.bVU().xG();
                if (ivt2.jjn != null) {
                    dnd2.cRM = ivt2.jjn;
                    dnd2.ewO = buk2.zu();
                }
                gkl2 = dnd2;
                cb2 = new k();
                break;
            }
            case 4: {
                object = new dyw();
                ((dyw)object).GUID = ivt2.dZg;
                ((dyw)object).eKN = ivt2.jjl;
                ((dyw)object).eKO = ivt2.eKO;
                ddp ddp2 = new ddp();
                ddp2.hqy = this.jaO.rK().aKg().br();
                ddp2.aNO = this.jaO.rK().getGUID();
                ddp2.Mc = ivt2.dZf;
                ddp2.eoN = object;
                ddp2.my = ivt2.my;
                gkl2 = ddp2;
                cb2 = new dgi();
                break;
            }
            case 8: {
                object = new dyw();
                ((dyw)object).GUID = ivt2.dZg;
                ((dyw)object).eKN = ivt2.jjl;
                ((dyw)object).eKO = ivt2.eKO;
                lm lm3 = new lm();
                lm3.GUID = ivt2.jjm;
                int n4 = 9;
                if (this.jaO.rK().getGUID().equals(ivt2.dZh)) {
                    n4 = 10;
                }
                but but2 = new but(n4);
                but2.cRI = this.jaO.rK().getGUID();
                but2.cRJ = ivt2.dZf;
                but2.cRK = object;
                but2.cRL = ivt2.dZh;
                but2.cRM = ivt2.dZi;
                but2.cRN = lm3;
                gkl2 = but2;
                cb2 = new lyc();
                break;
            }
            default: {
                dkh.c(5, "SFTransactionSessionManager", "startTransactionSession() Invalid operationtype provided: " + ivt2.FO);
                return;
            }
        }
        gkl2.hqw = this.MessageDelegator.DT();
        gkl2.ada = this.GUID;
        gkl2.hqx = this.jaO.rK().aKg().br();
        object = new cwv();
        ((cwv)object).hQ = this.bHX();
        ((cwv)object).efv = sFGUID;
        ((cwv)object).bu = ivt2.ac();
        ((cwv)object).efw = gkl2;
        ((cwv)object).efx = cb2;
        this.jaP.put(((cwv)object).hQ, object);
        cb2.setGUID(this.MessageDelegator.DT());
        cb2.a(this);
        cb2.a((cwv)object);
        this.MessageDelegator.a(cb2);
    }

    private cwv kf(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (cwv cwv2 : this.jaP.values()) {
            if (!cwv2.efw.hqw.equals(sFGUID)) continue;
            return cwv2;
        }
        return null;
    }

    private int bHX() {
        return this.aPE++;
    }

    private void a(irc irc2) {
        if (irc2.efw == null) {
            dkh.c(5, "SFTransactionInfoAssembler", "handleTransactionResponse() Info is null.");
            return;
        }
        cwv cwv2 = this.kf(irc2.efw.hqw);
        if (cwv2 == null) {
            dkh.c(5, "SFTransactionSessionManager", "handleTransactionResponse() TransactionSession was not found.");
            dkh.c(5, "SFTransactionSessionManager", "handleTransactionResponse() " + irc2.efw);
            return;
        }
        assert (cwv2.efv != null);
        assert (cwv2.efw != null);
        assert (cwv2.efx != null);
        cb cb2 = cwv2.efx;
        SFMessageBase sFMessageBase = cb2.a(irc2.aXH);
        if (sFMessageBase == null) {
            dkh.c(5, "SFTransactionSessionManager", "handleTransactionResponse() ResponseMessage is null.");
            dkh.c(5, "SFTransactionSessionManager", "handleTransactionResponse() InfoAssembler: " + cb2.getClass().getName());
        } else {
            this.MessageDelegator.w(sFMessageBase);
        }
        this.MessageDelegator.bv(cb2.getGUID());
        this.jaP.remove(cwv2.hQ);
        this.MessageDelegator.gA(irc2.efw.hqw);
    }

    private void b(gkl gkl2) {
        assert (gkl2 != null);
        jef jef2 = (jef)this.MessageDelegator.a(11265, this.GUID, bvd.cZk);
        jef2.cFw = gkl2;
        this.MessageDelegator.d(jef2);
    }
}

