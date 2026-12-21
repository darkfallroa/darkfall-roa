// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;

@XStreamAlias(value="Config")
public class SFLawLessTilesConfig {
    private List LawLessTiles = kvs.cgy();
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

    public final void setSecondsBeforeRogue(int n2) {
        this.SecondsBeforeRogue = n2;
    }

    public final boolean isSystemEnabled() {
        return this.SystemEnabled;
    }

    public final void setSystemEnabled(boolean bl2) {
        this.SystemEnabled = bl2;
    }

    public final boolean isUseDefaultValues() {
        return this.UseDefaultValues;
    }

    public final void setUseDefaultValues(boolean bl2) {
        this.UseDefaultValues = bl2;
    }

    public final int getSecondsCheckDelay() {
        return this.SecondsCheckDelay;
    }

    public final void setSecondsCheckDelay(int n2) {
        this.SecondsCheckDelay = n2;
    }
}

