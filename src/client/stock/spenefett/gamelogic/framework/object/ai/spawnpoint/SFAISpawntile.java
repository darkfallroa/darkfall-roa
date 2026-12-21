// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.monster.SFAIWildlife;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawntile$NavMeshState;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFAISpawntile
extends cgf
implements cgj {
    private SFVector3 iyq;
    private final String iyr = "tnm_";
    private bfw ipd;
    private final String iys;
    private final SFVector3 iyt;
    private int iyu;
    private SFAISpawntile$NavMeshState iyv;
    private SFVector3[] agj;
    private int iyw;
    private Map iyx;
    private bfp[] iyy;
    private float iyz;
    private float iza;
    private float izb;
    private float izc;
    private float izd;
    private float ize;
    private float izf;
    private int izg;
    private final Map izh = ner.rzk();

    private void abr(int n, int n2) {
        int n3 = this.iyy[n].izk;
        --this.iyy[n3].izl;
        this.iyy[n].izk = n2;
        ++this.iyy[n2].izl;
    }

    private void ash(int n) {
        int n2 = -1;
        for (int i = 0; i < this.izg; ++i) {
            if (i == n || this.iyy[i].izk != n) continue;
            if (n2 < 0) {
                n2 = i;
            }
            this.abr(i, n2);
        }
    }

    private int asi(int n) {
        if (this.iyy[n].izj == null) {
            return n;
        }
        int n2 = this.iyy[n].izj.getResourceType();
        int n3 = this.iyy[n].izj.cwm();
        for (int i = 0; i < this.izg; ++i) {
            int n4;
            if (i == n || this.iyy[i].izj == null || this.iyy[i].izk != i || this.iyy[i].izl >= n3 || n2 != (n4 = this.iyy[i].izj.getResourceType()) && !this.iyy[n].izj.aro(n4)) continue;
            return i;
        }
        return n;
    }

    public SFAISpawntile(String string, Map map2, int n, float f, float f2, float f3) {
        this.iys = string;
        this.iyx = map2;
        if (f3 > 0.0f) {
            this.izg = n;
            this.izb = 15.0f;
            this.izc = 20.0f;
            this.izd = 25.0f;
            this.ize = 20.0f;
            this.izf = 50.0f;
        } else {
            this.izg = (n + 1) / 2;
            this.izb = 40.0f;
            this.izc = 60.0f;
            this.izd = 50.0f;
            this.ize = 50.0f;
            this.izf = 250.0f;
        }
        this.iyz = f;
        this.iza = f2;
        if (this.izg != 0) {
            this.iyy = new bfp[this.izg];
            for (int i = 0; i < this.izg; ++i) {
                this.iyy[i] = new bfp(this);
                this.iyy[i].izj = null;
                this.iyy[i].iyi = -1.0;
                this.iyy[i].izk = i;
                this.iyy[i].izl = 1;
            }
        }
        this.iyu = -1;
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(string);
        this.iyt = new SFVector3(sFVector3.x + SFDarkfallConfig.bpkg.x / 2.0f, 0.0f, sFVector3.z + SFDarkfallConfig.bpkg.z / 2.0f);
        this.iyv = this.izg == 0 ? SFAISpawntile$NavMeshState.NOT_AVAILABLE : SFAISpawntile$NavMeshState.INIT;
    }

    @Override
    public String toString() {
        return this.ObjectDescriptionFilename;
    }

    public SFAISpawntile(String string) {
        this.iys = string.substring(0, string.indexOf(46));
        this.iyt = null;
        this.setObjectDescriptionFilename(string);
    }

    @Override
    public void cleanUp() {
        this.iyv = SFAISpawntile$NavMeshState.NOT_AVAILABLE;
        this.djw();
        this.izh.clear();
        for (int i = 0; i < this.izg; ++i) {
            if (this.iyy[i].izj == null) continue;
            this.iyy[i].izj.crn();
        }
        super.cleanUp();
    }

    private String dkk() {
        Iterator iterator = this.iyx.entrySet().iterator();
        int n = SFAIConstants.asl(100);
        int n2 = 0;
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (n >= (n2 += ((Integer)entry.getValue()).intValue())) continue;
            return (String)entry.getKey();
        }
        return null;
    }

    private void dkl() {
        if (rep.wmp() && !"ff32".equalsIgnoreCase(this.iys)) {
            SFAIConstants.jaj.brs("SPAWNTILE " + this.iys + " is off the tutorial island - not spawned on the island instance.");
            this.iyv = SFAISpawntile$NavMeshState.NOT_AVAILABLE;
            return;
        }
        SFAIConstants.jaj.brs("SPAWNTILE " + this.iys + " STARTED LOADING!");
        this.ipd = new bfw("tnm_" + this.iys);
        SFAIConstants.jaj.brs("SPAWNTILE " + this.iys + " LOADED HEIGHTMAP!");
        if (this.ipd == null || !this.ipd.dme()) {
            this.iyv = SFAISpawntile$NavMeshState.NOT_AVAILABLE;
            return;
        }
        abq abq2 = (abq)this.MessageDelegator.cfs(7);
        abq2.afs = this.GUID;
        abq2.FileName = "tnm_" + this.iys;
        abq2.afq = false;
        abq2.afr = -1;
        this.MessageDelegator.aaa(abq2);
        this.iyv = SFAISpawntile$NavMeshState.REQUEST_LOAD;
    }

    private void aaa(aca aca2) {
        this.iyv = SFAISpawntile$NavMeshState.NOT_AVAILABLE;
        if (aca2.agn < 0) {
            return;
        }
        if (aca2.afk < 0) {
            return;
        }
        this.iyu = aca2.afk;
        abo abo2 = (abo)this.MessageDelegator.cfs(6);
        abo2.Position = this.iyt;
        abo2.Radius = 2000.0f;
        abo2.afn = 200;
        abo2.afo = this.iyu;
        abo2.afs = this.GUID;
        this.MessageDelegator.aaa(abo2);
        this.iyv = SFAISpawntile$NavMeshState.REQUEST_INIT_POS;
    }

    private void djw() {
        if (this.iyu < 0) {
            return;
        }
        abu abu2 = (abu)this.MessageDelegator.cfs(8);
        abu2.afs = this.GUID;
        abu2.afk = this.iyu;
        this.MessageDelegator.aaa(abu2);
    }

    private void aaa(aby aby2) {
        this.iyv = SFAISpawntile$NavMeshState.NOT_AVAILABLE;
        if (aby2.agn < 0) {
            return;
        }
        if (aby2.agj == null) {
            return;
        }
        if (aby2.agj.length == 0) {
            return;
        }
        this.agj = this.aao(aby2.agj);
        this.iyw = SFAIConstants.asl(this.agj.length);
        SFAIConstants.jaj.brp("SPAWNTILE " + this.iys + " READY!");
        this.iyv = SFAISpawntile$NavMeshState.READY;
    }

    private SFVector3[] aao(SFVector3[] sFVector3Array) {
        if (sFVector3Array == null) {
            return sFVector3Array;
        }
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < sFVector3Array.length; ++i) {
            if (sFVector3Array[i] == null || !(sFVector3Array[i].y >= SFAIConstants.cdyf)) continue;
            arrayList.add(sFVector3Array[i]);
        }
        if (arrayList.isEmpty() || arrayList.size() == sFVector3Array.length) {
            return sFVector3Array;
        }
        SFAIConstants.jaj.brp("SPAWNTILE " + this.iys + ": dropped " + (sFVector3Array.length - arrayList.size()) + " of " + sFVector3Array.length + " spawn positions below sea level.");
        return arrayList.toArray(new SFVector3[arrayList.size()]);
    }

    public void aaa(SFAIWildlife sFAIWildlife) {
        if (sFAIWildlife == null) {
            return;
        }
        if (this.iyv != SFAISpawntile$NavMeshState.READY) {
            return;
        }
        SFGUID sFGUID = sFAIWildlife.cwn();
        if (sFGUID == null) {
            return;
        }
        SFVector3 sFVector3 = sFAIWildlife.getPosition();
        if (sFVector3 == null) {
            return;
        }
        sFAIWildlife.aaa(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING, null);
        abn abn2 = (abn)this.MessageDelegator.cfs(5);
        abn2.afs = this.GUID;
        abn2.afk = this.iyu;
        abn2.afi = sFVector3;
        abn2.afm = false;
        this.izh.put(abn2.GUID, sFGUID);
        this.MessageDelegator.aaa(abn2);
    }

    public void aaa(SFAIWildlife sFAIWildlife, SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return;
        }
        if (sFAIWildlife == null) {
            return;
        }
        if (this.iyv != SFAISpawntile$NavMeshState.READY) {
            return;
        }
        SFGUID sFGUID = sFAIWildlife.cwn();
        if (sFGUID == null) {
            return;
        }
        SFVector3 sFVector32 = sFAIWildlife.getPosition();
        if (sFVector32 == null) {
            return;
        }
        sFAIWildlife.aaa(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING, null);
        SFVector3 sFVector33 = sFVector3.createCopy();
        double d = 2.0 * Math.random() * Math.PI;
        sFVector33.x += (f *= 0.5f + 0.5f * (float)Math.random()) * (float)Math.cos(d);
        sFVector33.z += f * (float)Math.sin(d);
        abm abm2 = (abm)this.MessageDelegator.cfs(4);
        abm2.afs = this.GUID;
        abm2.afk = this.iyu;
        abm2.afi = sFVector32;
        abm2.afl = sFVector33;
        abm2.afh = true;
        this.izh.put(abm2.GUID, sFGUID);
        this.MessageDelegator.aaa(abm2);
    }

    private void aaa(SFGUID sFGUID, int n, SFVector2[] sFVector2Array, int n2, int n3) {
        SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes;
        SFGUID sFGUID2 = (SFGUID)this.izh.remove(sFGUID);
        SFVector2[] sFVector2Array2 = null;
        if (sFGUID2 == null) {
            return;
        }
        if (n < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
        } else if (n2 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE;
        } else if (n3 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION;
        } else if (sFVector2Array.length == 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION;
        } else {
            sFVector2Array2 = sFVector2Array;
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY;
        }
        for (int i = 0; i < this.izg; ++i) {
            if (!this.aab(this.iyy[i].izj) || !sFGUID2.equals(this.iyy[i].izj.cwn())) continue;
            this.iyy[i].izj.aaa(sFAIInternalMessage$SFAIInternalMessageTypes, sFVector2Array2);
            break;
        }
    }

    private void aaa(abx abx2) {
        this.aaa(abx2.agm, abx2.agn, abx2.agi, abx2.agh, abx2.agg);
    }

    private void aaa(abw abw2) {
        this.aaa(abw2.agm, abw2.agn, abw2.agi, abw2.agh, abw2.agg);
    }

    @Override
    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        if (sFAIResponseBase instanceof aca) {
            this.aaa((aca)sFAIResponseBase);
        } else if (sFAIResponseBase instanceof aby) {
            this.aaa((aby)sFAIResponseBase);
        } else if (sFAIResponseBase instanceof abx) {
            this.aaa((abx)sFAIResponseBase);
        } else if (sFAIResponseBase instanceof abw) {
            this.aaa((abw)sFAIResponseBase);
        } else {
            super.receiveAIResponse(sFAIResponseBase);
        }
    }

    private void acg(double d) {
        for (int i = 0; i < this.izg; ++i) {
            if (this.iyy[i].izj == null) {
                String string;
                if (this.iyy[i].iyi > d || (string = this.dkk()) == null) continue;
                this.iyw = (this.iyw + 1) % this.agj.length;
                SFVector3 sFVector3 = this.agj[this.iyw];
                if (this.iyq != null) {
                    sFVector3 = this.iyq;
                }
                this.iyy[i].izj = new SFAIWildlife(string, this.MessageDelegator, sFVector3, this.ipd);
                this.abr(i, this.asi(i));
                continue;
            }
            if (!this.iyy[i].izj.cro()) continue;
            this.abr(i, i);
            this.ash(i);
            this.iyy[i].izj = null;
            this.iyy[i].iyi = d + 60.0 * SFAIConstants.aaf((double)this.iyz, (double)this.iza);
        }
    }

    private boolean aab(SFAIWildlife sFAIWildlife) {
        if (sFAIWildlife == null) {
            return false;
        }
        if (sFAIWildlife.cro()) {
            return false;
        }
        return sFAIWildlife.cwi();
    }

    private boolean asj(int n) {
        if (this.iyy[n].izj == null) {
            return false;
        }
        if (!this.iyy[n].izj.cwg()) {
            return false;
        }
        if (this.iyy[n].izk == n) {
            return false;
        }
        if (this.iyy[this.iyy[n].izk].izj == null) {
            return false;
        }
        SFVector3 sFVector3 = this.iyy[this.iyy[n].izk].izj.getPosition();
        float f = sFVector3.distanceLength(this.iyy[n].izj.getPosition());
        if (f > this.izf || f < this.ize) {
            return false;
        }
        if (f < (this.izf + this.ize) / 2.0f || !this.iyy[n].izj.cwl()) {
            this.iyy[n].izj.cws();
        } else {
            this.iyy[n].izj.cwr();
        }
        this.aaa(this.iyy[n].izj, sFVector3, 5.0f);
        return true;
    }

    private boolean aaa(int n, double d) {
        if (this.iyy[n].izj == null) {
            return false;
        }
        if (!this.iyy[n].izj.cwg() && !this.iyy[n].izj.cwh()) {
            return false;
        }
        int n2 = SFAIConstants.asl(this.izg);
        if (n2 == n) {
            return false;
        }
        if (this.iyy[n2].izj == null) {
            return false;
        }
        if (!this.iyy[n].izj.arp(this.iyy[n2].izj.getResourceType())) {
            return false;
        }
        SFVector3 sFVector3 = this.iyy[n2].izj.getPosition();
        if (sFVector3.distanceLength(this.iyy[n].izj.getPosition()) > this.izb) {
            return false;
        }
        this.iyy[n].izj.abj(d);
        return true;
    }

    private boolean ask(int n) {
        if (this.iyy[n].izj == null) {
            return false;
        }
        if (!this.iyy[n].izj.cwg()) {
            return false;
        }
        int n2 = SFAIConstants.asl(this.izg);
        if (n2 == n) {
            return false;
        }
        if (this.iyy[n2].izj == null) {
            return false;
        }
        if (!this.iyy[n2].izj.arp(this.iyy[n].izj.getResourceType())) {
            return false;
        }
        SFVector3 sFVector3 = this.iyy[n2].izj.getPosition();
        if (sFVector3.distanceLength(this.iyy[n].izj.getPosition()) > this.izc) {
            return false;
        }
        this.iyy[n].izj.cwr();
        this.aaa(this.iyy[n].izj, sFVector3, 5.0f);
        return true;
    }

    private void ach(double d) {
        for (int i = 0; i < this.izg; ++i) {
            if (!this.aab(this.iyy[i].izj)) continue;
            if (!this.iyy[i].izj.cwo()) {
                this.aaa(this.iyy[i].izj);
                continue;
            }
            if (!this.aaa(i, d) && !this.asj(i) && !this.ask(i)) continue;
        }
    }

    private void aci(double d) {
        for (int i = 0; i < this.izg; ++i) {
            if (!this.aab(this.iyy[i].izj) || !this.iyy[i].izj.cwj()) continue;
            SFVector3 sFVector3 = this.iyy[i].izj.getPosition();
            this.iyy[i].izj.cwk();
            for (int j = 0; j < this.izg; ++j) {
                if (i == j || !this.aab(this.iyy[j].izj)) continue;
                this.iyy[j].izj.aaa(sFVector3, d, this.izd);
            }
        }
    }

    private void abm(double d) {
        for (int i = 0; i < this.izg; ++i) {
            if (!this.aab(this.iyy[i].izj)) continue;
            this.iyy[i].izj.abm(d);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        switch (this.iyv.ordinal()) {
            case 0: {
                if (Math.random() < 0.05) {
                    this.dkl();
                }
                return;
            }
            case 2: {
                return;
            }
            case 3: {
                return;
            }
            case 4: {
                return;
            }
        }
        this.acg(sFGameTime.TotalTime);
        this.aci(sFGameTime.TotalTime);
        this.ach(sFGameTime.TotalTime);
        this.abm(sFGameTime.TotalTime);
    }
}

