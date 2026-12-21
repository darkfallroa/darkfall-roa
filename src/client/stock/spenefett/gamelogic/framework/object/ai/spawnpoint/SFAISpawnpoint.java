// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIGroupStrategyManager;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAILocalTargetManagerComplex;
import spenefett.gamelogic.framework.object.ai.spawnpoint.ChampionSpawn;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$InoperativeReason;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$LinkType;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$NavMeshState;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAISpawnSensor;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAISpawnTimer;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAISpawnpointStatData;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo$SpecialTypes;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetPriority;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFAISpawnpoint
extends cgf
implements bcp,
bfh,
cgj {
    private int iuo = 0;
    private boolean iup = false;
    private boolean iuq = false;
    private static boolean iur = false;
    private static final float ius = 1.35f;
    private static final float cmja = 45.0f;
    private static final int iut = 0;
    private static final int iuu = 1;
    private SFVector3 iuv;
    private int iuw;
    public final bfk iux = new bfk(this);
    private final bfl[] iuy = new bfl[2];
    private final bfm iuz = new bfm(this);
    private ChampionSpawn iva;
    private int ivb = -1;
    private final bgg ivc = new bgg(2.0);
    private SFAILinkedSpawnpointsGroup ivd;
    private SFAIGroupStrategyManager cdyd;
    private bfw ipd;
    private final TreeSet ive = ner.rzu();
    private Map iud = ner.rzk();
    private Map ivf = ner.rzk();
    private SFAISpawnpoint$NavMeshState ivg = SFAISpawnpoint$NavMeshState.MISSING;
    private final Map ivh = ner.rzk();
    private int ivi = 0;
    private int ivj = 1;
    private boolean ivk = true;
    private final Map ivl = ner.rzk();
    private final Map ivm = new LinkedHashMap(16, 0.75f, false);
    private final Map ivn = ner.rzk();
    private double ivo;
    private SFGUID dhk;
    private SFGUID ivp;
    private SFAISpawnpoint$SFAISpawnSensor ivq = SFAISpawnpoint$SFAISpawnSensor.UNREGISTERED;
    private boolean ivr;
    private final Map ivs = ner.aab(SFAISpawnpoint$SFAISpawnpointStatData.class);
    private cht ivt;
    private final nkt ivu = new nkt();
    private final Map ivv = new LinkedHashMap(16, 0.75f, false);
    private final LinkedHashSet ivw = new LinkedHashSet();
    private Object[] ivx;
    protected Map ivy;
    private SFVector3[] ccju;
    public SFGameTime ihy;
    double ivz = SFAIConstants.aaf(90.0, 150.0);
    double iwa = SFAIConstants.aaf(25.0, 30.0);
    private boolean iwb;
    private SFGUID iwc;
    private Map iwd = ner.rzk();
    private boolean iwe = false;
    private boolean iwf = false;
    private boolean iwg = false;
    private int iwh = 0;
    private double iwi = 0.0;
    private double iwj = 0.0;
    private boolean iwk = false;
    private double iwl = 0.0;
    private double iwm = 0.0;
    private boolean iwn = false;
    private boolean iwo = false;
    private double iwp = 0.0;
    private double iwq = 1.0;
    private double iwr = 0.0;
    private final nhw iws = new nhw("SFAISpawnpoint");
    private SFGUID iwt = null;
    private boolean egg = false;
    private boolean iwu = false;
    private boolean iwv = false;
    private static final int ccjv = 8;
    private static final float ccjw = 35.0f;
    private boolean ccjx;
    private final rff cmjb = new bfi(this);
    private Boolean cmjc;
    private int cmjd;
    protected int cdgw = 2015168;

    private float wot() {
        return Math.max(this.iuz.Radius * 1.35f, this.iuz.Radius + 45.0f);
    }

    public SFAISpawnpoint() {
        this.ObjectType = 53;
        for (int i = 0; i < this.iuy.length; ++i) {
            this.iuy[i] = new bfl(this);
        }
    }

    public void aac(SFGUID sFGUID, double d) {
        SFAIMonsterTarget sFAIMonsterTarget = (SFAIMonsterTarget)this.ivv.get(this.ivm.get(sFGUID));
        if (sFAIMonsterTarget == null) {
            return;
        }
        if (this.ivn.containsKey(sFAIMonsterTarget.boo())) {
            return;
        }
        bfn bfn2 = new bfn(this.ivo * 86400.0, d);
        this.ivn.put(sFAIMonsterTarget.boo(), bfn2);
    }

    public void aax(SFAIMonsterTarget sFAIMonsterTarget) {
        if (!this.ivv.containsKey(sFAIMonsterTarget.cwn())) {
            this.ivv.put(sFAIMonsterTarget.cwn(), sFAIMonsterTarget);
        }
        this.ivm.put(sFAIMonsterTarget.dop(), sFAIMonsterTarget.cwn());
    }

    @Override
    public void cleanUp() {
        if (this.ivy != null) {
            for (bfo bfo2 : this.ivy.values()) {
                if (!bfo2.dkd()) continue;
                bfo2.dkb().ahf("Spawnpoint's cleaning up");
            }
            this.ivy.clear();
        }
        this.agw(false);
        this.djx();
        this.djw();
        this.ivm.clear();
        this.ivv.clear();
        this.ivw.clear();
        this.ive.clear();
        this.ivl.clear();
        this.ivn.clear();
        this.iud.clear();
        this.iwd.clear();
        super.cleanUp();
    }

    public SFVector3 dht() {
        bfl bfl2 = this.iuy[this.ivi];
        if (bfl2.ixj == null || bfl2.ixj.length == 0 || bfl2.ixg == null) {
            return this.iuz.Position;
        }
        int n = bfl2.ixg[bfl2.ixh];
        bfl2.ixh = (bfl2.ixh + 1) % bfl2.ixj.length;
        for (int i = 0; i < bfl2.ixj.length - 1; ++i) {
            boolean bl;
            int n2 = (bfl2.ixh + i) % bfl2.ixj.length;
            if (n > 0 && bfl2.ixg[n2] >= n || (bl = this.acg(bfl2.ixj[n2])) != this.iux.ixc) continue;
            bfl2.ixh = n2;
            break;
        }
        int n3 = bfl2.ixh;
        bfl2.ixg[n3] = bfl2.ixg[n3] + 1;
        return bfl2.ixj[bfl2.ixh];
    }

    public SFVector3 ukr() {
        bfl bfl2 = this.iuy[this.ivi];
        if (bfl2 == null || bfl2.ixj == null || bfl2.ixj.length == 0) {
            return null;
        }
        return bfl2.ixj[SFAIConstants.asl(bfl2.ixj.length)];
    }

    public SFVector3 uks() {
        this.ukz();
        if (this.ccju == null || this.ccju.length == 0) {
            return null;
        }
        return this.ccju[SFAIConstants.asl(this.ccju.length)];
    }

    private void ukz() {
        int n;
        SFVector3[] sFVector3Array;
        int n2;
        if (this.ccjx) {
            return;
        }
        bfl bfl2 = this.iuy[this.ivi];
        if (bfl2 == null || bfl2.ixj == null || bfl2.ixj.length == 0) {
            return;
        }
        this.ccjx = true;
        ArrayList arrayList = ner.rzj();
        if (this.ccju != null) {
            for (SFVector3 sFVector3 : this.ccju) {
                arrayList.add(sFVector3);
            }
        }
        SFVector3[] sFVector3Array2 = ner.rzj();
        float f = 1225.0f;
        int n3 = 480;
        for (n2 = 0; sFVector3Array2.size() < 8 && n2 < 480; ++n2) {
            sFVector3Array = bfl2.ixj[SFAIConstants.asl(bfl2.ixj.length)];
            n = 1;
            for (SFVector3 sFVector3 : arrayList) {
                float f2 = sFVector3Array.x - sFVector3.x;
                float f3 = sFVector3Array.z - sFVector3.z;
                if (!(f2 * f2 + f3 * f3 < 1225.0f)) continue;
                n = 0;
                break;
            }
            if (n == 0) continue;
            sFVector3Array2.add(sFVector3Array);
            arrayList.add(sFVector3Array);
        }
        if (sFVector3Array2.isEmpty()) {
            return;
        }
        n2 = this.ccju == null ? 0 : this.ccju.length;
        sFVector3Array = new SFVector3[n2 + sFVector3Array2.size()];
        for (n = 0; n < n2; ++n) {
            sFVector3Array[n] = this.ccju[n];
        }
        for (n = 0; n < sFVector3Array2.size(); ++n) {
            sFVector3Array[n2 + n] = (SFVector3)sFVector3Array2.get(n);
        }
        this.ccju = sFVector3Array;
    }

    public SFVector3 aar(SFVector3 sFVector3, float f) {
        bfl bfl2 = this.iuy[this.ivi];
        if (sFVector3 == null || bfl2 == null || bfl2.ixj == null || bfl2.ixj.length == 0) {
            return null;
        }
        float f2 = f * f;
        ArrayList arrayList = ner.rzj();
        for (SFVector3 sFVector32 : bfl2.ixj) {
            float f3 = sFVector32.x - sFVector3.x;
            float f4 = sFVector32.z - sFVector3.z;
            if (!(f3 * f3 + f4 * f4 <= f2)) continue;
            arrayList.add(sFVector32);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (SFVector3)arrayList.get(SFAIConstants.asl(arrayList.size()));
    }

    public SFAIMonster aaa(SFAIMonster sFAIMonster, float f) {
        if (sFAIMonster == null || this.ivy == null) {
            return null;
        }
        SFAIMonsterTarget sFAIMonsterTarget = sFAIMonster.ctq();
        if (sFAIMonsterTarget == null) {
            return null;
        }
        SFVector3 sFVector3 = sFAIMonsterTarget.getPosition();
        if (sFVector3 == null) {
            return null;
        }
        float f2 = f * f;
        for (bfo bfo2 : this.ivy.values()) {
            float f3;
            float f4;
            SFVector3 sFVector32;
            SFAIMonsterTarget sFAIMonsterTarget2;
            SFAIMonster sFAIMonster2 = bfo2.dkb();
            if (sFAIMonster2 == null || sFAIMonster2 == sFAIMonster || sFAIMonster2.cro() || !sFAIMonster2.ukq() || (sFAIMonsterTarget2 = sFAIMonster2.ctq()) == null || (sFVector32 = sFAIMonsterTarget2.getPosition()) == null || !((f4 = sFVector32.x - sFVector3.x) * f4 + (f3 = sFVector32.z - sFVector3.z) * f3 <= f2)) continue;
            return sFAIMonster2;
        }
        return null;
    }

    public SFAIMonsterTarget aab(SFAIMonster sFAIMonster, float f) {
        if (sFAIMonster == null) {
            return null;
        }
        SFAIMonsterTarget sFAIMonsterTarget = sFAIMonster.ctq();
        if (sFAIMonsterTarget == null) {
            return null;
        }
        SFVector3 sFVector3 = sFAIMonsterTarget.getPosition();
        if (sFVector3 == null) {
            return null;
        }
        float f2 = f * f;
        for (SFAIMonsterTarget sFAIMonsterTarget2 : this.ivv.values()) {
            float f3;
            float f4;
            SFVector3 sFVector32;
            if (sFAIMonsterTarget2 == null || !sFAIMonsterTarget2.dph() || (sFVector32 = sFAIMonsterTarget2.getPosition()) == null || !((f4 = sFVector32.x - sFVector3.x) * f4 + (f3 = sFVector32.z - sFVector3.z) * f3 <= f2)) continue;
            return sFAIMonsterTarget2;
        }
        return null;
    }

    public SFVector3 aay(SFAIMonsterTarget sFAIMonsterTarget) {
        if (sFAIMonsterTarget == null) {
            return this.dht();
        }
        SFVector3 sFVector3 = sFAIMonsterTarget.getPosition();
        float f = sFAIMonsterTarget.cta();
        bfl bfl2 = this.iuy[this.ivi];
        if (bfl2.ixj == null || bfl2.ixj.length == 0) {
            return this.iuz.Position;
        }
        int n = bfl2.ixj.length;
        for (int i = 0; i < 2; ++i) {
            int n2;
            int n3 = 0;
            for (n2 = 0; n2 < n; ++n2) {
                bfl2.ixi[n2] = 0;
                float f2 = sFVector3.distanceLength(bfl2.ixj[n2]);
                if (f2 < 16.0f || f2 > 40.0f || i == 0 && (double)bda.aaa(sFVector3, f, bfl2.ixj[n2]) > 1.0471975511965976) continue;
                bfl2.ixi[n2] = ++n3;
            }
            if (n3 < 8) continue;
            n2 = 1 + SFAIConstants.asl(n3);
            for (int j = 0; j < bfl2.ixj.length; ++j) {
                if (bfl2.ixi[j] != n2) continue;
                return bfl2.ixj[j];
            }
        }
        return bfl2.ixj[SFAIConstants.asl(n)];
    }

    @Override
    public void aab(SFAIInternalMessage sFAIInternalMessage) {
        double d = sFAIInternalMessage.crh();
        if (d <= 0.0) {
            this.aad(sFAIInternalMessage);
        } else {
            sFAIInternalMessage.abf(this.ihy.TotalTime + d);
            this.ive.add(sFAIInternalMessage);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        Object object2;
        this.ihy = sFGameTime;
        if (SFAIConstants.cdyx) {
            this.utn().akw(this.ihy.TotalTime);
        }
        if (this.ivc.acn(this.ihy.TotalTime)) {
            this.djh();
        }
        this.djg();
        if (!this.djd()) {
            return;
        }
        boolean bl = this.djf();
        if (!this.dje()) {
            return;
        }
        if (SFAISpawnpointLimiter.asg(this.iuz.dnv)) {
            bl = false;
        }
        this.djk();
        this.djy();
        this.alp(this.ihy.TotalTime);
        if (this.iwn) {
            bl = false;
        }
        if (this.iva.isActive()) {
            this.iva.doTick(this.ihy);
            if (this.iva.dgo()) {
                this.egg = true;
                if (!this.iva.dgr()) {
                    return;
                }
                if (!this.iwn) {
                    this.ivy = this.iva.dgs();
                    this.iuz.dnv = this.iva.dgt();
                    this.iud = this.iva.dgu();
                } else if (this.ihy.TotalTime > this.iwm + this.iwi) {
                    this.aaa(SFAILinkedSpawnpointsGroup$InoperativeReason.CHAMPION_STAGE_PASSED);
                    this.iwn = false;
                }
            } else {
                this.egg = false;
                if (this.ihy.TotalTime < this.iwj + this.iwl) {
                    return;
                }
            }
        }
        if (this.diw() && !this.iux.ixc && this.iwe) {
            this.diy();
        }
        if (!rfe.aaa(this.ivy, this.iuz.dnv, bl, this.cmjb)) {
            return;
        }
        if (!this.iwd.isEmpty() && this.ihy.TotalTime >= this.iwp) {
            this.iwp = this.ihy.TotalTime + this.iwq;
            object2 = this.iwd.entrySet().iterator();
            while (object2.hasNext()) {
                object = (bfj)((Map.Entry)object2.next()).getValue();
                if (!((bfj)object).acc(this.ihy.TotalTime)) continue;
                object2.remove();
            }
        }
        if (this.ihy.TotalTime >= this.iwr) {
            this.iwr = this.ihy.TotalTime + 10.0;
            object2 = this.djq();
            if (object2 != null && !object2.isEmpty()) {
                object = object2.iterator();
                while (object.hasNext()) {
                    SFAIMonsterTarget sFAIMonsterTarget = (SFAIMonsterTarget)object.next();
                    sFAIMonsterTarget.ajw(sFAIMonsterTarget.boo());
                }
            }
        }
    }

    public void aab(bfo bfo2) {
        String string;
        if (SFAIConstants.ahm(this.ahc(false)) && bfo2.acd(this.ihy.TotalTime) && !this.iwu) {
            string = SFResourceConstants.brt(SFGamelogicInfo.sby().arm(this.ahc(false)));
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFAIConstants.ahn(this.ahc(false));
            this.aae(sFChatConstants$ChatNotificationType, new nmc(SFGamelogicInfo.ajs(this.getPosition())));
            this.iwu = true;
            this.iwv = false;
        }
        if (SFAIConstants.ahm(this.ahc(false)) && this.iwu && bfo2.dkb() != null && !this.iwv && (string = SFResourceConstants.brt(SFGamelogicInfo.sby().arm(this.ahc(false)))) != null && bfo2.dkb().cto() != 0.0f && bfo2.dkb().ctn() != 0.0f && bfo2.dkb().cto() < bfo2.dkb().ctn() / 1000.0f) {
            this.iwv = true;
        }
    }

    public boolean aac(bfo bfo2) {
        this.aju(bfo2.dkb().ctc());
        if (this.ivb == bfo2.dkb().getResourceType()) {
            this.iva.dgl();
            return false;
        }
        int n = 60;
        boolean bl = bfo2.dkb().cvd();
        if (bl) {
            bfo2.ace(0.0);
        } else if (this.iva.dgo()) {
            bfo2.asf(this.iva.dgv());
            bfo2.acf(this.ihy.TotalTime);
            this.iux.ixf = bfo2.dkc();
        } else {
            double d = this.ihy.TotalTime + (double)(this.iuz.ixl * (float)n);
            double d2 = this.ihy.TotalTime + (double)(this.iuz.ixk * (float)n);
            if (d < this.iux.ixf && d2 > this.iux.ixf) {
                bfo2.ace(this.iux.ixf + SFAIConstants.dkv());
            } else {
                if (this.iwg) {
                    bfo2.asf((int)((this.iuz.ixm + this.iuz.ixk) / 2.0f) * n);
                } else {
                    bfo2.asf((int)SFAIConstants.aaf((double)this.iuz.ixl, (double)this.iuz.ixk) * n);
                }
                bfo2.acf(this.ihy.TotalTime);
            }
            this.iux.ixf = bfo2.dkc();
        }
        bfo2.aaa(null);
        ++this.iwh;
        int n2 = this.iuw = --this.iuw >= 0 ? this.iuw : 0;
        if (this.iuw == 0) {
            this.iwe = true;
            this.iwn = false;
        }
        if (this.iuw > this.iuz.dnv / 2) {
            this.iwg = false;
        }
        return true;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        SFAISpawnpoint sFAISpawnpoint = (SFAISpawnpoint)object;
        if (this.iuz.Name == null ? sFAISpawnpoint.iuz.Name != null : !this.iuz.Name.equals(sFAISpawnpoint.iuz.Name)) {
            return false;
        }
        if (this.iuz.Position == null ? sFAISpawnpoint.iuz.Position != null : !this.iuz.Position.equals(sFAISpawnpoint.iuz.Position)) {
            return false;
        }
        return !(this.GUID == null ? sFAISpawnpoint.GUID != null : !this.GUID.equals(sFAISpawnpoint.GUID));
    }

    public Collection dhu() {
        return this.ivv.values();
    }

    private void alp(double d) {
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ivv.values()) {
            if (sFAIMonsterTarget == null || !sFAIMonsterTarget.dpe()) continue;
            sFAIMonsterTarget.alq(d);
        }
    }

    public SFAIMonsterTarget aaq(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return null;
        }
        SFAIMonsterTarget sFAIMonsterTarget = null;
        float f2 = f * f;
        for (SFAIMonsterTarget sFAIMonsterTarget2 : this.ivv.values()) {
            float f3;
            if (sFAIMonsterTarget2 == null || !sFAIMonsterTarget2.dpe() || !((f3 = SFVector3.distanceSquared(sFAIMonsterTarget2.getPosition(), sFVector3)) <= f2)) continue;
            f2 = f3;
            sFAIMonsterTarget = sFAIMonsterTarget2;
        }
        return sFAIMonsterTarget;
    }

    public SFAIGroupStrategyManager utn() {
        if (this.cdyd == null) {
            this.cdyd = new SFAIGroupStrategyManager(this);
        }
        return this.cdyd;
    }

    public bfw dhv() {
        return this.ipd;
    }

    @Override
    public SFVector3 ctd() {
        return this.iuv;
    }

    public final float dhw() {
        return this.iuz.ixk;
    }

    public final float dhx() {
        return this.iuz.ixl;
    }

    public int dhy() {
        return this.iuz.ixn;
    }

    public int dhz() {
        return this.iuz.ixo;
    }

    public final Map dia() {
        return this.iud;
    }

    @Override
    public final String getName() {
        return this.iuz.Name.toLowerCase();
    }

    public final String dib() {
        return this.iuz.ixp.toLowerCase();
    }

    public SFAINavMeshGenerator$SFAINavMeshType dic() {
        return this.iuz.ixq;
    }

    public boolean did() {
        return this.iuz.ixu;
    }

    public String die() {
        return this.iuz.ixv;
    }

    public int dif() {
        return this.iuz.ixw;
    }

    public float dig() {
        return this.iuz.ixx;
    }

    public boolean dih() {
        return this.iuo >= this.dif();
    }

    public Collection dii() {
        ArrayList arrayList = ner.rzj();
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ivv.values()) {
            if (sFAIMonsterTarget.dpj()) continue;
            arrayList.add(sFAIMonsterTarget);
        }
        return arrayList;
    }

    public int cti() {
        return this.iuw;
    }

    @Override
    public final SFVector3 getPosition() {
        return this.iuz.Position;
    }

    public final float dij() {
        return this.iuz.Radius;
    }

    public final double dik() {
        return this.ivo == 0.0 ? 0.1 : this.ivo;
    }

    public SFAIMonster ajp(SFGUID sFGUID) {
        if (!this.ivy.containsKey(sFGUID)) {
            return null;
        }
        return ((bfo)this.ivy.get(sFGUID)).dkb();
    }

    public void aaa(SFAIMonsterTarget sFAIMonsterTarget, SFAIMonsterTarget sFAIMonsterTarget2, float f) {
        if (!SFAIConstants.cdyo) {
            return;
        }
        if (sFAIMonsterTarget == null || sFAIMonsterTarget2 == null || f <= 0.0f) {
            return;
        }
        SFGUID sFGUID = sFAIMonsterTarget.cwn();
        for (bfo bfo2 : this.ivy.values()) {
            SFAILocalTargetManagerComplex sFAILocalTargetManagerComplex;
            SFAIMonster sFAIMonster = bfo2.dkb();
            if (sFAIMonster == null || (sFAILocalTargetManagerComplex = sFAIMonster.ctf()) == null || !sFAILocalTargetManagerComplex.utl().bpp(sFGUID)) continue;
            sFAILocalTargetManagerComplex.aac(sFAIMonsterTarget2, f);
        }
    }

    public final SFGUID dil() {
        return this.ivp;
    }

    public void ada(SFGUID sFGUID, SFGUID sFGUID2) {
        if (!SFAIConstants.cdyo) {
            return;
        }
        if (sFGUID == null || sFGUID2 == null) {
            SFAIConstants.jaj.brp("taunt rejected: null guid (marked=" + String.valueOf(sFGUID) + " caster=" + String.valueOf(sFGUID2) + ")");
            return;
        }
        SFAIMonster sFAIMonster = this.ajp(sFGUID);
        if (sFAIMonster == null) {
            SFAIConstants.jaj.brp("taunt rejected: " + String.valueOf(sFGUID) + " is not a monster of this spawnpoint");
            return;
        }
        SFAILocalTargetManagerComplex sFAILocalTargetManagerComplex = sFAIMonster.ctf();
        if (sFAILocalTargetManagerComplex == null) {
            SFAIConstants.jaj.brp("taunt rejected: " + String.valueOf(sFGUID) + " has no threat table - not a grounded monster");
            return;
        }
        SFAIMonsterTarget sFAIMonsterTarget = this.ajq(sFGUID2);
        if (sFAIMonsterTarget == null) {
            SFAIConstants.jaj.brp("taunt rejected: caster " + String.valueOf(sFGUID2) + " is not a tracked target of this spawnpoint");
            return;
        }
        SFAIConstants.jaj.brp("taunt applied: " + String.valueOf(sFGUID) + " onto caster " + String.valueOf(sFGUID2));
        sFAILocalTargetManagerComplex.abe(sFAIMonsterTarget);
    }

    public SFAIMonsterTarget ajq(SFGUID sFGUID) {
        if (this.ivv.containsKey(sFGUID)) {
            return (SFAIMonsterTarget)this.ivv.get(sFGUID);
        }
        if (this.ivm.containsKey(sFGUID)) {
            return (SFAIMonsterTarget)this.ivv.get(this.ivm.get(sFGUID));
        }
        return null;
    }

    public SFGameTime ctu() {
        return this.ihy;
    }

    public chs aaz(SFAIMonsterTarget sFAIMonsterTarget) {
        if (sFAIMonsterTarget == null) {
            return null;
        }
        if (!sFAIMonsterTarget.dph()) {
            return null;
        }
        if (this.ivt == null) {
            return null;
        }
        return this.ivt.ava(sFAIMonsterTarget.dop());
    }

    public Object[] dim() {
        return this.ivx;
    }

    public boolean aba(SFAIMonsterTarget sFAIMonsterTarget) {
        return this.ajq(sFAIMonsterTarget.cwn()) != null;
    }

    @Override
    public void initialize() {
        this.iuz.dnv = this.iuz.ixn;
        this.djp();
        this.ivy = ner.dwc(this.iuz.dnv);
        float f = SFAIConstants.aab(this.iuz.ixq);
        assert (f >= 0.0f);
        this.iuz.Radius = this.iuz.Radius > f ? f : this.iuz.Radius;
        this.ivd = lsz.bhc(this.iuz.Name);
        if (this.ivd != null) {
            this.ivd.aaa(this, SFAILinkedSpawnpointsGroup$InoperativeReason.DEFAULT);
        } else {
            this.djt();
        }
        this.dju();
        this.ivg = SFAISpawnpoint$NavMeshState.REQUEST_LOAD;
        if (this.wov()) {
            SFAIConstants.jaj.brs(String.valueOf(this) + " is off the tutorial island - dormant on the island instance.");
            this.ivg = SFAISpawnpoint$NavMeshState.MISSING;
        }
        this.ivt = (cht)this.MessageDelegator.kbw().kbs().aad(net.bpbm);
        if (this.ivt == null) {
            // empty if block
        }
        this.agw(true);
        if (SFAIConstants.izx) {
            abj abj2 = (abj)this.MessageDelegator.cfs(9);
            abj2.afb = "path_names.txt";
            abj2.afc = "path_sizes.txt";
            abj2.afs = this.GUID;
            this.MessageDelegator.aaa(abj2);
            SFAIConstants.izx = false;
        }
        if (!bfu.dlj().isInitialized()) {
            bfu.dlj().setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(bfu.dlj());
        }
        super.initialize();
    }

    public final boolean din() {
        return this.ivd != null;
    }

    public boolean ajr(SFGUID sFGUID) {
        return this.ivn.containsKey(sFGUID);
    }

    @Override
    public boolean dhj() {
        return this.ivk;
    }

    public boolean abb(SFAIMonsterTarget sFAIMonsterTarget) {
        return sFAIMonsterTarget != null && sFAIMonsterTarget.dpj() && this.ivy.get(sFAIMonsterTarget.cwn()) != null;
    }

    public boolean cva() {
        return this.ivr;
    }

    public boolean dio() {
        return this.ivi == 1;
    }

    public boolean dip() {
        return this.iuz.ixr > 0.0f;
    }

    public void aaa(boolean bl, SFGUID sFGUID, String string, String string2) {
        SFGUID sFGUID2;
        if (sFGUID == null) {
            return;
        }
        if (string == null) {
            return;
        }
        gwr gwr2 = (gwr)this.MessageDelegator.aap(11075, this.GUID, net.bpcm);
        SFGUID[] sFGUIDArray = new SFGUID[1];
        String[] stringArray = new String[1];
        String[] stringArray2 = new String[1];
        String[] stringArray3 = new String[1];
        sFGUIDArray[0] = sFGUID2 = sFGUID;
        stringArray[0] = string;
        stringArray2[0] = "AI" + sFGUID2.getNodeID() + sFGUID2.getObjectSpaceGUID() + sFGUID2.getObjectGUID();
        stringArray3[0] = string2;
        gwr2.ajzu = bl;
        gwr2.ajzv = sFGUIDArray;
        gwr2.ajzw = stringArray;
        gwr2.ajzx = stringArray2;
        gwr2.ajzy = stringArray3;
        gwr2.Type = 1;
        this.MessageDelegator.abd(gwr2);
    }

    public void agw(boolean bl) {
        gwr gwr2 = (gwr)this.MessageDelegator.aap(11075, this.GUID, net.bpcm);
        SFGUID[] sFGUIDArray = new SFGUID[1];
        String[] stringArray = new String[1];
        String[] stringArray2 = new String[1];
        String[] stringArray3 = new String[1];
        sFGUIDArray[0] = this.GUID;
        stringArray[0] = "Spawnpoint";
        stringArray2[0] = "SPAWN" + this.GUID.getNodeID() + this.GUID.getObjectSpaceGUID() + this.GUID.getObjectGUID();
        stringArray3[0] = "" + this.iuz.Radius;
        gwr2.ajzu = bl;
        gwr2.ajzv = sFGUIDArray;
        gwr2.ajzw = stringArray;
        gwr2.ajzy = stringArray3;
        gwr2.ajzx = stringArray2;
        gwr2.Type = 2;
        this.MessageDelegator.abd(gwr2);
        if (!bl) {
            return;
        }
        gvt gvt2 = (gvt)this.MessageDelegator.aap(11077, this.GUID, net.bpcm);
        gvt2.Position = this.iuz.Position;
        this.MessageDelegator.abd(gvt2);
    }

    public void aaa(SFAISpawnpoint$NavMeshState sFAISpawnpoint$NavMeshState) {
        this.ivg = sFAISpawnpoint$NavMeshState;
    }

    public void aaa(SFAIMonsterTarget sFAIMonsterTarget, SFGUID sFGUID, float f) {
        if (sFAIMonsterTarget == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        SFAIMonsterTarget sFAIMonsterTarget2 = this.ajq(sFGUID);
        if (sFAIMonsterTarget2 == null || !sFAIMonsterTarget2.dpj()) {
            return;
        }
        bfo bfo2 = (bfo)this.ivy.get(sFAIMonsterTarget2.cwn());
        if (bfo2 == null) {
            return;
        }
        SFAIMonster sFAIMonster = bfo2.dkb();
        if (sFAIMonster != null) {
            sFAIMonster.aaa(sFAIMonsterTarget, f);
        }
    }

    public void aaa(SFAIMonsterTarget sFAIMonsterTarget, SFGUID sFGUID, bse bse2) {
        if (sFAIMonsterTarget == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        SFAIMonsterTarget sFAIMonsterTarget2 = this.ajq(sFGUID);
        if (sFAIMonsterTarget2 == null) {
            return;
        }
        if (this.iva.dgo()) {
            this.iva.aru(sFAIMonsterTarget.getResourceType());
        }
        if (!sFAIMonsterTarget2.dpj()) {
            if (sFAIMonsterTarget.dpj()) {
                this.aaa(sFAIMonsterTarget, sFAIMonsterTarget2, bse2);
            }
            this.aac(sFAIMonsterTarget, sFAIMonsterTarget2);
            this.aad(sFAIMonsterTarget, sFAIMonsterTarget2);
            if (this.did() && !this.dih() && sFAIMonsterTarget.getDisplayName() != null && !sFAIMonsterTarget.getDisplayName().equals(this.die())) {
                ++this.iuo;
            }
            return;
        }
        bfo bfo2 = (bfo)this.ivy.get(sFAIMonsterTarget2.cwn());
        if (bfo2 == null) {
            return;
        }
        SFAIMonster sFAIMonster = bfo2.dkb();
        if (sFAIMonster != null) {
            sFAIMonster.aac(sFAIMonsterTarget);
        }
    }

    private void aac(SFAIMonsterTarget sFAIMonsterTarget, SFAIMonsterTarget sFAIMonsterTarget2) {
        SFGUID sFGUID;
        if (!SFGamelogicInfo.sby().adz(sFAIMonsterTarget.getResourceType(), SFResourceConstants.ucn)) {
            return;
        }
        SFVector3 sFVector3 = sFAIMonsterTarget.getPosition();
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            return;
        }
        SFGUID sFGUID2 = sFGUID = sFAIMonsterTarget2 != null ? sFAIMonsterTarget2.boo() : null;
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID3 = net.acu(net.ccta, sFGUID.getNodeID());
        qal qal2 = (qal)this.MessageDelegator.aap(6172, this.GUID, sFGUID3);
        qal2.Position = sFVector3;
        qal2.ResourceType = sFAIMonsterTarget.getResourceType();
        qal2.ccrg = 2;
        qal2.dqd = sFGUID;
        this.MessageDelegator.abc(qal2);
    }

    private void aad(SFAIMonsterTarget sFAIMonsterTarget, SFAIMonsterTarget sFAIMonsterTarget2) {
        SFGUID sFGUID;
        if (!SFGamelogicInfo.sby().adz(sFAIMonsterTarget.getResourceType(), SFResourceConstants.ucn)) {
            return;
        }
        SFGUID sFGUID2 = sFGUID = sFAIMonsterTarget2 != null ? sFAIMonsterTarget2.boo() : null;
        if (sFGUID == null) {
            return;
        }
        qak qak2 = (qak)this.MessageDelegator.aap(34561, this.GUID, sFGUID);
        qak2.anq = sFAIMonsterTarget.getResourceType();
        this.MessageDelegator.abc(qak2);
    }

    private void aaa(SFAIMonsterTarget sFAIMonsterTarget, SFAIMonsterTarget sFAIMonsterTarget2, bse bse2) {
        Object object3;
        Iterator iterator;
        Object object22;
        if (!SFGamelogicInfo.sby().adz(sFAIMonsterTarget.getResourceType(), SFResourceConstants.ucn)) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        Collection collection = this.ivv.values();
        for (Object object22 : collection) {
            if (!((SFAIMonsterTarget)object22).dph() || !this.iwd.containsKey(((SFAIMonsterTarget)object22).cwn())) continue;
            arrayList2.add(object22);
            if (object22 == sFAIMonsterTarget2 || sFAIMonsterTarget2.azj() == null || !nle.aaj(sFAIMonsterTarget2.azj(), ((SFAIMonsterTarget)object22).azj())) continue;
            arrayList.add(object22);
        }
        bfo bfo2 = (bfo)this.ivy.get(sFAIMonsterTarget.cwn());
        if (bfo2 != null && (object22 = bfo2.dkb()) != null) {
            iterator = ((SFAIMonster)object22).cwd();
            for (Object object3 : iterator.keySet()) {
                bfj bfj2;
                SFAIMonsterTarget sFAIMonsterTarget3 = (SFAIMonsterTarget)this.ivv.get(object3);
                if (sFAIMonsterTarget3 == null || (bfj2 = (bfj)this.iwd.get(sFAIMonsterTarget3.cwn())) == null) continue;
                if (!arrayList2.contains(sFAIMonsterTarget3)) {
                    arrayList2.add(sFAIMonsterTarget3);
                }
                if (sFAIMonsterTarget3 == sFAIMonsterTarget2 || arrayList.contains(sFAIMonsterTarget3)) continue;
                arrayList.add(sFAIMonsterTarget3);
            }
        }
        this.aab(sFAIMonsterTarget2, arrayList);
        object22 = (deb)SFGamelogicInfo.sdk().get(sFAIMonsterTarget.getResourceType());
        if (object22 != null) {
            iterator = ner.rzj();
            if (arrayList2.size() > ((deb)object22).uav) {
                iterator = this.aae(((deb)object22).uav, arrayList2);
            } else {
                iterator.addAll(arrayList2);
            }
            if (((deb)object22).uaw != null && !((deb)object22).uaw.isEmpty()) {
                Object object4 = iterator.iterator();
                while (object4.hasNext()) {
                    object3 = (SFAIMonsterTarget)object4.next();
                    this.aaa((SFAIMonsterTarget)object3, sFAIMonsterTarget.getResourceType());
                }
            }
            if (((deb)object22).uax != null && !((deb)object22).uax.isEmpty()) {
                this.aaa(sFAIMonsterTarget, (List)((Object)iterator));
            }
        }
        this.aaa(sFAIMonsterTarget, sFAIMonsterTarget2, bse2, arrayList);
        this.aab(sFAIMonsterTarget, sFAIMonsterTarget2, bse2, arrayList);
        for (Object object4 : arrayList) {
            if (object4 == null) continue;
            object3 = (fme)this.MessageDelegator.aap(12548, this.getGUID(), ((SFAIMonsterTarget)object4).dos());
            bse2.hjk = ((SFAIMonsterTarget)object4).dos();
            bse2.hjl = ((SFAIMonsterTarget)object4).getResourceType();
            bse2.msa = true;
            ((fme)object3).ahsd = bse2;
            ((fme)object3).Position = sFAIMonsterTarget.getPosition();
            this.MessageDelegator.abd((SFMessageBase)object3);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void aaa(SFAIMonsterTarget sFAIMonsterTarget, SFAIMonsterTarget sFAIMonsterTarget2, bse bse2, List list) {
        Map map2 = ner.rzk();
        ArrayList arrayList = ner.rzj();
        arrayList.add(sFAIMonsterTarget2);
        arrayList.addAll(list);
        for (Object object : arrayList) {
            void object2;
            if (object == null || !((SFAIMonsterTarget)object).dph() || ((SFAIMonsterTarget)object).azj() == null || net.boys.equals(((SFAIMonsterTarget)object).azj()) || ((SFAIMonsterTarget)object).boo() == null) continue;
            List list2 = (List)map2.get(((SFAIMonsterTarget)object).azj());
            if (list2 == null) {
                ArrayList arrayList2 = ner.rzj();
                map2.put(((SFAIMonsterTarget)object).azj(), arrayList2);
            }
            if (object2.contains(((SFAIMonsterTarget)object).boo())) continue;
            object2.add(((SFAIMonsterTarget)object).boo());
        }
        if (map2.isEmpty()) {
            return;
        }
        int n = bse2 instanceof bsc ? ((bsc)bse2).hjm : 0;
        for (Map.Entry entry : map2.entrySet()) {
            List list3 = (List)entry.getValue();
            rag rag2 = (rag)this.MessageDelegator.aap(17966, this.getGUID(), (SFGUID)entry.getKey());
            rag2.anq = sFAIMonsterTarget.getResourceType();
            rag2.ajvz = n;
            rag2.ckpk = bse2.TargetObjectGUID;
            rag2.ajvo = sFAIMonsterTarget.getPosition();
            rag2.afoe = sFAIMonsterTarget2.boo();
            rag2.ckpn = list3.toArray(new SFGUID[list3.size()]);
            this.MessageDelegator.abd(rag2);
        }
    }

    private void aab(SFAIMonsterTarget sFAIMonsterTarget, SFAIMonsterTarget sFAIMonsterTarget2, bse bse2, List list) {
        Object object;
        Object object22;
        if (sFAIMonsterTarget == null || sFAIMonsterTarget2 == null || bse2 == null || bse2.TargetObjectGUID == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        Set set2 = ner.rzl();
        ArrayList arrayList2 = ner.rzj();
        arrayList2.add(sFAIMonsterTarget2);
        if (list != null) {
            arrayList2.addAll(list);
        }
        for (Object object22 : arrayList2) {
            if (object22 == null || !((SFAIMonsterTarget)object22).dph() || ((SFAIMonsterTarget)object22).boo() == null || !set2.add(((SFAIMonsterTarget)object22).boo())) continue;
            arrayList.add(object22);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SFGUID sFGUID = SFAISpawnpoint.abi(sFAIMonsterTarget2);
        object22 = (bfo)this.ivy.get(sFAIMonsterTarget.cwn());
        SFAIMonster sFAIMonster = object22 != null ? ((bfo)object22).dkb() : null;
        Map map2 = sFAIMonster != null ? sFAIMonster.cwd() : null;
        int n = arrayList.size();
        SFGUID[] sFGUIDArray = new SFGUID[n];
        SFGUID[] sFGUIDArray2 = new SFGUID[n];
        Float[] floatArray = new Float[n];
        for (int i = 0; i < n; ++i) {
            object = (SFAIMonsterTarget)arrayList.get(i);
            sFGUIDArray[i] = ((SFAIMonsterTarget)object).boo();
            sFGUIDArray2[i] = SFAISpawnpoint.abi((SFAIMonsterTarget)object);
            floatArray[i] = map2 != null ? (Float)map2.get(((SFAIMonsterTarget)object).cwn()) : null;
        }
        int[] nArray = rky.aaa(sFGUIDArray, sFGUIDArray2, floatArray, sFGUID, sFAIMonsterTarget.ctn());
        object = ner.rzk();
        for (SFAIMonsterTarget sFAIMonsterTarget3 : this.ivv.values()) {
            if (sFAIMonsterTarget3 == null || !sFAIMonsterTarget3.dph() || sFAIMonsterTarget3.boo() == null) continue;
            SFAISpawnpoint.aaa((Map)object, SFAISpawnpoint.abi(sFAIMonsterTarget3), sFAIMonsterTarget3.boo());
        }
        for (int i = 0; i < n; ++i) {
            SFAISpawnpoint.aaa((Map)object, sFGUIDArray2[i], sFGUIDArray[i]);
        }
        String string = String.valueOf(rmw.bwl(bse2.TargetObjectGUID));
        for (int i = 0; i < n; ++i) {
            feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), sFGUIDArray[i]);
            feg2.rjq = 113;
            feg2.agzz = rmw.aoj(nArray[i], ((Set)object.get(sFGUIDArray2[i])).size());
            feg2.agzy = string;
            this.MessageDelegator.abd(feg2);
        }
    }

    private void aab(SFAIMonsterTarget sFAIMonsterTarget, List list) {
        Set set2 = ner.rzl();
        SFAISpawnpoint.aaa(set2, sFAIMonsterTarget);
        for (SFAIMonsterTarget sFAIMonsterTarget2 : list) {
            SFAISpawnpoint.aaa(set2, sFAIMonsterTarget2);
        }
        if (set2.isEmpty()) {
            return;
        }
        for (SFAIMonsterTarget sFAIMonsterTarget2 : this.ivv.values()) {
            SFGUID sFGUID;
            if (sFAIMonsterTarget2 == null || sFAIMonsterTarget2 == sFAIMonsterTarget || !sFAIMonsterTarget2.dph() || sFAIMonsterTarget2.boo() == null || (sFGUID = sFAIMonsterTarget2.azj()) == null || !set2.contains(sFGUID) || list.contains(sFAIMonsterTarget2)) continue;
            list.add(sFAIMonsterTarget2);
        }
    }

    private static void aaa(Set set2, SFAIMonsterTarget sFAIMonsterTarget) {
        SFGUID sFGUID;
        SFGUID sFGUID2 = sFGUID = sFAIMonsterTarget == null ? null : sFAIMonsterTarget.azj();
        if (sFGUID != null && !net.boys.equals(sFGUID)) {
            set2.add(sFGUID);
        }
    }

    private static void aaa(Map map2, SFGUID sFGUID, SFGUID sFGUID2) {
        Set set2 = (Set)map2.get(sFGUID);
        if (set2 == null) {
            set2 = ner.rzl();
            map2.put(sFGUID, set2);
        }
        set2.add(sFGUID2);
    }

    private static SFGUID abi(SFAIMonsterTarget sFAIMonsterTarget) {
        SFGUID sFGUID = sFAIMonsterTarget.azj();
        return sFGUID != null && !net.boys.equals(sFGUID) ? sFGUID : sFAIMonsterTarget.boo();
    }

    private void aaa(SFAIMonsterTarget sFAIMonsterTarget, List list) {
        ddr[] ddrArray = dds.bqb(sFAIMonsterTarget.getResourceType());
        if (ddrArray == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        Random random = new Random();
        for (ddr ddr2 : ddrArray) {
            SFAIMonsterTarget sFAIMonsterTarget2 = (SFAIMonsterTarget)list.get(random.nextInt(list.size()));
            if (arrayList.contains(sFAIMonsterTarget2)) continue;
            arrayList.add(sFAIMonsterTarget2);
            this.aaa(new ddr[]{ddr2}, sFAIMonsterTarget2.boo());
        }
    }

    private void aaa(SFAIMonsterTarget sFAIMonsterTarget, int n) {
        deb deb2 = (deb)SFGamelogicInfo.sdk().get(n);
        if (deb2 == null || deb2.uaw == null || deb2.uaw.isEmpty()) {
            return;
        }
        ddr[] ddrArray = dds.bqa(n);
        if (ddrArray == null) {
            return;
        }
        if (sFAIMonsterTarget == null) {
            return;
        }
        this.aaa(ddrArray, sFAIMonsterTarget.boo());
    }

    private void aaa(ddr[] ddrArray, SFGUID sFGUID) {
        int[] nArray = new int[ddrArray.length];
        int[] nArray2 = new int[ddrArray.length];
        afn[] afnArray = null;
        for (int i = 0; i < ddrArray.length; ++i) {
            nArray[i] = ddrArray[i].ResourceType;
            nArray2[i] = ddrArray[i].gjm;
            if (ddrArray[i].caq == null) continue;
            afnArray = new afn[]{new afn(ddrArray[i].caq)};
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.GUID, sFGUID);
        fww2.aikp = false;
        fww2.ResourceTypes = nArray;
        fww2.ahtg = nArray2;
        fww2.aiko = afnArray;
        this.MessageDelegator.abd(fww2);
    }

    private List aae(int n, List list) {
        bfj[] bfjArray = new bfj[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            bfjArray[i] = (bfj)this.iwd.get(((SFAIMonsterTarget)list.get(i)).cwn());
        }
        bfj[] bfjArray2 = new bfj[n];
        for (int i = 0; i < n; ++i) {
            bfj bfj2 = bfjArray[0];
            int n2 = 0;
            for (int j = 0; j < bfjArray.length; ++j) {
                if (bfj2 == null || bfjArray[j] == null || !(bfj2.iwz < bfjArray[j].iwz)) continue;
                bfj2 = bfjArray[j];
                n2 = j;
            }
            bfjArray2[i] = bfj2;
            bfjArray[n2].iwz = 0.0f;
        }
        ArrayList arrayList = ner.rzj();
        for (bfj bfj3 : bfjArray2) {
            SFAIMonsterTarget sFAIMonsterTarget = (SFAIMonsterTarget)this.ivv.get(bfj3.dqd);
            arrayList.add(sFAIMonsterTarget);
        }
        return arrayList;
    }

    public void aab(SFAIMonsterTarget sFAIMonsterTarget, SFAIMonsterTarget sFAIMonsterTarget2) {
        SFVector3 sFVector3 = sFAIMonsterTarget.ctj();
        ArrayList<SFAIMonsterTarget> arrayList = new ArrayList<SFAIMonsterTarget>();
        Collection collection = this.ivv.values();
        for (SFAIMonsterTarget sFAIMonsterTarget3 : collection) {
            float f;
            if (!sFAIMonsterTarget3.dph() || sFAIMonsterTarget3.aqf() == -1000 || arrayList.contains(sFAIMonsterTarget3)) continue;
            if (sFAIMonsterTarget3 == sFAIMonsterTarget2) {
                arrayList.add(sFAIMonsterTarget3);
                continue;
            }
            if (!this.iuz.ixs || sFAIMonsterTarget2.azj() == null || !nle.aaj(sFAIMonsterTarget2.azj(), sFAIMonsterTarget3.azj()) || sFVector3 == null || SFVector3.distance(sFAIMonsterTarget3.getPosition(), sFVector3) > this.iuz.ixt || !((double)(f = bda.aaa(sFAIMonsterTarget3.getPosition(), sFAIMonsterTarget3.cta(), sFVector3)) < 0.7853981633974483)) continue;
            arrayList.add(sFAIMonsterTarget3);
        }
        float f = sFAIMonsterTarget.ctn() * this.iuz.ixr / (float)arrayList.size() * 1.0f;
        for (SFAIMonsterTarget sFAIMonsterTarget4 : arrayList) {
            if (sFAIMonsterTarget4 == null) continue;
            emj emj2 = (emj)this.MessageDelegator.aap(23298, this.GUID, sFAIMonsterTarget4.boo());
            emj2.afow = f;
            emj2.afov = true;
            emj2.afox = sFAIMonsterTarget.getGUID();
            this.MessageDelegator.abd(emj2);
        }
    }

    @Override
    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        switch (sFAIResponseBase.abi()) {
            case 5: {
                this.aaa((aca)sFAIResponseBase);
                break;
            }
            case 6: {
                this.aaa((acc)sFAIResponseBase);
                break;
            }
            case 1: {
                abw abw2 = (abw)sFAIResponseBase;
                this.aaa((SFGUID)this.ivl.remove(abw2.agm), abw2.agn, abw2.agh, abw2.agg, abw2.agi);
                break;
            }
            case 2: {
                abx abx2 = (abx)sFAIResponseBase;
                this.aaa((SFGUID)this.ivl.remove(abx2.agm), abx2.agn, abx2.agh, abx2.agg, abx2.agi);
                break;
            }
            case 4: {
                abz abz2 = (abz)sFAIResponseBase;
                this.aaa((SFGUID)this.ivl.remove(abz2.agm), abz2.agn, abz2.agk, abz2.afp);
                break;
            }
            case 3: {
                this.aaa((aby)sFAIResponseBase);
                break;
            }
            default: {
                super.receiveAIResponse(sFAIResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13331: {
                this.aaa((elw)sFMessageBase);
                break;
            }
            case 13325: {
                break;
            }
            case 11080: {
                this.aaa((gyx)sFMessageBase);
                break;
            }
            case 13319: {
                this.aaa((elr)sFMessageBase);
                break;
            }
            case 13321: {
                this.aaa((elt)sFMessageBase);
                break;
            }
            case 12837: {
                this.aaa((eqw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0) {
            return;
        }
        int n = sFResponseBase.roa();
        switch (n) {
            case 512: {
                this.dhk = ((mtm)sFResponseBase).gau();
                break;
            }
            case 532: {
                this.aaa((mtn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public boolean aac(SFGUID sFGUID, SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        if (this.ivg == SFAISpawnpoint$NavMeshState.LOCK_AND_LOAD) {
            abp abp2 = (abp)this.MessageDelegator.cfs(1);
            abp2.afs = this.GUID;
            abp2.afk = this.iuy[this.ivi].ID;
            abp2.afp = sFVector3;
            this.ivl.put(abp2.GUID, sFGUID);
            this.MessageDelegator.aaa(abp2);
            return true;
        }
        return false;
    }

    public boolean aaa(SFVector3 sFVector3, SFGUID sFGUID, SFVector3 sFVector32, boolean bl) {
        if (sFVector3 == null) {
            return false;
        }
        if (sFVector32 == null) {
            return false;
        }
        if (this.ivg == SFAISpawnpoint$NavMeshState.LOCK_AND_LOAD) {
            abm abm2 = (abm)this.MessageDelegator.cfs(4);
            abm2.afs = this.GUID;
            abm2.afk = this.iuy[this.ivi].ID;
            abm2.afi = sFVector32;
            abm2.afl = sFVector3;
            abm2.afh = bl;
            this.ivl.put(abm2.GUID, sFGUID);
            this.MessageDelegator.aaa(abm2);
            return true;
        }
        return false;
    }

    public boolean aaa(SFGUID sFGUID, SFVector3 sFVector3, boolean bl) {
        if (sFVector3 == null) {
            return false;
        }
        if (this.ivg == SFAISpawnpoint$NavMeshState.LOCK_AND_LOAD) {
            abn abn2 = (abn)this.MessageDelegator.cfs(5);
            abn2.afs = this.GUID;
            abn2.afk = this.iuy[this.ivi].ID;
            abn2.afi = sFVector3;
            abn2.afm = bl;
            this.ivl.put(abn2.GUID, sFGUID);
            this.MessageDelegator.aaa(abn2);
            return true;
        }
        return false;
    }

    public void aaa(bfw bfw2) {
        this.ipd = bfw2;
    }

    public final void aes(float f) {
        this.iuz.ixk = f;
    }

    public final void aet(float f) {
        this.iuz.ixl = f;
    }

    public final void aeu(float f) {
        this.iuz.ixm = f;
    }

    public void arx(int n) {
        this.iuz.ixn = n;
    }

    public void ary(int n) {
        this.iuz.ixo = n;
    }

    public final void aaj(Map map2) {
        this.iud = map2;
        this.ivf = map2;
        this.aak(map2);
    }

    public final void ahi(String string) {
        this.iuz.Name = string.toLowerCase();
        this.iwb = this.iuz.Name.contains("dungeon");
    }

    public final void ahj(String string) {
        this.iuz.ixp = string.toLowerCase();
    }

    public void aaa(SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType) {
        this.iuz.ixq = sFAINavMeshGenerator$SFAINavMeshType;
    }

    @Override
    public void aaa(SFAILinkedSpawnpointsGroup sFAILinkedSpawnpointsGroup, boolean bl) {
        if (this.ivd != sFAILinkedSpawnpointsGroup) {
            return;
        }
        this.ivk = bl;
        if (this.ivk) {
            this.djt();
        } else {
            this.djx();
        }
    }

    public final void acf(SFVector3 sFVector3) {
        this.iuz.Position = sFVector3;
        if (this.iuz.Position != null) {
            this.iuv = this.iuz.Position.createCopy();
        }
    }

    public final void aev(float f) {
        this.iuz.Radius = f;
    }

    public final void aan(SFVector3[] sFVector3Array) {
        this.ccju = sFVector3Array;
    }

    public final void aew(float f) {
        this.iuz.ixr = f;
    }

    public final void agx(boolean bl) {
        this.iuz.ixs = bl;
    }

    public final void aex(float f) {
        this.iuz.ixt = f;
    }

    public final void agy(boolean bl) {
        this.iuz.ixu = bl;
    }

    public final void aaa(ChampionSpawn championSpawn) {
        this.iva = championSpawn;
    }

    public final void abx(double d) {
        this.iwj = d;
        this.iwl = this.ihy.TotalTime;
        this.aaa(SFAILinkedSpawnpointsGroup$InoperativeReason.CHAMPION_STAGE_FAILED);
        this.iuz.dnv = this.iuz.ixn;
        this.ivy = ner.dwc(this.iuz.dnv);
        this.iud = this.ivf;
    }

    public final void aby(double d) {
        this.iwi = d;
        this.iwm = this.ihy.TotalTime;
        this.iwn = true;
    }

    public void abz(double d) {
        this.iwi = d;
        this.iwm = this.ihy.TotalTime;
        this.aaa(SFAILinkedSpawnpointsGroup$InoperativeReason.CHAMPION_STAGE_PASSED);
    }

    public final void agz(boolean bl) {
        this.iuz.iya = bl;
    }

    public final boolean diq() {
        return this.iuz.iya;
    }

    public final void arz(int n) {
        this.iuz.ixz = n;
    }

    public final int dir() {
        return this.iuz.ixz;
    }

    public final void aha(boolean bl) {
        this.iuz.iyb = bl;
    }

    public boolean dis() {
        return this.iuz.iyb;
    }

    public void aca(double d) {
        this.iuz.iyc = d;
    }

    public double dit() {
        return this.iuz.iyc;
    }

    public void asa(int n) {
        this.iuz.iyd = n;
    }

    public int diu() {
        return this.iuz.iyd;
    }

    public void asb(int n) {
        this.iuz.iye = n;
    }

    public int div() {
        return this.iuz.iye;
    }

    public final void ahb(boolean bl) {
        this.iuz.ixy = bl;
    }

    public boolean diw() {
        return this.iuz.ixy;
    }

    public final void bwa(boolean bl) {
        this.iuz.cmjh = bl;
        if (bl) {
            this.ahb(false);
        }
    }

    public boolean wou() {
        return this.iuz.cmjh;
    }

    public float dix() {
        float f = 0.0f;
        int n = 0;
        for (bfo bfo2 : this.ivy.values()) {
            SFAIMonsterTarget sFAIMonsterTarget;
            SFAIMonster sFAIMonster = bfo2.iyg;
            float f2 = 0.0f;
            if (sFAIMonster != null && (sFAIMonsterTarget = bfo2.iyg.ctq()) != null) {
                f2 = sFAIMonsterTarget.ctn();
            }
            f += f2;
            ++n;
        }
        if (n > 0 && f > 0.0f) {
            return f / (float)n;
        }
        return 0.0f;
    }

    public final void aad(SFGUID sFGUID, float f) {
        bfj bfj2 = (bfj)this.iwd.get(sFGUID);
        if (bfj2 != null) {
            bfj2.aaa(f, this.ihy.TotalTime);
        } else {
            bfj2 = new bfj(this, sFGUID, f);
            this.iwd.put(sFGUID, bfj2);
        }
    }

    public final void ahk(String string) {
        this.iuz.ixv = string;
    }

    public final void asc(int n) {
        this.iuz.ixw = n;
    }

    public final void aey(float f) {
        this.iuz.ixx = f;
    }

    public final void acb(double d) {
        this.ivo = d <= 0.0 ? 0.1 : d;
    }

    public final void ajs(SFGUID sFGUID) {
        this.ivp = sFGUID;
    }

    public void abh(double d) {
        if (this.ivr) {
            return;
        }
        this.ivr = true;
        SFAISpawnpoint$SFAISpawnTimer sFAISpawnpoint$SFAISpawnTimer = SFAISpawnpoint$SFAISpawnTimer.GLOBAL_SPECIAL_DELAY;
        this.ivu.aaa(this.ihy.TotalTime + d, (Object)sFAISpawnpoint$SFAISpawnTimer);
    }

    public final void aab(Object[] objectArray) {
        this.ivx = objectArray;
    }

    @Override
    public String toString() {
        return String.format("Spawnpoint: %s at %s with radius [%f]", this.iuz.Name, this.iuz.Position, Float.valueOf(this.iuz.Radius));
    }

    public boolean ajt(SFGUID sFGUID) {
        SFGUID sFGUID2 = null;
        for (Map.Entry entry : this.ivy.entrySet()) {
            if (!((bfo)entry.getValue()).dkd() || !SFGUID.equal(((bfo)entry.getValue()).dkb().ctc(), sFGUID)) continue;
            sFGUID2 = (SFGUID)entry.getKey();
            break;
        }
        if (sFGUID2 == null) {
            return false;
        }
        this.ivy.put(sFGUID, (bfo)this.ivy.remove(sFGUID2));
        return true;
    }

    private void aak(Map map2) {
        if (this.iuz.cmjh) {
            this.ahb(false);
            return;
        }
        int n = 100;
        for (String string : map2.keySet()) {
            if (!SFResourceConstants.aqg(string)) {
                this.ahb(false);
                return;
            }
            int n2 = SFResourceConstants.aqh(string);
            if (n2 >= n) continue;
            n = n2;
        }
        this.ahb(true);
        if (this.iwb && n > 5) {
            n = 5;
        }
        this.asb(n);
    }

    private void diy() {
        double d;
        bfo bfo2 = this.diz();
        if (bfo2 == null) {
            return;
        }
        double d2 = bfo2.dkc();
        double d3 = d2 - this.ihy.TotalTime;
        if (d3 > (d = (double)(this.iuz.ixk * 60.0f)) * 0.4) {
            double d4 = d3 / d;
            if (d4 > this.iuz.iyc) {
                this.asd(this.iuz.iyd);
                this.iwf = true;
            }
            this.aae(d2, d4);
            this.iwg = true;
        } else if (d3 > 0.0) {
            if (this.iuz.dnv > this.iuz.ixn) {
                this.asd(-1);
            }
            this.aae(d2, 0.0);
            this.iwg = true;
        } else {
            if (this.iuz.dnv > this.iuz.ixn) {
                this.asd(-2);
            }
            this.iwe = false;
        }
    }

    private void asd(int n) {
        this.iuz.dnv += n;
        if (this.iuz.dnv > this.iuz.ixn + this.iuz.iye) {
            this.iuz.dnv = this.iuz.ixn + this.iuz.iye;
        }
        if (this.iuz.dnv < this.iuz.ixo) {
            this.iuz.dnv = this.iuz.ixo;
        }
    }

    private bfo diz() {
        bfo bfo2 = null;
        Iterator iterator = this.ivy.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            bfo bfo3 = (bfo)entry.getValue();
            if (bfo3.dkc() - this.ihy.TotalTime < 0.0) {
                if (bfo3.dkb() != null) continue;
                iterator.remove();
                continue;
            }
            if (bfo2 != null && !(bfo2.dkc() > bfo3.dkc())) continue;
            bfo2 = bfo3;
        }
        return bfo2;
    }

    private bfo dja() {
        bfo bfo2 = null;
        for (Map.Entry entry : this.ivy.entrySet()) {
            bfo bfo3 = (bfo)entry.getValue();
            if (bfo2 != null && !(bfo2.dkc() < bfo3.dkc())) continue;
            bfo2 = bfo3;
        }
        return bfo2;
    }

    private void aae(double d, double d2) {
        double d3 = d - this.ihy.TotalTime;
        double d4 = d3 * d2;
        double d5 = d - d4;
        double d6 = 0.0;
        for (Map.Entry entry : this.ivy.entrySet()) {
            bfo bfo2 = (bfo)entry.getValue();
            if (bfo2.dkb() != null) continue;
            bfo2.ace(d5 + d6);
            bfo2.asf((int)this.iuz.ixm * 60);
            d6 += 0.5;
        }
        this.iux.ixf = this.dja().dkc();
        this.iwe = false;
    }

    private int djb() {
        float f = 0.0f;
        int n = 0;
        if (this.iwd.size() > 1) {
            bfj bfj2;
            for (Map.Entry entry : this.iwd.entrySet()) {
                bfj2 = (bfj)entry.getValue();
                if (!(bfj2.iwz > f)) continue;
                f = bfj2.iwz;
            }
            for (Map.Entry entry : this.iwd.entrySet()) {
                if (!(f > 0.0f)) continue;
                bfj2 = (bfj)entry.getValue();
                if (!((double)bfj2.iwz >= (double)f * 0.25)) continue;
                ++n;
            }
        } else {
            return this.iwd.size();
        }
        return n;
    }

    private void aaa(SFAISpawnpoint$SFAISpawnpointStatData sFAISpawnpoint$SFAISpawnpointStatData) {
        Integer n = (Integer)this.ivs.get((Object)sFAISpawnpoint$SFAISpawnpointStatData);
        n = n == null ? Integer.valueOf(1) : Integer.valueOf(n + 1);
        this.ivs.put(sFAISpawnpoint$SFAISpawnpointStatData, n);
    }

    private boolean djc() {
        int n = 0;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        for (Map.Entry entry : this.ivy.entrySet()) {
            SFVector3 sFVector32;
            SFAIMonster sFAIMonster = ((bfo)entry.getValue()).dkb();
            if (sFAIMonster == null || (sFVector32 = sFAIMonster.getPosition()) == null) continue;
            ++n;
            sFVector3.add(sFVector32);
        }
        if (n < 1) {
            return false;
        }
        sFVector3.multiply(1.0f / (float)n);
        float f = sFVector3.distanceLength(this.iuz.Position);
        return f < 0.9f * this.iuz.Radius;
    }

    private boolean wov() {
        if (!rep.wmp() || this.iuz.Position == null) {
            return false;
        }
        String string = SFDarkfallConfig.ajj(this.iuz.Position);
        return string == null || !"ff32".equalsIgnoreCase(string);
    }

    private boolean djd() {
        switch (this.ivg.ordinal()) {
            case 0: 
            case 1: 
            case 2: 
            case 4: 
            case 7: {
                return false;
            }
            case 3: {
                break;
            }
            case 5: {
                this.selfDestruct();
                this.MessageDelegator.bel(this.GUID);
                return false;
            }
            case 6: {
                this.djn();
                return false;
            }
            default: {
                return false;
            }
        }
        return !bga.jfc;
    }

    protected boolean dje() {
        switch (this.ivq.ordinal()) {
            case 0: {
                return true;
            }
            case 1: 
            case 2: 
            case 3: {
                return false;
            }
        }
        return false;
    }

    private boolean djf() {
        SFAILinkedSpawnpointsGroup$InoperativeReason sFAILinkedSpawnpointsGroup$InoperativeReason;
        boolean bl;
        block21: {
            block20: {
                if (this.ivd != null && !this.ivk && Math.random() < 0.1 && !this.ivd.aaa(this)) {
                    this.ivd.aab(this);
                    int n = this.djj();
                    if (n > -1) {
                        this.ivi = 1;
                        this.iuy[this.ivi].ID = n;
                        this.aaa(n, 50.0f, this.ivd.dhl());
                        this.ivg = SFAISpawnpoint$NavMeshState.LOADED;
                        SFAISpawnpoint$SFAISpawnTimer sFAISpawnpoint$SFAISpawnTimer = SFAISpawnpoint$SFAISpawnTimer.UPDATE_SPAWN;
                        this.ivu.aaa(this.ihy.TotalTime + 4.0, (Object)sFAISpawnpoint$SFAISpawnTimer);
                    }
                    return false;
                }
                if (!this.ivk) {
                    return false;
                }
                if (this.dio() && this.djc()) {
                    this.ahd(false);
                    this.iux.ixd = -1.0;
                    this.ivi = 0;
                    return false;
                }
                boolean bl2 = this.djr();
                boolean bl3 = this.djs();
                if (!bl2) {
                    this.iux.ixd = this.ihy.TotalTime;
                }
                if (!bl3) {
                    this.iux.ixe = this.ihy.TotalTime;
                }
                if (this.ivd == null && this.iux.ixd < 0.0 && this.iux.ixe < 0.0) {
                    return false;
                }
                if (this.ivd != null && this.iux.ixd < 0.0) {
                    this.iux.ixd = this.ihy.TotalTime - this.ivz / 2.0;
                }
                bl = false;
                sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.INVALID;
                if (bl2) {
                    bl = true;
                }
                if (this.iux.ixd < 0.0) break block20;
                double d = this.ihy.TotalTime - this.iux.ixd;
                double d2 = this.iva.dgo() ? 15.0 : this.ivz;
                if (!(d > d2)) break block21;
            }
            bl = true;
            sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.NOPLAYERS;
        }
        if (SFAIConstants.jab || this.dio()) {
            bl = false;
            sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.INVALID;
        }
        if (this.ivd != null && this.iux.ixe >= 0.0 && this.ihy.TotalTime - this.iux.ixe > this.iwa) {
            if (this.dio()) {
                bl = true;
                sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.DEFAULT;
            } else if (SFAIConstants.dkw() < 0.6f) {
                this.iux.ixe = -1.0;
            } else {
                bl = true;
                sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.NOSPAWNS;
            }
        }
        if (SFAIConstants.jaa) {
            bl = true;
            sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.DEFAULT;
        }
        if (sFAILinkedSpawnpointsGroup$InoperativeReason != SFAILinkedSpawnpointsGroup$InoperativeReason.INVALID) {
            this.aaa(sFAILinkedSpawnpointsGroup$InoperativeReason);
        }
        return !bl;
    }

    private void djg() {
        SFAISpawnpoint$SFAISpawnTimer sFAISpawnpoint$SFAISpawnTimer = (SFAISpawnpoint$SFAISpawnTimer)((Object)this.ivu.aiy(this.ihy.TotalTime));
        if (sFAISpawnpoint$SFAISpawnTimer == null) {
            return;
        }
        switch (sFAISpawnpoint$SFAISpawnTimer.ordinal()) {
            case 1: {
                this.ahd(true);
                break;
            }
            case 0: {
                this.ivr = false;
            }
        }
    }

    private boolean acg(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        if (this.ivv == null) {
            return false;
        }
        Collection collection = this.ivv.values();
        for (SFAIMonsterTarget sFAIMonsterTarget : collection) {
            float f;
            if (!sFAIMonsterTarget.dph() || (double)SFVector3.distance(sFAIMonsterTarget.getPosition(), sFVector3) > 40.0 || !((double)(f = bda.aaa(sFAIMonsterTarget.getPosition(), sFAIMonsterTarget.cta(), sFVector3)) < 0.7853981633974483)) continue;
            return true;
        }
        return false;
    }

    private void aad(SFAIInternalMessage sFAIInternalMessage) {
        SFGUID sFGUID = sFAIInternalMessage.crk();
        if (sFGUID.equals(this.GUID)) {
            this.aac(sFAIInternalMessage);
        } else if (sFGUID.equals(SFAIInternalMessage.iec)) {
            for (bfo bfo2 : this.ivy.values()) {
                SFGUID sFGUID2;
                SFAIMonster sFAIMonster;
                if (bfo2 == null || !bfo2.dkd() || (sFAIMonster = bfo2.dkb()).cro() || (sFGUID2 = sFAIInternalMessage.crl()).equals(sFAIMonster.ctc())) continue;
                if (sFAIMonster.cvb()) {
                    sFAIMonster.aac(sFAIInternalMessage);
                    continue;
                }
                SFAIInternalMessage sFAIInternalMessage2 = new SFAIInternalMessage(sFGUID2, sFAIMonster.ctc(), sFAIInternalMessage.crj());
                sFAIInternalMessage2.abf(2.0);
                sFAIInternalMessage2.aag(sFAIInternalMessage.cri());
                sFAIInternalMessage2.ahe("Monster " + String.valueOf(sFAIMonster) + " not tracked");
                this.aab(sFAIInternalMessage2);
            }
        } else {
            bfo bfo3 = (bfo)this.ivy.get(sFGUID);
            if (bfo3 == null || !bfo3.dkd()) {
                return;
            }
            SFAIMonster sFAIMonster = bfo3.dkb();
            if (sFAIMonster.cro()) {
                return;
            }
            if (sFAIMonster.cvb()) {
                sFAIMonster.aac(sFAIInternalMessage);
            } else {
                this.aaa(sFAIInternalMessage, 2.0, "Monster " + String.valueOf(sFAIMonster) + " not tracked");
            }
        }
    }

    private void aaa(SFAILinkedSpawnpointsGroup$InoperativeReason sFAILinkedSpawnpointsGroup$InoperativeReason) {
        if (sFAILinkedSpawnpointsGroup$InoperativeReason == SFAILinkedSpawnpointsGroup$InoperativeReason.INVALID) {
            return;
        }
        for (bfo bfo2 : this.ivy.values()) {
            SFAIMonster sFAIMonster = bfo2.dkb();
            if (sFAIMonster == null || !sFAIMonster.ahf("Spawnpoint is stopping the spawning business")) continue;
            bfo2.aaa(null);
            bfo2.ace(0.0);
        }
        if (this.iva != null && this.iva.dgo() && sFAILinkedSpawnpointsGroup$InoperativeReason != SFAILinkedSpawnpointsGroup$InoperativeReason.CHAMPION_STAGE_PASSED) {
            this.iva.dgm();
            this.ivy = ner.dwc(this.iuz.dnv);
            this.iud = this.ivf;
        }
        this.iuw = 0;
        this.iwg = false;
        this.aaa(SFAISpawnpoint$SFAISpawnpointStatData.ACTIVATIONS);
        this.iuz.dnv = this.iuz.ixn;
        this.iwd.clear();
        this.iwh = 0;
        this.iux.ixd = -1.0;
        this.iux.ixe = -1.0;
        this.iux.ixc = true;
        this.ivi = 0;
        if (this.ivd != null) {
            this.ivd.aaa(this, sFAILinkedSpawnpointsGroup$InoperativeReason);
            this.uni();
        }
    }

    protected void uni() {
        if (this.ivv != null) {
            for (SFAIMonsterTarget sFAIMonsterTarget : this.ivv.values()) {
                if (sFAIMonsterTarget == null) continue;
                try {
                    sFAIMonsterTarget.cww();
                }
                catch (Exception exception) {
                    SFAIConstants.jaj.brs("Failed to terminate tracked target " + String.valueOf(sFAIMonsterTarget) + ": " + String.valueOf(exception));
                }
            }
            this.ivv.clear();
        }
        if (this.ivm != null) {
            this.ivm.clear();
        }
    }

    private void djh() {
        double d = this.ihy.TotalTime;
        while (!this.ive.isEmpty() && ((SFAIInternalMessage)this.ive.first()).crh() < d) {
            SFAIInternalMessage sFAIInternalMessage = (SFAIInternalMessage)this.ive.pollFirst();
            assert (sFAIInternalMessage.crh() > 0.0);
            this.aad(sFAIInternalMessage);
        }
    }

    private SFGUID dji() {
        SFGUID sFGUID;
        if (this.ivj == Integer.MAX_VALUE) {
            assert (this.ivy.size() != Integer.MAX_VALUE);
            this.ivj = 1;
        }
        if (this.ivy.containsKey(sFGUID = new SFGUID(this.ivj++))) {
            this.dji();
        }
        return sFGUID;
    }

    private String ahc(boolean bl) {
        return this.aah(bl, false);
    }

    private String aah(boolean bl, boolean bl2) {
        Object object;
        assert (this.iud.size() > 0) : "Nothing to spawn";
        String string = "";
        int n = 0;
        int n2 = SFAIConstants.dkz();
        if (bl2 && this.did() && this.dih() && !this.iva.dgo() && (float)n2 < this.dig()) {
            this.iuo = 0;
            return this.die();
        }
        if (bl && this.iva.dgo() && this.iva.dgn() && !this.iva.itq && (object = this.iva.dgq().dhi()) != null && ((bfg)object).ResourceName != null && !((bfg)object).ResourceName.equals("")) {
            this.iva.itq = true;
            this.ivb = SFGamelogicInfo.sby().arm(((bfg)object).ResourceName);
            return ((bfg)object).ResourceName;
        }
        for (Map.Entry entry : this.iud.entrySet()) {
            if (n2 >= (n += ((Integer)entry.getValue()).intValue())) continue;
            string = (String)entry.getKey();
            break;
        }
        return string;
    }

    private int djj() {
        if (this.dio()) {
            return -1;
        }
        if (!this.ivk) {
            return -1;
        }
        if (this.ivd == null) {
            return -1;
        }
        if (this.ivd.dhm() != SFAILinkedSpawnpointsGroup$InoperativeReason.NOSPAWNS) {
            return -1;
        }
        for (Map.Entry entry : this.ivh.entrySet()) {
            if (!((String)entry.getValue()).contains(this.ivd.dhq())) continue;
            return (Integer)entry.getKey();
        }
        return -1;
    }

    private void djk() {
        if (SFAIConstants.izz && !iur) {
            iur = true;
        } else if (!SFAIConstants.izz && iur) {
            iur = false;
            this.ivn.clear();
        }
    }

    private void djl() {
        this.iuz.ixp = "nm_" + this.iuz.Name;
        SFAINavMeshGenerator sFAINavMeshGenerator = SFAINavMeshGenerator.aaa(this.iuz.Position, this.iuz.Radius, this.iuz.ixq, this.iuz.ixp);
        sFAINavMeshGenerator.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(sFAINavMeshGenerator);
        bga.aaa(sFAINavMeshGenerator, this);
    }

    private void aaa(aby aby2) {
        SFVector3[] sFVector3Array = aby2.agj;
        if (sFVector3Array.length == 0) {
            // empty if block
        }
        ArrayList<SFVector3> arrayList = new ArrayList<SFVector3>(40);
        for (SFVector3 sFVector3 : sFVector3Array) {
            if (sFVector3 == null) continue;
            arrayList.add(sFVector3);
        }
        if (arrayList.isEmpty()) {
            // empty if block
        }
        bfl bfl2 = this.iuy[this.ivi];
        bfl2.ixj = arrayList.toArray(new SFVector3[arrayList.size()]);
        if (bfl2.ixj.length > 0) {
            bfl2.ixg = new int[bfl2.ixj.length];
            bfl2.ixi = new int[bfl2.ixj.length];
        }
        float f = Float.MAX_VALUE;
        if (this.ivi == 0) {
            for (SFVector3 sFVector3 : bfl2.ixj) {
                float f2 = SFVector3.distanceSquared(this.iuz.Position, sFVector3);
                if (!(f2 < f)) continue;
                f = f2;
                this.iuv = sFVector3.createCopy();
            }
        }
        this.ivg = SFAISpawnpoint$NavMeshState.LOCK_AND_LOAD;
    }

    private void aaa(aca aca2) {
        boolean bl = this.djo().equalsIgnoreCase(aca2.FileName);
        if (aca2.agn < 0) {
            if (bl) {
                this.ivg = SFAISpawnpoint$NavMeshState.NOT_AVAILABLE;
            }
        } else {
            assert (aca2.afk >= 0);
            if (bl) {
                this.iuy[0].ID = aca2.afk;
                this.aaa(aca2.afk, this.iuz.Radius, this.iuz.Position);
                this.ivg = SFAISpawnpoint$NavMeshState.LOADED;
                if (this.iuz.ixq == SFAINavMeshGenerator$SFAINavMeshType.AIR || this.iuz.ixq == SFAINavMeshGenerator$SFAINavMeshType.UNDERWATER) {
                    this.ipd = new bfw(this.iuz.ixp);
                    if (this.ipd == null || !this.ipd.dme()) {
                        this.selfDestruct();
                        this.MessageDelegator.bel(this.GUID);
                    }
                }
            } else {
                this.ivh.put(aca2.afk, aca2.FileName);
            }
        }
    }

    private void aaa(SFGUID[] sFGUIDArray, int[] nArray, SFVector3[] sFVector3Array) {
        assert (nArray != null && sFVector3Array != null && nArray.length == sFVector3Array.length && nArray.length == sFGUIDArray.length);
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            SFAIMonsterTarget$SFAITargetPriority sFAIMonsterTarget$SFAITargetPriority;
            SFAIMonsterTarget$SFAITargetType sFAIMonsterTarget$SFAITargetType;
            SFAIMonsterTarget sFAIMonsterTarget;
            SFGUID sFGUID;
            int n;
            block19: {
                Set set2;
                block21: {
                    block20: {
                        block18: {
                            n = nArray[i];
                            if (n <= 0) continue;
                            sFGUID = sFGUIDArray[i];
                            if (SFDarkfallConfig.sah() && (sFGUID.getObjectSpaceGUID() != 5000 ? sFGUIDArray[i].getNodeID() != 7000 : sFGUID.getNodeID() == 3) || (sFAIMonsterTarget = (SFAIMonsterTarget)this.ivv.get(sFGUID)) != null) continue;
                            set2 = ner.rzl();
                            ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
                            do {
                                if ((ngx2 = SFGamelogicInfo.sby().aai(ngx2)) == null) continue;
                                set2.add(ngx2.getType());
                            } while (ngx2 != null);
                            sFAIMonsterTarget$SFAITargetType = null;
                            sFAIMonsterTarget$SFAITargetPriority = null;
                            if (!set2.contains(SFResourceConstants.ucs)) break block18;
                            sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.PLAYER;
                            sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGH;
                            break block19;
                        }
                        if (!set2.contains(SFResourceConstants.ucw)) break block20;
                        sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.WILDLIFE;
                        sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.LOWEST;
                        break block19;
                    }
                    if (!set2.contains(SFResourceConstants.ucn)) break block21;
                    sFAIMonsterTarget$SFAITargetType = this.ivy.containsKey(sFGUID) ? SFAIMonsterTarget$SFAITargetType.SPAWN : SFAIMonsterTarget$SFAITargetType.MONSTER;
                    switch (sFAIMonsterTarget$SFAITargetType) {
                        case MONSTER: {
                            sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.LOW;
                            break block19;
                        }
                        case SPAWN: {
                            sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.NORMAL;
                            break block19;
                        }
                        default: {
                            assert (false) : "Target type " + String.valueOf((Object)sFAIMonsterTarget$SFAITargetType) + " for monster " + SFResourceConstants.bsl(n) + " is wrong!";
                            break block19;
                        }
                    }
                }
                if (set2.contains(SFResourceConstants.uco)) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.MOUNT;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGH;
                } else if (set2.contains(SFResourceConstants.utr)) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.VEHICLE_FUN;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGHEST;
                } else if (set2.contains(SFResourceConstants.utq)) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.VEHICLE_WAR;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGHEST;
                } else if (set2.contains(SFResourceConstants.utv) && SFGamelogicInfo.sby().dww(n).endsWith("Base")) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.ARTILLERY;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGHEST;
                } else if (set2.contains(SFResourceConstants.uub)) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.SHIP;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGHEST;
                } else {
                    if (!set2.contains(SFResourceConstants.ucy)) continue;
                    this.ivw.add(sFGUID);
                    continue;
                }
            }
            sFAIMonsterTarget = new SFAIMonsterTarget(this, sFGUID, sFVector3Array[i], n, sFAIMonsterTarget$SFAITargetType, sFAIMonsterTarget$SFAITargetPriority);
            sFAIMonsterTarget.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(sFAIMonsterTarget);
            this.ivv.put(sFGUID, sFAIMonsterTarget);
            if (!sFAIMonsterTarget.dph() || this.iva == null || !this.iva.isActive()) continue;
            this.iva.aav(sFAIMonsterTarget);
        }
    }

    public int djm() {
        return this.ivw.size();
    }

    private void aaa(SFGUID sFGUID, int n, int n2, int n3, SFVector2[] sFVector2Array) {
        SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes = null;
        SFVector2[] sFVector2Array2 = null;
        if (n < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
        } else if (n2 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE;
        } else if (n3 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION;
        } else {
            int n4 = sFVector2Array.length;
            if (n4 == 0) {
                sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION;
            } else {
                sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY;
                sFVector2Array2 = sFVector2Array;
            }
        }
        SFAIInternalMessage sFAIInternalMessage = new SFAIInternalMessage(this.GUID, sFGUID, sFAIInternalMessage$SFAIInternalMessageTypes);
        sFAIInternalMessage.aag(sFVector2Array2);
        this.aad(sFAIInternalMessage);
    }

    private void aaa(SFGUID sFGUID, int n, boolean bl, SFVector3 sFVector3) {
        SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes = null;
        sFAIInternalMessage$SFAIInternalMessageTypes = n < 0 || !bl ? SFAIInternalMessage$SFAIInternalMessageTypes.POINT_OUTSIDE_NAVMESH : SFAIInternalMessage$SFAIInternalMessageTypes.POINT_INSIDE_NAVMESH;
        SFAIInternalMessage sFAIInternalMessage = new SFAIInternalMessage(this.GUID, sFGUID, sFAIInternalMessage$SFAIInternalMessageTypes);
        sFAIInternalMessage.aag(sFVector3);
        this.aad(sFAIInternalMessage);
    }

    private void aaa(elr elr2) {
        if (!elr2.afns) {
            this.ivq = SFAISpawnpoint$SFAISpawnSensor.UNREGISTERED;
            this.aaa(SFAILinkedSpawnpointsGroup$InoperativeReason.GAMELOGIC_PROBLEM);
            return;
        }
        this.ivq = SFAISpawnpoint$SFAISpawnSensor.REGISTERED;
        this.dju();
    }

    private void aaa(elt elt2) {
        if (!elt2.afnt) {
            this.ivq = SFAISpawnpoint$SFAISpawnSensor.REGISTERED;
            return;
        }
        this.ivq = SFAISpawnpoint$SFAISpawnSensor.UNREGISTERED;
    }

    private void aaa(eqw eqw2) {
        if (this.iva == null) {
            return;
        }
        if (!this.iva.isActive()) {
            return;
        }
        boolean bl = false;
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ivv.values()) {
            if (!sFAIMonsterTarget.boo().equals(eqw2.dbz)) continue;
            bl = true;
        }
        if (!bl) {
            return;
        }
        if (this.iva.dgo()) {
            return;
        }
        if (this.iva.dgk()) {
            return;
        }
        this.iva.agv(true);
    }

    private void aaa(elw elw2) {
        if (!elw2.jsh) {
            return;
        }
    }

    private void aaa(mtn mtn2) {
        SFGUID[] sFGUIDArray = mtn2.bngl;
        int[] nArray = mtn2.bnel;
        SFVector3[] sFVector3Array = mtn2.bngm;
        SFGUID[] sFGUIDArray2 = mtn2.bngn;
        if (sFGUIDArray2 != null && sFGUIDArray2.length > 0) {
            this.aae(sFGUIDArray2);
        }
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            this.aaa(sFGUIDArray, nArray, sFVector3Array);
        }
    }

    private void aaa(gyx gyx2) {
        Object object22;
        int n = 0;
        ArrayList<SFGUID> arrayList = gyx2.akde ? new ArrayList<SFGUID>() : null;
        String[] stringArray = gyx2.akdf ? new String[this.iud.size()] : null;
        int[] nArray = gyx2.akdf ? new int[this.iud.size()] : null;
        for (Object object22 : this.ivv.values()) {
            if (!((SFAIMonsterTarget)object22).dph()) continue;
            ++n;
            if (arrayList == null) continue;
            arrayList.add(((SFAIMonsterTarget)object22).boo());
        }
        if (stringArray != null) {
            int n2 = 0;
            for (Map.Entry object3 : this.iud.entrySet()) {
                stringArray[n2] = (String)object3.getKey();
                nArray[n2] = (Integer)object3.getValue();
                ++n2;
            }
        }
        gyy gyy2 = (gyy)this.MessageDelegator.aap(11081, this.GUID, gyx2.aej());
        gyy2.rps = cuu.rps;
        gyy2.akdj = n;
        gyy2.fux = arrayList != null ? arrayList.toArray(new SFGUID[arrayList.size()]) : null;
        gyy2.akdg = this.iuz.ixn;
        gyy2.akdh = stringArray;
        gyy2.akdi = nArray;
        object22 = new int[SFAISpawnpoint$SFAISpawnpointStatData.Values.size()];
        for (SFAISpawnpoint$SFAISpawnpointStatData sFAISpawnpoint$SFAISpawnpointStatData : SFAISpawnpoint$SFAISpawnpointStatData.Values) {
            Integer n2 = (Integer)this.ivs.get((Object)sFAISpawnpoint$SFAISpawnpointStatData);
            object22[SFAISpawnpoint$SFAISpawnpointStatData.getOrdinal((SFAISpawnpoint$SFAISpawnpointStatData)sFAISpawnpoint$SFAISpawnpointStatData)] = n2 == null ? 0 : n2;
        }
        gyy2.akdk = (int[])object22;
        this.MessageDelegator.abd(gyy2);
    }

    private void aaa(acc acc2) {
        for (int i = 0; i < this.iuy.length; ++i) {
            if (acc2.afk != this.iuy[i].ID) continue;
            this.iuy[i].ID = -1;
        }
        this.ivh.remove(acc2.afk);
        this.ivg = SFAISpawnpoint$NavMeshState.UNLOADED;
    }

    private void djn() {
        if (this.ivg != SFAISpawnpoint$NavMeshState.REQUEST_LOAD) {
            return;
        }
        if (this.iuy[0].ID >= 0) {
            return;
        }
        this.ahl(this.djo());
        if (this.ivd != null && this.ivd.dho() == SFAILinkedSpawnpointsGroup$LinkType.USESTRIP) {
            for (String string : this.ivd.dhn()) {
                String string2 = string.substring(0, string.indexOf(46));
                if (string2.equals(this.iuz.Name)) continue;
                this.ahl("snm_" + string2 + "_" + this.iuz.Name);
                this.ahl("snm_" + this.iuz.Name + "_" + string2);
            }
        }
        this.ivg = SFAISpawnpoint$NavMeshState.LOADING;
    }

    private void ahl(String string) {
        abq abq2 = (abq)this.MessageDelegator.cfs(7);
        abq2.afs = this.GUID;
        abq2.FileName = string;
        abq2.afq = false;
        abq2.afr = -1;
        this.MessageDelegator.aaa(abq2);
    }

    private String djo() {
        return this.iuz.ixp == null ? "nm_" + this.iuz.Name : this.iuz.ixp;
    }

    private void djp() {
        int n;
        Iterator iterator = this.iud.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            int n2 = SFGamelogicInfo.sby().arm((String)entry.getKey());
            SFAIMonsterInfo sFAIMonsterInfo = (SFAIMonsterInfo)SFGamelogicInfo.scz().get(n2);
            if (sFAIMonsterInfo != null && sFAIMonsterInfo.isValid()) continue;
            iterator.remove();
        }
        if (this.iud.size() == 0) {
            this.djw();
            this.selfDestruct();
            this.MessageDelegator.bel(this.GUID);
            return;
        }
        if (this.did() && !SFResourceConstants.buk(n = SFResourceConstants.aql(this.die()))) {
            this.agy(false);
        }
    }

    private List djq() {
        ArrayList arrayList = ner.rzj();
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ivv.values()) {
            if (!sFAIMonsterTarget.dph()) continue;
            arrayList.add(sFAIMonsterTarget);
        }
        return arrayList;
    }

    private boolean djr() {
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ivv.values()) {
            if (!sFAIMonsterTarget.dph()) continue;
            return false;
        }
        return true;
    }

    private boolean djs() {
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ivv.values()) {
            if (!sFAIMonsterTarget.dpj()) continue;
            return false;
        }
        return true;
    }

    private void aac(SFAIInternalMessage sFAIInternalMessage) {
        switch (sFAIInternalMessage.crj()) {
            case CREATE_GRAPHPATH: {
                this.djl();
                break;
            }
        }
    }

    private void aaa(SFAIInternalMessage sFAIInternalMessage, double d, String string) {
        SFAIInternalMessage sFAIInternalMessage2 = new SFAIInternalMessage(sFAIInternalMessage.crl(), sFAIInternalMessage.crk(), sFAIInternalMessage.crj());
        sFAIInternalMessage2.abf(d);
        sFAIInternalMessage2.aag(sFAIInternalMessage.cri());
        sFAIInternalMessage2.ahe(string);
        this.aab(sFAIInternalMessage2);
    }

    protected void djt() {
        if (this.ivq == SFAISpawnpoint$SFAISpawnSensor.REGISTERED) {
            return;
        }
        if (this.ivq == SFAISpawnpoint$SFAISpawnSensor.WAITING_REG) {
            return;
        }
        if (this.ivq == SFAISpawnpoint$SFAISpawnSensor.WAITING_UNREG) {
            return;
        }
        assert (this.iuz.Radius > 0.0f);
        assert (this.iuz.Position != null);
        elq elq2 = (elq)this.MessageDelegator.aap(13318, this.GUID, net.bowe);
        elq2.ivp = this.GUID;
        elq2.Position = this.iuz.Position.createCopy();
        elq2.dnw = this.wot();
        this.MessageDelegator.abd(elq2);
        this.dhk = this.MessageDelegator.kbu();
        mml mml2 = (mml)this.MessageDelegator.aae(534);
        mml2.bmgb = true;
        mml2.bmlj = true;
        mml2.bmlk = false;
        mml2.afs = this.GUID;
        mml2.ajnu = false;
        mml2.njs = false;
        mml2.dhk = this.dhk;
        mml2.bmlh = 0;
        mml2.nkt = 0.0f;
        mml2.bmli = this.wot();
        mml2.bmgz = this.iuz.Position.createCopy();
        mml2.bmle = true;
        this.MessageDelegator.aaa(mml2);
        this.ivq = SFAISpawnpoint$SFAISpawnSensor.WAITING_REG;
    }

    private boolean ula() {
        if (this.iud.isEmpty()) {
            return false;
        }
        for (String string : this.iud.keySet()) {
            int n = SFGamelogicInfo.sby().arm(string);
            SFAIMonsterInfo sFAIMonsterInfo = (SFAIMonsterInfo)SFGamelogicInfo.scz().get(n);
            if (sFAIMonsterInfo != null && sFAIMonsterInfo.dmo() == SFAIMonsterInfo$SpecialTypes.CITIZEN) continue;
            return false;
        }
        return true;
    }

    protected void dju() {
        if (this.ula()) {
            return;
        }
        String[] stringArray = new String[this.iud.size()];
        int[] nArray = new int[this.iud.size()];
        int n = 0;
        for (Map.Entry entry : this.iud.entrySet()) {
            stringArray[n] = (String)entry.getKey();
            nArray[n] = (Integer)entry.getValue();
            ++n;
        }
        elu elu2 = (elu)this.MessageDelegator.aap(13336, this.GUID, net.bowe);
        elu2.ivp = this.GUID;
        elu2.Position = this.iuz.Position.createCopy();
        elu2.dnw = this.wot();
        elu2.afnu = stringArray;
        elu2.afnv = nArray;
        elu2.dnv = this.iuz.dnv;
        this.MessageDelegator.abd(elu2);
        if (this.iva.isActive()) {
            this.djv();
        }
    }

    private void djv() {
        if (this.iwt == null) {
            this.iwt = this.MessageDelegator.kbu();
        }
        Map map2 = this.iva.dgy();
        elu elu2 = (elu)this.MessageDelegator.aap(13336, this.GUID, net.bowe);
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(this.iva.dhb());
        String[] stringArray = arrayList.toArray(new String[0]);
        elu2.ivp = this.iwt;
        elu2.Position = this.iuz.Position.createCopy();
        elu2.dnw = this.wot();
        elu2.afnu = stringArray;
        elu2.dnv = 1;
        elu2.afnv = new int[stringArray.length];
        this.MessageDelegator.abd(elu2);
    }

    private void aae(SFGUID[] sFGUIDArray) {
        for (SFGUID sFGUID : sFGUIDArray) {
            bfo bfo2;
            if (this.ivw.contains(sFGUID)) {
                this.ivw.remove(sFGUID);
                continue;
            }
            SFAIMonsterTarget sFAIMonsterTarget = (SFAIMonsterTarget)this.ivv.get(sFGUID);
            if (sFAIMonsterTarget == null) continue;
            if (sFAIMonsterTarget.dpj() && (bfo2 = (bfo)this.ivy.get(sFGUID)) != null && bfo2.dkd()) {
                if (bfo2.dkb().umw()) continue;
                bfo2.dkb().ahf("Monster's out of sensor area");
            }
            this.ivv.remove(sFGUID);
            this.ivm.remove(sFAIMonsterTarget.dop());
            if (sFAIMonsterTarget.dph() && sFAIMonsterTarget.doz()) {
                this.aaa(SFAISpawnpoint$SFAISpawnpointStatData.PLAYERS_DEATHS);
            }
            if (SFAIConstants.ahm(this.ahc(false)) && this.iwu && this.iwv && this.cti() == 0) {
                this.iwu = false;
            }
            if (sFAIMonsterTarget.dph() && this.iva != null && this.iva.isActive()) {
                this.iva.aaw(sFAIMonsterTarget);
            }
            sFAIMonsterTarget.cww();
        }
    }

    private void aju(SFGUID sFGUID) {
        SFAIMonsterTarget sFAIMonsterTarget = (SFAIMonsterTarget)this.ivv.get(sFGUID);
        if (sFAIMonsterTarget != null) {
            this.ivv.remove(sFGUID);
            this.ivm.remove(sFAIMonsterTarget.dop());
            if (sFAIMonsterTarget.doi() < 0.3f) {
                this.aaa(SFAISpawnpoint$SFAISpawnpointStatData.MOBS_DEATH);
            }
            sFAIMonsterTarget.cww();
        }
    }

    private void aaa(int n, float f, SFVector3 sFVector3) {
        abo abo2 = (abo)this.MessageDelegator.cfs(6);
        abo2.Position = sFVector3;
        abo2.Radius = f;
        abo2.afn = 100;
        abo2.afo = n;
        abo2.afs = this.GUID;
        this.MessageDelegator.aaa(abo2);
    }

    private boolean aaa(int n, bfo bfo2) {
        if (this.cmjc == null) {
            nkl nkl2 = this.getPosition() == null ? null : SFGamelogicInfo.ajt(this.getPosition());
            this.cmjc = nkl2 != null && "ff32".equalsIgnoreCase(nkl2.skg());
            this.cmjd = SFGamelogicInfo.sby().arm("r_goblin fighter");
        }
        if (!this.cmjc.booleanValue() || this.cmjd <= 0 || n != this.cmjd) {
            return false;
        }
        for (bfo bfo3 : this.ivy.values()) {
            SFAIMonster sFAIMonster = bfo3.dkb();
            if (bfo3 == bfo2 || sFAIMonster == null || sFAIMonster.cro() || sFAIMonster.getResourceType() != this.cmjd || !sFAIMonster.wod() && !sFAIMonster.woe()) continue;
            return false;
        }
        return true;
    }

    public void aaa(bfo bfo2) {
        Object object;
        if (!bfo2.acd(this.ihy.TotalTime)) {
            return;
        }
        String string = this.aah(true, true);
        if ("".equals(string)) {
            return;
        }
        int n = SFGamelogicInfo.sby().arm(string);
        if (!this.iwb && (object = (SFAIMonsterInfo)SFGamelogicInfo.scz().get(n)) != null && !((SFAIMonsterInfo)object).aaa(this.ihy.getDayPeriod())) {
            return;
        }
        if (this.ivb == n) {
            this.egg = false;
        }
        object = new SFAIMonster(this.egg, string, this);
        bfo2.aaa((SFAIMonster)object);
        if (this.aaa(n, bfo2)) {
            ((SFAIMonster)object).bvz(true);
        }
        this.iuw = ++this.iuw > this.iuz.dnv ? this.iuz.dnv : this.iuw;
        SFAISpawnpointLimiter.aaa(SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter.COUNT_UP);
        this.iwv = false;
    }

    public void aae(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(sFChatConstants$ChatNotificationType);
        etw2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(etw2);
    }

    protected void ahd(boolean bl) {
        float f = this.iuz.Radius * 1.35f;
        SFVector3 sFVector3 = this.iuz.Position.createCopy();
        if (bl) {
            sFVector3 = SFVector3.add(this.ivd.dhk(), this.iuz.Position);
            sFVector3.multiply(0.5f);
            f = 42.426407f + SFVector3.distance(this.ivd.dhk(), this.iuz.Position) / 2.0f;
        }
        elv elv2 = (elv)this.MessageDelegator.aap(13330, this.GUID, net.bowe);
        elv2.ivp = this.GUID;
        elv2.Position = sFVector3;
        elv2.dnw = f;
        this.MessageDelegator.abd(elv2);
        mmu mmu2 = (mmu)this.MessageDelegator.aae(541);
        mmu2.dhk = this.dhk;
        mmu2.afs = this.GUID;
        mmu2.bmiu = sFVector3.createCopy();
        mmu2.bmiv = new nir();
        mmu2.acom = false;
        mmu2.ajnu = false;
        mmu2.njs = false;
        mmu2.bmle = true;
        mmu2.njs = false;
        this.MessageDelegator.aaa(mmu2);
        mmt mmt2 = (mmt)this.MessageDelegator.aae(540);
        mmt2.dhk = this.dhk;
        mmt2.afs = this.GUID;
        mmt2.njs = false;
        mmt2.acom = false;
        mmt2.ajnu = false;
        mmt2.InnerRadius = mmt2.OuterRadius = f;
        mmt2.bmgc = mmt2.bmgd = this.cdgw;
        this.MessageDelegator.aaa(mmt2);
    }

    private void djw() {
        this.ase(this.iuy[0].ID);
        for (Integer n : this.ivh.keySet()) {
            this.ase(n);
        }
    }

    private void ase(int n) {
        if (n < 0) {
            return;
        }
        abu abu2 = (abu)this.MessageDelegator.cfs(8);
        abu2.afs = this.GUID;
        abu2.afk = n;
        this.ivg = SFAISpawnpoint$NavMeshState.UNLOADED;
        this.MessageDelegator.aaa(abu2);
    }

    protected void djx() {
        if (this.ivq == SFAISpawnpoint$SFAISpawnSensor.UNREGISTERED) {
            return;
        }
        if (this.ivq == SFAISpawnpoint$SFAISpawnSensor.WAITING_UNREG) {
            return;
        }
        if (this.ivq == SFAISpawnpoint$SFAISpawnSensor.WAITING_REG) {
            return;
        }
        els els2 = (els)this.MessageDelegator.aap(13320, this.GUID, net.bowe);
        els2.ivp = this.GUID;
        this.MessageDelegator.abd(els2);
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.bjk(false);
        mmm2.blu(this.GUID);
        mmm2.bll(this.dhk);
        this.MessageDelegator.aaa(mmm2);
        this.MessageDelegator.bel(this.dhk);
        this.dhk = null;
        this.ivq = SFAISpawnpoint$SFAISpawnSensor.WAITING_UNREG;
    }

    private void djy() {
        if (this.ivn.size() <= 0) {
            return;
        }
        Iterator iterator = this.ivn.entrySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next().getKey();
            bfn bfn2 = (bfn)this.ivn.get(sFGUID);
            if (bfn2.iyf > this.ihy.TotalTime - bfn2.StartTime) {
                return;
            }
            iterator.remove();
        }
    }

    public bfo djz() {
        bfo bfo2 = new bfo((int)(SFAIConstants.aaf((double)this.iuz.ixl, (double)this.iuz.ixk) * 60.0));
        double d = SFAIConstants.aaf(0.0, (double)this.iuz.ixl) * 60.0;
        if (this.iwf) {
            bfo2.ace(this.iux.ixf);
            this.iwf = false;
        } else if (SFAIConstants.ahm(this.ahc(false))) {
            bfo2.ace(this.ihy.TotalTime + d);
        } else {
            bfo2.ace(this.ihy.TotalTime + 2.0);
        }
        return this.ivy.put(this.dji(), bfo2);
    }

    void aaa(SFVector3 sFVector3, SFVector3 sFVector32, boolean bl, SFColorRGBA sFColorRGBA) {
        miw miw2 = (miw)this.MessageDelegator.aae(1031);
        miw2.avf(false);
        miw2.bjk(false);
        miw2.ayg(false);
        miw2.blu(this.GUID);
        miw2.ahm(this.MessageDelegator.kbu());
        miw2.setLineWidth(0.004f);
        miw2.setConstantSize(false);
        miw2.setGlobalColor(sFColorRGBA);
        miw2.setPosition(sFVector3);
        miw2.setRotation(new nir());
        miw2.setTextureName("");
        miw2.setHasTexture(false);
        miw2.setTransformPoints(true);
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector33.subtract(sFVector3);
        SFVector3 sFVector34 = new SFVector3();
        sFVector34.normalize();
        SFVector3[] sFVector3Array = new SFVector3[]{sFVector34, sFVector33};
        if (bl) {
            miw2.aak(sFVector3Array);
            miw2.dqi(1);
            this.MessageDelegator.aaa(miw2);
        } else {
            miw2.aak(sFVector3Array);
            miw2.dqi(8);
            this.MessageDelegator.aaa(miw2);
        }
    }

    void ach(SFVector3 sFVector3) {
        mji mji2 = (mji)this.MessageDelegator.aae(1033);
        mji2.blu(this.MessageDelegator.kbu());
        mji2.bjk(false);
        mji2.avf(false);
        mji2.ayg(false);
        mji2.cvr(1);
        mji2.ahm(this.MessageDelegator.kbu());
        mji2.setRadius(0.5f);
        mji2.cfa(5);
        mji2.cez(5);
        mji2.setPosition(sFVector3);
        mji2.setRotation(new SFVector3());
        this.MessageDelegator.aaa(mji2);
    }
}

