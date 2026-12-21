// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;

@XStreamAlias(value="StartingTownConfig")
public class SFStartingTownConfig {
    public final List Bindstones;
    public final String MapTexture;

    public SFStartingTownConfig(List list, String string) {
        this.Bindstones = list;
        this.MapTexture = string;
    }
}

