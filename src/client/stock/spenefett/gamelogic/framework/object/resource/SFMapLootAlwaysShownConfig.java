// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;
import java.util.Set;
import spenefett.util.SFListItemTree;

@XStreamAlias(value="Config")
public class SFMapLootAlwaysShownConfig {
    private List Resources = ner.rzj();
    private transient Set ResolvedTypes = null;
    private transient SFListItemTree ResolvedAgainst = null;

    public void copy(SFMapLootAlwaysShownConfig sFMapLootAlwaysShownConfig) {
        if (sFMapLootAlwaysShownConfig != null && sFMapLootAlwaysShownConfig.Resources != null) {
            this.getResources().addAll(sFMapLootAlwaysShownConfig.Resources);
        }
        this.ResolvedTypes = null;
        this.ResolvedAgainst = null;
    }

    public List getResources() {
        if (this.Resources == null) {
            this.Resources = ner.rzj();
        }
        return this.Resources;
    }

    public synchronized Set getResolvedTypes(SFListItemTree sFListItemTree) {
        if (this.ResolvedTypes != null && this.ResolvedAgainst == sFListItemTree) {
            return this.ResolvedTypes;
        }
        Set set2 = ner.rzl();
        if (sFListItemTree != null) {
            List list = this.getResources();
            for (int i = 0; i < list.size(); ++i) {
                String string = (String)list.get(i);
                if (string == null || string.trim().isEmpty()) continue;
                int n = sFListItemTree.arm(string.trim());
                if (n > 0) {
                    set2.add(n);
                    continue;
                }
                nhv.aav(4, "SFMapLootAlwaysShownConfig", "getResolvedTypes() '" + string.trim() + "' is not a resource below the tree root, it is ignored.");
            }
        }
        this.ResolvedTypes = set2;
        this.ResolvedAgainst = sFListItemTree;
        return set2;
    }
}

