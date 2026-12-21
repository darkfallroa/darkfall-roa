// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qtg
extends djq {
    @Override
    public void imp() {
        if (!(this.rcs.isy() instanceof cux)) {
            return;
        }
        cux cux2 = (cux)this.rcs.isy();
        if (cux2.bes() == null || cux2.bes().vin() == null) {
            return;
        }
        qta qta2 = cux2.bes().vin();
        String string = this.ioq();
        if ("s_Provoke_1".equals(string)) {
            qta2.vku();
        } else if ("s_Unbroken Line_1".equals(string) || "s_Red Harvest_1".equals(string) || "s_Volley_1".equals(string) || "s_Sanctuary_1".equals(string) || "s_Enrage_1".equals(string)) {
            qta2.vkk();
        } else if ("s_Vanguard Aura_1".equals(string) || "s_Cutthroat Aura_1".equals(string) || "s_Deadeye Aura_1".equals(string) || "s_Oracle Aura_1".equals(string) || "s_Berserker Aura_1".equals(string)) {
            qta2.vkt();
        }
    }
}

