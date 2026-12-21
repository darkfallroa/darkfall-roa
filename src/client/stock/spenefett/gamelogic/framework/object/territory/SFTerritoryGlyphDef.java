// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.territory;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;

@XStreamAlias(value="Glyph")
public class SFTerritoryGlyphDef {
    public static final String REGION_LAWFUL_MAIN = "lawful-main";
    public static final String CONQUEST_MODE_RUNE = "rune";
    @XStreamAsAttribute
    @XStreamAlias(value="Tile")
    public String TileCode;
    @XStreamAsAttribute
    @XStreamAlias(value="Name")
    public String Name;
    @XStreamAsAttribute
    @XStreamAlias(value="Region")
    public String uac;
    @XStreamAsAttribute
    @XStreamAlias(value="WorldX")
    public float WorldX;
    @XStreamAsAttribute
    @XStreamAlias(value="WorldZ")
    public float WorldZ;
    @XStreamAsAttribute
    @XStreamAlias(value="ConquestMode")
    public String ConquestMode;
    @XStreamAsAttribute
    @XStreamAlias(value="ReceiverY")
    public String ReceiverYText;
    public transient float ReceiverY;
    @XStreamAsAttribute
    @XStreamAlias(value="Altars")
    public String Altars;
    @XStreamAsAttribute
    @XStreamAlias(value="AltarPlatforms")
    public String AltarPlatforms;
    public transient rpn RuneSite;

    public boolean isLawful() {
        return REGION_LAWFUL_MAIN.equals(this.uac);
    }

    public boolean isRuneConquest() {
        return this.RuneSite != null;
    }

    public rpn getRuneSite() {
        return this.RuneSite;
    }
}

