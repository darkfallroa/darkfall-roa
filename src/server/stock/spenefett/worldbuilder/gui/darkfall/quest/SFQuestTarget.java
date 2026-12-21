// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall.quest;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.TreeMap;
import spenefett.util.SFVector3;

@XStreamAlias(value="QuestTarget")
public class SFQuestTarget {
    public String FileName;
    public String DisplayName;
    public SFVector3 Position;
    public String Tile;
    private TreeMap Children = new TreeMap();

    public void copyFrom(SFQuestTarget sFQuestTarget) {
        this.FileName = sFQuestTarget.FileName;
        this.DisplayName = sFQuestTarget.DisplayName;
        this.Position = sFQuestTarget.Position;
        this.Tile = sFQuestTarget.Tile;
        if (sFQuestTarget.Children == null) {
            this.Children = null;
        } else {
            this.Children = kvs.cgJ();
            for (String string : sFQuestTarget.Children.keySet()) {
                SFQuestTarget sFQuestTarget2 = (SFQuestTarget)sFQuestTarget.Children.get(string);
                SFQuestTarget sFQuestTarget3 = new SFQuestTarget();
                sFQuestTarget3.copyFrom(sFQuestTarget2);
                this.Children.put(string, sFQuestTarget3);
            }
        }
    }

    public void addChild(SFQuestTarget sFQuestTarget) {
        if (!this.Children.containsKey(sFQuestTarget.DisplayName)) {
            this.Children.put(sFQuestTarget.DisplayName, sFQuestTarget);
        }
    }

    public void clear() {
        this.Children.clear();
        this.FileName = null;
        this.DisplayName = null;
        this.Position = null;
        this.Tile = null;
    }

    public TreeMap getChildren() {
        return this.Children;
    }
}

