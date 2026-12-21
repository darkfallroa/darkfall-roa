// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.util.SFGUID;

public class lqm
extends awl {
    public static final String[] cRD = new String[]{"createareaofinterest", "removeareaofinterest"};
    public static final SFExternalCommandManager$AccessLevel qp = SFExternalCommandManager$AccessLevel.Admin;
    public static eka cRE = null;
    private SFGUID lre = null;

    @Override
    public void initialize() {
        super.initialize();
        if (this.bmM.equals(cRD[0])) {
            this.cpm();
        } else {
            this.cpn();
        }
    }

    @Override
    protected void FR() {
        if (this.lre != null) {
            cRE.m(this.lre, false);
        }
        this.FS();
    }

    void LF(int n2) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("ID", "" + this.lre.getGUID());
        treeMap.put("Event", "Updated");
        treeMap.put("Count", "" + n2);
        this.c(treeMap);
    }

    void cpl() {
        assert (this.lre != null);
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("ID", "" + this.lre.getGUID());
        treeMap.put("Event", "Removed");
        this.c(treeMap);
        this.FS();
    }

    private void cpm() {
        String string = (String)this.bmO.get("X");
        String string2 = (String)this.bmO.get("Y");
        String string3 = (String)this.bmO.get("Z");
        String string4 = (String)this.bmO.get("R");
        if (string == null || string2 == null || string3 == null || string4 == null) {
            this.cU("One or more required parameter missing. Required: X, Y, Z, R");
            return;
        }
        try {
            float f2 = Float.parseFloat(string);
            float f3 = Float.parseFloat(string2);
            float f4 = Float.parseFloat(string3);
            float f5 = Float.parseFloat(string4);
            this.lre = cRE.a(this, f2, f3, f4, f5);
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("ID", "" + this.lre.getGUID());
            treeMap.put("Event", "Created");
            this.c(treeMap);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("One or more required parameter invalid. Required: X, Y, Z, R");
        }
    }

    private void cpn() {
        String string = (String)this.bmO.get("AOIID");
        if (string == null) {
            this.cU("Required parameter 'AOIID' not found");
            return;
        }
        try {
            long l2 = Long.parseLong(string);
            cRE.m(new SFGUID(l2), true);
            this.FS();
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("Parameter 'AOIID' is invalid");
            return;
        }
    }
}

