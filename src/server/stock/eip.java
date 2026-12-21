// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class eip
extends ahv {
    private final Set fnw = kvs.cgA();
    private final Set fnx = kvs.cgA();
    private SFGUID L;
    private final Set fny = kvs.cgA();
    private final Map fnz = kvs.cgz();
    private final SFVector3 fnA = new SFVector3();

    protected eip(SFVector3 sFVector3, elt elt2, gcu gcu2) {
        super(sFVector3, elt2, gcu2);
        this.ayj = false;
    }

    @Override
    public boolean b(Set set) {
        this.wn();
        return this.fnw.addAll(set);
    }

    @Override
    public boolean c(Set set) {
        this.wn();
        return this.fnx.addAll(set);
    }

    @Override
    public boolean d(Set set) {
        this.wn();
        return this.fny.addAll(set);
    }

    @Override
    public boolean aa(SFGUID sFGUID) {
        this.wn();
        return this.fnw.add(sFGUID);
    }

    @Override
    public boolean ab(SFGUID sFGUID) {
        this.wn();
        return this.fnx.add(sFGUID);
    }

    @Override
    public boolean ac(SFGUID sFGUID) {
        this.wn();
        return this.fny.add(sFGUID);
    }

    @Override
    public void nn() {
        this.wn();
        this.fnw.clear();
    }

    @Override
    public void no() {
        this.wn();
        this.fnx.clear();
    }

    @Override
    public void np() {
        this.wn();
        this.fny.clear();
    }

    @Override
    public SFGUID nu() {
        return this.L;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.getResult() != 0) {
            return;
        }
        switch (sFResponseBase.azW()) {
            case 4870: {
                this.a((cjl)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public boolean ae(SFGUID sFGUID) {
        this.wn();
        return this.fnw.remove(sFGUID);
    }

    @Override
    public boolean af(SFGUID sFGUID) {
        this.wn();
        return this.fnx.remove(sFGUID);
    }

    @Override
    public boolean ag(SFGUID sFGUID) {
        this.wn();
        return this.fny.remove(sFGUID);
    }

    @Override
    public void ai(SFGUID sFGUID) {
        this.wn();
        this.L = sFGUID;
        if (this.L == null) {
            this.b(SFGuardTowerKOSPolicy.NeverAttack);
        }
    }

    @Override
    public void b(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        this.wn();
        this.ayk = sFGuardTowerKOSPolicy;
    }

    @Override
    public void b(hin hin2) {
        if (hin2 instanceof lve) {
            lve lve2 = (lve)hin2;
            if (lve2.cri()) {
                this.ayg.remove(lve2.mO());
            } else {
                this.ayg.add(lve2.mO());
            }
            return;
        }
        if (hin2 instanceof dat) {
            dat dat2 = (dat)hin2;
            SFGUID sFGUID = dat2.mO();
            kab kab2 = (kab)this.ayi.get(sFGUID);
            if (dat2.isGM()) {
                if (this.ayg.contains(sFGUID)) {
                    this.ayg.remove(dat2.mO());
                    if (kab2 != null) {
                        kab2.cau();
                        kab2.bWh();
                    }
                }
                return;
            }
            if (this.ayh.contains(dat2.yc())) {
                if (!this.ayg.contains(sFGUID)) {
                    this.ayg.add(sFGUID);
                    if (kab2 != null) {
                        kab2.cat();
                        kab2.bWg();
                    }
                }
                return;
            }
            if (this.fny.contains(dat2.nu())) {
                if (!this.ayg.contains(sFGUID)) {
                    this.ayg.add(sFGUID);
                    if (kab2 != null) {
                        kab2.cat();
                        kab2.bWg();
                    }
                }
                return;
            }
            if (this.L != null && this.L.equals(dat2.nu())) {
                if (this.ayg.contains(sFGUID)) {
                    this.ayg.remove(sFGUID);
                    if (kab2 != null) {
                        kab2.cau();
                        kab2.bWh();
                    }
                }
                return;
            }
            if (this.fnx.contains(dat2.nu())) {
                if (this.ayg.contains(sFGUID)) {
                    this.ayg.remove(sFGUID);
                    if (kab2 != null) {
                        kab2.cau();
                        kab2.bWh();
                    }
                }
                return;
            }
            if (this.fnw.contains(dat2.yc())) {
                if (this.ayg.contains(sFGUID)) {
                    this.ayg.remove(sFGUID);
                    if (kab2 != null) {
                        kab2.cau();
                        kab2.bWh();
                    }
                }
                return;
            }
            switch (this.ayk) {
                case KillAllButAllies: {
                    if (!this.ayg.contains(sFGUID)) {
                        this.ayg.add(sFGUID);
                        if (kab2 != null) {
                            kab2.cat();
                            kab2.bWg();
                        }
                    }
                    return;
                }
            }
        }
    }

    private void a(cjl cjl2) {
        dum[] dumArray = cjl2.aew();
        this.ayl.clear();
        this.ayl.addAll(this.ayg);
        for (dum dum2 : dumArray) {
            SFGUID sFGUID;
            if (this.fnz.isEmpty()) break;
            if (dum2.mF.getNodeID() == bvd.cVR.getNodeID()) {
                sFGUID = (SFGUID)this.fnz.remove(dum2.eGh);
                if (sFGUID == null) continue;
                this.ayl.remove(sFGUID);
                continue;
            }
            if (hip.bqA() && dum2.mF.getNodeID() != 3 || dum2.mF.equals(this.bp) || dum2.mF.equals(this.fnz.get(dum2.eGh)) || hsj.bvJ().isDescendant(dum2.ResourceType, lft.kYb) || (sFGUID = (SFGUID)this.fnz.remove(dum2.eGh)) == null) continue;
            this.ayl.remove(sFGUID);
        }
        this.fnz.clear();
    }

    @Override
    protected void wl() {
        Object object2;
        int n2 = this.ayg.size();
        if (n2 <= 0) {
            return;
        }
        ArrayList arrayList = kvs.Il(n2);
        int n3 = 0;
        for (Object object2 : this.ayg) {
            kgj kgj2 = (kgj)this.ayi.get(object2);
            if (kgj2 == null) continue;
            hud hud2 = new hud();
            float f2 = kgj2.q(this.Position, this.fnA);
            if (f2 < 0.0f) {
                return;
            }
            hud2.Length = f2;
            float f3 = this.fnA.length();
            if (koz.E(f3, 0.0f)) continue;
            this.fnA.x /= f3;
            this.fnA.y /= f3;
            this.fnA.z /= f3;
            hud2.Direction = this.fnA.createCopy();
            hud2.GS = this.Position;
            arrayList.add(hud2);
            this.fnz.put(n3++, object2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        hud[] hudArray = new hud[arrayList.size()];
        arrayList.toArray(hudArray);
        object2 = (gmb)this.MessageDelegator.ef(2823);
        int n4 = 30;
        ((gmb)object2).a(hudArray);
        ((gmb)object2).wz(30);
        ((jad)object2).i(this.GUID);
        ((gcc)object2).vp(0);
        ((gmb)object2).k(new SFGUID[0]);
        this.MessageDelegator.a((jad)object2);
    }
}

