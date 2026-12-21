// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.logicobject.worldbuilder;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="MinimapGenerationConfig")
public class SFMinimapGeneratorConfig {
    public String[] MinimapsToGenerate;
    public boolean TakeISOScreens;
    public boolean TakeWireframScreens;
    public boolean OnlyTerrain = false;
    public boolean LoadNeighbours = false;
    public boolean ReplaceWaterShaders = false;
    public int Size = 768;
}

