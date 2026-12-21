// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;

@XStreamAlias(value="CapitalArea")
public class SFCapitalAreaConfig {
    private String alliance = "";
    private List tiles = ner.rzj();

    public SFCapitalAreaConfig() {
    }

    public SFCapitalAreaConfig(String string, List list) {
        this.alliance = string;
        this.tiles = list;
    }

    public String getAlliance() {
        return this.alliance;
    }

    public List ups() {
        return this.tiles;
    }
}

