// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient;

public class dib
extends SFDurationSkillClient {
    private float wzq = 0.0f;
    private float wzr = 0.0f;
    private float wzs = 0.0f;
    private float wzt = 0.0f;
    private float wzu = 0.0f;

    public float irq() {
        return this.wzq;
    }

    public void aln(float f) {
        this.wzq = f;
    }

    public float irr() {
        return this.wzr;
    }

    public void alo(float f) {
        this.wzr = f;
    }

    public float irs() {
        return this.wzs;
    }

    public void alp(float f) {
        this.wzs = f;
    }

    public float irt() {
        return this.wzt;
    }

    public void alq(float f) {
        this.wzt = f;
    }

    public float iru() {
        return this.wzu;
    }

    public void alr(float f) {
        this.wzu = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 5: {
                return this.wzq;
            }
            case 6: {
                return this.wzr;
            }
            case 20: {
                return this.wzs;
            }
            case 19: {
                return this.wzt;
            }
            case 21: {
                return this.wzu;
            }
        }
        return super.bwk(n);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dib dib2 = (dib)dhf2;
        dib2.aln(this.wzq);
        dib2.alo(this.wzr);
        dib2.alp(this.wzs);
        dib2.alq(this.wzt);
        dib2.alr(this.wzu);
    }
}

