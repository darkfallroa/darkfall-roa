// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.objectspace;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.duel.SFDuelClient;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class SFSystemObjectSpace
extends dxg {
    protected SFSystemObjectSpace$States aaku;
    protected dxb jto;
    protected SFClientStateInfo yqf = SFClientStateInfo.kaj();
    private dxc qpw = null;
    protected SFGamelogicActionHandler aakv = null;
    protected abh aakw = null;
    protected cgk aakx = null;
    protected chu aaky = null;
    protected cha aakz = null;
    protected cgo aala = null;
    protected chf pbv = null;
    protected chi pbn = null;
    protected cht pbb = null;
    private final SFListItemTree aalb = SFGamelogicInfo.sby();
    private final SFListItemTree aalc = SFGamelogicInfo.sbz();
    private final Map aald = ner.rzk();
    private int nhn = 1;
    private final Map aale = ner.rzk();
    private final Map cguv = ner.rzk();
    private final Map cguw = ner.rzk();
    private final Map cgux = ner.rzk();
    private static volatile int cqng = 0;
    private static volatile int cqnh = 0;
    private static volatile long cqni = 0L;
    private static final Map cqnj = ner.rzk();
    private final Map aalf = ner.rzk();
    private final List aalg = ner.rzj();
    private final Map aalh = ner.rzk();
    private final List aali = ner.rzj();
    private boolean aalj = true;
    private nem cqnk = null;
    protected List aalk = ner.dwb(5);

    public static int xqz() {
        return cqng;
    }

    public static int xra() {
        return cqnh;
    }

    public static long xrb() {
        return cqni;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean fkm(int n) {
        Map map2 = cqnj;
        synchronized (map2) {
            for (Integer n2 : cqnj.values()) {
                if (n2 <= n) continue;
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static boolean fkn(int n) {
        Map map2 = cqnj;
        synchronized (map2) {
            return cqnj.containsKey(n);
        }
    }

    protected void xrc() {
        if (this.aalj) {
            return;
        }
        if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.saf()) {
            return;
        }
        nem nem2 = rep.wmq();
        if (this.cqnk != null && nem2.bopt.equals(this.cqnk.bopt) && nem2.bopu.equals(this.cqnk.bopu)) {
            return;
        }
        mkr mkr2 = (mkr)this.aae(3331);
        mkr2.blu(this.GUID);
        mkr2.ahm(this.GUID);
        mkr2.bltv = 128;
        mkr2.blty = nem2;
        this.aaa(mkr2);
        this.cqnk = nem2;
        nhv.aav(3, "SFSystemObjectSpace", "refreshWorldClampBox() world clamp now " + String.valueOf(nem2.bopt) + " -> " + String.valueOf(nem2.bopu));
    }

    public SFSystemObjectSpace(abh abh2) {
        this.aafq = 2;
        this.aaku = SFSystemObjectSpace$States.STATE_IDLE;
        this.aakw = abh2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.setActive(true);
        this.aaku = SFSystemObjectSpace$States.STATE_IDLE;
        if (SFDarkfallConfig.sah()) {
            SFGUID sFGUID = net.acu(net.bpbv, this.GUID.getNodeID());
            this.qpw = new dxc();
            this.qpw.setGUID(sFGUID);
        } else {
            assert (this.GUID.getNodeID() == net.bpbv.getNodeID()) : "GUID PROBLEMS!!!";
            this.qpw = new dxc();
            this.qpw.setGUID(net.bpbv);
        }
        this.aaa(this.qpw);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        Object object22;
        Object object3;
        super.doTick(sFGameTime);
        if (!this.aalf.isEmpty()) {
            object3 = this.aalf.values().iterator();
            while (object3.hasNext()) {
                object22 = (dxf)object3.next();
                assert (!((dxf)object22).aafo.isEmpty());
                object = (cjc)this.aic.aad(((dxf)object22).aafn);
                if (!((cjc)object).isReadyToRun()) continue;
                int n = ((dxf)object22).aafo.size();
                for (int i = 0; i < n; ++i) {
                    this.aaf((gze)((dxf)object22).aafo.get(i));
                }
                object3.remove();
            }
        }
        if (!this.aalg.isEmpty()) {
            object3 = this.aalg.iterator();
            while (object3.hasNext()) {
                object22 = (gep)object3.next();
                object = ((gep)object22).aakf;
                if (this.aic.beq(((SFGUID)object).getOSGUID()) == null) continue;
                object3.remove();
                ((SFMessageBase)object22).bfa(((SFGUID)object).getOSGUID());
                this.aic.abc((SFMessageBase)object22);
            }
        }
        if (!this.aali.isEmpty()) {
            for (Object object22 : this.aali) {
                this.aaa((dxa)object22);
            }
            this.aali.clear();
        }
        if (!this.aalh.isEmpty()) {
            this.kdj();
        }
        if (this.aalj) {
            if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah() || SFDarkfallConfig.saf()) {
                object3 = (mkr)this.aae(3331);
                ((mfr)object3).blu(this.GUID);
                ((mkn)object3).ahm(this.GUID);
                ((mkr)object3).bltv = 232;
                ((mkr)object3).bltx = true;
                ((mkr)object3).blty = rep.wmq();
                ((mkr)object3).blud = true;
                ((mkr)object3).bluc = true;
                if (SFDarkfallConfig.saf()) {
                    ((mkr)object3).bltv |= 0x800;
                    ((mkr)object3).bluf = 4;
                    ((mkr)object3).bltv |= 0x2000;
                    ((mkr)object3).bluh = 10;
                }
                this.aaa((mfr)object3);
                this.cqnk = ((mkr)object3).blty;
            }
            this.aalj = false;
        }
    }

    @Override
    public final boolean abi(SFMessageBase sFMessageBase) {
        if (sFMessageBase.ess().equals(this.GUID)) {
            this.receiveMessage(sFMessageBase);
            return true;
        }
        return super.abi(sFMessageBase);
    }

    @Override
    public SFMessageBase abm(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1028: {
                SFGUID sFGUID = net.bmt(this.jto.dgi);
                sFMessageBase.bfa(sFGUID);
                this.aic.abc(sFMessageBase);
                return null;
            }
        }
        return super.abm(sFMessageBase);
    }

    public void aaa(geq geq2) {
        switch (geq2.kor()) {
            case 12292: {
                gep gep2 = (gep)geq2;
                if (gep2.aakf == null) {
                    return;
                }
                if (gep2.aakf.getNodeID() != this.GUID.getNodeID()) {
                    return;
                }
                if (gep2.aakf.getOSGUID().equals(this.GUID)) {
                    super.abi(geq2);
                    break;
                }
                this.aalg.add(gep2);
                break;
            }
            case 12293: {
                gev gev2 = (gev)geq2;
                if (gev2.aakf == null) {
                    return;
                }
                if (gev2.aakf.getNodeID() != this.GUID.getNodeID()) {
                    return;
                }
                if (gev2.aakf.getOSGUID().equals(this.GUID)) {
                    super.abi(geq2);
                    break;
                }
                Object object = this.aalg.iterator();
                while (object.hasNext()) {
                    gep gep3 = (gep)object.next();
                    if (!gev2.aej().equals(gep3.aej()) || !gev2.aakf.equals(gep3.aakf)) continue;
                    object.remove();
                    return;
                }
                object = gev2.aakf.getOSGUID();
                if (this.aic.beq((SFGUID)object) != null) {
                    gev2.bfa((SFGUID)object);
                    this.aic.abc(gev2);
                    break;
                }
                assert (false);
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kov()) {
            case 12288: {
                this.aaa((geq)sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.kor()) {
            case 11527: {
                this.aab((fyh)sFMessageBase);
                break;
            }
            case 11033: {
                this.aaf((gze)sFMessageBase);
                break;
            }
            case 11051: {
                this.aaa((gyz)sFMessageBase);
                break;
            }
            default: {
                return;
            }
        }
    }

    protected final dpv kdh() {
        dpv dpv2 = new dpv();
        dpv2.aod(0.25f);
        dpv2.aoe(380.0f);
        dpv2.ccr(SFDarkfallConfig.bpja);
        dpv2.ccs(SFDarkfallConfig.bpjb);
        dpv2.aof((float)Math.toRadians(100.0) / 2.0f);
        dpv2.aab(new SFVector3(0.0f, 0.01f, 0.0f));
        dpv2.setActive(true);
        return dpv2;
    }

    protected final dpw kdi() {
        dpw dpw2 = new dpw();
        return dpw2;
    }

    protected final void aab(dxa dxa2) {
        assert (dxa2 != null);
        assert (dxa2.dny != null);
        if (this.aalh.containsKey(dxa2.dny)) {
            return;
        }
        this.aalh.put(dxa2.dny, dxa2);
    }

    private void kdj() {
        Iterator iterator = this.aalh.values().iterator();
        while (iterator.hasNext()) {
            dxa dxa2 = (dxa)iterator.next();
            if (dxa2.kai()) {
                this.aali.add(dxa2);
                iterator.remove();
                continue;
            }
            if (!dxa2.aadj || dxa2.aadk || !this.beu(dxa2.dho)) continue;
            dxa2.aadk = true;
        }
    }

    protected final dxa abg(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        if (bl) {
            return (dxa)this.aalh.get(sFGUID);
        }
        for (dxa dxa2 : this.aalh.values()) {
            if (dxa2.dgi == null || !dxa2.dgi.equals(sFGUID)) continue;
            return dxa2;
        }
        return null;
    }

    protected final dxa bes(SFGUID sFGUID) {
        dxa dxa2;
        assert (sFGUID != null);
        Object object = this.aalh.values().iterator();
        while (object.hasNext()) {
            dxa2 = (dxa)object.next();
            if (dxa2.dpj == null || !dxa2.dpj.equalsObjectSpace(sFGUID)) continue;
            return dxa2;
        }
        if (this instanceof dxv && (dxa2 = (dxa)((dxv)(object = (dxv)this)).kdp().get(sFGUID.getOSGUID())) != null) {
            dxa2.reset();
            this.aab(dxa2);
            return dxa2;
        }
        return null;
    }

    protected final dxa bet(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (dxa dxa2 : this.aalh.values()) {
            if (dxa2.dho == null || !dxa2.dho.equals(sFGUID)) continue;
            return dxa2;
        }
        return null;
    }

    private boolean beu(SFGUID sFGUID) {
        assert (sFGUID != null);
        cjc cjc2 = (cjc)this.aic.aad(sFGUID);
        if (cjc2 == null) {
            nhv.aav(5, "SFSystemObjectSpace", "isMeshObjectAssembled() MeshObject " + String.valueOf(sFGUID) + " was not found.");
            return false;
        }
        return cjc2.isReadyToRun();
    }

    protected void aaa(dxa dxa2) {
        assert (dxa2 != null);
    }

    private void aam(SFObject sFObject) {
        if (sFObject instanceof SFPhysicalObject && this.aakz != null) {
            this.aakz.aan((SFPhysicalObject)sFObject);
        }
        if (sFObject instanceof cza) {
            if (this.aaky != null) {
                this.aaky.aab((cza)sFObject);
            }
        } else if (sFObject instanceof cqy) {
            if (this.aakx != null) {
                this.aakx.aab((cqy)sFObject);
            }
        } else if (sFObject instanceof cuv && this.pbn != null) {
            this.pbn.aaj((cuv)sFObject);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void aan(SFObject sFObject) {
        assert (sFObject != null);
        assert (sFObject.getGUID() != null);
        dxa dxa2 = this.bes(sFObject.getGUID());
        if (dxa2 == null) {
            if (sFObject instanceof SFPhysicalObject && this.aakz != null) {
                this.aakz.aam((SFPhysicalObject)sFObject);
            }
            if (sFObject instanceof cuv) {
                cuv cuv2 = (cuv)sFObject;
                this.aal(cuv2);
                if (this.pbn == null) return;
                if (!this.aalb.adz(cuv2.getResourceType(), SFResourceConstants.ucs)) return;
                this.pbn.aai(cuv2);
                return;
            }
            if (sFObject instanceof cqy) {
                if (this.aakx == null) return;
                this.aakx.aaa((cqy)sFObject);
                return;
            }
            if (sFObject instanceof cya) {
                this.aab((cya)sFObject);
                return;
            }
            if (sFObject instanceof bmg) {
                if (this.aala == null) return;
                this.aala.aaa((bmg)sFObject);
                return;
            }
            if (sFObject instanceof cyj) {
                this.aad((cyj)sFObject);
                return;
            }
            if (sFObject instanceof cjc) {
                this.aaa((cjc)sFObject, false);
                return;
            }
            if (!(sFObject instanceof cza)) return;
            if (this.aaky == null) return;
            this.aaky.aaa((cza)sFObject);
            return;
        }
        if (sFObject instanceof SFPhysicalObject) {
            if (!sFObject.getGUID().equals(dxa2.ejf)) {
                if (!(sFObject instanceof cuv)) return;
                this.aal((cuv)sFObject);
                return;
            }
            if (dxa2.aadi) {
                nhv.aav(5, "SFSystemObjectSpace", "notifyObjectCreated() CreatureObject already created for creature " + String.valueOf(dxa2.ejf));
                assert (false);
                return;
            }
            if (sFObject instanceof css) {
                Object object;
                if (!(sFObject instanceof csz || sFObject instanceof cti || sFObject instanceof ctl || sFObject instanceof cuv)) {
                    nhv.aav(5, "SFSystemObjectSpace", "notifyObjectCreated() CreatureObject has invalid type: " + sFObject.getClass().getName());
                    return;
                }
                dxa2.ejf = sFObject.getGUID();
                dxa2.aadi = true;
                css css2 = (css)sFObject;
                if (css2 instanceof csz) {
                    ((csz)css2).aom(true);
                } else if (css2 instanceof cti) {
                    ((cti)css2).aon(true);
                } else if (css2 instanceof ctl) {
                    ((ctl)css2).aoo(true);
                } else {
                    object = (cuv)css2;
                    ((cuv)object).aow(true);
                    ((cuv)object).aaa(this.aakv.qis());
                    if (this.pbn != null && this.aalb.adz(css2.getResourceType(), SFResourceConstants.ucs)) {
                        this.pbn.aai((cuv)object);
                    }
                }
                object = net.acu(css2.getGUID(), dxa2.dgi.getNodeID());
                css2.hbf().bbd((SFGUID)object);
                return;
            }
            if (sFObject instanceof cze) {
                cze cze2 = (cze)sFObject;
                cze2.aom(true);
                dxa2.ejf = sFObject.getGUID();
                dxa2.aadi = true;
                return;
            }
            nhv.aav(5, "SFSystemObjectSpace", "notifyObjectCreated() CreatureObject is not a creatureobject.");
            return;
        }
        if (sFObject instanceof cjc) {
            if (!sFObject.getGUID().equals(dxa2.dho)) {
                this.aaa((cjc)sFObject, false);
                return;
            }
            if (dxa2.aadj) {
                return;
            }
            if (dxa2.aadk) {
                return;
            }
            dxa2.dho = sFObject.getGUID();
            dxa2.aadj = true;
            this.aaa((cjc)sFObject, true);
            return;
        }
        if (sFObject instanceof cdl) {
            if (!sFObject.getGUID().equals(dxa2.aadg)) {
                return;
            }
            if (dxa2.aadl) {
                return;
            }
            dxa2.aadg = sFObject.getGUID();
            dxa2.aadl = true;
            return;
        }
        if (!(sFObject instanceof cdb)) {
            if (!(sFObject instanceof dhf)) return;
            ++dxa2.aadq;
            return;
        }
        if (!sFObject.getGUID().equals(dxa2.odg)) {
            return;
        }
        if (dxa2.aadm) {
            return;
        }
        dxa2.odg = sFObject.getGUID();
        dxa2.aadm = true;
        if (!(sFObject instanceof cdw)) return;
        cdw cdw2 = (cdw)sFObject;
        cdw2.alg(false);
        cdw2.alh(this instanceof dxx);
    }

    private void aaa(SFGUID sFGUID, int n, SFGUID sFGUID2, SFGUID sFGUID3) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        dxa dxa2 = this.bes(sFGUID);
        if (dxa2 == null) {
            return;
        }
        switch (n) {
            case 1027: {
                if (!sFGUID2.equals(dxa2.ejf)) {
                    return;
                }
                if (!sFGUID3.equals(dxa2.dho)) {
                    return;
                }
                if (dxa2.aadn) {
                    nhv.aav(5, "SFSystemObjectSpace", "notifyRelationCreated() MeshObjectRelation for character " + String.valueOf(dxa2.ejf) + " has already been created.");
                    assert (false);
                    return;
                }
                dxa2.aadn = true;
                break;
            }
            case 1028: {
                break;
            }
            case 1032: {
                if (!sFGUID2.equals(dxa2.ejf)) {
                    return;
                }
                if (!sFGUID3.equals(dxa2.aadg)) {
                    return;
                }
                if (dxa2.aado) {
                    nhv.aav(5, "SFSystemObjectSpace", "notifyRelationCreated() InventoryManagerRelation for character " + String.valueOf(dxa2.ejf) + " has already been created.");
                    assert (false);
                    return;
                }
                dxa2.aado = true;
                break;
            }
            case 1031: {
                if (!sFGUID2.equals(dxa2.aadg)) {
                    return;
                }
                if (!sFGUID3.equals(dxa2.odg)) {
                    return;
                }
                if (dxa2.aadp) {
                    return;
                }
                dxa2.aadp = true;
                break;
            }
            case 1034: {
                break;
            }
            case 1035: {
                break;
            }
            case 1036: {
                break;
            }
            default: {
                nhv.aav(5, "SFSystemObjectSpace", "notifyRelationCreated() Invalid relationtype provided: " + n);
                return;
            }
        }
    }

    protected final void aab(fxw fxw2) {
        if (fxw2.hqo() == -1) {
            return;
        }
        gze gze2 = (gze)this.aald.get(fxw2.hqo());
        if (gze2 == null) {
            nhv.aav(5, "SFSystemObjectSpace", "createObject() No message mapped to MessageTag=" + fxw2.hqo());
            return;
        }
        this.aakw.abb();
    }

    protected final void kdk() {
        int n = this.aalk.size();
        for (int i = 0; i < n; ++i) {
            dxg dxg2 = this.aic.beo((SFGUID)this.aalk.get(i));
            if (dxg2 == null) continue;
            this.aae(dxg2);
        }
    }

    private void aae(dxg dxg2) {
        assert (dxg2 != null);
        if (dxg2.kbr().isEmpty()) {
            return;
        }
        for (SFObject sFObject : dxg2.kbr()) {
            if (!(sFObject instanceof ckx)) continue;
            this.adx(sFObject.getGUID());
        }
    }

    private SFObject aqp(int n) {
        switch (n) {
            case 30: {
                return new SFPhysicalObject(false);
            }
            case 164: {
                return new pzg(false);
            }
            case 85: {
                return new cyk();
            }
            case 92: {
                return new cys(false);
            }
            case 96: {
                return new cza();
            }
            case 99: {
                return new crs();
            }
            case 100: {
                return new crg();
            }
            case 159: {
                return new cri();
            }
            case 139: {
                return new cro();
            }
            case 101: {
                return new cre();
            }
            case 148: {
                return new crc();
            }
            case 102: {
                return new crk();
            }
            case 147: {
                return new crm();
            }
            case 152: {
                return new cwj();
            }
            case 103: {
                return new cvm();
            }
            case 124: {
                return new cwm();
            }
            case 129: {
                return new cvp();
            }
            case 153: {
                return new crx();
            }
            case 154: {
                return new cry();
            }
            case 155: {
                return new crz();
            }
            case 130: {
                return new csh();
            }
            case 132: {
                return new cwz();
            }
            case 131: {
                return new cxp();
            }
            case 133: {
                return new cvj();
            }
            case 146: {
                return new cxx();
            }
            case 136: 
            case 143: {
                return new cwc();
            }
            case 137: {
                return new cwv();
            }
        }
        nhv.aav(5, "SFSystemObjectSpace", "createObject() Invalid objecttype provided: " + n);
        assert (false);
        return null;
    }

    private void aaf(gze gze2) {
        switch (gze2.goz) {
            case 1: {
                this.aad(gze2);
                break;
            }
            case 2: {
                this.aae(gze2);
                break;
            }
            case 8: {
                this.aag(gze2);
                break;
            }
            case 16: {
                this.aah(gze2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private static boolean ejy(int n) {
        switch (n) {
            case 111: 
            case 112: 
            case 117: 
            case 125: 
            case 134: {
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aag(gze gze2) {
        if (gze2.aej() == null) {
            return;
        }
        Integer n = gze2.aej().getNodeID();
        int n2 = ++cqng;
        Map map2 = cqnj;
        synchronized (map2) {
            cqnj.put(n, n2);
        }
        cqni = System.nanoTime();
        map2 = ner.rzk();
        for (Map.Entry entry : this.cguv.entrySet()) {
            Integer n3 = (Integer)this.cguw.get(entry.getKey());
            if (n3 == null || !n3.equals(n)) continue;
            map2.put((SFGUID)entry.getKey(), (Integer)entry.getValue());
        }
        this.cgux.put(n, map2);
        nhv.aav(2, "SFSystemObjectSpace", "[#328] resync begin from node " + n + " - tracking " + map2.size() + " of this node's " + this.cguv.size() + " sweepable object(s)");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aah(gze gze2) {
        Integer n;
        if (gze2.aej() == null) {
            return;
        }
        Integer n2 = gze2.aej().getNodeID();
        Map map2 = cqnj;
        synchronized (map2) {
            n = (Integer)cqnj.remove(n2);
        }
        if (n != null) {
            ++cqnh;
            cqni = System.nanoTime();
        } else {
            nhv.aav(4, "SFSystemObjectSpace", "[#478] resync end from node " + n2 + " without a matching begin - not counted towards the reconnect overlay");
        }
        map2 = (Map)this.cgux.remove(n2);
        if (map2 == null) {
            return;
        }
        Map map3 = map2;
        int n3 = 0;
        for (Map.Entry entry : map3.entrySet()) {
            int n4;
            int n5;
            SFObject sFObject = this.aic.aad((SFGUID)entry.getKey());
            if (sFObject == null) continue;
            if (!SFSystemObjectSpace.ejy(sFObject.getObjectType())) {
                nhv.aav(4, "SFSystemObjectSpace", "[#328] refusing to sweep " + String.valueOf(entry.getKey()) + ": recorded type " + String.valueOf(entry.getValue()) + " but the held object is type " + sFObject.getObjectType() + " (" + sFObject.getClass().getName() + ")");
                continue;
            }
            nhv.aav(2, "SFSystemObjectSpace", "[#328] sweeping ghost " + String.valueOf(entry.getKey()) + " type=" + sFObject.getObjectType() + " class=" + sFObject.getClass().getName());
            ArrayList arrayList = null;
            dxg dxg2 = this.aic.beo(((SFGUID)entry.getKey()).getOSGUID());
            if (dxg2 != null) {
                arrayList = new ArrayList(dxg2.kbr());
                n5 = arrayList.size();
                for (n4 = 0; n4 < n5; ++n4) {
                    if (((SFObject)arrayList.get(n4)).getObjectType() != 114) continue;
                    nhv.aav(4, "SFSystemObjectSpace", "[#328] refusing to retire objectspace " + String.valueOf(((SFGUID)entry.getKey()).getOSGUID()) + ": it hosts a player object - sweeping the creature alone");
                    arrayList = null;
                    break;
                }
            }
            if (arrayList != null) {
                n5 = arrayList.size();
                for (n4 = 0; n4 < n5; ++n4) {
                    SFObject sFObject2 = (SFObject)arrayList.get(n4);
                    nhv.aav(2, "SFSystemObjectSpace", "[#328]   retiring member " + String.valueOf(sFObject2.getGUID()) + " type=" + sFObject2.getObjectType());
                    gze gze3 = (gze)this.aap(11033, this.GUID, this.GUID);
                    gze3.goz = 2;
                    gze3.ObjectType = sFObject2.getObjectType();
                    gze3.eer = sFObject2.getGUID();
                    this.aae(gze3);
                }
            } else {
                gze gze4 = (gze)this.aap(11033, this.GUID, this.GUID);
                gze4.goz = 2;
                gze4.ObjectType = sFObject.getObjectType();
                gze4.eer = (SFGUID)entry.getKey();
                this.aae(gze4);
            }
            ++n3;
        }
        if (n3 > 0) {
            nhv.aav(2, "SFSystemObjectSpace", "[#328] resync end from node " + n2 + " - reconciled " + n3 + " ghost(s) that died or despawned while disconnected");
        } else {
            nhv.aav(2, "SFSystemObjectSpace", "[#328] resync end from node " + n2 + " - no ghosts to reconcile");
        }
    }

    private static asq[] aaa(asq[] asqArray, SFGUID sFGUID) {
        ArrayList<asq> arrayList = new ArrayList<asq>(asqArray.length);
        int n = 0;
        block3: for (asq asq2 : asqArray) {
            if (asq2 == null) continue;
            switch (asq2.dhv) {
                case 2: 
                case 3: 
                case 5: 
                case 7: {
                    ++n;
                    continue block3;
                }
                default: {
                    arrayList.add(asq2);
                }
            }
        }
        if (n > 0) {
            nhv.aav(2, "SFSystemObjectSpace", "[#478] resync repaint of own character mesh " + String.valueOf(sFGUID) + " - kept the client's pose, dropped " + n + " stale positional/animation propert" + (n == 1 ? "y" : "ies"));
        }
        return arrayList.toArray(new asq[arrayList.size()]);
    }

    private void aad(gze gze2) {
        Object object;
        if (SFSystemObjectSpace.ejy(gze2.ObjectType) && gze2.eer != null) {
            this.cguv.put(gze2.eer, gze2.ObjectType);
            if (gze2.aej() != null) {
                Integer n = gze2.aej().getNodeID();
                this.cguw.put(gze2.eer, n);
            }
            for (Map map2 : this.cgux.values()) {
                map2.remove(gze2.eer);
            }
        }
        int n = gze2.ObjectType;
        int n2 = gze2.gyv;
        SFGUID sFGUID = gze2.eer;
        asq[] asqArray = gze2.ajzz;
        if (n <= 0) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        if (this.cfy(n) && this.bew(sFGUID)) {
            SFObject sFObject = this.aic.aad(sFGUID);
            if (sFObject != null && this.bes(sFGUID) != null) {
                nhv.aav(3, "SFSystemObjectSpace", "handleAddObjectEvent() already-held object " + String.valueOf(sFGUID) + " belongs to a character awaiting assembly (cluster transfer) - running the creation notification instead of a repaint.");
                if (sFObject instanceof cgf && gze2.ajzz != null && gze2.ajzz.length > 0) {
                    ((cgf)sFObject).receiveMessage(gze2);
                }
                this.aan(sFObject);
                return;
            }
            if (sFObject instanceof cjc && ((cjc)sFObject).gat() == SFMeshObjectConstants$MeshTypes.MESH_FOR_LOCAL_CREATURE && gze2.ajzz != null && gze2.aej() != null && SFSystemObjectSpace.fkn(gze2.aej().getNodeID())) {
                gze2.ajzz = SFSystemObjectSpace.aaa(gze2.ajzz, sFGUID);
            }
            if (sFObject instanceof cgf && gze2.ajzz != null && gze2.ajzz.length > 0) {
                ((cgf)sFObject).receiveMessage(gze2);
            }
            return;
        }
        dxg dxg2 = this.aic.beq(sFGUID);
        if (dxg2 == null) {
            object = sFGUID.getOSGUID();
            this.aic.aaa((SFGUID)object);
            dxg2 = this.aic.beq(sFGUID);
        }
        if ((n == 5 || n == 13) && (object = (dxf)this.aalf.get(sFGUID)) != null) {
            ((dxf)object).aafo.add(gze2);
            return;
        }
        object = null;
        switch (n) {
            case 5: {
                SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = SFMeshObjectConstants$MeshTypes.getMeshType(n2);
                if (sFMeshObjectConstants$MeshTypes == null) {
                    return;
                }
                cjc cjc2 = cjo.aac(sFMeshObjectConstants$MeshTypes);
                if (cjc2 == null) {
                    return;
                }
                cjc2.setGUID(sFGUID);
                object = cjc2;
                this.aan((SFObject)object);
                dxg2.bej(sFGUID);
                cjc2.receiveMessage(gze2);
                break;
            }
            case 13: {
                SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = SFMeshObjectConstants$MeshTypes.getMeshType(n2);
                if (sFMeshObjectConstants$MeshTypes == null) {
                    return;
                }
                String string = this.aab(asqArray, SFMeshObjectConstants.aab(sFMeshObjectConstants$MeshTypes));
                if (string == null) {
                    return;
                }
                dxa dxa2 = this.bet(sFGUID);
                if (dxa2 != null) {
                    sFMeshObjectConstants$MeshTypes = SFMeshObjectConstants$MeshTypes.MESH_FOR_LOCAL_CREATURE;
                }
                fyi fyi2 = (fyi)this.aap(11526, this.GUID, net.bowh);
                fyi2.amu(13);
                fyi2.ams(false);
                fyi2.adh(null);
                fyi2.avo(string);
                fyi2.axg(true);
                fyi2.bhw(this.GUID);
                fyi2.blt(this.nhn);
                fyi2.aae(sFMeshObjectConstants$MeshTypes);
                this.abc(fyi2);
                this.aald.put(this.nhn, gze2);
                ++this.nhn;
                this.aale.put(sFGUID, false);
                dxg2.bej(sFGUID);
                return;
            }
            case 55: 
            case 95: {
                cdc cdc2 = null;
                if (n == 55) {
                    cdc2 = new cdw();
                } else if (n == 95) {
                    cdc2 = new cee();
                } else {
                    return;
                }
                cdc2.setGUID(sFGUID);
                cdc2.receiveMessage(gze2);
                object = cdc2;
                this.aan((SFObject)object);
                break;
            }
            case 63: {
                ceg ceg2 = new ceg(false);
                ceg2.setGUID(sFGUID);
                ceg2.receiveMessage(gze2);
                object = ceg2;
                this.aan((SFObject)object);
                break;
            }
            case 56: {
                String string = this.aalc.dww(n2);
                if (string == null) {
                    nhv.aav(5, "SFSystemObjectSpace", "handleAddObjectEvent() ObjectSubType is invalid for skill " + String.valueOf(sFGUID));
                    return;
                }
                fyi fyi3 = (fyi)this.aap(11526, this.GUID, net.bowh);
                fyi3.amu(56);
                fyi3.amv(n2);
                fyi3.ams(false);
                fyi3.adh(SFDarkfallConfig.bptx);
                fyi3.avo(string + ".xml");
                fyi3.axg(true);
                fyi3.bhw(this.GUID);
                fyi3.blt(this.nhn);
                this.abc(fyi3);
                this.aald.put(this.nhn, gze2);
                ++this.nhn;
                this.aale.put(sFGUID, false);
                dxg2.bej(sFGUID);
                return;
            }
            case 37: {
                this.aab(gze2.aej(), n2, sFGUID, asqArray);
                return;
            }
            case 30: 
            case 85: 
            case 92: 
            case 96: 
            case 99: 
            case 100: 
            case 101: 
            case 102: 
            case 103: 
            case 124: 
            case 129: 
            case 130: 
            case 131: 
            case 132: 
            case 133: 
            case 136: 
            case 137: 
            case 139: 
            case 143: 
            case 146: 
            case 147: 
            case 148: 
            case 152: 
            case 153: 
            case 154: 
            case 155: 
            case 159: 
            case 164: {
                SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.aqp(n);
                if (sFPhysicalObject == null) {
                    nhv.aav(5, "SFSystemObjectSpace", "handleAddObjectEvent() ObjectType is invalid: " + n);
                    assert (false);
                    return;
                }
                if (sFPhysicalObject instanceof cys) {
                    cys cys2 = (cys)sFPhysicalObject;
                    cys2.amh(gze2.aej().getNodeID());
                } else if (sFPhysicalObject instanceof cxx) {
                    cxx cxx2 = (cxx)sFPhysicalObject;
                    cxx2.bln(gze2.aej().getNodeID());
                }
                sFPhysicalObject.setGUID(sFGUID);
                sFPhysicalObject.receiveMessage(gze2);
                object = sFPhysicalObject;
                dxg2.bej(sFGUID);
                this.aan((SFObject)object);
                break;
            }
            case 65: {
                cad cad2 = new cad();
                cad2.setGUID(sFGUID);
                cad2.receiveMessage(gze2);
                object = cad2;
                break;
            }
            case 42: {
                object = new cac();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 66: {
                object = new bzv();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 67: {
                object = new caa();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 68: {
                object = new bzz();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 127: {
                object = new bzw();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 43: {
                object = new cab();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 44: {
                object = new bzu();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 165: {
                object = new qwt();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 166: {
                object = new rkn();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 167: {
                object = new rkm();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 138: {
                object = new bzx();
                ((SFObject)object).setGUID(sFGUID);
                break;
            }
            case 73: {
                if (SFDarkfallConfig.sah() && this.GUID.getNodeID() == 7000) {
                    gze2.bfa(this.bev(net.bpfw));
                    this.abc(gze2);
                    return;
                }
                assert (this.kbs().beo(gze2.eer) != null);
                gze2.bfa(net.bpfw);
                this.abc(gze2);
                return;
            }
            case 70: {
                ckx ckx2 = new ckx();
                ckx2.setGUID(sFGUID);
                ckx2.receiveMessage(gze2);
                object = ckx2;
                SFGUID sFGUID2 = sFGUID.getOSGUID();
                if (this.aalk.contains(sFGUID2)) break;
                this.aalk.add(sFGUID2);
                break;
            }
            case 157: {
                cxh cxh2 = new cxh();
                cxh2.setGUID(sFGUID);
                cxh2.setObjectType(n);
                cxh2.receiveMessage(gze2);
                object = cxh2;
                break;
            }
            case 108: 
            case 115: 
            case 116: 
            case 117: {
                cxe cxe2 = new cxe();
                cxe2.setGUID(sFGUID);
                cxe2.setObjectType(n);
                cxe2.receiveMessage(gze2);
                object = cxe2;
                break;
            }
            case 118: 
            case 119: {
                cdm cdm2 = new cdm();
                cdm2.setGUID(sFGUID);
                cdm2.setObjectType(n);
                if (this instanceof dxx) {
                    cdm2.ald(true);
                }
                object = cdm2;
                this.aan((SFObject)object);
                break;
            }
            case 97: {
                cqg cqg2 = new cqg();
                cqg2.setGUID(sFGUID);
                dxg2 = this.aic.beq(sFGUID);
                if (dxg2 == null) {
                    return;
                }
                dxg2.aaa(cqg2);
                cqg2.receiveMessage(gze2);
                this.aan(cqg2);
                return;
            }
            case 98: {
                if (this.pbb == null) {
                    return;
                }
                this.pbb.aaa(sFGUID, asqArray);
                return;
            }
            case 105: {
                bmg bmg2 = new bmg();
                bmg2.setGUID(sFGUID);
                bmg2.aaa(asqArray);
                object = bmg2;
                this.aan((SFObject)object);
                break;
            }
            case 107: {
                cpw cpw2 = new cpw();
                cpw2.setGUID(sFGUID);
                cpw2.receiveMessage(gze2);
                object = cpw2;
                this.aan((SFObject)object);
                break;
            }
            case 122: {
                bgy bgy2 = new bgy();
                bgy2.setGUID(sFGUID);
                bgy2.setMessageDelegator(dxg2);
                bgy2.receiveMessage(gze2);
                object = bgy2;
                this.aan((SFObject)object);
                break;
            }
            case 128: {
                csx csx2 = new csx(false);
                csx2.setGUID(sFGUID);
                csx2.receiveMessage(gze2);
                object = csx2;
                this.aan((SFObject)object);
                break;
            }
            case 84: 
            case 86: 
            case 93: 
            case 111: 
            case 112: 
            case 114: 
            case 125: 
            case 134: {
                String string = this.aad(asqArray);
                if (string == null) {
                    nhv.aav(5, "SFSystemObjectSpace", "handleAddObjectEvent() Unable to get ResourceName for object " + String.valueOf(sFGUID));
                    assert (false);
                    return;
                }
                if (n2 <= 0) {
                    nhv.aav(5, "SFSystemObjectSpace", "handleAddObjectEvent() Object " + String.valueOf(sFGUID) + " has invalid resourcetype.");
                    assert (false);
                    return;
                }
                fyi fyi4 = (fyi)this.aap(11526, this.GUID, net.bowh);
                fyi4.amu(62);
                fyi4.amv(n2);
                fyi4.ams(false);
                fyi4.adh("xml-files/client/resource/");
                fyi4.avo(string);
                fyi4.axg(true);
                fyi4.bhw(this.GUID);
                fyi4.blt(this.nhn);
                this.abc(fyi4);
                this.aald.put(this.nhn, gze2);
                ++this.nhn;
                this.aale.put(sFGUID, false);
                dxg2.bej(sFGUID);
                return;
            }
            case 160: {
                SFDuelClient sFDuelClient = new SFDuelClient();
                sFDuelClient.setGUID(sFGUID);
                dxg2 = this.aic.beq(sFGUID);
                if (dxg2 == null) {
                    nhv.acy("SFSystemObjectSpace", "handleAddObjectEvent() ObjectSpace " + String.valueOf(sFGUID.getOSGUID()) + " was not found.");
                    return;
                }
                dxg2.aaa(sFDuelClient);
                sFDuelClient.receiveMessage(gze2);
                this.aan(sFDuelClient);
                return;
            }
            default: {
                object = this.aic.cfv(n);
                if (object != null) break;
                nhv.aav(5, "SFSystemObjectSpace", "handleAddObjectEvent() ObjectType is invalid: " + n);
                assert (false);
                return;
            }
        }
        dxg2 = this.aic.beq(sFGUID);
        if (dxg2 == null) {
            return;
        }
        dxg2.aaa((SFObject)object);
    }

    private void aae(gze gze2) {
        Object object;
        int n = gze2.ObjectType;
        SFGUID sFGUID = gze2.eer;
        if (sFGUID != null) {
            this.cguv.remove(sFGUID);
            this.cguw.remove(sFGUID);
            object = this.cgux.values().iterator();
            while (object.hasNext()) {
                Map map2 = (Map)object.next();
                map2.remove(sFGUID);
            }
        }
        if (n <= 0) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        if (this.cfy(n)) {
            if (this.aale.containsKey(sFGUID)) {
                this.aale.put(sFGUID, true);
                return;
            }
            if (!this.bew(sFGUID)) {
                return;
            }
        }
        if ((n == 5 || n == 13) && (object = (dxf)this.aalf.get(sFGUID)) != null) {
            ((dxf)object).aafo.add(gze2);
            return;
        }
        switch (n) {
            case 37: {
                if (gze2.gyv <= 0) {
                    return;
                }
                this.aaz(gze2.gyv, sFGUID);
                return;
            }
            case 73: {
                gze2.bfa(net.bpfw);
                this.abc(gze2);
                return;
            }
            case 70: {
                this.adx(sFGUID);
                return;
            }
            case 98: {
                if (this.pbb == null) {
                    return;
                }
                this.pbb.avc(sFGUID);
                return;
            }
            case 105: {
                if (this.aala == null) break;
                this.aala.aug(sFGUID);
            }
        }
        this.aam(this.aic.aad(sFGUID));
        this.aic.aoi(sFGUID);
    }

    private void aaa(gyz gyz2) {
        if (gyz2.eer == null) {
            return;
        }
        if (gyz2.ajzz == null || gyz2.ajzz.length == 0) {
            return;
        }
        SFGUID sFGUID = gyz2.eer;
        if (SFDarkfallConfig.sag() && sFGUID.getNodeID() != net.boqm) {
            sFGUID = net.aak(sFGUID, net.boqm, SFDarkfallConfig.aom.getObjectSpaceGUID());
        }
        asq[] asqArray = gyz2.ajzz;
        switch (gyz2.ObjectType) {
            case 37: {
                this.qpw.aaa(1282, sFGUID, asqArray);
                break;
            }
            case 98: {
                if (this.pbb == null) {
                    return;
                }
                this.pbb.aab(sFGUID, asqArray);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aab(fyh fyh2) {
        SFObject sFObject = (SFObject)fyh2.aink;
        if (sFObject == null) {
            return;
        }
        gze gze2 = (gze)this.aald.remove(fyh2.nhn);
        if (gze2 == null) {
            return;
        }
        Boolean bl = (Boolean)this.aale.remove(gze2.eer);
        boolean bl2 = false;
        if (bl != null && bl.booleanValue()) {
            bl2 = true;
        }
        dxg dxg2 = this.aic.beq(gze2.eer);
        if (bl2) {
            if (dxg2 != null) {
                dxg2.abf(gze2.eer, true);
            }
            return;
        }
        switch (sFObject.getObjectType()) {
            case 55: {
                cdc cdc2 = (cdc)sFObject;
                cdc2.setGUID(gze2.eer);
                cdc2.receiveMessage(gze2);
                this.aan(sFObject);
                break;
            }
            case 56: {
                dhf dhf2 = (dhf)sFObject;
                if (dhf2 instanceof dhs) {
                    dhs dhs2 = (dhs)dhf2;
                    dhs2.setGUID(gze2.eer);
                    dhs2.bwh(gze2.gyv);
                    dhs2.receiveMessage(gze2);
                } else if (dhf2 instanceof dhe) {
                    dhe dhe2 = (dhe)dhf2;
                    dhe2.setGUID(gze2.eer);
                    dhe2.bwh(gze2.gyv);
                    dhe2.receiveMessage(gze2);
                }
                this.aan(sFObject);
                break;
            }
            case 13: {
                cjb cjb2 = (cjb)sFObject;
                cjb2.setGUID(gze2.eer);
                cjb2.bea(0);
                cjb2.receiveMessage(gze2);
                this.aan(sFObject);
                break;
            }
            case 84: {
                cyb cyb2 = (cyb)sFObject;
                cyb2.setGUID(gze2.eer);
                cyb2.receiveMessage(gze2);
                cyb2.amh(gze2.aej().getNodeID());
                this.aan(sFObject);
                break;
            }
            case 86: {
                cyq cyq2 = (cyq)sFObject;
                cyq2.setGUID(gze2.eer);
                cyq2.receiveMessage(gze2);
                cyq2.amh(gze2.aej().getNodeID());
                this.aan(sFObject);
                break;
            }
            case 93: {
                cym cym2 = (cym)sFObject;
                cym2.setGUID(gze2.eer);
                cym2.receiveMessage(gze2);
                cym2.amh(gze2.aej().getNodeID());
                this.aan(sFObject);
                break;
            }
            case 111: 
            case 112: 
            case 125: {
                ctn ctn2 = (ctn)sFObject;
                if (this.jto != null && gze2.eer.equals(this.jto.aadx)) {
                    cuv cuv2 = new cuv();
                    cuv2.bhn(ctn2.getResourceType());
                    ((ctl)ctn2).hca().aab(cuv2.hfk());
                    ctq[] ctqArray = new ctq[]{new ctp(), new cvf()};
                    ((coi)cuv2.hfk()).aaa(ctqArray);
                    cuv2.setGUID(gze2.eer);
                    cuv2.receiveMessage(gze2);
                    sFObject = cuv2;
                    this.aan(sFObject);
                    break;
                }
                ctn2.setGUID(gze2.eer);
                ctn2.receiveMessage(gze2);
                this.aan(sFObject);
                if (ctn2 instanceof csz) {
                    ((csz)ctn2).biy(gze2.aej().getNodeID());
                    break;
                }
                if (ctn2 instanceof cti) {
                    ((cti)ctn2).bjc(gze2.aej().getNodeID());
                    break;
                }
                if (!(ctn2 instanceof ctl)) break;
                ((ctl)ctn2).bjd(gze2.aej().getNodeID());
                break;
            }
            case 114: {
                cuv cuv3 = (cuv)sFObject;
                cuv3.setGUID(gze2.eer);
                cuv3.receiveMessage(gze2);
                this.aan(sFObject);
                break;
            }
            case 134: {
                cze cze2 = (cze)sFObject;
                cze2.setGUID(gze2.eer);
                cze2.receiveMessage(gze2);
                this.aan(sFObject);
                cze2.amh(gze2.aej().getNodeID());
                break;
            }
            default: {
                nhv.aav(5, "SFSystemObjectSpace", "handleLoadedObjectIOMessage() Unhandled object: " + sFObject.getClass().getName() + " GUID=" + String.valueOf(sFObject.getGUID()));
                assert (false);
                break;
            }
        }
        if (dxg2 == null) {
            nhv.aav(5, "SFSystemObjectSpace", "handleAddObjectEvent() ObjectSpace " + String.valueOf(sFObject.getGUID().getOSGUID()) + " was not found.");
            return;
        }
        dxg2.aaa(sFObject);
    }

    protected final SFGUID bev(SFGUID sFGUID) {
        if (sFGUID.getNodeID() == this.GUID.getNodeID()) {
            return sFGUID;
        }
        if (SFDarkfallConfig.saf()) {
            return net.aal(sFGUID, this.GUID.getNodeID(), sFGUID.getObjectSpaceGUID());
        }
        return net.acu(sFGUID, this.GUID.getNodeID());
    }

    private String aab(asq[] asqArray, boolean bl) {
        if (asqArray == null) {
            return null;
        }
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (!(bl ? asqArray[i].dhv == 6 : asqArray[i].dhv == 5)) continue;
            return ((asu)asqArray[i]).Value;
        }
        return null;
    }

    private String aad(asq[] asqArray) {
        if (asqArray == null) {
            return null;
        }
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (asqArray[i].dhv != 1) continue;
            int n2 = ((asn)asqArray[i]).Value;
            return this.aalb.dww(n2);
        }
        return null;
    }

    protected final boolean bew(SFGUID sFGUID) {
        SFObject sFObject = this.aic.aad(sFGUID);
        return sFObject != null;
    }

    private boolean cfy(int n) {
        switch (n) {
            case 37: 
            case 73: 
            case 98: {
                return false;
            }
        }
        return true;
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2, boolean bl) {
        gyd gyd2 = (gyd)this.aap(11029, this.GUID, sFGUID);
        gyd2.eer = sFGUID2;
        gyd2.aiti = bl;
        this.abc(gyd2);
    }

    private void aab(cya cya2) {
        assert (!cya2.gvu());
    }

    private void aad(cyj cyj2) {
        assert (!cyj2.gvu());
    }

    private void aaa(cjc cjc2, boolean bl) {
        assert (cjc2 != null);
        assert (cjc2.getGUID() != null);
        if (cjc2 instanceof cjg && SFResourceConstants.bvf(cjc2.gba())) {
            ((cjg)cjc2).amk(false);
        }
    }

    private void aal(cuv cuv2) {
        assert (cuv2 != null);
        assert (cuv2.getGUID() != null);
        coi coi2 = (coi)cuv2.hfk();
        if (coi2.gpt() != null) {
            coi2.aaa((ctq[])null);
        }
    }

    private void aab(SFGUID sFGUID, int n, SFGUID sFGUID2, asq[] asqArray) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (sFGUID2 != null);
        assert (asqArray != null);
        SFGUID sFGUID3 = null;
        SFGUID sFGUID4 = null;
        block4: for (int i = 0; i < asqArray.length; ++i) {
            switch (asqArray[i].dhv) {
                case 1: {
                    sFGUID3 = ((asm)asqArray[i]).cxr;
                    sFGUID3 = this.convertToLocalGUID(sFGUID3);
                    continue block4;
                }
                case 2: {
                    sFGUID4 = ((asm)asqArray[i]).cxr;
                    sFGUID4 = this.convertToLocalGUID(sFGUID4);
                }
            }
        }
        if (sFGUID3 == null) {
            return;
        }
        if (sFGUID4 == null) {
            return;
        }
        if ((n & 0xFFF00) == 1280) {
            this.qpw.aaa(n, sFGUID2, sFGUID3, sFGUID4, asqArray);
        } else {
            this.aaa(sFGUID2, n, sFGUID3, sFGUID4);
            gnj gnj2 = (gnj)this.aap(769, this.GUID, this.getGUID());
            gnj2.RelationGUID = sFGUID2;
            gnj2.RelationType = n;
            gnj2.gym = sFGUID3;
            gnj2.gyn = sFGUID4;
            this.abd(gnj2);
        }
    }

    private void aaz(int n, SFGUID sFGUID) {
        if (dyv.cgp(n) == 1280) {
            this.qpw.bef(sFGUID);
            return;
        }
        gnp gnp2 = (gnp)this.aap(770, this.GUID, this.getGUID());
        gnp2.RelationType = n;
        gnp2.RelationGUID = sFGUID;
        this.abd(gnp2);
    }

    protected final void bex(SFGUID sFGUID) {
        gvp gvp2 = (gvp)this.aap(11028, this.GUID, sFGUID);
        this.abc(gvp2);
    }

    private void adx(SFGUID sFGUID) {
        gdg gdg2 = (gdg)this.aap(1027, this.GUID, sFGUID);
        gdg2.aiuz = gdg.aiuy;
        gdg2.eer = sFGUID;
        this.abd(gdg2);
    }

    public chu kdl() {
        return this.aaky;
    }

    public void aaa(chu chu2) {
        this.aaky = chu2;
    }

    public final dxb kdm() {
        return this.jto;
    }

    public final void aaa(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.aakv = sFGamelogicActionHandler;
    }

    public final void aaa(cgk cgk2) {
        this.aakx = cgk2;
    }

    public final void aaa(cgo cgo2) {
        this.aala = cgo2;
    }

    public final void aaa(chf chf2) {
        this.pbv = chf2;
    }

    public final void aab(chi chi2) {
        this.pbn = chi2;
    }

    public final void aab(cht cht2) {
        this.pbb = cht2;
    }

    public final cha kdn() {
        return this.aakz;
    }

    public final void aaa(cha cha2) {
        this.aakz = cha2;
    }
}

