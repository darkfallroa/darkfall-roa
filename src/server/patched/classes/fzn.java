// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAILocalTargetManagerComplex;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fzn
extends xp {
    public static final float haT = 0.33f;
    private static final float haU = 90.0f;
    private final LinkedHashSet haV = new LinkedHashSet();
    private final Map haW = kvs.cgz();
    private kfz haX = null;
    private float haY = 0.0f;
    private final Map haZ = kvs.cgz();
    private final Map hba = kvs.cgz();
    private final SFVector3 fnA = new SFVector3();
    private final SFVector3 hbb = new SFVector3();
    private final SFVector3 hbc = new SFVector3();
    private final SFVector3 hbd = new SFVector3();
    private final SFVector3 hbe = new SFVector3();
    private float hbf = 0.0f;
    private final SFVector3 hbg = new SFVector3();
    private double hbh = 0.0;
    private double hbi = 0.0;

    public fzn(lzi lzi2) {
        super(lzi2);
    }

    public boolean a(float f, boolean bl) {
        float f2 = this.WU.cts().bZA();
        float f3 = f2 * f2;
        this.hbb.copyFrom(this.WU.getPosition());
        this.hbb.y += f2;
        this.q(f, 2.0f * f2);
        this.hbg.add(this.hbb);
        if (!bl) {
            for (kfz kfz2 : this.WU.cth()) {
                if (kfz2.equals(this.WU.cts()) || kfz2.equals(this.WW) || !(kfz2.getPosition().distanceLengthSquared(this.WU.getPosition()) > f3) || !this.a(this.hbb, this.hbg, kfz2, true)) continue;
                return false;
            }
        }
        this.hbg.y -= f2;
        return !this.k(this.WU.getPosition(), this.hbg);
    }

    @Override
    public boolean ah(boolean bl) {
        return this.a(this.WU.bZC() + (float)Math.PI, bl);
    }

    @Override
    public boolean ai(boolean bl) {
        return this.a(this.WU.bZC(), bl);
    }

    @Override
    public boolean aj(boolean bl) {
        return this.a(this.WU.bZC() - 1.5707964f, bl);
    }

    @Override
    public boolean ak(boolean bl) {
        return this.a(this.WU.bZC() + 1.5707964f, bl);
    }

    @Override
    public boolean pn() {
        if (this.WW == null) {
            return true;
        }
        float f = SFVector3.distance((SFVector3)this.WU.getPosition(), (SFVector3)this.WW.getPosition());
        if (f < 0.1f + this.WU.cts().bZA() + this.WW.bZA()) {
            return false;
        }
        return !this.WU.b(this.WW, 0.9f);
    }

    @Override
    public boolean po() {
        return this.aj(false);
    }

    @Override
    public boolean pp() {
        return this.ak(false);
    }

    @Override
    public boolean pq() {
        return this.ai(false);
    }

    @Override
    public boolean pr() {
        return this.ah(false);
    }

    @Override
    public void g(SFGameTime sFGameTime) {
        super.g(sFGameTime);
        if (this.haX != null) {
            boolean bl = false;
            if (!this.WU.x(this.haX)) {
                bl = true;
            } else if (this.haX.bZV()) {
                bl = true;
            } else if ((float)sFGameTime.TotalTime - this.hbf > 90.0f) {
                bl = true;
            }
            if (bl) {
                this.haX = null;
                this.haY = 0.0f;
                this.hbf = 0.0f;
            }
        }
    }

    @Override
    public boolean ps() {
        if (this.WW == null) {
            return false;
        }
        if (!this.pu()) {
            return false;
        }
        return this.a(this.WW);
    }

    @Override
    public boolean a(kfz kfz2) {
        SFVector3 sFVector3 = kfz2.getPosition();
        SFVector3 sFVector32 = this.WU.getPosition();
        for (kfz kfz3 : this.WU.cth()) {
            if (kfz3.equals(this.WU.cts()) || kfz3.equals(kfz2) || this.i(kfz2) || !this.a(sFVector32, sFVector3, kfz3, false)) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean pt() {
        if (this.WW == null) {
            return false;
        }
        return this.haV.contains(this.WW);
    }

    @Override
    public boolean pu() {
        return this.al(true);
    }

    @Override
    public boolean al(boolean bl) {
        return this.a(this.WW, bl);
    }

    @Override
    protected boolean j(kfz kfz2) {
        if (!super.j(kfz2)) {
            return false;
        }
        if (kfz2.caj()) {
            return true;
        }
        if (kfz2.equals(this.haX)) {
            return true;
        }
        if (this.r(kfz2)) {
            return true;
        }
        if (this.q(kfz2)) {
            return true;
        }
        return this.a(kfz2, false);
    }

    public void b(cjl cjl2) {
        SFVector3 sFVector3 = (SFVector3)this.hba.remove(cjl2.gJ());
        if (sFVector3 != null) {
            this.a(sFVector3, cjl2.aew());
            return;
        }
        kfz kfz2 = (kfz)this.haZ.remove(cjl2.gJ());
        this.a(kfz2, cjl2.aew());
    }

    public void a(kfz kfz2, float f, SFGameTime sFGameTime) {
        if (kfz2 == null) {
            return;
        }
        this.haV.remove(kfz2);
        float f2 = ((float)sFGameTime.TotalTime - this.hbf) / 90.0f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f2 * f < this.haY) {
            return;
        }
        this.haY = f;
        this.hbf = (float)sFGameTime.TotalTime;
        this.haX = kfz2;
    }

    @Override
    public void pw() {
        if (hpf.btS() < 0.5f && this.f(this.haX) < 4.0f) {
            this.WW = this.haX;
            return;
        }
        if (hpf.btS() < 0.6f && this.f(this.WZ) < 4.0f) {
            this.WW = this.WZ;
            return;
        }
        if (hpf.btS() < 0.7f && this.f(this.haX) < 7.5f) {
            this.WW = this.haX;
            return;
        }
        if (hpf.btS() < 0.8f && this.f(this.WY) < 7.5f) {
            this.WW = this.WY;
            return;
        }
        if (hpf.btS() < 0.9f && this.f(this.WZ) < 7.5f) {
            this.WW = this.WZ;
            return;
        }
        this.WW = this.haX != null ? this.haX : this.WZ;
    }

    @Override
    public void terminate() {
        this.haV.clear();
        this.haW.clear();
    }

    public void O(SFGameTime sFGameTime) {
        if (this.pJ()) {
            if (sFGameTime.TotalTime > this.hbi) {
                this.hbi = sFGameTime.TotalTime + 1.0 + hpf.btR() / 2.0;
                this.s(this.WW);
            }
        } else {
            this.hbi = 0.0;
        }
        if (sFGameTime.TotalTime > this.hbh) {
            this.hbh = sFGameTime.TotalTime + 1.0 + (1.0 + hpf.btR()) * Math.sqrt(Math.max(1, this.WU.cth().size() - this.WU.ayK()));
            for (kfz kfz2 : this.WU.cth()) {
                if (kfz2.equals(this.WU.cts()) || !this.i(kfz2)) continue;
                this.s(kfz2);
            }
        }
    }

    private void a(SFVector3 sFVector3, dum[] dumArray) {
        if (dumArray.length > 0) {
            return;
        }
        this.WU.ctq().j(sFVector3, this.WU.cts().getPosition());
    }

    private void a(kfz kfz2, dum[] dumArray) {
        if (kfz2 == null) {
            return;
        }
        boolean[] blArray = new boolean[SFAILocalTargetManagerComplex.SFAIVisibilityLines.Values.size()];
        Arrays.fill(blArray, false);
        for (dum dum2 : dumArray) {
            SFAILocalTargetManagerComplex.SFAIVisibilityLines sFAIVisibilityLines = (SFAILocalTargetManagerComplex.SFAIVisibilityLines)SFAILocalTargetManagerComplex.SFAIVisibilityLines.Values.get(dum2.eGh);
            if (sFAIVisibilityLines != SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_EYE && sFAIVisibilityLines != SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_LEG && sFAIVisibilityLines != SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_PELVIS) {
                return;
            }
            if (hip.bqA() && (dum2.mF.getObjectSpaceGUID() != 5000 ? dum2.mF.getNodeID() != 7000 : dum2.mF.getNodeID() == 3)) continue;
            if (hsj.bvJ().isDescendant(dum2.ResourceType, lft.kYb) || kfz2.bZS() && hsj.bvJ().isDescendant(dum2.ResourceType, lft.lbp) || sFAIVisibilityLines == SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_EYE && lft.Kh(dum2.ResourceType)) continue;
            blArray[SFAILocalTargetManagerComplex.SFAIVisibilityLines.getOrdinal((SFAILocalTargetManagerComplex.SFAIVisibilityLines)sFAIVisibilityLines)] = true;
        }
        this.haW.remove(kfz2);
        this.haV.remove(kfz2);
        if (blArray[SFAILocalTargetManagerComplex.SFAIVisibilityLines.getOrdinal((SFAILocalTargetManagerComplex.SFAIVisibilityLines)SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_PELVIS)] && blArray[SFAILocalTargetManagerComplex.SFAIVisibilityLines.getOrdinal((SFAILocalTargetManagerComplex.SFAIVisibilityLines)SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_LEG)] && blArray[SFAILocalTargetManagerComplex.SFAIVisibilityLines.getOrdinal((SFAILocalTargetManagerComplex.SFAIVisibilityLines)SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_EYE)]) {
            this.haV.add(kfz2);
            return;
        }
        if (blArray[SFAILocalTargetManagerComplex.SFAIVisibilityLines.getOrdinal((SFAILocalTargetManagerComplex.SFAIVisibilityLines)SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_EYE)]) {
            this.haW.put(kfz2, SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_EYE);
        } else if (blArray[SFAILocalTargetManagerComplex.SFAIVisibilityLines.getOrdinal((SFAILocalTargetManagerComplex.SFAIVisibilityLines)SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_PELVIS)]) {
            this.haW.put(kfz2, SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_PELVIS);
        } else if (blArray[SFAILocalTargetManagerComplex.SFAIVisibilityLines.getOrdinal((SFAILocalTargetManagerComplex.SFAIVisibilityLines)SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_LEG)]) {
            this.haW.put(kfz2, SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_LEG);
        }
    }

    private boolean a(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f) {
        float f2 = (sFVector33.x - sFVector3.x) * (sFVector32.x - sFVector3.x) + (sFVector33.y - sFVector3.y) * (sFVector32.y - sFVector3.y) + (sFVector33.z - sFVector3.z) * (sFVector32.z - sFVector3.z);
        float f3 = (sFVector32.x - sFVector3.x) * (sFVector32.x - sFVector3.x) + (sFVector32.y - sFVector3.y) * (sFVector32.y - sFVector3.y) + (sFVector32.z - sFVector3.z) * (sFVector32.z - sFVector3.z);
        float f4 = f2 / f3;
        if (f4 < 0.0f) {
            return false;
        }
        if (f4 > 1.0f) {
            return false;
        }
        SFVector3.subtract((SFVector3)sFVector32, (SFVector3)sFVector3, (SFVector3)this.fnA);
        this.fnA.multiply(f4);
        this.fnA.add(sFVector3);
        float f5 = this.fnA.distanceLengthSquared(sFVector33);
        return f5 < f * f;
    }

    private boolean k(SFVector3 sFVector3, SFVector3 sFVector32) {
        float f = 0.33f;
        SFVector3[] sFVector3Array = this.WU.ctq().aRy();
        for (int i = 0; i < this.WU.ctq().aRz(); ++i) {
            if (sFVector3Array[i] == null || !this.a(sFVector3, sFVector32, sFVector3Array[i], 0.33f)) continue;
            float f2 = SFVector3.distance((SFVector3)sFVector3, (SFVector3)sFVector3Array[i]);
            if (f2 < 0.33f) {
                SFVector3.subtract((SFVector3)sFVector3Array[i], (SFVector3)sFVector3, (SFVector3)this.hbd);
                this.hbd.normalize();
                SFVector3.subtract((SFVector3)sFVector32, (SFVector3)sFVector3, (SFVector3)this.hbe);
                this.hbe.normalize();
                if (SFVector3.dot((SFVector3)this.hbd, (SFVector3)this.hbe) < 0.0f) continue;
            }
            return true;
        }
        return false;
    }

    private boolean a(SFVector3 sFVector3, SFVector3 sFVector32, kfz kfz2, boolean bl) {
        if (kfz2 == null) {
            return false;
        }
        if (sFVector3 == null) {
            return false;
        }
        if (sFVector32 == null) {
            return false;
        }
        float f = kfz2.bZA();
        this.hbc.copyFrom(kfz2.getPosition());
        if (bl) {
            this.hbc.y += f;
        }
        return this.a(sFVector3, sFVector32, this.hbc, f);
    }

    private boolean q(kfz kfz2) {
        float f = this.WU.cto().EG() * kfz2.bZL();
        float f2 = SFVector3.distanceSquared((SFVector3)kfz2.getPosition(), (SFVector3)this.WU.getPosition());
        return f2 < f * f;
    }

    private boolean r(kfz kfz2) {
        if (!this.WU.cto().EP()) {
            return false;
        }
        float f = SFVector3.distanceSquared((SFVector3)kfz2.getPosition(), (SFVector3)this.WU.getPosition());
        return f < 2500.0f;
    }

    private boolean a(kfz kfz2, boolean bl) {
        if (DfAiPerception.close(this.WU, kfz2, this.haV.contains(kfz2))) {
            return true;
        }
        if (kfz2 == null) {
            return false;
        }
        float f = this.WU.getPosition().distanceLength(kfz2.getPosition());
        if (!this.WU.cto().EF().isInFOV(f, this.h(kfz2))) {
            return false;
        }
        if (!bl && !this.WU.cto().EK().isSpotted(f, this.WU.ayN().getDayPeriod(), kfz2.bZL())) {
            return false;
        }
        if (bl && f < 4.0f) {
            return true;
        }
        return !this.haV.contains(kfz2);
    }

    public void h(SFVector3 sFVector3, float f) {
        int n;
        gmb gmb2;
        SFGUID[] sFGUIDArray = null;
        Collection collection = this.WU.cth();
        if (collection.size() > 0) {
            sFGUIDArray = new SFGUID[collection.size()];
            gmb2 = collection.iterator();
            n = 0;
            while (gmb2.hasNext()) {
                sFGUIDArray[n] = ((kfz)gmb2.next()).cp();
                ++n;
            }
        }
        gmb2 = (gmb)this.WU.getMessageDelegator().ef(2823);
        n = 0xD | (this.WU.cts().bZy() ? 0 : 16);
        hud[] hudArray = new hud[]{new hud()};
        hudArray[0].GS = new SFVector3(sFVector3);
        hudArray[0].GS.y += f;
        hudArray[0].Direction = new SFVector3(0.0f, -1.0f, 0.0f);
        hudArray[0].Length = 2.0f * f;
        gmb2.k(sFGUIDArray);
        gmb2.a(hudArray);
        gmb2.wz(n);
        gmb2.i(this.WU.getGUID());
        gmb2.vp(0);
        this.WU.getMessageDelegator().a((jad)gmb2);
        this.hba.put(gmb2.GUID, sFVector3);
    }

    private void s(kfz kfz2) {
        SFGUID[] sFGUIDArray;
        SFGUID sFGUID = this.WU.getGUID();
        float f = this.WU.cts().bZH();
        if (kfz2.bZV()) {
            return;
        }
        SFVector3 sFVector3 = this.WU.getPosition().createCopy();
        sFVector3.y += f;
        SFVector3.subtract((SFVector3)kfz2.getPosition(), (SFVector3)sFVector3, (SFVector3)this.fnA);
        hud[] hudArray = new hud[SFAILocalTargetManagerComplex.SFAIVisibilityLines.Values.size()];
        for (SFAILocalTargetManagerComplex.SFAIVisibilityLines sFAIVisibilityLines : SFAILocalTargetManagerComplex.SFAIVisibilityLines.Values) {
            sFGUIDArray = new hud();
            sFGUIDArray.GS = sFVector3;
            boolean bl = false;
            switch (ckv.dIc[sFAIVisibilityLines.ordinal()]) {
                case 1: {
                    sFGUIDArray.Direction = this.fnA.createCopy();
                    sFGUIDArray.Direction.y += kfz2.bZH() * 0.95f;
                    sFGUIDArray.Length = sFGUIDArray.Direction.length();
                    if (sFGUIDArray.Length < 0.001f) {
                        bl = true;
                        break;
                    }
                    sFGUIDArray.Direction.multiply(1.0f / sFGUIDArray.Length);
                    break;
                }
                case 2: {
                    sFGUIDArray.Direction = this.fnA.createCopy();
                    sFGUIDArray.Direction.y += kfz2.bZH() * 0.6f;
                    sFGUIDArray.Length = sFGUIDArray.Direction.length();
                    if (sFGUIDArray.Length < 0.001f) {
                        bl = true;
                        break;
                    }
                    sFGUIDArray.Direction.multiply(1.0f / sFGUIDArray.Length);
                    break;
                }
                case 3: {
                    sFGUIDArray.Direction = this.fnA.createCopy();
                    sFGUIDArray.Direction.y += kfz2.bZH() * 0.15f;
                    sFGUIDArray.Length = sFGUIDArray.Direction.length();
                    if (sFGUIDArray.Length < 0.001f) {
                        bl = true;
                        break;
                    }
                    sFGUIDArray.Direction.multiply(1.0f / sFGUIDArray.Length);
                }
            }
            hudArray[sFAIVisibilityLines.ordinal()] = sFGUIDArray;
            if (!bl) continue;
            this.haV.remove(kfz2);
            this.haW.remove(kfz2);
            return;
        }
        gmb gmb2 = (gmb)this.WU.getMessageDelegator().ef(2823);
        int n = 13;
        sFGUIDArray = new SFGUID[]{this.WU.ctk(), kfz2.cp()};
        gmb2.k(sFGUIDArray);
        gmb2.a(hudArray);
        gmb2.wz(13);
        gmb2.i(sFGUID);
        gmb2.vp(0);
        this.haZ.put(gmb2.GUID, kfz2);
        this.WU.getMessageDelegator().a((jad)gmb2);
    }

    private void q(float f, float f2) {
        if ((double)f > Math.PI) {
            f -= (float)Math.PI * 2;
        } else if ((double)f < -Math.PI) {
            f += (float)Math.PI * 2;
        }
        hpf.a((float)f2, (float)f, (SFVector3)this.hbg);
    }

    public SFVector3 aZD() {
        SFVector3 sFVector3 = this.WU.getPosition().createCopy();
        float f = (float)(Math.PI * 2 * hpf.btR());
        float f2 = 0.33f * (2.0f + hpf.btS());
        sFVector3.x = (float)((double)sFVector3.x + (double)f2 * Math.cos(f));
        sFVector3.z = (float)((double)sFVector3.z + (double)f2 * Math.sin(f));
        return sFVector3;
    }

    @Override
    public float b(kfz kfz2) {
        SFAILocalTargetManagerComplex.SFAIVisibilityLines sFAIVisibilityLines = (SFAILocalTargetManagerComplex.SFAIVisibilityLines)this.haW.get(kfz2);
        if (sFAIVisibilityLines == SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_PELVIS) {
            return 0.95f;
        }
        return 0.6f;
    }

    @Override
    public float c(kfz kfz2) {
        SFAILocalTargetManagerComplex.SFAIVisibilityLines sFAIVisibilityLines = (SFAILocalTargetManagerComplex.SFAIVisibilityLines)this.haW.get(kfz2);
        if (kfz2.bZW() || sFAIVisibilityLines == SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_PELVIS) {
            return 0.95f;
        }
        if (sFAIVisibilityLines == SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_LEG || sFAIVisibilityLines == SFAILocalTargetManagerComplex.SFAIVisibilityLines.EYE_TO_EYE) {
            return 0.6f;
        }
        return 0.15f;
    }
}

