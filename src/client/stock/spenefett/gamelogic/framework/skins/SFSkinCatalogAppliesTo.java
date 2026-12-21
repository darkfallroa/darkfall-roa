// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.skins;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;

@XStreamAlias(value="Resource")
public class SFSkinCatalogAppliesTo {
    private String ResourceName = "";
    private List Tiers = ner.rzj();

    public String getResourceName() {
        return this.ResourceName;
    }

    public List getTiers() {
        if (this.Tiers == null) {
            this.Tiers = ner.rzj();
        }
        return this.Tiers;
    }
}

