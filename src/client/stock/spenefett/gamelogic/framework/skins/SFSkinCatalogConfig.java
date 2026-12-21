// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.skins;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.skins.SFSkinCatalogEntry;

@XStreamAlias(value="SkinCatalog")
public class SFSkinCatalogConfig {
    private List Skins = ner.rzj();
    private transient Map LookupByName = null;

    public void copy(SFSkinCatalogConfig sFSkinCatalogConfig) {
        if (sFSkinCatalogConfig != null && sFSkinCatalogConfig.Skins != null) {
            this.pst().addAll(sFSkinCatalogConfig.Skins);
        }
        this.LookupByName = null;
    }

    public List pst() {
        if (this.Skins == null) {
            this.Skins = ner.rzj();
        }
        return this.Skins;
    }

    public synchronized SFSkinCatalogEntry getEntry(String string) {
        if (string == null) {
            return null;
        }
        if (this.LookupByName == null) {
            Map map2 = ner.rzk();
            for (SFSkinCatalogEntry sFSkinCatalogEntry : this.pst()) {
                if (sFSkinCatalogEntry == null || sFSkinCatalogEntry.getName() == null) continue;
                map2.put(sFSkinCatalogEntry.getName().toLowerCase(), sFSkinCatalogEntry);
            }
            this.LookupByName = map2;
        }
        return (SFSkinCatalogEntry)this.LookupByName.get(string.toLowerCase());
    }
}

