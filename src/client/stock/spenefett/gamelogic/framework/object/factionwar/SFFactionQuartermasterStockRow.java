// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.factionwar;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="Row")
public class SFFactionQuartermasterStockRow {
    @XStreamAlias(value="Resource")
    public String Resource = null;
    @XStreamAlias(value="Quantity")
    public int gjm = 1;
    @XStreamAlias(value="Price")
    public int aqwa = 0;
    @XStreamAlias(value="MinRank")
    public int MinRank = 0;
    @XStreamAlias(value="MaxPerPurchase")
    public int MaxPerPurchase = 1;
    @XStreamAlias(value="Skin")
    public String Skin = null;
    public transient int ResourceType = 0;
}

