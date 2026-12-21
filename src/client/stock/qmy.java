// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.framework.components.SFComponentClanNewsTab;

public class qmy
implements Comparator {
    public qmy(SFComponentClanNewsTab sFComponentClanNewsTab) {
    }

    public int aam(String string, String string2) {
        return string2.length() - string.length();
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aam((String)object, (String)object2);
    }
}

