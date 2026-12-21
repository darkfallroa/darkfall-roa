// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class drk
extends cgf {
    private dri yzk = null;
    private Map yzl = ner.rzk();
    private int ohn = 1;

    public drk(dri dri2) {
        this.yzk = dri2;
    }

    public dri jmw() {
        return this.yzk;
    }

    @Override
    public void cleanUp() {
        if (this.yzl.isEmpty()) {
            return;
        }
        nhv.aav(5, "SFTransactionSessionManager", "cleanUp() TransactionSessionMap is not empty for " + String.valueOf(this.GUID));
        for (drj drj2 : this.yzl.values()) {
            nhv.aav(5, "SFTransactionSessionManager", "cleanUp() " + String.valueOf(drj2));
        }
    }

    public void aaa(dsw dsw2) {
        assert (this.yzk != null);
        assert (dsw2 != null);
        assert (dsw2.jnk() != null);
        this.aaa(dsw2.jnk().yzi);
    }

    public void aab(dsw dsw2) {
        assert (this.yzk != null);
        assert (dsw2 != null);
        assert (dsw2.jnk() != null);
        SFMessageBase sFMessageBase = dsw2.aso(false);
        if (sFMessageBase == null) {
            nhv.aav(5, "SFTransactionSessionManager", "notifyInfoAssemblerFailed() ResponseMessage is null.");
            nhv.aav(5, "SFTransactionSessionManager", "notifyInfoAssemblerFailed() InfoAssembler: " + dsw2.getClass().getName());
        } else {
            this.MessageDelegator.abd(sFMessageBase);
        }
        dsw2.jnl();
        this.MessageDelegator.aoi(dsw2.getGUID());
        this.yzl.remove(dsw2.jnk().hjo);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11266: {
                this.aaa((hdk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(SFGUID sFGUID, fun fun2) {
        Object object;
        if (sFGUID == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() RequestorClientGUID is null.");
            return;
        }
        if (fun2 == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        assert (fun2.nvw != null);
        Object object2 = null;
        dsw dsw2 = null;
        switch (fun2.yzq) {
            case 1: {
                object = new drp();
                ((drp)object).yzs = this.yzk.fgb().fmd().getResourceType();
                ((drp)object).odg = fun2.nvw;
                ((drp)object).gpb = fun2.nvw;
                ((drp)object).ork = fun2.ork;
                ((drp)object).yzx = fun2.yzx;
                ((drp)object).yzy = fun2.aigq;
                object2 = object;
                dsw2 = new dsj();
                break;
            }
            case 2: {
                object = new drs();
                ((drs)object).yzs = this.yzk.fgb().fmd().getResourceType();
                ((drs)object).odg = fun2.nvw;
                ((drs)object).gpb = fun2.nvw;
                ((drs)object).ork = fun2.ork;
                ((drs)object).zah = fun2.zah;
                ((drs)object).yzx = fun2.yzx;
                ((drs)object).yzy = fun2.aigq;
                object2 = object;
                dsw2 = new dsn();
                break;
            }
            case 3: {
                assert (fun2.ili != null);
                object = new dsf();
                ((dsf)object).GUID = fun2.ili;
                ((dsf)object).ResourceType = fun2.gdu;
                ((dsf)object).gjm = fun2.aigp;
                ((dsf)object).gpi = fun2.aigq * (float)fun2.aigp;
                assert (this.yzk.fgb() instanceof ceg);
                ceg ceg2 = (ceg)this.yzk.fgb();
                ccq ccq2 = ceg2.fqm();
                dsd dsd2 = new dsd();
                dsd2.GUID = ccq2.getGUID();
                drv drv2 = new drv();
                drv2.yzs = this.yzk.fgb().fmd().getResourceType();
                drv2.zaj = this.yzk.fgb().getGUID();
                drv2.zak = this.yzk.fgb().getGUID();
                drv2.zaq = object;
                drv2.zar = dsd2;
                drv2.zam = fun2.nvw;
                drv2.zan = fun2.nvw;
                object2 = drv2;
                dsw2 = new dsq();
                break;
            }
            default: {
                nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() Invalid transactiontype provided: " + fun2.yzq);
                return;
            }
        }
        ((drn)object2).yzr = this.MessageDelegator.kbu();
        ((drn)object2).afs = this.GUID;
        object = new drj();
        ((drj)object).hjo = this.jmx();
        ((drj)object).yzh = sFGUID;
        ((drj)object).nhn = fun2.hqo();
        ((drj)object).yzi = object2;
        ((drj)object).yzj = dsw2;
        this.yzl.put(((drj)object).hjo, object);
        dsw2.setGUID(this.MessageDelegator.kbu());
        dsw2.aaa(this);
        dsw2.aaa((drj)object);
        this.MessageDelegator.aaa(dsw2);
    }

    public void aaa(SFGUID sFGUID, fvb fvb2) {
        if (sFGUID == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() RequestorClientGUID is null.");
            return;
        }
        if (fvb2 == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        assert (fvb2.ili != null);
        assert (fvb2.ork >= 0);
        dsi dsi2 = new dsi();
        dsi2.GUID = fvb2.ili;
        dsi2.ork = fvb2.ork;
        drr drr2 = new drr();
        drr2.yzt = this.yzk.fgb().fmd().getResourceType();
        drr2.odg = this.yzk.fgb().getGUID();
        drr2.zag = dsi2;
        dsm dsm2 = new dsm();
        drr2.yzr = this.MessageDelegator.kbu();
        drr2.afs = this.GUID;
        drr2.yzs = this.yzk.fgb().fmd().getResourceType();
        drj drj2 = new drj();
        drj2.hjo = this.jmx();
        drj2.yzh = sFGUID;
        drj2.nhn = fvb2.hqo();
        drj2.yzi = drr2;
        drj2.yzj = dsm2;
        this.yzl.put(drj2.hjo, drj2);
        dsm2.setGUID(this.MessageDelegator.kbu());
        dsm2.aaa(this);
        dsm2.aaa(drj2);
        this.MessageDelegator.aaa(dsm2);
    }

    public void aaa(SFGUID sFGUID, fus fus2) {
        if (sFGUID == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() requestorClientGUID is null.");
            return;
        }
        if (fus2 == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        Object var3_3 = null;
        Object var4_4 = null;
    }

    public void aaa(SFGUID sFGUID, fuv fuv2, boolean bl) {
        Object object;
        if (sFGUID == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() RequestorClientGUID is null.");
            return;
        }
        if (fuv2 == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        assert (fuv2.zbe != null);
        assert (fuv2.aigu != null);
        drm drm2 = null;
        dsl dsl2 = null;
        if (fuv2.aigv == null) {
            object = new drl();
            ((drl)object).fux = fuv2.aigu;
            drm drm3 = new drm();
            drm3.yzt = this.yzk.fgb().fmd().getResourceType();
            drm3.odg = this.yzk.fgb().getGUID();
            drm3.gpb = fuv2.zbe;
            drm3.yzo = object;
            drm3.dgh = fuv2.dgh;
            drm3.yzp = !bl;
            drm2 = drm3;
            dsl2 = new dsl();
        }
        if (drm2 == null) {
            return;
        }
        drm2.yzr = this.MessageDelegator.kbu();
        drm2.afs = this.GUID;
        drm2.yzs = this.yzk.fgb().fmd().getResourceType();
        object = new drj();
        ((drj)object).hjo = this.jmx();
        ((drj)object).yzh = sFGUID;
        ((drj)object).nhn = fuv2.hqo();
        ((drj)object).yzi = drm2;
        ((drj)object).yzj = dsl2;
        this.yzl.put(((drj)object).hjo, object);
        dsl2.setGUID(this.MessageDelegator.kbu());
        dsl2.aaa(this);
        dsl2.aaa((drj)object);
        this.MessageDelegator.aaa(dsl2);
    }

    public void aaa(SFGUID sFGUID, fvw fvw2, boolean bl) {
        Object object;
        if (sFGUID == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() RequestorClientGUID is null.");
            return;
        }
        if (fvw2 == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        assert (fvw2.zbe != null);
        assert (fvw2.ahxo != null);
        drn drn2 = null;
        dsw dsw2 = null;
        if (fvw2.aigv == null) {
            object = new dsd();
            ((dsd)object).GUID = fvw2.ahxo;
            dru dru2 = new dru();
            dru2.yzt = this.yzk.fgb().fmd().getResourceType();
            dru2.odg = this.yzk.fgb().getGUID();
            dru2.gpb = fvw2.zbe;
            dru2.zap = object;
            dru2.dgh = fvw2.dgh;
            dru2.yzp = !bl;
            drn2 = dru2;
            dsw2 = new dsp();
        } else if (this.yzk.fgb().getGUID().equals(fvw2.aigv)) {
            assert (fvw2.zbf != null);
            object = new dsi();
            ((dsi)object).GUID = fvw2.ahxo;
            ((dsi)object).ork = fvw2.ork;
            dsc dsc2 = new dsc();
            dsc2.yzt = this.yzk.fgb().fmd().getResourceType();
            dsc2.odg = this.yzk.fgb().getGUID();
            dsc2.zbe = fvw2.zbe;
            dsc2.zag = object;
            dsc2.zbf = fvw2.zbf;
            cec cec2 = (cec)this.yzk.fgb();
            cdi cdi2 = cec2.ase(fvw2.ahxo);
            ((dsi)object).gdu = cdi2.getResourceType();
            ((dsi)object).orh = cdi2.fnm();
            dsc2.zbd = cdi2.fnz();
            if (fvw2.aihx != null) {
                dsc2.zbf = fvw2.aihx;
                ccu ccu2 = cec2.fmi().frc();
                if (ccu2 != null && dsc2.zbf.equals(ccu2.getGUID())) {
                    dsc2.zbd = false;
                }
            }
            drn2 = dsc2;
            dsw2 = new dsy();
        } else {
            assert (fvw2.zbf != null);
            object = new dsi();
            ((dsi)object).GUID = fvw2.ahxo;
            ((dsi)object).ork = fvw2.ork;
            dsb dsb2 = new dsb();
            dsb2.zaj = this.yzk.fgb().getGUID();
            dsb2.zak = fvw2.zbe;
            dsb2.zbc = object;
            dsb2.zam = fvw2.aigv;
            dsb2.zan = fvw2.zbf;
            cec cec3 = (cec)this.yzk.fgb();
            cdi cdi3 = cec3.ase(fvw2.ahxo);
            ((dsi)object).zbj = cdi3.fqo().fsc();
            ((dsi)object).zbk = cdi3.fqo().fsd();
            ((dsi)object).gdu = cdi3.getResourceType();
            if (fvw2.aihx != null) {
                dsb2.zan = fvw2.aihx;
                dsb2.zbd = cdi3.fnz();
            }
            drn2 = dsb2;
            dsw2 = new dsx();
        }
        drn2.yzr = this.MessageDelegator.kbu();
        drn2.afs = this.GUID;
        drn2.yzs = this.yzk.fgb().fmd().getResourceType();
        object = new drj();
        ((drj)object).hjo = this.jmx();
        ((drj)object).yzh = sFGUID;
        ((drj)object).nhn = fvw2.hqo();
        ((drj)object).yzi = drn2;
        ((drj)object).yzj = dsw2;
        this.yzl.put(((drj)object).hjo, object);
        dsw2.setGUID(this.MessageDelegator.kbu());
        dsw2.aaa(this);
        dsw2.aaa((drj)object);
        this.MessageDelegator.aaa(dsw2);
    }

    public void aaa(SFGUID sFGUID, fwb fwb2) {
        Object object;
        if (sFGUID == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() RequestorClientGUID is null.");
            return;
        }
        if (fwb2 == null) {
            nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() Message is null.");
            return;
        }
        assert (fwb2.zbe != null);
        assert (fwb2.ahxo != null);
        drn drn2 = null;
        dsw dsw2 = null;
        switch (fwb2.rjq) {
            case 32: {
                object = new drl();
                ((drl)object).fux = fwb2.aiin;
                dsd dsd2 = new dsd();
                dsd2.GUID = fwb2.aiip;
                drq drq2 = new drq();
                drq2.zaa = this.yzk.fgb().getGUID();
                drq2.zab = fwb2.zbe;
                drq2.zac = object;
                drq2.zad = fwb2.aigv;
                drq2.zae = fwb2.zbf;
                drq2.zaf = dsd2;
                drn2 = drq2;
                dsw2 = new dsk();
                break;
            }
            case 1: {
                object = new dsd();
                ((dsd)object).GUID = fwb2.ahxo;
                dsd dsd3 = new dsd();
                dsd3.GUID = fwb2.aiip;
                int n = 3;
                if (this.yzk.fgb().getGUID().equals(fwb2.aigv)) {
                    n = 4;
                }
                drt drt2 = new drt(n);
                drt2.zaj = this.yzk.fgb().getGUID();
                drt2.zak = fwb2.zbe;
                drt2.zal = object;
                drt2.zam = fwb2.aigv;
                drt2.zan = fwb2.zbf;
                drt2.zao = dsd3;
                drn2 = drt2;
                dsw2 = new dso();
                break;
            }
            case 64: {
                object = (cec)this.yzk.fgb();
                cdi cdi2 = ((cec)object).ase(fwb2.ahxo);
                dsh dsh2 = new dsh();
                dsh2.GUID = fwb2.ahxo;
                dsh2.zbh = fwb2.aiio;
                dsh2.zbi = fwb2.zbi;
                dsh2.ork = fwb2.ork;
                dsh2.gdu = cdi2.getResourceType();
                int n = 17;
                drz drz2 = new drz(n);
                drz2.zaj = this.yzk.fgb().getGUID();
                drz2.zak = fwb2.zbe;
                drz2.zat = dsh2;
                drz2.zam = fwb2.aigv;
                drz2.zan = fwb2.zbf;
                drz2.zau = this.MessageDelegator.kbu();
                dsh2.zbj = cdi2.fqo().fsc();
                dsh2.zbk = cdi2.fqo().fsd();
                if (fwb2.aiiq != null) {
                    drz2.zan = fwb2.aiiq;
                    drz2.zav = false;
                }
                drn2 = drz2;
                dsw2 = new dst();
                break;
            }
            case 2: {
                object = (cec)this.yzk.fgb();
                cdi cdi3 = ((cec)object).ase(fwb2.ahxo);
                dsh dsh3 = new dsh();
                dsh3.GUID = fwb2.ahxo;
                dsh3.zbh = fwb2.aiio;
                dsh3.zbi = fwb2.zbi;
                dsh3.ork = fwb2.ork;
                dsh3.gdu = cdi3.getResourceType();
                int n = 7;
                if (this.yzk.fgb().getGUID().equals(fwb2.aigv)) {
                    n = 11;
                }
                drw drw2 = new drw(n);
                drw2.zaj = this.yzk.fgb().getGUID();
                drw2.zak = fwb2.zbe;
                drw2.zat = dsh3;
                drw2.zam = fwb2.aigv;
                drw2.zan = fwb2.zbf;
                drw2.zau = this.MessageDelegator.kbu();
                dsh3.zbj = cdi3.fqo().fsc();
                dsh3.zbk = cdi3.fqo().fsd();
                if (fwb2.aiiq != null) {
                    drw2.zan = fwb2.aiiq;
                    drw2.zav = drk.aab(cdi3, fwb2.zbe, fwb2.aiiq);
                }
                drn2 = drw2;
                dsw2 = new dsv();
                break;
            }
            case 16: {
                drn2 = this.aab(fwb2);
                dsw2 = new dss();
                break;
            }
            case 4: {
                object = new dsg();
                ((dsg)object).GUID = fwb2.ahxo;
                ((dsg)object).zbh = fwb2.aiio;
                ((dsg)object).zbi = fwb2.zbi;
                drx drx2 = new drx();
                drx2.yzt = this.yzk.fgb().fmd().getResourceType();
                drx2.odg = this.yzk.fgb().getGUID();
                drx2.gpb = fwb2.zbe;
                drx2.zay = object;
                drx2.dgh = fwb2.dgh;
                drn2 = drx2;
                dsw2 = new dsr();
                break;
            }
            case 8: {
                object = new dsg();
                ((dsg)object).GUID = fwb2.ahxo;
                ((dsg)object).zbh = fwb2.aiio;
                ((dsg)object).zbi = fwb2.zbi;
                dsd dsd4 = new dsd();
                dsd4.GUID = fwb2.aiip;
                int n = 9;
                if (this.yzk.fgb().getGUID().equals(fwb2.aigv)) {
                    n = 10;
                }
                dsa dsa2 = new dsa(n);
                dsa2.zaj = this.yzk.fgb().getGUID();
                dsa2.zak = fwb2.zbe;
                dsa2.zbb = object;
                dsa2.zam = fwb2.aigv;
                dsa2.zan = fwb2.zbf;
                dsa2.zao = dsd4;
                drn2 = dsa2;
                dsw2 = new dsu();
                break;
            }
            default: {
                nhv.aav(5, "SFTransactionSessionManager", "startTransactionSession() Invalid operationtype provided: " + fwb2.rjq);
                return;
            }
        }
        drn2.yzr = this.MessageDelegator.kbu();
        drn2.afs = this.GUID;
        drn2.yzs = this.yzk.fgb().fmd().getResourceType();
        object = new drj();
        ((drj)object).hjo = this.jmx();
        ((drj)object).yzh = sFGUID;
        ((drj)object).nhn = fwb2.hqo();
        ((drj)object).yzi = drn2;
        ((drj)object).yzj = dsw2;
        this.yzl.put(((drj)object).hjo, object);
        dsw2.setGUID(this.MessageDelegator.kbu());
        dsw2.aaa(this);
        dsw2.aaa((drj)object);
        this.MessageDelegator.aaa(dsw2);
    }

    static boolean aab(cdi cdi2, SFGUID sFGUID, SFGUID sFGUID2) {
        return cdi2.fnz() && !sFGUID2.equals(sFGUID);
    }

    private drn aab(fwb fwb2) {
        cec cec2 = (cec)this.yzk.fgb();
        cdi cdi2 = cec2.ase(fwb2.ahxo);
        dsh dsh2 = new dsh();
        dsh2.GUID = fwb2.ahxo;
        dsh2.zbh = fwb2.aiio;
        dsh2.zbi = fwb2.zbi;
        dsh2.ork = fwb2.ork;
        dsh2.gdu = cdi2.getResourceType();
        dry dry2 = new dry();
        dry2.zaj = this.yzk.fgb().getGUID();
        dry2.zak = fwb2.zbe;
        dry2.zat = dsh2;
        dry2.zam = fwb2.aigv;
        dry2.zan = fwb2.zbf;
        dry2.zau = this.MessageDelegator.kbu();
        dry2.yzt = dsh2.gdu;
        dry2.zba = this.yzk.getGUID();
        dsh2.zbj = cdi2.fqo().fsc();
        dsh2.zbk = cdi2.fqo().fsd();
        if (fwb2.aiiq != null) {
            dry2.zan = fwb2.aiiq;
        }
        return dry2;
    }

    private void aab(SFGUID sFGUID, fwb fwb2) {
        for (SFGUID sFGUID2 : fwb2.aiin) {
            drt drt2 = null;
            dso dso2 = null;
            dsd dsd2 = new dsd();
            dsd2.GUID = sFGUID2;
            dsd dsd3 = new dsd();
            dsd3.GUID = fwb2.aiip;
            int n = 3;
            if (this.yzk.fgb().getGUID().equals(fwb2.aigv)) {
                n = 4;
            }
            drt drt3 = new drt(n);
            drt3.zaj = this.yzk.fgb().getGUID();
            drt3.zak = fwb2.zbe;
            drt3.zal = dsd2;
            drt3.zam = fwb2.aigv;
            drt3.zan = fwb2.zbf;
            drt3.zao = dsd3;
            drt2 = drt3;
            dso2 = new dso();
            drt2.yzr = this.MessageDelegator.kbu();
            drt2.afs = this.GUID;
            drt2.yzs = this.yzk.fgb().fmd().getResourceType();
            drj drj2 = new drj();
            drj2.hjo = this.jmx();
            drj2.yzh = sFGUID;
            drj2.nhn = fwb2.hqo();
            drj2.yzi = drt2;
            drj2.yzj = dso2;
            this.yzl.put(drj2.hjo, drj2);
            dso2.setGUID(this.MessageDelegator.kbu());
            dso2.aaa(this);
            dso2.aaa(drj2);
            this.MessageDelegator.aaa(dso2);
        }
    }

    private drj bct(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (drj drj2 : this.yzl.values()) {
            if (!drj2.yzi.yzr.equals(sFGUID)) continue;
            return drj2;
        }
        return null;
    }

    private int jmx() {
        return this.ohn++;
    }

    private void aaa(hdk hdk2) {
        if (hdk2.yzi == null) {
            nhv.aav(5, "SFTransactionInfoAssembler", "handleTransactionResponse() Info is null.");
            return;
        }
        drj drj2 = this.bct(hdk2.yzi.yzr);
        if (drj2 == null) {
            nhv.aav(5, "SFTransactionSessionManager", "handleTransactionResponse() TransactionSession was not found.");
            nhv.aav(5, "SFTransactionSessionManager", "handleTransactionResponse() " + String.valueOf(hdk2.yzi));
            return;
        }
        assert (drj2.yzh != null);
        assert (drj2.yzi != null);
        assert (drj2.yzj != null);
        dsw dsw2 = drj2.yzj;
        SFMessageBase sFMessageBase = dsw2.aso(hdk2.aigr);
        if (sFMessageBase == null) {
            nhv.aav(5, "SFTransactionSessionManager", "handleTransactionResponse() ResponseMessage is null.");
            nhv.aav(5, "SFTransactionSessionManager", "handleTransactionResponse() InfoAssembler: " + dsw2.getClass().getName());
        } else {
            this.MessageDelegator.abd(sFMessageBase);
        }
        this.MessageDelegator.aoi(dsw2.getGUID());
        this.yzl.remove(drj2.hjo);
        this.MessageDelegator.bel(hdk2.yzi.yzr);
    }

    private void aaa(drn drn2) {
        assert (drn2 != null);
        hdj hdj2 = (hdj)this.MessageDelegator.aap(11265, this.GUID, net.bpgi);
        hdj2.zfc = drn2;
        this.MessageDelegator.abc(hdj2);
    }
}

