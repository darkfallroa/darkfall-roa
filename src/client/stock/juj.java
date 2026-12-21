// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew$Mode;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class juj
implements kag {
    final /* synthetic */ juf avxi;

    juj(juf juf2) {
        this.avxi = juf2;
    }

    @Override
    public String mth() {
        return nfb.brhq.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new SFComponentInventoryEnchantingNew(juf.aaa(this.avxi), null, sFPoint, juf.aab((juf)this.avxi).mfz().aofz.aumt, juf.aac((juf)this.avxi).anuo.mhi(), SFComponentInventoryEnchantingNew$Mode.ENCHANT);
    }
}

