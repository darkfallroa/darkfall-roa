// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class dia
extends SFDurationSkillClient {
    private float wze = 0.0f;
    private float wzi = 0.0f;
    private float wzf = 0.0f;
    private boolean wzj = false;

    public float irc() {
        return this.wze;
    }

    public void ali(float f) {
        this.wze = f;
    }

    public float irg() {
        return this.wzi;
    }

    public void alm(float f) {
        this.wzi = f;
    }

    public float ird() {
        return this.wzf;
    }

    public void alj(float f) {
        this.wzf = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 2: {
                return this.wze;
            }
            case 3: {
                return this.wzi;
            }
            case 10: {
                return this.wzf;
            }
        }
        return super.bwk(n);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dia dia2 = (dia)dhf2;
        dia2.ali(this.wze);
        dia2.alm(this.wzi);
        dia2.alj(this.wzf);
    }

    @Override
    public void aad(grh grh2) {
        super.aad(grh2);
        if (this.rcs.isy().dph() && this.rcs.aaf(this.SkillType, SFSkillExtension$ExtensionType.ALLOW_JUMPING) == null) {
            ((cuc)this.rcs.isy().hap()).hdu().agc(Float.MAX_VALUE);
            this.wzj = true;
        }
    }

    @Override
    public void imm() {
        super.imm();
        if (this.wzj) {
            ((cuc)this.rcs.isy().hap()).hdu().eua();
            this.wzj = false;
        }
    }
}

