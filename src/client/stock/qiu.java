// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;

public class qiu
implements ndk {
    final /* synthetic */ SFComponentAbilitiesListPanel cstt;

    public qiu(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
        this.cstt = sFComponentAbilitiesListPanel;
    }

    @Override
    public final void observeEvent() {
        if (this.cstt.cstn.isEmpty()) {
            this.cstt.yam();
            this.cstt.csto = false;
            return;
        }
        SFColorRGBA sFColorRGBA = sfh.aac(this.cstt.axfv.axkj);
        for (int i = 0; i < this.cstt.cstm.size() && i < this.cstt.cfek.size(); ++i) {
            SFComponentText sFComponentText = (SFComponentText)this.cstt.cstm.get(i);
            if (sFComponentText == null || !sFComponentText.ouu() || !this.cstt.cstn.contains(((SFAbilityEntry)this.cstt.cfek.get(i)).uxv())) continue;
            if (!this.cstt.cstp.containsKey(sFComponentText)) {
                this.cstt.cstp.put(sFComponentText, sFComponentText.pof());
            }
            sFComponentText.abw(sFColorRGBA);
        }
        this.cstt.axfv.axkj.aag(this.cstt.cstq);
    }
}

