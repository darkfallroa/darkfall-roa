// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.factionwar;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToIntFunction;
import spenefett.gamelogic.framework.object.factionwar.SFFactionXpBoostItem;

@XStreamAlias(value="XpBoost")
public class SFFactionXpBoostConfig {
    private static final float DEFAULT_RATE = 1.0f;
    private static final int DEFAULT_MAX_TOTAL_SECONDS = 0;
    private static final int DEFAULT_PERSIST_STEP_SECONDS = 60;
    @XStreamAlias(value="Enabled")
    private boolean Enabled = false;
    @XStreamAlias(value="Rate")
    private Float Rate = null;
    @XStreamAlias(value="MaxTotalSeconds")
    private Integer MaxTotalSeconds = null;
    @XStreamAlias(value="PersistStepSeconds")
    private Integer PersistStepSeconds = null;
    @XStreamAlias(value="Items")
    private SFFactionXpBoostItem[] Items = new SFFactionXpBoostItem[0];

    public boolean isEnabled() {
        return this.Enabled;
    }

    public float getRate() {
        return this.Rate == null ? 1.0f : Math.max(0.0f, this.Rate.floatValue());
    }

    public int getMaxTotalSeconds() {
        return this.MaxTotalSeconds == null ? 0 : Math.max(0, this.MaxTotalSeconds);
    }

    public int getPersistStepSeconds() {
        return this.PersistStepSeconds == null ? 60 : Math.max(1, this.PersistStepSeconds);
    }

    public List validate(ToIntFunction toIntFunction) {
        ArrayList<CallSite> arrayList = new ArrayList<CallSite>();
        ArrayList<SFFactionXpBoostItem> arrayList2 = new ArrayList<SFFactionXpBoostItem>();
        for (SFFactionXpBoostItem sFFactionXpBoostItem : this.Items == null ? new SFFactionXpBoostItem[]{} : this.Items) {
            int n;
            int n2 = n = sFFactionXpBoostItem == null || sFFactionXpBoostItem.Resource == null ? -1 : toIntFunction.applyAsInt(sFFactionXpBoostItem.Resource.trim());
            if (n <= 0 || sFFactionXpBoostItem.gbz < 1) {
                arrayList.add((CallSite)((Object)("xp boost item " + (sFFactionXpBoostItem == null ? "null" : sFFactionXpBoostItem.Resource) + " dropped")));
                continue;
            }
            sFFactionXpBoostItem.ResourceType = n;
            arrayList2.add(sFFactionXpBoostItem);
        }
        this.Items = arrayList2.toArray(new SFFactionXpBoostItem[arrayList2.size()]);
        return arrayList;
    }

    public int secondsFor(String string) {
        for (SFFactionXpBoostItem sFFactionXpBoostItem : this.Items == null ? new SFFactionXpBoostItem[]{} : this.Items) {
            if (sFFactionXpBoostItem.Resource == null || !sFFactionXpBoostItem.Resource.trim().equalsIgnoreCase(string == null ? "" : string.trim())) continue;
            return sFFactionXpBoostItem.gbz;
        }
        return 0;
    }

    public int secondsForType(int n) {
        for (SFFactionXpBoostItem sFFactionXpBoostItem : this.Items == null ? new SFFactionXpBoostItem[]{} : this.Items) {
            if (sFFactionXpBoostItem.ResourceType <= 0 || sFFactionXpBoostItem.ResourceType != n) continue;
            return sFFactionXpBoostItem.gbz;
        }
        return 0;
    }
}

