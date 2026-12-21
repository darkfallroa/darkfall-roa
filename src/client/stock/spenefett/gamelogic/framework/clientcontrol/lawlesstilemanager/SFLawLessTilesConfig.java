// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;

@XStreamAlias(value="Config")
public class SFLawLessTilesConfig {
    private List LawLessTiles = ner.rzj();
    private int SecondsBeforeRogue = 5;
    private int SecondsCheckDelay = 1;
    private boolean SystemEnabled = true;
    private boolean UseDefaultValues = true;

    public void copy(SFLawLessTilesConfig sFLawLessTilesConfig) {
        if (sFLawLessTilesConfig.LawLessTiles != null) {
            this.LawLessTiles.addAll(sFLawLessTilesConfig.LawLessTiles);
        }
        this.SecondsBeforeRogue = sFLawLessTilesConfig.SecondsBeforeRogue;
        this.SystemEnabled = sFLawLessTilesConfig.SystemEnabled;
        this.UseDefaultValues = sFLawLessTilesConfig.UseDefaultValues;
        this.SecondsCheckDelay = sFLawLessTilesConfig.SecondsCheckDelay;
    }

    public final List getLawLessTiles() {
        return this.LawLessTiles;
    }

    public final void setLawLessTiles(List list) {
        this.LawLessTiles = list;
    }

    public final int getSecondsBeforeRogue() {
        return this.SecondsBeforeRogue;
    }

    public final void setSecondsBeforeRogue(int n) {
        this.SecondsBeforeRogue = n;
    }

    public final boolean isSystemEnabled() {
        return this.SystemEnabled;
    }

    public final void setSystemEnabled(boolean bl) {
        this.SystemEnabled = bl;
    }

    public final boolean isUseDefaultValues() {
        return this.UseDefaultValues;
    }

    public final void setUseDefaultValues(boolean bl) {
        this.UseDefaultValues = bl;
    }

    public final int getSecondsCheckDelay() {
        return this.SecondsCheckDelay;
    }

    public final void setSecondsCheckDelay(int n) {
        this.SecondsCheckDelay = n;
    }
}

