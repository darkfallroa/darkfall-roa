// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;

@XStreamAlias(value="CharacterSheet")
public class SFCharacterSheet {
    private String FirstName;
    private String LastName;
    private int Race;
    private int Gender;
    private List Features;
    private String BindstoneName;
    private float SkinToneValue;
    private float HairColorValue;

    public String getFirstName() {
        return this.FirstName;
    }

    public void setFirstName(String string) {
        this.FirstName = string;
    }

    public String getLastName() {
        return this.LastName;
    }

    public void setLastName(String string) {
        this.LastName = string;
    }

    public int getRace() {
        return this.Race;
    }

    public void setRace(int n) {
        this.Race = n;
    }

    public int getGender() {
        return this.Gender;
    }

    public void setGender(int n) {
        this.Gender = n;
    }

    public List getFeatures() {
        return this.Features;
    }

    public void setFeatures(List list) {
        this.Features = list;
    }

    public boolean isValid() {
        return this.FirstName != null && this.LastName != null && this.Race != 0 && this.Gender != 0;
    }

    public String getBindstoneName() {
        return this.BindstoneName;
    }

    public void setBindstoneName(String string) {
        this.BindstoneName = string;
    }

    public float getSkinToneValue() {
        return this.SkinToneValue;
    }

    public void setSkinToneValue(float f) {
        this.SkinToneValue = f;
    }

    public float getHairColorValue() {
        return this.HairColorValue;
    }

    public void setHairColorValue(float f) {
        this.HairColorValue = f;
    }
}

