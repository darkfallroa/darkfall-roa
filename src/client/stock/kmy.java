// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class kmy
implements klw {
    final cdi azan;
    final cec azar;
    final cec azbj;
    final cdi azbl;

    kmy(cdi cdi2, cec cec2, cec cec3, cdi cdi3) {
        this.azan = cdi2;
        this.azar = cec2;
        this.azbj = cec3;
        this.azbl = cdi3;
    }

    @Override
    public void aad(ekm ekm2) {
        if (!this.azar.abi(this.azan)) {
            nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS during combine rollback - itemGUID=" + String.valueOf(this.azan.getGUID()) + " RT=" + this.azan.getResourceType() + " qty=" + this.azan.byd() + " - GM RECOVERY NEEDED");
            return;
        }
        this.azan.fod();
        ceo ceo2 = new ceo();
        ceo2.orf = this.azan;
        if (!this.azbj.aaa(ceo2, this.azbl.getGUID(), false)) {
            nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS during combine rollback (origin re-add failed) - itemGUID=" + String.valueOf(this.azan.getGUID()) + " RT=" + this.azan.getResourceType() + " qty=" + this.azan.byd() + " - GM RECOVERY NEEDED");
        }
    }
}

