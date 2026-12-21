// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.util.SFGUID;

public class bvh
extends bte {
    public static final String[] neo = new String[]{"createplayercountsensor", "removeplayercountsensor"};
    public static final SFExternalCommandManager$AccessLevel nep = SFExternalCommandManager$AccessLevel.Admin;
    public static bvb ndn = null;
    private SFGUID dhk = null;

    @Override
    public void initialize() {
        super.initialize();
        if (this.jqk.equals(neo[0])) {
            this.fae();
        } else {
            this.fad();
        }
    }

    void fac() {
        TreeMap treeMap = ner.rzt();
        treeMap.put("ID", "" + this.dhk.getGUID());
        treeMap.put("Event", "Removed");
        this.aal(treeMap);
        this.ezk();
    }

    void ayj(int n) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("ID", "" + this.dhk.getGUID());
        treeMap.put("Event", "Updated");
        treeMap.put("Count", "" + n);
        this.aal(treeMap);
    }

    @Override
    protected void ezj() {
        if (this.dhk != null) {
            ndn.aat(this.dhk, false);
        }
        this.ezk();
    }

    private void fad() {
        String string = (String)this.naq.get("ID");
        if (string == null) {
            this.akq("Required parameter ID missing or invalid");
            return;
        }
        long l = 0L;
        try {
            l = Long.parseLong(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("Required parameter ID missing or invalid");
            return;
        }
        SFGUID sFGUID = new SFGUID(l);
        if (ndn.aat(sFGUID, true)) {
            this.ezk();
        } else {
            this.akq("Could not find sensor with id " + string);
        }
    }

    private void fae() {
        String string = (String)this.naq.get("Interval");
        if (string == null) {
            this.akq("Required parameter Interval missing or invalid");
            return;
        }
        int n = 0;
        try {
            n = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (n < 1) {
            this.akq("Required parameter Interval missing or invalid");
            return;
        }
        this.dhk = ndn.aaa(n, this);
        TreeMap treeMap = ner.rzt();
        treeMap.put("ID", "" + this.dhk.getGUID());
        treeMap.put("Event", "Created");
        this.aal(treeMap);
    }
}

