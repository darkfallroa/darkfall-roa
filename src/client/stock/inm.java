// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;

public class inm
implements ndk {
    final /* synthetic */ SFComponentInventoryEnchantingNew areq;

    public inm(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew) {
        this.areq = sFComponentInventoryEnchantingNew;
    }

    @Override
    public final void observeEvent() {
        hsc hsc2 = (hsc)this.areq.arch.prk();
        if (hsc2 == null) {
            return;
        }
        if (this.areq.arch.bave.abc(hsc2)) {
            boolean bl = this.areq.arch.bave.abd(hsc2);
            this.areq.arch.aaa(hsc2, !bl, true);
        } else {
            htr htr2 = this.areq.ndf().aofz.aumr;
            agi agi2 = hsc2.adl(4100);
            SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
            if (agi2 != null) {
                sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(agi2.aqc().toUpperCase());
            }
            if (!hsc2.mjw().aaa(htr2, this.areq.aqzq, false, sFAttributeTypes$DropTypes)) {
                return;
            }
            int n = this.areq.aas(hsc2);
            if (n < 0) {
                return;
            }
            hsc hsc3 = this.areq.czf(hsc2.aobs.Type);
            if (hsc3 == null) {
                hsc3 = hsc2;
            }
            this.areq.ndf().aaa(hsc3, this.areq, null, n, true);
        }
    }
}

