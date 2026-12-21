// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lob
extends esw
implements lct {
    private final boolean bX = false;
    private Map loR = kvs.cgz();
    private Map loS = kvs.cgz();
    private int jV = 1;
    private Map loT = kvs.cgz();
    private Map loU = kvs.cgz();
    private SFGUID loV = null;
    private SFGUID dAO;
    private final int loW = 120;
    private boolean loX = false;
    private double loY = 0.0;
    private int loZ = 0;
    private int lpa = 0;
    private int lpb = 0;
    private int lpc = 500;
    private boolean lpd = false;
    private erm lpe = null;
    private fzs lpf = null;
    private boolean lpg = false;
    private boolean lph;
    private boolean lpi;
    private int lpj = 0;
    private final int lpk = 28;
    private static final boolean lpl = false;
    public static boolean lpm;
    private List lpn = kvs.cgy();

    public lob() {
        this.setGUID(bvd.cZo);
        if (hip.bqD() || hip.bqE()) {
            this.lpd = true;
        }
        if (hip.bqz()) {
            hip.idZ = null;
        }
    }

    @Override
    public void initialize() {
        assert (hip.idX) : "Dynamic loading must be set!";
        this.cox();
        this.a(SFObject$States.INITIALIZED);
        super.initialize();
    }

    private void cox() {
        this.lpe = new erm();
        this.MessageDelegator.a(this.lpe);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (lpm) {
            if (this.lpe.isEnabled()) {
                this.lpe.disable();
            } else {
                this.lpe.enable();
            }
            lpm = false;
        }
        if (!this.lpg) {
            if (hip.bqy()) {
                if (hip.idE == 4 || hip.idE == 5 || hip.idE == 6) {
                    this.c((fzs)krb.iYS.get(hip.idZ));
                    this.lpg = true;
                }
            } else if (hip.bqz() || hip.bqA()) {
                this.ph(true);
                this.lpg = true;
            }
        }
        if (this.CurrentObjectState == SFObject$States.RUNNING) {
            if (this.lph) {
                if (sFGameTime.TotalTime < this.loY) {
                    return;
                }
                if (this.lpe.isEnabled()) {
                    this.lpe.disable();
                }
                this.lph = false;
            }
            if (this.loX) {
                // empty if block
            }
        } else if (this.CurrentObjectState == SFObject$States.INITIALIZED) {
            this.a(SFObject$States.READY);
        } else if (this.CurrentObjectState == SFObject$States.READY) {
            this.a(SFObject$States.RUNNING);
        }
    }

    private void coy() {
        assert (this.loV != null);
        lgw lgw2 = (lgw)this.MessageDelegator.a(3843, this.GUID, this.loV);
        lgw2.ni(true);
        lgw2.FA(this.loZ);
        lgw2.FB(this.lpa);
        this.MessageDelegator.w(lgw2);
        this.loV = null;
        hip.idf = true;
    }

    private final void a(SFObject$States sFObject$States) {
        if (sFObject$States == null) {
            assert (false);
            return;
        }
        switch (sFObject$States) {
            case UNINITIALIZED: {
                return;
            }
            case INITIALIZED: {
                break;
            }
            case READY: {
                break;
            }
            case RUNNING: {
                break;
            }
            case PREPARE_FOR_CLEANUP: {
                this.ScheduledForRemoval = true;
                break;
            }
            case CLEANUP: {
                break;
            }
            default: {
                assert (false) : "Unknown state type!";
                break;
            }
        }
        this.CurrentObjectState = sFObject$States;
    }

    private void ph(boolean bl2) {
        ela ela2 = (ela)this.MessageDelegator.ef(522);
        ela2.gg(this.GUID);
        ela2.i(this.GUID);
        ela2.a(this.MessageDelegator.DT());
        if (bl2) {
            ela2.qC(1);
        } else {
            ela2.qC(2);
        }
        this.MessageDelegator.a(ela2);
    }

    private void c(fzs fzs2) {
        if (fzs2 == null) {
            assert (false);
            return;
        }
        if (fzs2.aZM() == null) {
            return;
        }
        List list = fzs2.aZL();
        if (list == null) {
            assert (false);
            return;
        }
        if (hip.bqz() || hip.bqA()) {
            this.lpe.enable();
        }
        for (kic kic2 : list) {
            if (kic2 == null) continue;
            kkc kkc2 = (kkc)this.MessageDelegator.eh(16);
            kkc2.fG(kic2.cbi());
            kkc2.i(this.GUID);
            kkc2.aH(this.lpd);
            this.MessageDelegator.a(kkc2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13059: {
                this.b((ecw)sFMessageBase);
                break;
            }
            case 3842: {
                this.a((hao)sFMessageBase);
                break;
            }
            case 3844: {
                this.a((ilf)sFMessageBase);
                break;
            }
            case 3845: {
                this.a((due)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(due due2) {
        if (!hip.bqy() || !hip.ieb) {
            assert (false) : "loadDyanmicObjectsFromMessage is only supported on AI nodes.";
            return;
        }
        fzs fzs2 = (fzs)krb.iYS.get(hip.idZ);
        if (fzs2 == null) {
            assert (false);
            return;
        }
        if (fzs2.aZM() == null) {
            return;
        }
        List list = fzs2.aZL();
        if (list == null) {
            assert (false);
            return;
        }
        for (kic kic2 : list) {
            if (kic2 == null || !hip.bqy()) continue;
            this.q(kic2.cbj());
        }
    }

    private void a(ilf ilf2) {
        Map map2 = (Map)((HashMap)this.loR).clone();
        Set set = map2.keySet();
        for (SFGUID sFGUID : set) {
            this.mS(sFGUID);
        }
    }

    private void a(hao hao2) {
        assert (hao2.aZM() != null) : "ZoneName is null!";
        fzs fzs2 = (fzs)krb.iYS.get(hao2.aZM());
        if (fzs2 == null) {
            String string = "Zone [" + hao2.aZM() + "] not found in ZoneMap. Missing config for zone [" + hao2.aZM() + "] in 'zones.xml' file probably!";
            assert (false) : string;
            return;
        }
        if (fzs2.isLoaded()) {
            this.loV = hao2.cC();
            this.e(true, false);
            if (hip.bqz() || hip.bqA()) {
                this.lpe.enable();
            }
            return;
        }
        for (fzs fzs3 : krb.iYS.values()) {
            if (!fzs3.isLoaded()) continue;
            this.d(fzs3);
        }
        this.lpf = fzs2;
        this.lpf.z(true);
        this.c(this.lpf);
        this.loV = hao2.cC();
        this.e(true, false);
    }

    private void e(boolean bl2, boolean bl3) {
        int n2 = 1;
        if (this.dAO == null) {
            if (bl3) {
                return;
            }
            this.dAO = this.MessageDelegator.DT();
        } else {
            if (!bl3) assert (false) : "Can't add when sensor isn't null!";
            n2 = 2;
        }
        pd pd2 = (pd)this.MessageDelegator.ef(524);
        pd2.bH(n2);
        pd2.i(this.GUID);
        pd2.setPosition(new SFVector3());
        pd2.setRadius(100.0f);
        pd2.a(this.dAO);
        pd2.b(false);
        pd2.W(bl2);
        this.MessageDelegator.a(pd2);
        if (n2 == 2) {
            this.dAO = null;
        }
    }

    private void d(fzs fzs2) {
        if (!fzs2.isLoaded()) {
            assert (false);
            return;
        }
        List list = fzs2.aZL();
        for (kic kic2 : list) {
            dia dia2 = (dia)this.MessageDelegator.ef(1036);
            dia2.nV(1);
            dia2.c(SFGUID.DUMMY_GUID);
            dia2.fG(kic2.cbi());
            dia2.i(this.GUID);
            this.MessageDelegator.a(dia2);
            SFGUID sFGUID = (SFGUID)this.loU.get(kic2.cbj());
            if (sFGUID == null) continue;
            this.mS(sFGUID);
        }
        fzs2.z(false);
        fzs2.jS(false);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 521: {
                this.a((im)sFResponseBase);
                break;
            }
            case 524: {
                this.a((jna)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void a(jna jna2) {
        if (jna2.bSv()) {
            if (jna2.bSw() == 0 && jna2.aoT() == 0) {
                return;
            }
            if (!this.loX) {
                this.loX = true;
                this.lph = true;
                this.loY = this.MessageDelegator.yx().TotalTime + 120.0;
                this.loZ = jna2.bSw();
                this.lpa = jna2.aoT();
                if (this.lpf != null) {
                    this.lpf.jS(true);
                    this.lpf = null;
                }
                this.coy();
                this.e(true, true);
                this.loX = false;
                this.loZ = 0;
                this.lpb = 0;
                this.coz();
            } else {
                this.loZ = jna2.bSw();
                this.lpa = jna2.aoT();
            }
        } else if (this.loX && this.lpb != this.lpc) {
            this.loX = false;
            this.loY = this.MessageDelegator.yx().TotalTime + 120.0;
        }
    }

    private void a(im im2) {
        SFGUID sFGUID = im2.Jr();
        if (im2.isLoaded()) {
            this.mP(sFGUID);
        } else {
            this.mS(sFGUID);
        }
    }

    private void b(ecw ecw2) {
        SFGUID sFGUID = this.O(ecw2);
        if (sFGUID == null) {
            assert (false);
            return;
        }
        List list = (List)this.loR.get(sFGUID);
        if (list == null) {
            list = kvs.cgy();
            this.loR.put(sFGUID, list);
        }
        list.add(ecw2.kl);
    }

    private SFGUID O(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof hbm) {
            Integer n2 = new Integer(((hbm)((Object)sFMessageBase)).ac());
            SFGUID sFGUID = (SFGUID)this.loT.remove(n2);
            if (sFGUID == null) {
                assert (false);
                return null;
            }
            return sFGUID;
        }
        return null;
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            case 8: {
                this.a((csa)sFResourceResponseBase);
                break;
            }
            case 6: {
                this.a((ll)sFResourceResponseBase);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    private void a(ll ll2) {
        if (ll2.getResult() != 0) {
            dkh.c(5, this.getClass().getName(), "handleResourceAudioAssembleResponse() : error assembling audio resource " + ll2.aj());
        }
    }

    private void a(csa csa2) {
        if (csa2.getResult() != 0) assert (false);
    }

    public String rS(String string) {
        String string2;
        String string3 = string;
        int n2 = string3.lastIndexOf(46);
        if (n2 != -1) {
            string3 = string3.substring(0, n2);
        }
        if ((string3 = string3.toLowerCase()).endsWith(string2 = "_empty")) {
            string3 = string3.substring(0, string3.indexOf(string2));
        }
        string3 = string3 + ".lvl";
        return string3;
    }

    private void mP(SFGUID sFGUID) {
        int n2 = sFGUID.getObjectSpaceGUID();
        if (this.loU.containsKey(n2)) {
            return;
        }
        this.mR(sFGUID);
        this.q(n2);
        this.m(n2);
        this.n(n2);
        this.o(n2);
        this.p(n2);
        this.l(n2);
        this.mQ(sFGUID);
        this.loU.put(n2, sFGUID);
    }

    private void l(Integer n2) {
        if (!hip.bqA()) {
            return;
        }
    }

    private void m(Integer n2) {
        if (!hip.bqA()) {
            return;
        }
        List list = (List)krb.kHT.get(n2);
        if (list == null || list.isEmpty()) {
            return;
        }
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            ckm ckm2 = (ckm)list.get(i2);
            this.a((git)ckm2);
        }
    }

    private void n(Integer n2) {
        if (!hip.bqA()) {
            return;
        }
        List list = (List)krb.kHU.get(n2);
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = krb.kHU;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n2);
        if (list2 == null) {
            return;
        }
        for (ckm ckm2 : list2) {
            assert (ckm2 instanceof dzy);
            dzy dzy2 = (dzy)ckm2;
            SFGUID sFGUID = bvd.cWe;
            bzz bzz2 = (bzz)this.MessageDelegator.a(22275, this.GUID, sFGUID);
            bzz2.Filename = dzy2.getResourceName();
            bzz2.Name = dzy2.getName();
            bzz2.Position = dzy2.getPosition();
            bzz2.Rotation = dzy2.getRotation();
            this.MessageDelegator.w(bzz2);
        }
    }

    private void o(Integer n2) {
        if (!hip.bqA()) {
            return;
        }
        List list = (List)krb.kHV.get(n2);
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = krb.kHV;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n2);
        if (list2 == null) {
            return;
        }
        for (ckm ckm2 : list2) {
            assert (ckm2 instanceof bgt);
            bgt bgt2 = (bgt)ckm2;
            SFGUID sFGUID = bvd.cWe;
            jfo jfo2 = (jfo)this.MessageDelegator.a(22276, this.GUID, sFGUID);
            jfo2.Filename = bgt2.getResourceName();
            jfo2.Position = bgt2.getPosition();
            jfo2.Rotation = bgt2.getRotation();
            this.MessageDelegator.w(jfo2);
        }
    }

    private void p(Integer n2) {
        if (!hip.bqA()) {
            return;
        }
        List list = (List)krb.kHW.get(n2);
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = krb.kHW;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n2);
        if (list2 == null) {
            return;
        }
        for (ckm ckm2 : list2) {
            assert (ckm2 instanceof kjx);
            kjx kjx2 = (kjx)ckm2;
            SFGUID sFGUID = bvd.cWe;
            bz bz2 = (bz)this.MessageDelegator.a(22277, this.GUID, sFGUID);
            bz2.ResourceName = kjx2.ResourceName;
            bz2.Position = kjx2.Position;
            bz2.Rotation = kjx2.Rotation;
            bz2.da = kjx2.da;
            bz2.db = kjx2.db;
            bz2.dc = kjx2.dc;
            bz2.DisplayName = kjx2.DisplayName;
            this.MessageDelegator.w(bz2);
        }
    }

    private void mQ(SFGUID sFGUID) {
        if (!(hip.bqA() || hip.bqz() || hip.bqE())) {
            return;
        }
    }

    private void coz() {
        for (SFGUID sFGUID : this.lpn) {
            guv guv2 = this.MessageDelegator.aKm().bkz().bu(sFGUID);
            int n2 = sFGUID.getObjectSpaceGUID();
            List list = (List)krb.kHX.get(n2);
            if (list == null || list.isEmpty()) {
                return;
            }
            List list2 = (List)this.loS.get(n2);
            if (list2 == null) {
                list2 = kvs.cgy();
                this.loS.put(sFGUID, list2);
            }
            for (ckm ckm2 : list) {
                bia bia2 = (bia)ckm2;
                SFGUID sFGUID2 = this.MessageDelegator.DT();
                list2.add(sFGUID2);
                byn byn2 = new byn();
                byn2.i(this.GUID);
                byn2.kx(1);
                byn2.ky(2);
                byn2.aH(true);
                byn2.c(sFGUID2);
                byn2.bt(bia2.MY());
                byn2.dU(true);
                byn2.aJ(true);
                byn2.setMaxDistance(bia2.getMaxRadius());
                byn2.setMinDistance(bia2.MZ());
                byn2.setPosition(bia2.getPosition());
                byn2.setInsideConeAngle(bia2.MU());
                byn2.setOutsideConeAngle(bia2.MW());
                byn2.setConeOrientation(bia2.MV());
                byn2.setConeOutsideVolume(bia2.getConeOutsideVolume());
                byn2.setVelocity(new SFVector3(0.0f, 0.0f, 0.0f));
                byn2.setMode(0);
                byn2.setRollOffType(bia2.getRollOffType());
                this.MessageDelegator.a(byn2);
            }
        }
        this.lpn.clear();
    }

    private void mR(SFGUID sFGUID) {
        if (!(hip.bqA() || hip.bqz() || hip.bqE())) {
            return;
        }
        int n2 = sFGUID.getObjectSpaceGUID();
        List list = (List)krb.kHR.get(n2);
        if (list == null || list.isEmpty()) {
            return;
        }
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            ckm ckm2 = (ckm)list.get(i2);
            this.a(sFGUID, (kjv)ckm2);
        }
    }

    private void q(Integer n2) {
        if (hip.bqA() && !hip.ieb) {
            return;
        }
        if (!(hip.bqA() && hip.ieg || hip.bqy() && hip.ieb)) {
            return;
        }
        List list = (List)krb.kHS.get(n2);
        if (list == null || list.isEmpty()) {
            return;
        }
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            ckm ckm2 = (ckm)list.get(i2);
            this.a((dhi)ckm2);
        }
    }

    private void mS(SFGUID sFGUID) {
        Object object;
        Integer n2 = new Integer(sFGUID.getObjectSpaceGUID());
        if (!this.loU.containsKey(n2)) {
            return;
        }
        this.loU.remove(n2);
        List list = (List)this.loS.remove(n2);
        if (list != null) {
            object = list.iterator();
            while (object.hasNext()) {
                SFGUID sFGUID2 = (SFGUID)object.next();
                awh awh2 = (awh)this.MessageDelegator.ef(1287);
                awh2.gH(sFGUID2);
                awh2.gj(1);
                awh2.i(this.GUID);
                awh2.ey(false);
                this.MessageDelegator.a(awh2);
            }
        }
        if ((object = (List)this.loR.remove(sFGUID)) == null) {
            return;
        }
        int n3 = object.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            this.mT((SFGUID)object.get(i2));
        }
        object.clear();
    }

    private void mT(SFGUID sFGUID) {
        if (!hip.bqz() && !hip.bqA()) {
            return;
        }
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
        cvu2.kl = sFGUID;
        cvu2.eer = 1;
        this.MessageDelegator.w(cvu2);
    }

    private void a(SFGUID sFGUID, kjv kjv2) {
        int n2 = kjv2.es();
        SFVector3 sFVector3 = kjv2.getSourcePosition();
        SFVector3 sFVector32 = kjv2.getTargetPosition();
        if (n2 <= 0) {
            assert (false);
            return;
        }
        SFGUID sFGUID2 = null;
        sFGUID2 = bvd.cZb != null ? bvd.cZb : bvd.cZc;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID2);
        gmp2.setDuration(-2.0);
        gmp2.setTargetPosition(sFVector32);
        int n3 = 8;
        if (sFVector3 != null) {
            gmp2.setSourcePosition(sFVector3);
            n3 |= 2;
        }
        gmp2.wC(n3);
        gmp2.setSpecialEffectType(n2);
        gmp2.ku(true);
        this.e(sFGUID, gmp2);
        this.MessageDelegator.w(gmp2);
    }

    private void a(git git2) {
        lnk lnk2 = (lnk)this.MessageDelegator.a(20225, this.GUID, bvd.cWF);
        lnk2.rR(git2.bi());
        lnk2.setPosition(git2.getPosition());
        lnk2.setRotation(new jei(git2.getRotation()));
        lnk2.pa(true);
        this.MessageDelegator.w(lnk2);
    }

    private void a(dhi dhi2) {
        SFGUID sFGUID = lp.hR().aO(bvd.cVt.getObjectSpaceGUID()).DT();
        if (hip.bqA()) {
            sFGUID = lp.hR().i(7000, bvd.cVt.getObjectSpaceGUID()).DT();
            assert (sFGUID.getNodeID() == 7000);
            lp.hR().i(7000, sFGUID.getObjectSpaceGUID()).ho(sFGUID);
        } else {
            lp.hR().aO(sFGUID.getObjectSpaceGUID()).ho(sFGUID);
        }
        String string = "xml-files/object/spawnpoint/";
        iqx iqx2 = (iqx)this.MessageDelegator.a(11521, this.GUID, bvd.cUQ);
        iqx2.aL(string + dhi2.bi());
        iqx2.setPosition(dhi2.getPosition());
        iqx2.aH(sFGUID);
        iqx2.mo(false);
        iqx2.kr(false);
        iqx2.setServerObject(false);
        this.MessageDelegator.w(iqx2);
    }

    private void e(SFGUID sFGUID, SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof hbm) {
            ((hbm)((Object)sFMessageBase)).j(this.jV);
            this.loT.put(new Integer(this.jV), sFGUID);
            ++this.jV;
            if (this.jV == Integer.MAX_VALUE) {
                this.jV = 0;
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

