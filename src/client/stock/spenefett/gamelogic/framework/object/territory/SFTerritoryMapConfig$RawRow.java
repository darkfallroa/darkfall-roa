// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.territory;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;

@XStreamAlias(value="Row")
public final class SFTerritoryMapConfig$RawRow {
    @XStreamAsAttribute
    @XStreamAlias(value="Y")
    int Y;
    @XStreamAsAttribute
    @XStreamAlias(value="Owners")
    String Owners;
}

