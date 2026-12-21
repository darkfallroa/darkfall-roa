// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="Feature")
public class SFCharacterSheetFeature {
    private String Name;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }
}

