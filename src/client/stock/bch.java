// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo;

class bch {
    private final SFAIGuardTowerAttackInfo idr;
    private final bgg ids;
    private boolean Enabled = true;
    final /* synthetic */ bcf idt;

    public bch(bcf bcf2, SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo) {
        this.idt = bcf2;
        this.idr = sFAIGuardTowerAttackInfo;
        this.ids = new bgg(1.0 / (double)sFAIGuardTowerAttackInfo.dlm());
    }

    public SFAIGuardTowerAttackInfo cqw() {
        return this.idr;
    }

    boolean cqx() {
        return this.ids.acn(this.idt.icy);
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void cqy() {
        this.Enabled = false;
    }

    public void cqz() {
        this.Enabled = true;
    }
}

