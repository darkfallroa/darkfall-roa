// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dig
extends dhs {
    private SFVector3[] wzy = null;
    private int xak = -1;
    private float xal = 0.0f;
    private boolean xam = true;
    private boolean xan = false;

    public SFVector3[] irv() {
        return this.wzy;
    }

    public void aae(SFVector3[] sFVector3Array) {
        this.wzy = sFVector3Array;
    }

    public int isg() {
        return this.xak;
    }

    public void bzf(int n) {
        this.xak = n;
    }

    public float ish() {
        return this.xal;
    }

    public void alu(float f) {
        this.xal = f;
    }

    public boolean isi() {
        return this.xam;
    }

    public void arc(boolean bl) {
        this.xam = bl;
    }

    public boolean isj() {
        return this.xan;
    }

    public void ard(boolean bl) {
        this.xan = bl;
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dig dig2 = (dig)dhf2;
        SFVector3[] sFVector3Array = new SFVector3[this.wzy.length];
        for (int i = 0; i < sFVector3Array.length; ++i) {
            if (this.wzy[i] == null) continue;
            sFVector3Array[i] = this.wzy[i].createCopy();
        }
        dig2.aae(sFVector3Array);
        dig2.bzf(this.xak);
        dig2.alu(this.xal);
        dig2.arc(this.xam);
        dig2.ard(this.xan);
    }

    @Override
    public void imp() {
        assert (this.vul.qjl != null);
        boolean[] blArray = this.vul.qjl;
        SFVector3 sFVector3 = new SFVector3();
        for (int i = 0; i < blArray.length; ++i) {
            if (!blArray[i] || this.wzy[i] == null) continue;
            this.aae(sFVector3, this.wzy[i], 0.0f);
        }
        this.aai(this.rcs.isy().getGUID(), sFVector3);
    }

    private void aae(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        sFVector3.x += sFVector32.x * f;
        sFVector3.y += sFVector32.y * f;
        sFVector3.z += sFVector32.z * f;
    }

    private void aai(SFGUID sFGUID, SFVector3 sFVector3) {
        gjs gjs2 = (gjs)this.MessageDelegator.aap(6402, this.GUID, sFGUID);
        gjs2.crl(1);
        gjs2.ahh(sFVector3);
        gjs2.arc(this.xam);
        gjs2.ard(this.xan);
        gjs2.axx(true);
        gjs2.axz(true);
        nhv.aav(0, "SFMovementSkill", "sendPhysicsMessage() Skill '" + this.ioq() + "' applies the force " + String.valueOf(sFVector3) + " on skillowner.");
        this.MessageDelegator.abf(gjs2);
    }
}

