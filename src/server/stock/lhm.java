// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawntile$NavMeshState;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lhm
extends esw
implements lct {
    private SFVector3 ljl;
    private final String aIX = "tnm_";
    private eqw fbu;
    private final String aCn;
    private final SFVector3 Position;
    private int ljm;
    private SFAISpawntile$NavMeshState ljn;
    private SFVector3[] hup;
    private int ljo;
    private Map ljp;
    private bjh[] ljq;
    private float ljr;
    private float ljs;
    private float ljt;
    private float lju;
    private float ljv;
    private float ljw;
    private float ljx;
    private int ljy;
    private final Map fbC = kvs.cgz();

    private void ci(int n2, int n3) {
        int n4 = this.ljq[n2].cvn;
        --this.ljq[n4].cvo;
        this.ljq[n2].cvn = n3;
        ++this.ljq[n3].cvo;
    }

    private void KH(int n2) {
        int n3 = -1;
        for (int i2 = 0; i2 < this.ljy; ++i2) {
            if (i2 == n2 || this.ljq[i2].cvn != n2) continue;
            if (n3 < 0) {
                n3 = i2;
            }
            this.ci(i2, n3);
        }
    }

    private int KI(int n2) {
        if (this.ljq[n2].cvl == null) {
            return n2;
        }
        int n3 = this.ljq[n2].cvl.br();
        int n4 = this.ljq[n2].cvl.co();
        for (int i2 = 0; i2 < this.ljy; ++i2) {
            int n5;
            if (i2 == n2 || this.ljq[i2].cvl == null || this.ljq[i2].cvn != i2 || this.ljq[i2].cvo >= n4 || n3 != (n5 = this.ljq[i2].cvl.br()) && !this.ljq[n2].cvl.F(n5)) continue;
            return i2;
        }
        return n2;
    }

    public lhm(String string, Map map2, int n2, float f2, float f3, float f4) {
        this.aCn = string;
        this.ljp = map2;
        if (f4 > 0.0f) {
            this.ljy = n2;
            this.ljt = 15.0f;
            this.lju = 20.0f;
            this.ljv = 25.0f;
            this.ljw = 20.0f;
            this.ljx = 50.0f;
        } else {
            this.ljy = (n2 + 1) / 2;
            this.ljt = 40.0f;
            this.lju = 60.0f;
            this.ljv = 50.0f;
            this.ljw = 50.0f;
            this.ljx = 250.0f;
        }
        this.ljr = f2;
        this.ljs = f3;
        if (this.ljy != 0) {
            this.ljq = new bjh[this.ljy];
            for (int i2 = 0; i2 < this.ljy; ++i2) {
                this.ljq[i2] = new bjh(this);
                this.ljq[i2].cvl = null;
                this.ljq[i2].cvm = -1.0;
                this.ljq[i2].cvn = i2;
                this.ljq[i2].cvo = 1;
            }
        }
        this.ljm = -1;
        SFVector3 sFVector3 = hip.lI(string);
        this.Position = new SFVector3(sFVector3.x + hip.idN.x / 2.0f, 0.0f, sFVector3.z + hip.idN.z / 2.0f);
        this.ljn = this.ljy == 0 ? SFAISpawntile$NavMeshState.NOT_AVAILABLE : SFAISpawntile$NavMeshState.INIT;
    }

    @Override
    public String toString() {
        return this.ObjectDescriptionFilename;
    }

    public lhm(String string) {
        this.aCn = string.substring(0, string.indexOf(46));
        this.Position = null;
        this.setObjectDescriptionFilename(string);
    }

    @Override
    public void cleanUp() {
        this.ljn = SFAISpawntile$NavMeshState.NOT_AVAILABLE;
        this.azk();
        this.fbC.clear();
        for (int i2 = 0; i2 < this.ljy; ++i2) {
            if (this.ljq[i2].cvl == null) continue;
            this.ljq[i2].cvl.Kr();
        }
        super.cleanUp();
    }

    private String clI() {
        Iterator iterator = this.ljp.entrySet().iterator();
        int n2 = hpf.zV(100);
        int n3 = 0;
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (n2 >= (n3 += ((Integer)entry.getValue()).intValue())) continue;
            return (String)entry.getKey();
        }
        return null;
    }

    private void clJ() {
        hpf.aP.warning("SPAWNTILE " + this.aCn + " STARTED LOADING!");
        this.fbu = new eqw("tnm_" + this.aCn);
        hpf.aP.warning("SPAWNTILE " + this.aCn + " LOADED HEIGHTMAP!");
        if (this.fbu == null || !this.fbu.isLoaded()) {
            this.ljn = SFAISpawntile$NavMeshState.NOT_AVAILABLE;
            return;
        }
        hbt hbt2 = (hbt)this.MessageDelegator.ei(7);
        hbt2.ada = this.GUID;
        hbt2.FileName = "tnm_" + this.aCn;
        hbt2.hRB = false;
        hbt2.hRC = -1;
        this.MessageDelegator.a(hbt2);
        this.ljn = SFAISpawntile$NavMeshState.REQUEST_LOAD;
    }

    private void a(cso cso2) {
        this.ljn = SFAISpawntile$NavMeshState.NOT_AVAILABLE;
        if (cso2.cW < 0) {
            return;
        }
        if (cso2.cLE < 0) {
            return;
        }
        this.ljm = cso2.cLE;
        dki dki2 = (dki)this.MessageDelegator.ei(6);
        dki2.Position = this.Position;
        dki2.Radius = 2000.0f;
        dki2.etD = 200;
        dki2.etE = this.ljm;
        dki2.ada = this.GUID;
        this.MessageDelegator.a(dki2);
        this.ljn = SFAISpawntile$NavMeshState.REQUEST_INIT_POS;
    }

    private void azk() {
        if (this.ljm < 0) {
            return;
        }
        gqj gqj2 = (gqj)this.MessageDelegator.ei(8);
        gqj2.ada = this.GUID;
        gqj2.cLE = this.ljm;
        this.MessageDelegator.a(gqj2);
    }

    private void a(gnc gnc2) {
        this.ljn = SFAISpawntile$NavMeshState.NOT_AVAILABLE;
        if (gnc2.cW < 0) {
            return;
        }
        if (gnc2.hup == null) {
            return;
        }
        if (gnc2.hup.length == 0) {
            return;
        }
        this.hup = gnc2.hup;
        this.ljo = hpf.zV(this.hup.length);
        hpf.aP.info("SPAWNTILE " + this.aCn + " READY!");
        this.ljn = SFAISpawntile$NavMeshState.READY;
    }

    public void a(dx dx2) {
        if (dx2 == null) {
            return;
        }
        if (this.ljn != SFAISpawntile$NavMeshState.READY) {
            return;
        }
        SFGUID sFGUID = dx2.cp();
        if (sFGUID == null) {
            return;
        }
        SFVector3 sFVector3 = dx2.getPosition();
        if (sFVector3 == null) {
            return;
        }
        dx2.a(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING, null);
        gdi gdi2 = (gdi)this.MessageDelegator.ei(5);
        gdi2.ada = this.GUID;
        gdi2.cLE = this.ljm;
        gdi2.cLC = sFVector3;
        gdi2.hfF = false;
        this.fbC.put(gdi2.GUID, sFGUID);
        this.MessageDelegator.a(gdi2);
    }

    public void a(dx dx2, SFVector3 sFVector3, float f2) {
        if (sFVector3 == null) {
            return;
        }
        if (dx2 == null) {
            return;
        }
        if (this.ljn != SFAISpawntile$NavMeshState.READY) {
            return;
        }
        SFGUID sFGUID = dx2.cp();
        if (sFGUID == null) {
            return;
        }
        SFVector3 sFVector32 = dx2.getPosition();
        if (sFVector32 == null) {
            return;
        }
        dx2.a(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING, null);
        SFVector3 sFVector33 = sFVector3.createCopy();
        double d2 = 2.0 * Math.random() * Math.PI;
        sFVector33.x += (f2 *= 0.5f + 0.5f * (float)Math.random()) * (float)Math.cos(d2);
        sFVector33.z += f2 * (float)Math.sin(d2);
        bqq bqq2 = (bqq)this.MessageDelegator.ei(4);
        bqq2.ada = this.GUID;
        bqq2.cLE = this.ljm;
        bqq2.cLC = sFVector32;
        bqq2.cLF = sFVector33;
        bqq2.cLB = true;
        this.fbC.put(bqq2.GUID, sFGUID);
        this.MessageDelegator.a(bqq2);
    }

    private void a(SFGUID sFGUID, int n2, SFVector2[] sFVector2Array, int n3, int n4) {
        SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes;
        SFGUID sFGUID2 = (SFGUID)this.fbC.remove(sFGUID);
        SFVector2[] sFVector2Array2 = null;
        if (sFGUID2 == null) {
            return;
        }
        if (n2 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
        } else if (n3 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE;
        } else if (n4 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION;
        } else if (sFVector2Array.length == 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION;
        } else {
            sFVector2Array2 = sFVector2Array;
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY;
        }
        for (int i2 = 0; i2 < this.ljy; ++i2) {
            if (!this.b(this.ljq[i2].cvl) || !sFGUID2.equals(this.ljq[i2].cvl.cp())) continue;
            this.ljq[i2].cvl.a(sFAIInternalMessage$SFAIInternalMessageTypes, sFVector2Array2);
            break;
        }
    }

    private void a(cxz cxz2) {
        this.a(cxz2.pt, cxz2.cW, cxz2.egA, cxz2.egz, cxz2.egy);
    }

    private void a(dvg dvg2) {
        this.a(dvg2.pt, dvg2.cW, dvg2.egA, dvg2.egz, dvg2.egy);
    }

    @Override
    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        if (sFAIResponseBase instanceof cso) {
            this.a((cso)sFAIResponseBase);
        } else if (sFAIResponseBase instanceof gnc) {
            this.a((gnc)sFAIResponseBase);
        } else if (sFAIResponseBase instanceof cxz) {
            this.a((cxz)sFAIResponseBase);
        } else if (sFAIResponseBase instanceof dvg) {
            this.a((dvg)sFAIResponseBase);
        } else {
            super.receiveAIResponse(sFAIResponseBase);
        }
    }

    private void bY(double d2) {
        for (int i2 = 0; i2 < this.ljy; ++i2) {
            if (this.ljq[i2].cvl == null) {
                String string;
                if (this.ljq[i2].cvm > d2 || (string = this.clI()) == null) continue;
                this.ljo = (this.ljo + 1) % this.hup.length;
                SFVector3 sFVector3 = this.hup[this.ljo];
                if (this.ljl != null) {
                    sFVector3 = this.ljl;
                }
                this.ljq[i2].cvl = new dx(string, this.MessageDelegator, sFVector3, this.fbu);
                this.ci(i2, this.KI(i2));
                continue;
            }
            if (!this.ljq[i2].cvl.isTerminated()) continue;
            this.ci(i2, i2);
            this.KH(i2);
            this.ljq[i2].cvl = null;
            this.ljq[i2].cvm = d2 + 60.0 * hpf.f(this.ljr, this.ljs);
        }
    }

    private boolean b(dx dx2) {
        if (dx2 == null) {
            return false;
        }
        if (dx2.isTerminated()) {
            return false;
        }
        return dx2.isCreated();
    }

    private boolean KJ(int n2) {
        if (this.ljq[n2].cvl == null) {
            return false;
        }
        if (!this.ljq[n2].cvl.cj()) {
            return false;
        }
        if (this.ljq[n2].cvn == n2) {
            return false;
        }
        if (this.ljq[this.ljq[n2].cvn].cvl == null) {
            return false;
        }
        SFVector3 sFVector3 = this.ljq[this.ljq[n2].cvn].cvl.getPosition();
        float f2 = sFVector3.distanceLength(this.ljq[n2].cvl.getPosition());
        if (f2 > this.ljx || f2 < this.ljw) {
            return false;
        }
        if (f2 < (this.ljx + this.ljw) / 2.0f || !this.ljq[n2].cvl.cn()) {
            this.ljq[n2].cvl.cv();
        } else {
            this.ljq[n2].cvl.cu();
        }
        this.a(this.ljq[n2].cvl, sFVector3, 5.0f);
        return true;
    }

    private boolean f(int n2, double d2) {
        if (this.ljq[n2].cvl == null) {
            return false;
        }
        if (!this.ljq[n2].cvl.cj() && !this.ljq[n2].cvl.ck()) {
            return false;
        }
        int n3 = hpf.zV(this.ljy);
        if (n3 == n2) {
            return false;
        }
        if (this.ljq[n3].cvl == null) {
            return false;
        }
        if (!this.ljq[n2].cvl.G(this.ljq[n3].cvl.br())) {
            return false;
        }
        SFVector3 sFVector3 = this.ljq[n3].cvl.getPosition();
        if (sFVector3.distanceLength(this.ljq[n2].cvl.getPosition()) > this.ljt) {
            return false;
        }
        this.ljq[n2].cvl.c(d2);
        return true;
    }

    private boolean KK(int n2) {
        if (this.ljq[n2].cvl == null) {
            return false;
        }
        if (!this.ljq[n2].cvl.cj()) {
            return false;
        }
        int n3 = hpf.zV(this.ljy);
        if (n3 == n2) {
            return false;
        }
        if (this.ljq[n3].cvl == null) {
            return false;
        }
        if (!this.ljq[n3].cvl.G(this.ljq[n2].cvl.br())) {
            return false;
        }
        SFVector3 sFVector3 = this.ljq[n3].cvl.getPosition();
        if (sFVector3.distanceLength(this.ljq[n2].cvl.getPosition()) > this.lju) {
            return false;
        }
        this.ljq[n2].cvl.cu();
        this.a(this.ljq[n2].cvl, sFVector3, 5.0f);
        return true;
    }

    private void bZ(double d2) {
        for (int i2 = 0; i2 < this.ljy; ++i2) {
            if (!this.b(this.ljq[i2].cvl)) continue;
            if (!this.ljq[i2].cvl.cq()) {
                this.a(this.ljq[i2].cvl);
                continue;
            }
            if (!this.f(i2, d2) && !this.KJ(i2) && !this.KK(i2)) continue;
        }
    }

    private void ca(double d2) {
        for (int i2 = 0; i2 < this.ljy; ++i2) {
            if (!this.b(this.ljq[i2].cvl) || !this.ljq[i2].cvl.cl()) continue;
            SFVector3 sFVector3 = this.ljq[i2].cvl.getPosition();
            this.ljq[i2].cvl.cm();
            for (int i3 = 0; i3 < this.ljy; ++i3) {
                if (i2 == i3 || !this.b(this.ljq[i3].cvl)) continue;
                this.ljq[i3].cvl.a(sFVector3, d2, this.ljv);
            }
        }
    }

    private void f(double d2) {
        for (int i2 = 0; i2 < this.ljy; ++i2) {
            if (!this.b(this.ljq[i2].cvl)) continue;
            this.ljq[i2].cvl.f(d2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        switch (this.ljn) {
            case INIT: {
                if (Math.random() < 0.05) {
                    this.clJ();
                }
                return;
            }
            case NOT_AVAILABLE: {
                return;
            }
            case REQUEST_LOAD: {
                return;
            }
            case REQUEST_INIT_POS: {
                return;
            }
        }
        this.bY(sFGameTime.TotalTime);
        this.ca(sFGameTime.TotalTime);
        this.bZ(sFGameTime.TotalTime);
        this.f(sFGameTime.TotalTime);
    }
}

