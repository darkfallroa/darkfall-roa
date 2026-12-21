// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class rdn
extends SFAITactic {
    public static final double clol = 10.0;
    public static final float clom = 12.0f;
    public static final float clon = 40.0f;
    static final double cloo = 2.5;
    static final double clop = 0.3;
    static final double cloq = 0.6;
    static final float clor = 3.5f;
    static final float clos = 6.0f;
    static final float clot = 90.0f;
    static final float clou = 30.0f;
    static final float clov = 4.0f;
    private boolean clow;
    private boolean clox;
    private boolean cloy;
    private SFVector3 cloz;
    private SFVector3 clpa;
    private float clpb;
    private int clpc;

    public rdn(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 2.5;
        this.isu = true;
    }

    @Override
    public boolean ddu() {
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public boolean aac(SFVector3 sFVector3, boolean bl) {
        if (this.cloz == null || sFVector3 == null || !this.cloz.equals(sFVector3)) {
            return false;
        }
        this.clox = bl;
        return true;
    }

    @Override
    public void abs(double d) {
        if (this.cloz == null || !this.clox) {
            return;
        }
        if (d > 0.3 && d <= 0.8999999999999999) {
            float f;
            if (!this.cloy) {
                if (this.ikg.getPosition() == null) {
                    return;
                }
                this.cloy = true;
                this.clpa = this.ikg.getPosition().createCopy();
                this.clpb = this.ikg.cta();
            }
            if ((f = (float)((0.8999999999999999 - d) / 0.6)) < 0.0f) {
                f = 0.0f;
            }
            if (f > 1.0f) {
                f = 1.0f;
            }
            SFVector3 sFVector3 = new SFVector3(this.clpa.x + (this.cloz.x - this.clpa.x) * f, this.clpa.y + (this.cloz.y - this.clpa.y) * f + 14.0f * f * (1.0f - f), this.clpa.z + (this.cloz.z - this.clpa.z) * f);
            ++this.clpc;
            bcv.aaa(sFVector3, this.clpb, this.clpc, this.ikg.ctc(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
            return;
        }
        if (d < 0.3 && !this.clow) {
            this.clow = true;
            SFVector3 sFVector3 = this.cloz.createCopy();
            sFVector3.y += 0.5f;
            this.ikg.aaa("Demon leap onto target", sFVector3, -1, false);
            this.ikg.aag(SFSpecialEffectConstants.yhi, this.cloz);
            this.ikg.aaa(this.cloz, SFGamelogicInfo.sbv().arm("Fire Damage"), 90.0f + 30.0f * SFAIConstants.dkw(), 4.0f, 6.0f);
        }
    }

    @Override
    public void initialize() {
        this.clow = false;
        this.clox = false;
        this.cloy = false;
        this.cloz = null;
        this.clpa = null;
        this.clpc = 0;
        SFAIMonsterTarget sFAIMonsterTarget = this.ikg.cte().cxu();
        if (sFAIMonsterTarget != null && sFAIMonsterTarget.getPosition() != null) {
            this.cloz = sFAIMonsterTarget.getPosition().createCopy();
        }
        this.ikg.arj(196793);
        if (this.cloz == null) {
            return;
        }
        this.ikg.aby(this.cloz);
        this.ikg.aag(SFSpecialEffectConstants.clpu, this.cloz);
        this.ikg.aag(SFSpecialEffectConstants.clpv, this.ikg.getPosition());
    }

    @Override
    public String ddw() {
        return "DEMON LEAP";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

