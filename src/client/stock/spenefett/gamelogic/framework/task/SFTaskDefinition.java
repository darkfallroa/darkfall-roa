// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.task;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;
import spenefett.util.SFGUID;

@XStreamAlias(value="SFTaskDefinition")
public class SFTaskDefinition
implements Comparable {
    public static final String TILE_NAME_START = "{$";
    public static final String TILE_NAME_END = "}";
    public SFTaskDefinition$TaskTypes Type;
    public int ID;
    public String Name = "";
    private nlg NameUtterance = null;
    public String ShortDescription = "";
    private nlg ShortDescriptionUtterance = null;
    public String Filename = "";
    public SFGUID GUID = null;

    public SFGUID getTaskDefinitionGUID() {
        if (this.GUID == null) {
            this.GUID = new SFGUID(0, 0, this.ID);
        }
        return this.GUID;
    }

    public nlg getNameUtterance() {
        if (this.NameUtterance == null) {
            this.NameUtterance = new nmc(this.Name);
        }
        return this.NameUtterance;
    }

    public String getUtterName() {
        return this.getNameUtterance().fjh();
    }

    public nlg getShortDescriptionUtterance() {
        if (this.ShortDescriptionUtterance == null) {
            this.ShortDescriptionUtterance = new nmc(this.ShortDescription);
        }
        return this.ShortDescriptionUtterance;
    }

    public String getUtterShortDescription() {
        return this.getShortDescriptionUtterance().fjh();
    }

    public int compareTo(Object object) {
        assert (object instanceof SFTaskDefinition);
        return this.Filename.compareTo(((SFTaskDefinition)object).Filename);
    }

    public String toString() {
        return this.Filename + "|, Type [" + this.Type.name() + "], Name [" + this.Name + "]";
    }
}

