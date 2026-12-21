// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.factionwar;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterStockRow;

@XStreamAlias(value="Quartermaster")
public class SFFactionQuartermasterEntry {
    @XStreamAlias(value="Template")
    public String Template = null;
    @XStreamAlias(value="Name")
    public String Name = null;
    @XStreamAlias(value="ObjectSpaceGuid")
    public int ObjectSpaceGuid = 0;
    @XStreamAlias(value="ObjectGuid")
    public int ObjectGuid = 0;
    @XStreamAlias(value="Alliance")
    public int Alliance = 0;
    @XStreamAlias(value="Stock")
    public SFFactionQuartermasterStockRow[] Stock = new SFFactionQuartermasterStockRow[0];
}

