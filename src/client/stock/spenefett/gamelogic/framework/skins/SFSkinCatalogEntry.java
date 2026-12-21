// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.skins;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;

@XStreamAlias(value="Skin")
public class SFSkinCatalogEntry {
    private String Name = "";
    private List AppliesTo = ner.rzj();

    public String getName() {
        return this.Name;
    }

    public List getAppliesTo() {
        if (this.AppliesTo == null) {
            this.AppliesTo = ner.rzj();
        }
        return this.AppliesTo;
    }
}

