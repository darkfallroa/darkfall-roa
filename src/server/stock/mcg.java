// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mcg
extends esw {
    private static final dux ResourceTree = hsj.bvJ();
    private static final double lJX = 4.0;
    private static final float lJY = 30.0f;
    private static final float lJZ = 35.0f;
    private final feg bxK;
    private final List lIR;
    private SFGUID cZO = null;
    private SFGUID cT = null;
    private boolean lKa = false;
    private List lKb = kvs.cgy();
    private Map lKc = kvs.cgz();
    private double lKd = 0.0;

    public mcg(feg feg2) {
        this.bxK = feg2;
        this.lIR = this.bxK.cwl();
    }

    public void ad(SFGUID sFGUID, SFGUID sFGUID2) {
        this.cT = sFGUID;
        this.cZO = sFGUID2;
        if (this.lIR == null || this.lIR.isEmpty()) {
            this.bxK.b(false, this.cZO, 0);
            this.reset();
            assert (false);
            return;
        }
        if (this.bxK.bu() == null) {
            this.bxK.b(false, this.cZO, 0);
            this.reset();
            return;
        }
        if (this.bxK.bu().getPosition() == null) {
            this.bxK.b(false, this.cZO, 0);
            this.reset();
            return;
        }
        if (this.cT == null) {
            this.bxK.b(false, this.cZO, 0);
            this.reset();
            return;
        }
        if (this.bxK.iG() == null) {
            this.bxK.b(false, this.cZO, 0);
            this.reset();
            return;
        }
        SFGUID sFGUID3 = bvd.dO(this.bxK.iG());
        if (!this.cT.equals(sFGUID3)) {
            this.bxK.b(false, this.cZO, 0);
            this.reset();
            return;
        }
        if (this.lKa) {
            this.bxK.b(false, this.cZO, 3);
            this.reset();
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime;
        if (d2 < this.lKd + 4.0) {
            this.bxK.b(false, this.cZO, 2);
            return;
        }
        this.lKa = true;
        this.lKd = d2;
        int n2 = this.bxK.Tc().cwq();
        this.bxK.vy(n2);
        for (dqc dqc2 : this.lIR) {
            SFVector3 sFVector3 = new SFVector3();
            jei jei2 = new jei();
            dqc2.a(this.bxK.bu().getPosition(), this.bxK.bu().getRotation(), sFVector3, jei2);
            czo czo2 = (czo)this.MessageDelegator.ef(2819);
            czo2.ada = this.GUID;
            czo2.hdj = 0;
            czo2.eiH = sFVector3;
            czo2.SphereRadius = 30.0f;
            czo2.dzf = true;
            czo2.eiI = 10;
            czo2.eiJ = false;
            czo2.ObjectType = 0;
            czo2.eiL = true;
            this.MessageDelegator.a(czo2);
            this.lKc.put(czo2.GUID, sFVector3);
        }
    }

    private void a(gtz gtz2) {
        SFVector3 sFVector3 = (SFVector3)this.lKc.remove(gtz2.pt);
        if (sFVector3 == null) {
            assert (false) : "RequestGUID :" + gtz2.pt;
            return;
        }
        SFGUID[] sFGUIDArray = gtz2.cKp;
        SFGUID[] sFGUIDArray2 = gtz2.cKq;
        int[] nArray = gtz2.ResourceTypes;
        SFVector3[] sFVector3Array = gtz2.cKs;
        if (sFGUIDArray != null && sFGUIDArray2 != null && nArray != null && sFVector3Array != null && sFGUIDArray.length == sFGUIDArray2.length && sFGUIDArray.length == nArray.length && sFGUIDArray.length == sFVector3Array.length && sFGUIDArray.length > 0) {
            int n2 = sFGUIDArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.a(sFGUIDArray[i2], sFGUIDArray2[i2], sFVector3Array[i2], nArray[i2]);
            }
        }
        if (this.lKc.isEmpty()) {
            this.bxK.b(true, this.cZO, -1);
            this.reset();
        }
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        if (this.u(sFGUID2, n2)) {
            return;
        }
        if (this.lKb.contains(sFGUID2)) {
            return;
        }
        this.lKb.add(sFGUID2);
        this.a(sFGUID2, sFVector3, n2, SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
    }

    private void a(SFGUID sFGUID, SFVector3 sFVector3, int n2, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        assert (sFGUID != null);
        assert (sFSkillConstants$HitLocationTypes != null);
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = lmr.lnF;
        gsx2.SourceObjectGUID = bvd.cVR;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = this.bxK.iG();
        gsx2.NG = lft.kYg;
        gsx2.IY = arc.cJF;
        gsx2.IZ = 0.0f;
        gsx2.Magnitude = 35.0f;
        gsx2.Duration = 0.0;
        gsx2.hFe = 0.0f;
        gsx2.hQ = -1;
        gsx2.EffectType = mk.uq;
        gsx2.dva = 0;
        gsx2.dvb = 1;
        gsx2.EffectDuration = -3.0;
        gsx2.SourcePosition = sFVector3;
        gsx2.TargetResourceType = n2;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.a(sFSkillConstants$HitLocationTypes);
        this.MessageDelegator.w(gsx2);
    }

    private boolean u(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        if (n2 <= 0) {
            dkh.c(5, "SFTargetHarvesterBoat", "skipObject() Skipping object with invalid resourcetype.");
            return true;
        }
        if (!ResourceTree.isDescendant(n2, lft.kYg) && !ResourceTree.isDescendant(n2, lft.kYe)) {
            return true;
        }
        if (sFGUID.equals(bvd.cVR)) {
            return false;
        }
        return hip.bqA() && !hip.zl(sFGUID.getNodeID());
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        int n2 = sFResponseBase.azW();
        switch (n2) {
            case 4867: {
                this.a((gtz)sFResponseBase);
                break;
            }
        }
    }

    @Override
    public void reset() {
        this.cT = null;
        this.cZO = null;
        this.lKa = false;
        this.lKb.clear();
        this.lKc.clear();
    }

    public final boolean cwv() {
        return this.lKa;
    }
}

