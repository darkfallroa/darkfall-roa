// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.interaction.quest.utils;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="Attribute")
public class SFAchievementAttribute {
    private String AttributeName = null;
    private float DynamicAffect = 0.0f;
    private float StaticAffect = 0.0f;

    public String getAttributeName() {
        return this.AttributeName;
    }

    public void setAttributeName(String string) {
        this.AttributeName = string;
    }

    public float getDynamicAffect() {
        return this.DynamicAffect;
    }

    public void setDynamicAffect(float f2) {
        this.DynamicAffect = f2;
    }

    public float getStaticAffect() {
        return this.StaticAffect;
    }

    public void setStaticAffect(float f2) {
        this.StaticAffect = f2;
    }
}

