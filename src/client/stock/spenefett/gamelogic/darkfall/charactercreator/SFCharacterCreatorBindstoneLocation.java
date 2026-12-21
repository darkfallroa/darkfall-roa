// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFPoint;

@XStreamAlias(value="BindstoneLocation")
public class SFCharacterCreatorBindstoneLocation {
    private String BindstoneName;
    private String LocationName;
    private String Texture;
    private SFPoint Location;

    public String getBindstoneName() {
        return this.BindstoneName;
    }

    public void setBindstoneName(String string) {
        this.BindstoneName = string;
    }

    public SFPoint getLocation() {
        return this.Location;
    }

    public void setLocation(SFPoint sFPoint) {
        this.Location = sFPoint;
    }

    public String getTexture() {
        return this.Texture;
    }

    public void setTexture(String string) {
        this.Texture = string;
    }

    public String getLocationName() {
        return this.LocationName;
    }

    public void setLocationName(String string) {
        this.LocationName = string;
    }
}

