// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.util.SFGUID;

public class bve
extends bte {
    public static final String[] neg = new String[]{"createareaofinterest", "removeareaofinterest"};
    public static final SFExternalCommandManager$AccessLevel neh = SFExternalCommandManager$AccessLevel.Admin;
    public static bvb ndn = null;
    private SFGUID nei = null;

    @Override
    public void initialize() {
        super.initialize();
        if (this.jqk.equals(neg[0])) {
            this.faa();
        } else {
            this.fab();
        }
    }

    @Override
    protected void ezj() {
        if (this.nei != null) {
            ndn.aau(this.nei, false);
        }
        this.ezk();
    }

    void ayi(int n) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("ID", "" + this.nei.getGUID());
        treeMap.put("Event", "Updated");
        treeMap.put("Count", "" + n);
        this.aal(treeMap);
    }

    void ezz() {
        assert (this.nei != null);
        TreeMap treeMap = ner.rzt();
        treeMap.put("ID", "" + this.nei.getGUID());
        treeMap.put("Event", "Removed");
        this.aal(treeMap);
        this.ezk();
    }

    private void faa() {
        String string = (String)this.naq.get("X");
        String string2 = (String)this.naq.get("Y");
        String string3 = (String)this.naq.get("Z");
        String string4 = (String)this.naq.get("R");
        if (string == null || string2 == null || string3 == null || string4 == null) {
            this.akq("One or more required parameter missing. Required: X, Y, Z, R");
            return;
        }
        try {
            float f = Float.parseFloat(string);
            float f2 = Float.parseFloat(string2);
            float f3 = Float.parseFloat(string3);
            float f4 = Float.parseFloat(string4);
            this.nei = ndn.aaa(this, f, f2, f3, f4);
            TreeMap treeMap = ner.rzt();
            treeMap.put("ID", "" + this.nei.getGUID());
            treeMap.put("Event", "Created");
            this.aal(treeMap);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("One or more required parameter invalid. Required: X, Y, Z, R");
        }
    }

    private void fab() {
        String string = (String)this.naq.get("AOIID");
        if (string == null) {
            this.akq("Required parameter 'AOIID' not found");
            return;
        }
        try {
            long l = Long.parseLong(string);
            ndn.aau(new SFGUID(l), true);
            this.ezk();
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("Parameter 'AOIID' is invalid");
            return;
        }
    }
}

