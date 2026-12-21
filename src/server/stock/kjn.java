// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kjn
extends guv {
    protected SFSystemObjectSpace$States kxp;
    protected lgb bmf;
    protected ltp hBz = ltp.cqN();
    private hpe kxq = null;
    protected jhk dCK = null;
    protected isd kxr = null;
    protected jsz kxs = null;
    protected axf kxt = null;
    protected fsh kxu = null;
    protected fud kxv = null;
    protected gri hBR = null;
    protected lle inK = null;
    protected hko bcC = null;
    private final dux ResourceTree = hsj.bvJ();
    private final dux Xl = hsj.bvK();
    private final Map izx = kvs.cgz();
    private int bu = 1;
    private final Map kxw = kvs.cgz();
    private final Map kxx = kvs.cgz();
    private final List kxy = kvs.cgy();
    private final Map kxz = kvs.cgz();
    private final List kxA = kvs.cgy();
    private boolean kxB = true;
    protected List kxC = kvs.Il(5);

    public kjn(isd isd2) {
        this.hJj = 2;
        this.kxp = SFSystemObjectSpace$States.STATE_IDLE;
        this.kxr = isd2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.setActive(true);
        this.kxp = SFSystemObjectSpace$States.STATE_IDLE;
        if (hip.bqA()) {
            SFGUID sFGUID = bvd.i(bvd.cXm, this.GUID.getNodeID());
            this.kxq = new hpe();
            this.kxq.setGUID(sFGUID);
        } else {
            assert (this.GUID.getNodeID() == bvd.cXm.getNodeID()) : "GUID PROBLEMS!!!";
            this.kxq = new hpe();
            this.kxq.setGUID(bvd.cXm);
        }
        this.a(this.kxq);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        Object object22;
        Object object3;
        super.doTick(sFGameTime);
        if (!this.kxx.isEmpty()) {
            object3 = this.kxx.values().iterator();
            while (object3.hasNext()) {
                object22 = (fxi)object3.next();
                assert (!((fxi)object22).fHF.isEmpty());
                object = (bdf)this.gcl.br(((fxi)object22).bT);
                if (!((bdf)object).isReadyToRun()) continue;
                int n2 = ((fxi)object22).fHF.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    this.f((brv)((fxi)object22).fHF.get(i2));
                }
                object3.remove();
            }
        }
        if (!this.kxy.isEmpty()) {
            object3 = this.kxy.iterator();
            while (object3.hasNext()) {
                object22 = (kz)object3.next();
                object = ((kz)object22).rj;
                if (this.gcl.bx(((SFGUID)object).getOSGUID()) == null) continue;
                object3.remove();
                ((SFMessageBase)object22).hD(((SFGUID)object).getOSGUID());
                this.gcl.d((SFMessageBase)object22);
            }
        }
        if (!this.kxA.isEmpty()) {
            for (Object object22 : this.kxA) {
                this.a((gry)object22);
            }
            this.kxA.clear();
        }
        if (!this.kxz.isEmpty()) {
            this.cbX();
        }
        if (this.kxB) {
            if (hip.bqz() || hip.bqA() || hip.bqy()) {
                object3 = (gfn)this.ef(3331);
                ((jad)object3).i(this.GUID);
                ((zc)object3).c(this.GUID);
                ((gfn)object3).hiu = 232;
                ((gfn)object3).hiw = true;
                ((gfn)object3).hix = new fcx();
                ((gfn)object3).hix.fWU = hip.idP;
                ((gfn)object3).hix.fWU.x += 1.0f;
                ((gfn)object3).hix.fWU.z += 1.0f;
                ((gfn)object3).hix.fWV = hip.idQ;
                ((gfn)object3).hix.fWV.x -= 1.0f;
                ((gfn)object3).hix.fWV.z -= 1.0f;
                ((gfn)object3).hiC = true;
                ((gfn)object3).hiB = true;
                if (hip.bqy()) {
                    ((gfn)object3).hiu |= 0x800;
                    ((gfn)object3).hiD = 4;
                    ((gfn)object3).hiu |= 0x2000;
                    ((gfn)object3).hiF = 10;
                }
                this.a((jad)object3);
            }
            this.kxB = false;
        }
    }

    @Override
    public final boolean f(SFMessageBase sFMessageBase) {
        if (sFMessageBase.alC().equals(this.GUID)) {
            this.receiveMessage(sFMessageBase);
            return true;
        }
        return super.f(sFMessageBase);
    }

    @Override
    protected SFMessageBase E(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1028: {
                SFGUID sFGUID = bvd.dO(this.bmf.acH);
                sFMessageBase.hD(sFGUID);
                this.gcl.d(sFMessageBase);
                return null;
            }
        }
        return super.E(sFMessageBase);
    }

    protected void a(cwg cwg2) {
        switch (cwg2.caC()) {
            case 12292: {
                kz kz2 = (kz)cwg2;
                if (kz2.rj == null) {
                    return;
                }
                if (kz2.rj.getNodeID() != this.GUID.getNodeID()) {
                    return;
                }
                if (kz2.rj.getOSGUID().equals(this.GUID)) {
                    super.f(cwg2);
                    break;
                }
                this.kxy.add(kz2);
                break;
            }
            case 12293: {
                hki hki2 = (hki)cwg2;
                if (hki2.rj == null) {
                    return;
                }
                if (hki2.rj.getNodeID() != this.GUID.getNodeID()) {
                    return;
                }
                if (hki2.rj.getOSGUID().equals(this.GUID)) {
                    super.f(cwg2);
                    break;
                }
                Object object = this.kxy.iterator();
                while (object.hasNext()) {
                    kz kz3 = (kz)object.next();
                    if (!hki2.cC().equals(kz3.cC()) || !hki2.rj.equals(kz3.rj)) continue;
                    object.remove();
                    return;
                }
                object = hki2.rj.getOSGUID();
                if (this.gcl.bx((SFGUID)object) != null) {
                    hki2.hD((SFGUID)object);
                    this.gcl.d(hki2);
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

    protected void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 12288: {
                this.a((cwg)sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            case 11527: {
                this.a((fmo)sFMessageBase);
                break;
            }
            case 11033: {
                this.f((brv)sFMessageBase);
                break;
            }
            case 11051: {
                this.a((jgk)sFMessageBase);
                break;
            }
            default: {
                return;
            }
        }
    }

    protected final gqz alm() {
        gqz gqz2 = new gqz();
        gqz2.cr(0.25f);
        gqz2.cs(380.0f);
        gqz2.hY(hip.idk);
        gqz2.hZ(hip.idl);
        gqz2.ct(0.7853982f);
        gqz2.x(new SFVector3(0.0f, 0.01f, 0.0f));
        gqz2.setActive(true);
        return gqz2;
    }

    protected final ezy cbW() {
        ezy ezy2 = new ezy();
        return ezy2;
    }

    protected final void b(gry gry2) {
        assert (gry2 != null);
        assert (gry2.dD != null);
        if (this.kxz.containsKey(gry2.dD)) {
            return;
        }
        this.kxz.put(gry2.dD, gry2);
    }

    private void cbX() {
        Iterator iterator = this.kxz.values().iterator();
        while (iterator.hasNext()) {
            gry gry2 = (gry)iterator.next();
            if (gry2.bjb()) {
                this.kxA.add(gry2);
                iterator.remove();
                continue;
            }
            if (!gry2.hCu || gry2.eai || !this.lL(gry2.bp)) continue;
            gry2.eai = true;
        }
    }

    protected final gry D(SFGUID sFGUID, boolean bl2) {
        assert (sFGUID != null);
        if (bl2) {
            return (gry)this.kxz.get(sFGUID);
        }
        for (gry gry2 : this.kxz.values()) {
            if (gry2.acH == null || !gry2.acH.equals(sFGUID)) continue;
            return gry2;
        }
        return null;
    }

    protected final gry lJ(SFGUID sFGUID) {
        gry gry2;
        assert (sFGUID != null);
        Object object = this.kxz.values().iterator();
        while (object.hasNext()) {
            gry2 = (gry)object.next();
            if (gry2.UG == null || !gry2.UG.equalsObjectSpace(sFGUID)) continue;
            return gry2;
        }
        if (this instanceof ipe && (gry2 = (gry)((ipe)(object = (ipe)this)).bHY().get(sFGUID.getOSGUID())) != null) {
            gry2.reset();
            this.b(gry2);
            return gry2;
        }
        return null;
    }

    private gry lK(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (gry gry2 : this.kxz.values()) {
            if (gry2.bp == null || !gry2.bp.equals(sFGUID)) continue;
            return gry2;
        }
        return null;
    }

    private boolean lL(SFGUID sFGUID) {
        assert (sFGUID != null);
        bdf bdf2 = (bdf)this.gcl.br(sFGUID);
        if (bdf2 == null) {
            dkh.c(5, "SFSystemObjectSpace", "isMeshObjectAssembled() MeshObject " + sFGUID + " was not found.");
            return false;
        }
        return bdf2.isReadyToRun();
    }

    protected void a(gry gry2) {
        assert (gry2 != null);
    }

    private void G(kof kof2) {
        if (kof2 instanceof gcu && this.kxu != null) {
            this.kxu.i((gcu)kof2);
        }
        if (kof2 instanceof ifc) {
            if (this.kxt != null) {
                this.kxt.b((ifc)kof2);
            }
        } else if (kof2 instanceof czk) {
            if (this.kxs != null) {
                this.kxs.b((czk)kof2);
            }
        } else if (kof2 instanceof dll && this.inK != null) {
            this.inK.m((dll)kof2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void H(kof kof2) {
        assert (kof2 != null);
        assert (kof2.getGUID() != null);
        gry gry2 = this.lJ(kof2.getGUID());
        if (gry2 == null) {
            if (kof2 instanceof gcu && this.kxu != null) {
                this.kxu.h((gcu)kof2);
            }
            if (kof2 instanceof dll) {
                dll dll2 = (dll)kof2;
                this.g(dll2);
                if (this.inK == null) return;
                if (!this.ResourceTree.isDescendant(dll2.br(), lft.kYg)) return;
                this.inK.l(dll2);
                return;
            }
            if (kof2 instanceof czk) {
                if (this.kxs == null) return;
                this.kxs.a((czk)kof2);
                return;
            }
            if (kof2 instanceof bni) {
                this.b((bni)kof2);
                return;
            }
            if (kof2 instanceof izv) {
                if (this.kxv == null) return;
                this.kxv.a((izv)kof2);
                return;
            }
            if (kof2 instanceof guh) {
                this.d((guh)kof2);
                return;
            }
            if (kof2 instanceof bdf) {
                this.a((bdf)kof2, false);
                return;
            }
            if (!(kof2 instanceof ifc)) return;
            if (this.kxt == null) return;
            this.kxt.a((ifc)kof2);
            return;
        }
        if (kof2 instanceof gcu) {
            if (!kof2.getGUID().equals(gry2.egU)) {
                if (!(kof2 instanceof dll)) return;
                this.g((dll)kof2);
                return;
            }
            if (gry2.hCt) {
                dkh.c(5, "SFSystemObjectSpace", "notifyObjectCreated() CreatureObject already created for creature " + gry2.egU);
                assert (false);
                return;
            }
            if (kof2 instanceof drx) {
                Object object;
                if (!(kof2 instanceof era || kof2 instanceof gn || kof2 instanceof aun || kof2 instanceof dll)) {
                    dkh.c(5, "SFSystemObjectSpace", "notifyObjectCreated() CreatureObject has invalid type: " + kof2.getClass().getName());
                    return;
                }
                gry2.egU = kof2.getGUID();
                gry2.hCt = true;
                drx drx2 = (drx)kof2;
                if (drx2 instanceof era) {
                    ((era)drx2).r(true);
                } else if (drx2 instanceof gn) {
                    ((gn)drx2).r(true);
                } else if (drx2 instanceof aun) {
                    ((aun)drx2).r(true);
                } else {
                    object = (dll)drx2;
                    ((dll)object).r(true);
                    ((dll)object).a(this.dCK.bPW());
                    if (this.inK != null && this.ResourceTree.isDescendant(drx2.br(), lft.kYg)) {
                        this.inK.l((dll)object);
                    }
                }
                object = bvd.i(drx2.getGUID(), gry2.acH.getNodeID());
                drx2.atT().my((SFGUID)object);
                return;
            }
            if (kof2 instanceof acd) {
                acd acd2 = (acd)kof2;
                acd2.r(true);
                gry2.egU = kof2.getGUID();
                gry2.hCt = true;
                return;
            }
            dkh.c(5, "SFSystemObjectSpace", "notifyObjectCreated() CreatureObject is not a creatureobject.");
            return;
        }
        if (kof2 instanceof bdf) {
            if (!kof2.getGUID().equals(gry2.bp)) {
                this.a((bdf)kof2, false);
                return;
            }
            if (gry2.hCu) {
                return;
            }
            if (gry2.eai) {
                return;
            }
            gry2.bp = kof2.getGUID();
            gry2.hCu = true;
            this.a((bdf)kof2, true);
            return;
        }
        if (kof2 instanceof exn) {
            if (!kof2.getGUID().equals(gry2.hCs)) {
                return;
            }
            if (gry2.hCv) {
                return;
            }
            gry2.hCs = kof2.getGUID();
            gry2.hCv = true;
            return;
        }
        if (!(kof2 instanceof kna)) {
            if (!(kof2 instanceof kor)) return;
            ++gry2.hCA;
            return;
        }
        if (!kof2.getGUID().equals(gry2.aNO)) {
            return;
        }
        if (gry2.hCw) {
            return;
        }
        gry2.aNO = kof2.getGUID();
        gry2.hCw = true;
        if (!(kof2 instanceof hxm)) return;
        hxm hxm2 = (hxm)kof2;
        hxm2.lF(false);
        hxm2.lG(this instanceof cgk);
    }

    private void a(SFGUID sFGUID, int n2, SFGUID sFGUID2, SFGUID sFGUID3) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        gry gry2 = this.lJ(sFGUID);
        if (gry2 == null) {
            return;
        }
        switch (n2) {
            case 1027: {
                if (!sFGUID2.equals(gry2.egU)) {
                    return;
                }
                if (!sFGUID3.equals(gry2.bp)) {
                    return;
                }
                if (gry2.hCx) {
                    dkh.c(5, "SFSystemObjectSpace", "notifyRelationCreated() MeshObjectRelation for character " + gry2.egU + " has already been created.");
                    assert (false);
                    return;
                }
                gry2.hCx = true;
                break;
            }
            case 1028: {
                break;
            }
            case 1032: {
                if (!sFGUID2.equals(gry2.egU)) {
                    return;
                }
                if (!sFGUID3.equals(gry2.hCs)) {
                    return;
                }
                if (gry2.hCy) {
                    dkh.c(5, "SFSystemObjectSpace", "notifyRelationCreated() InventoryManagerRelation for character " + gry2.egU + " has already been created.");
                    assert (false);
                    return;
                }
                gry2.hCy = true;
                break;
            }
            case 1031: {
                if (!sFGUID2.equals(gry2.hCs)) {
                    return;
                }
                if (!sFGUID3.equals(gry2.aNO)) {
                    return;
                }
                if (gry2.hCz) {
                    return;
                }
                gry2.hCz = true;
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
                dkh.c(5, "SFSystemObjectSpace", "notifyRelationCreated() Invalid relationtype provided: " + n2);
                return;
            }
        }
    }

    protected final void a(hfj hfj2) {
        if (hfj2.ac() == -1) {
            return;
        }
        brv brv2 = (brv)this.izx.get(hfj2.ac());
        if (brv2 == null) {
            dkh.c(5, "SFSystemObjectSpace", "createObject() No message mapped to MessageTag=" + hfj2.ac());
            return;
        }
        this.kxr.aLX();
    }

    protected final void cbY() {
        int n2 = this.kxC.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            guv guv2 = this.gcl.bu((SFGUID)this.kxC.get(i2));
            if (guv2 == null) continue;
            this.f(guv2);
        }
    }

    private void f(guv guv2) {
        assert (guv2 != null);
        if (guv2.bky().isEmpty()) {
            return;
        }
        for (kof kof2 : guv2.bky()) {
            if (!(kof2 instanceof jfb)) continue;
            this.dv(kof2.getGUID());
        }
    }

    private kof Ho(int n2) {
        switch (n2) {
            case 30: {
                return new gcu(false);
            }
            case 85: {
                return new lem();
            }
            case 92: {
                return new mp(false);
            }
            case 96: {
                return new ifc();
            }
            case 99: {
                return new jan();
            }
            case 100: {
                return new kyt();
            }
            case 139: {
                return new exg();
            }
            case 101: {
                return new dru();
            }
            case 102: {
                return new ae();
            }
            case 103: {
                return new ewx();
            }
            case 124: {
                return new dtu();
            }
            case 129: {
                return new aoh();
            }
            case 130: {
                return new coq();
            }
            case 132: {
                return new afd();
            }
            case 131: {
                return new sw();
            }
            case 133: {
                return new kau();
            }
            case 146: {
                return new dpr();
            }
            case 136: 
            case 143: {
                return new asv();
            }
            case 137: {
                return new fey();
            }
        }
        dkh.c(5, "SFSystemObjectSpace", "createObject() Invalid objecttype provided: " + n2);
        assert (false);
        return null;
    }

    private void f(brv brv2) {
        switch (brv2.aGI) {
            case 1: {
                this.b(brv2);
                break;
            }
            case 2: {
                this.c(brv2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void b(brv brv2) {
        Object object;
        int n2 = brv2.ObjectType;
        int n3 = brv2.aJE;
        SFGUID sFGUID = brv2.bT;
        enm[] enmArray = brv2.Li;
        if (n2 <= 0) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        if (this.Hp(n2) && this.objectExists(sFGUID)) {
            kof kof2 = this.gcl.br(sFGUID);
            return;
        }
        guv guv2 = this.gcl.bx(sFGUID);
        if (guv2 == null) {
            object = sFGUID.getOSGUID();
            this.gcl.bs((SFGUID)object);
            guv2 = this.gcl.bx(sFGUID);
        }
        if ((n2 == 5 || n2 == 13) && (object = (fxi)this.kxx.get(sFGUID)) != null) {
            ((fxi)object).fHF.add(brv2);
            return;
        }
        object = null;
        switch (n2) {
            case 5: {
                SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = SFMeshObjectConstants$MeshTypes.getMeshType(n3);
                if (sFMeshObjectConstants$MeshTypes == null) {
                    return;
                }
                bdf bdf2 = pj.a(sFMeshObjectConstants$MeshTypes);
                if (bdf2 == null) {
                    return;
                }
                bdf2.setGUID(sFGUID);
                object = bdf2;
                this.H((kof)object);
                guv2.in(sFGUID);
                bdf2.receiveMessage(brv2);
                break;
            }
            case 13: {
                SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = SFMeshObjectConstants$MeshTypes.getMeshType(n3);
                if (sFMeshObjectConstants$MeshTypes == null) {
                    return;
                }
                String string = this.b(enmArray, gxq.c(sFMeshObjectConstants$MeshTypes));
                if (string == null) {
                    return;
                }
                gry gry2 = this.lK(sFGUID);
                if (gry2 != null) {
                    sFMeshObjectConstants$MeshTypes = SFMeshObjectConstants$MeshTypes.MESH_FOR_LOCAL_CREATURE;
                }
                anh anh2 = (anh)this.a(11526, this.GUID, bvd.cUQ);
                anh2.setObjectType(13);
                anh2.setServerObject(false);
                anh2.setDirectoryName(null);
                anh2.aL(string);
                anh2.mo(true);
                anh2.kh(this.GUID);
                anh2.j(this.bu);
                anh2.d(sFMeshObjectConstants$MeshTypes);
                this.d(anh2);
                this.izx.put(this.bu, brv2);
                ++this.bu;
                this.kxw.put(sFGUID, false);
                guv2.in(sFGUID);
                return;
            }
            case 55: 
            case 95: {
                fxn fxn2 = null;
                if (n2 == 55) {
                    fxn2 = new hxm();
                } else if (n2 == 95) {
                    fxn2 = new bdq();
                } else {
                    return;
                }
                fxn2.setGUID(sFGUID);
                fxn2.receiveMessage(brv2);
                object = fxn2;
                this.H((kof)object);
                break;
            }
            case 63: {
                hzz hzz2 = new hzz(false);
                hzz2.setGUID(sFGUID);
                hzz2.receiveMessage(brv2);
                object = hzz2;
                this.H((kof)object);
                break;
            }
            case 56: {
                String string = this.Xl.getName(n3);
                if (string == null) {
                    dkh.c(5, "SFSystemObjectSpace", "handleAddObjectEvent() ObjectSubType is invalid for skill " + sFGUID);
                    return;
                }
                anh anh3 = (anh)this.a(11526, this.GUID, bvd.cUQ);
                anh3.setObjectType(56);
                anh3.er(n3);
                anh3.setServerObject(false);
                anh3.setDirectoryName(hip.iii);
                anh3.aL(string + ".xml");
                anh3.mo(true);
                anh3.kh(this.GUID);
                anh3.j(this.bu);
                this.d(anh3);
                this.izx.put(this.bu, brv2);
                ++this.bu;
                this.kxw.put(sFGUID, false);
                guv2.in(sFGUID);
                return;
            }
            case 37: {
                this.b(brv2.cC(), n3, sFGUID, enmArray);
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
            case 146: {
                gcu gcu2 = (gcu)this.Ho(n2);
                if (gcu2 == null) {
                    dkh.c(5, "SFSystemObjectSpace", "handleAddObjectEvent() ObjectType is invalid: " + n2);
                    assert (false);
                    return;
                }
                if (gcu2 instanceof mp) {
                    mp mp2 = (mp)gcu2;
                    mp2.ac(brv2.cC().getNodeID());
                } else if (gcu2 instanceof dpr) {
                    dpr dpr2 = (dpr)gcu2;
                    dpr2.ac(brv2.cC().getNodeID());
                }
                gcu2.setGUID(sFGUID);
                gcu2.receiveMessage(brv2);
                object = gcu2;
                guv2.in(sFGUID);
                this.H((kof)object);
                break;
            }
            case 65: {
                lht lht2 = new lht();
                lht2.setGUID(sFGUID);
                lht2.receiveMessage(brv2);
                object = lht2;
                break;
            }
            case 42: {
                object = new jit();
                ((kof)object).setGUID(sFGUID);
                break;
            }
            case 66: {
                object = new jhm();
                ((kof)object).setGUID(sFGUID);
                break;
            }
            case 67: {
                object = new fxa();
                ((kof)object).setGUID(sFGUID);
                break;
            }
            case 68: {
                object = new lmy();
                ((kof)object).setGUID(sFGUID);
                break;
            }
            case 127: {
                object = new cdy();
                ((kof)object).setGUID(sFGUID);
                break;
            }
            case 43: {
                object = new ehn();
                ((kof)object).setGUID(sFGUID);
                break;
            }
            case 44: {
                object = new bsj();
                ((kof)object).setGUID(sFGUID);
                break;
            }
            case 138: {
                object = new lnx();
                ((kof)object).setGUID(sFGUID);
                break;
            }
            case 73: {
                if (hip.bqA() && this.GUID.getNodeID() == 7000) {
                    brv2.hD(this.jh(bvd.cZb));
                    this.d(brv2);
                    return;
                }
                assert (this.bkz().bu(brv2.bT) != null);
                brv2.hD(bvd.cZb);
                this.d(brv2);
                return;
            }
            case 70: {
                jfb jfb2 = new jfb();
                jfb2.setGUID(sFGUID);
                jfb2.receiveMessage(brv2);
                object = jfb2;
                SFGUID sFGUID2 = sFGUID.getOSGUID();
                if (this.kxC.contains(sFGUID2)) break;
                this.kxC.add(sFGUID2);
                break;
            }
            case 108: 
            case 115: 
            case 116: 
            case 117: {
                glc glc2 = new glc();
                glc2.setGUID(sFGUID);
                glc2.setObjectType(n2);
                glc2.receiveMessage(brv2);
                object = glc2;
                break;
            }
            case 118: 
            case 119: {
                cnt cnt2 = new cnt();
                cnt2.setGUID(sFGUID);
                cnt2.setObjectType(n2);
                if (this instanceof cgk) {
                    cnt2.eF(true);
                }
                object = cnt2;
                this.H((kof)object);
                break;
            }
            case 97: {
                cfu cfu2 = new cfu();
                cfu2.setGUID(sFGUID);
                guv2 = this.gcl.bx(sFGUID);
                if (guv2 == null) {
                    return;
                }
                guv2.a(cfu2);
                cfu2.receiveMessage(brv2);
                this.H(cfu2);
                return;
            }
            case 98: {
                if (this.bcC == null) {
                    return;
                }
                this.bcC.a(sFGUID, enmArray);
                return;
            }
            case 105: {
                izv izv2 = new izv();
                izv2.setGUID(sFGUID);
                izv2.b(enmArray);
                object = izv2;
                this.H((kof)object);
                break;
            }
            case 107: {
                jjw jjw2 = new jjw();
                jjw2.setGUID(sFGUID);
                jjw2.receiveMessage(brv2);
                object = jjw2;
                this.H((kof)object);
                break;
            }
            case 122: {
                apc apc2 = new apc();
                apc2.setGUID(sFGUID);
                apc2.setMessageDelegator(guv2);
                apc2.receiveMessage(brv2);
                object = apc2;
                this.H((kof)object);
                break;
            }
            case 128: {
                cim cim2 = new cim(false);
                cim2.setGUID(sFGUID);
                cim2.receiveMessage(brv2);
                object = cim2;
                this.H((kof)object);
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
                String string = this.d(enmArray);
                if (string == null) {
                    dkh.c(5, "SFSystemObjectSpace", "handleAddObjectEvent() Unable to get ResourceName for object " + sFGUID);
                    assert (false);
                    return;
                }
                if (n3 <= 0) {
                    dkh.c(5, "SFSystemObjectSpace", "handleAddObjectEvent() Object " + sFGUID + " has invalid resourcetype.");
                    assert (false);
                    return;
                }
                anh anh4 = (anh)this.a(11526, this.GUID, bvd.cUQ);
                anh4.setObjectType(62);
                anh4.er(n3);
                anh4.setServerObject(false);
                anh4.setDirectoryName("xml-files/client/resource/");
                anh4.aL(string);
                anh4.mo(true);
                anh4.kh(this.GUID);
                anh4.j(this.bu);
                this.d(anh4);
                this.izx.put(this.bu, brv2);
                ++this.bu;
                this.kxw.put(sFGUID, false);
                guv2.in(sFGUID);
                return;
            }
            default: {
                object = this.gcl.ee(n2);
                if (object != null) break;
                dkh.c(5, "SFSystemObjectSpace", "handleAddObjectEvent() ObjectType is invalid: " + n2);
                assert (false);
                return;
            }
        }
        guv2 = this.gcl.bx(sFGUID);
        if (guv2 == null) {
            return;
        }
        guv2.a((kof)object);
    }

    private void c(brv brv2) {
        fxi fxi2;
        int n2 = brv2.ObjectType;
        SFGUID sFGUID = brv2.bT;
        if (n2 <= 0) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        if (this.Hp(n2)) {
            if (this.kxw.containsKey(sFGUID)) {
                this.kxw.put(sFGUID, true);
                return;
            }
            if (!this.objectExists(sFGUID)) {
                return;
            }
        }
        if ((n2 == 5 || n2 == 13) && (fxi2 = (fxi)this.kxx.get(sFGUID)) != null) {
            fxi2.fHF.add(brv2);
            return;
        }
        switch (n2) {
            case 37: {
                if (brv2.aJE <= 0) {
                    return;
                }
                this.t(brv2.aJE, sFGUID);
                return;
            }
            case 73: {
                brv2.hD(bvd.cZb);
                this.d(brv2);
                return;
            }
            case 70: {
                this.dv(sFGUID);
                return;
            }
            case 98: {
                if (this.bcC == null) {
                    return;
                }
                this.bcC.jc(sFGUID);
                return;
            }
            case 105: {
                if (this.kxv == null) break;
                this.kxv.hq(sFGUID);
            }
        }
        this.G(this.gcl.br(sFGUID));
        this.gcl.bv(sFGUID);
    }

    private void a(jgk jgk2) {
        if (jgk2.bT == null) {
            return;
        }
        if (jgk2.Li == null || jgk2.Li.length == 0) {
            return;
        }
        SFGUID sFGUID = jgk2.bT;
        if (hip.bqz() && sFGUID.getNodeID() != bvd.cSg) {
            sFGUID = bvd.e(sFGUID, bvd.cSg, hip.gQ.getObjectSpaceGUID());
        }
        enm[] enmArray = jgk2.Li;
        switch (jgk2.ObjectType) {
            case 37: {
                this.kxq.a(1282, sFGUID, enmArray);
                break;
            }
            case 98: {
                if (this.bcC == null) {
                    return;
                }
                this.bcC.b(sFGUID, enmArray);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(fmo fmo2) {
        kof kof2 = (kof)fmo2.ghI;
        if (kof2 == null) {
            return;
        }
        brv brv2 = (brv)this.izx.remove(fmo2.bu);
        if (brv2 == null) {
            return;
        }
        Boolean bl2 = (Boolean)this.kxw.remove(brv2.bT);
        boolean bl3 = false;
        if (bl2 != null && bl2.booleanValue()) {
            bl3 = true;
        }
        guv guv2 = this.gcl.bx(brv2.bT);
        if (bl3) {
            if (guv2 != null) {
                guv2.p(brv2.bT, true);
            }
            return;
        }
        switch (kof2.getObjectType()) {
            case 55: {
                fxn fxn2 = (fxn)kof2;
                fxn2.setGUID(brv2.bT);
                fxn2.receiveMessage(brv2);
                this.H(kof2);
                break;
            }
            case 56: {
                kor kor2 = (kor)kof2;
                if (kor2 instanceof evf) {
                    evf evf2 = (evf)kor2;
                    evf2.setGUID(brv2.bT);
                    evf2.au(brv2.aJE);
                    evf2.receiveMessage(brv2);
                } else if (kor2 instanceof aml) {
                    aml aml2 = (aml)kor2;
                    aml2.setGUID(brv2.bT);
                    aml2.au(brv2.aJE);
                    aml2.receiveMessage(brv2);
                }
                this.H(kof2);
                break;
            }
            case 13: {
                fr fr2 = (fr)kof2;
                fr2.setGUID(brv2.bT);
                fr2.S(0);
                fr2.receiveMessage(brv2);
                this.H(kof2);
                break;
            }
            case 84: {
                grm grm2 = (grm)kof2;
                grm2.setGUID(brv2.bT);
                grm2.receiveMessage(brv2);
                grm2.ac(brv2.cC().getNodeID());
                this.H(kof2);
                break;
            }
            case 86: {
                gvv gvv2 = (gvv)kof2;
                gvv2.setGUID(brv2.bT);
                gvv2.receiveMessage(brv2);
                gvv2.ac(brv2.cC().getNodeID());
                this.H(kof2);
                break;
            }
            case 93: {
                fth fth2 = (fth)kof2;
                fth2.setGUID(brv2.bT);
                fth2.receiveMessage(brv2);
                fth2.ac(brv2.cC().getNodeID());
                this.H(kof2);
                break;
            }
            case 111: 
            case 112: 
            case 125: {
                cgv cgv2 = (cgv)kof2;
                if (this.bmf != null && brv2.bT.equals(this.bmf.lif)) {
                    dll dll2 = new dll();
                    dll2.S(cgv2.br());
                    ((aun)cgv2).bKQ().b(dll2.cdd());
                    aay[] aayArray = new aay[]{new fiz(), new jfd()};
                    ((kui)dll2.cdd()).a(aayArray);
                    dll2.setGUID(brv2.bT);
                    dll2.receiveMessage(brv2);
                    kof2 = dll2;
                    this.H(kof2);
                    break;
                }
                cgv2.setGUID(brv2.bT);
                cgv2.receiveMessage(brv2);
                this.H(kof2);
                if (cgv2 instanceof era) {
                    ((era)cgv2).ac(brv2.cC().getNodeID());
                    break;
                }
                if (cgv2 instanceof gn) {
                    ((gn)cgv2).ac(brv2.cC().getNodeID());
                    break;
                }
                if (!(cgv2 instanceof aun)) break;
                ((aun)cgv2).ac(brv2.cC().getNodeID());
                break;
            }
            case 114: {
                dll dll3 = (dll)kof2;
                dll3.setGUID(brv2.bT);
                dll3.receiveMessage(brv2);
                this.H(kof2);
                break;
            }
            case 134: {
                acd acd2 = (acd)kof2;
                acd2.setGUID(brv2.bT);
                acd2.receiveMessage(brv2);
                this.H(kof2);
                acd2.ac(brv2.cC().getNodeID());
                break;
            }
            default: {
                dkh.c(5, "SFSystemObjectSpace", "handleLoadedObjectIOMessage() Unhandled object: " + kof2.getClass().getName() + " GUID=" + kof2.getGUID());
                assert (false);
                break;
            }
        }
        if (guv2 == null) {
            dkh.c(5, "SFSystemObjectSpace", "handleAddObjectEvent() ObjectSpace " + kof2.getGUID().getOSGUID() + " was not found.");
            return;
        }
        guv2.a(kof2);
    }

    protected final SFGUID jh(SFGUID sFGUID) {
        if (sFGUID.getNodeID() == this.GUID.getNodeID()) {
            return sFGUID;
        }
        if (hip.bqy()) {
            return bvd.f(sFGUID, this.GUID.getNodeID(), sFGUID.getObjectSpaceGUID());
        }
        return bvd.i(sFGUID, this.GUID.getNodeID());
    }

    private String b(enm[] enmArray, boolean bl2) {
        if (enmArray == null) {
            return null;
        }
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(bl2 ? enmArray[i2].tj == 6 : enmArray[i2].tj == 5)) continue;
            return ((cho)enmArray[i2]).Value;
        }
        return null;
    }

    private String d(enm[] enmArray) {
        if (enmArray == null) {
            return null;
        }
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (enmArray[i2].tj != 1) continue;
            int n3 = ((kyx)enmArray[i2]).Value;
            return this.ResourceTree.getName(n3);
        }
        return null;
    }

    protected final boolean objectExists(SFGUID sFGUID) {
        kof kof2 = this.gcl.br(sFGUID);
        return kof2 != null;
    }

    private boolean Hp(int n2) {
        switch (n2) {
            case 37: 
            case 73: 
            case 98: {
                return false;
            }
        }
        return true;
    }

    private void c(SFGUID sFGUID, SFGUID sFGUID2, boolean bl2) {
        krf krf2 = (krf)this.a(11029, this.GUID, sFGUID);
        krf2.bT = sFGUID2;
        krf2.clU = bl2;
        this.d(krf2);
    }

    private void b(bni bni2) {
        assert (!bni2.isServerObject());
    }

    private void d(guh guh2) {
        assert (!guh2.isServerObject());
    }

    private void a(bdf bdf2, boolean bl2) {
        assert (bdf2 != null);
        assert (bdf2.getGUID() != null);
        if (bdf2 instanceof kzu && lft.Ky(bdf2.br())) {
            ((kzu)bdf2).ow(false);
        }
    }

    private void g(dll dll2) {
        assert (dll2 != null);
        assert (dll2.getGUID() != null);
        kui kui2 = (kui)dll2.cdd();
        if (kui2.cgq() != null) {
            kui2.a((aay[])null);
        }
    }

    private void b(SFGUID sFGUID, int n2, SFGUID sFGUID2, enm[] enmArray) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (sFGUID2 != null);
        assert (enmArray != null);
        SFGUID sFGUID3 = null;
        SFGUID sFGUID4 = null;
        block4: for (int i2 = 0; i2 < enmArray.length; ++i2) {
            switch (enmArray[i2].tj) {
                case 1: {
                    sFGUID3 = ((lxk)enmArray[i2]).jxj;
                    sFGUID3 = this.convertToLocalGUID(sFGUID3);
                    continue block4;
                }
                case 2: {
                    sFGUID4 = ((lxk)enmArray[i2]).jxj;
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
        if ((n2 & 0xFFF00) == 1280) {
            this.kxq.a(n2, sFGUID2, sFGUID3, sFGUID4, enmArray);
        } else {
            this.a(sFGUID2, n2, sFGUID3, sFGUID4);
            das das2 = (das)this.a(769, this.GUID, this.getGUID());
            das2.RelationGUID = sFGUID2;
            das2.RelationType = n2;
            das2.wc = sFGUID3;
            das2.wd = sFGUID4;
            this.w(das2);
        }
    }

    private void t(int n2, SFGUID sFGUID) {
        if (hnt.zT(n2) == 1280) {
            this.kxq.jg(sFGUID);
            return;
        }
        bvf bvf2 = (bvf)this.a(770, this.GUID, this.getGUID());
        bvf2.RelationType = n2;
        bvf2.RelationGUID = sFGUID;
        this.w(bvf2);
    }

    protected final void lM(SFGUID sFGUID) {
        ffx ffx2 = (ffx)this.a(11028, this.GUID, sFGUID);
        this.d(ffx2);
    }

    private void dv(SFGUID sFGUID) {
        aon aon2 = (aon)this.a(1027, this.GUID, sFGUID);
        aon2.aMl = aon.aMk;
        aon2.bT = sFGUID;
        this.w(aon2);
    }

    public axf cbZ() {
        return this.kxt;
    }

    public void a(axf axf2) {
        this.kxt = axf2;
    }

    public final lgb cca() {
        return this.bmf;
    }

    public final void a(jhk jhk2) {
        this.dCK = jhk2;
    }

    public final void a(jsz jsz2) {
        this.kxs = jsz2;
    }

    public final void a(fud fud2) {
        this.kxv = fud2;
    }

    public final void a(gri gri2) {
        this.hBR = gri2;
    }

    public final void a(lle lle2) {
        this.inK = lle2;
    }

    public final void a(hko hko2) {
        this.bcC = hko2;
    }

    public final fsh ccb() {
        return this.kxu;
    }

    public final void a(fsh fsh2) {
        this.kxu = fsh2;
    }
}

