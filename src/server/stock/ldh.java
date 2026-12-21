// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ldh
extends evf {
    private SFVector3[] bkU = null;
    private int kVv = -1;
    private float kVw = 0.0f;
    private boolean duT = true;
    private boolean duU = false;

    public SFVector3[] Fk() {
        return this.bkU;
    }

    public void a(SFVector3[] sFVector3Array) {
        this.bkU = sFVector3Array;
    }

    public int cky() {
        return this.kVv;
    }

    public void IT(int n2) {
        this.kVv = n2;
    }

    public float ckz() {
        return this.kVw;
    }

    public void jS(float f2) {
        this.kVw = f2;
    }

    public boolean aaw() {
        return this.duT;
    }

    public void dZ(boolean bl2) {
        this.duT = bl2;
    }

    public boolean aax() {
        return this.duU;
    }

    public void ea(boolean bl2) {
        this.duU = bl2;
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        ldh ldh2 = (ldh)kor2;
        SFVector3[] sFVector3Array = new SFVector3[this.bkU.length];
        for (int i2 = 0; i2 < sFVector3Array.length; ++i2) {
            if (this.bkU[i2] == null) continue;
            sFVector3Array[i2] = this.bkU[i2].createCopy();
        }
        ldh2.a(sFVector3Array);
        ldh2.IT(this.kVv);
        ldh2.jS(this.kVw);
        ldh2.dZ(this.duT);
        ldh2.ea(this.duU);
    }

    @Override
    protected void Ne() {
        assert (this.loN.aYJ != null);
        boolean[] blArray = this.loN.aYJ;
        SFVector3 sFVector3 = new SFVector3();
        for (int i2 = 0; i2 < blArray.length; ++i2) {
            if (!blArray[i2] || this.bkU[i2] == null) continue;
            this.d(sFVector3, this.bkU[i2], 0.0f);
        }
        this.l(this.HM.bWI().getGUID(), sFVector3);
    }

    private void d(SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        sFVector3.x += sFVector32.x * f2;
        sFVector3.y += sFVector32.y * f2;
        sFVector3.z += sFVector32.z * f2;
    }

    private void l(SFGUID sFGUID, SFVector3 sFVector3) {
        caf caf2 = (caf)this.MessageDelegator.a(6402, this.GUID, sFGUID);
        caf2.kD(1);
        caf2.ae(sFVector3);
        caf2.dZ(this.duT);
        caf2.ea(this.duU);
        caf2.eb(true);
        caf2.ec(true);
        dkh.c(0, "SFMovementSkill", "sendPhysicsMessage() Skill '" + this.getName() + "' applies the force " + sFVector3 + " on skillowner.");
        this.MessageDelegator.x(caf2);
    }
}

