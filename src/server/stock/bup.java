// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.util.SFGUID;

public class bup
extends awl {
    public static final String[] cRD = new String[]{"createplayercountsensor", "removeplayercountsensor"};
    public static final SFExternalCommandManager$AccessLevel qp = SFExternalCommandManager$AccessLevel.Admin;
    public static eka cRE = null;
    private SFGUID ab = null;

    @Override
    public void initialize() {
        super.initialize();
        if (this.bmM.equals(cRD[0])) {
            this.Xl();
        } else {
            this.Xk();
        }
    }

    void Xj() {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("ID", "" + this.ab.getGUID());
        treeMap.put("Event", "Removed");
        this.c(treeMap);
        this.FS();
    }

    void jy(int n2) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("ID", "" + this.ab.getGUID());
        treeMap.put("Event", "Updated");
        treeMap.put("Count", "" + n2);
        this.c(treeMap);
    }

    @Override
    protected void FR() {
        if (this.ab != null) {
            cRE.l(this.ab, false);
        }
        this.FS();
    }

    private void Xk() {
        String string = (String)this.bmO.get("ID");
        if (string == null) {
            this.cU("Required parameter ID missing or invalid");
            return;
        }
        long l2 = 0L;
        try {
            l2 = Long.parseLong(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("Required parameter ID missing or invalid");
            return;
        }
        SFGUID sFGUID = new SFGUID(l2);
        if (cRE.l(sFGUID, true)) {
            this.FS();
        } else {
            this.cU("Could not find sensor with id " + string);
        }
    }

    private void Xl() {
        String string = (String)this.bmO.get("Interval");
        if (string == null) {
            this.cU("Required parameter Interval missing or invalid");
            return;
        }
        int n2 = 0;
        try {
            n2 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (n2 < 1) {
            this.cU("Required parameter Interval missing or invalid");
            return;
        }
        this.ab = cRE.a(n2, this);
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("ID", "" + this.ab.getGUID());
        treeMap.put("Event", "Created");
        this.c(treeMap);
    }
}

