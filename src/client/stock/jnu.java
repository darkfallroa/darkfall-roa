// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jnu
extends jzo {
    private List avbz = new ArrayList();

    public jnu(SFManagerForCharacter sFManagerForCharacter) {
        super(sFManagerForCharacter);
    }

    public alf abn(String string, String string2) {
        if (this.axdr == null) {
            return null;
        }
        if (!this.otg()) {
            kbr.axki.bro("[" + this.getClass().getSimpleName() + "] getWindowPersistence(): No Sqlite Connection");
            return null;
        }
        String string3 = "Select * FROM `Windows` WHERE PersistentName = '" + string + "' AND PersistentID = '" + string2 + "' LIMIT 1;";
        List list = this.axdr.acd(string3, "Windows");
        if (list == null || list.isEmpty()) {
            return null;
        }
        HashMap hashMap = (HashMap)list.get(0);
        boolean bl = false;
        alf alf2 = new alf(new SFPoint(Integer.parseInt((String)hashMap.get("X")), Integer.parseInt((String)hashMap.get("Y"))), new SFSize(Integer.parseInt((String)hashMap.get("Width")), Integer.parseInt((String)hashMap.get("Height"))), (String)hashMap.get("PersistentName"), (String)hashMap.get("PersistentID"), Boolean.valueOf((String)hashMap.get("Sticky")), Float.valueOf((String)hashMap.get("Opacity")).floatValue(), Boolean.valueOf((String)hashMap.get("Open")), Boolean.valueOf((String)hashMap.get("Resizable")));
        for (alf alf3 : this.avbz) {
            if (!alf3.bie().equals(alf2.bie()) || !alf3.bif().equals(alf2.bif())) continue;
            nhv.aav(2, this.getClass().getSimpleName(), "Window match found. Name = " + alf2.bie() + " PID = " + alf2.bif());
            bl = true;
            break;
        }
        if (!bl) {
            this.avbz.add(alf2);
            nhv.aav(2, this.getClass().getSimpleName(), "Window added to window persistence list. Name = " + alf2.bie() + " PID = " + alf2.bif());
        }
        return alf2;
    }

    public void aaa(alf alf2) {
        if (alf2 == null || this.axdr == null) {
            return;
        }
        String string = alf2.bie();
        String string2 = alf2.bif();
        SFSize sFSize = alf2.bid();
        SFPoint sFPoint = alf2.bic();
        float f = alf2.bih();
        boolean bl = alf2.big();
        boolean bl2 = alf2.bii();
        boolean bl3 = alf2.bij();
        nhv.aav(2, this.getClass().getSimpleName(), "Attempting to write window persistence for " + string);
        String string3 = "DELETE FROM `Windows` WHERE PersistentName = '" + string + "' AND PersistentID = '" + string2 + "';";
        this.axdr.acc(string3, "Windows");
        string3 = "INSERT INTO `Windows` (PersistentName, PersistentID, Width, Height, X, Y, Opacity, Sticky, Open, Resizable) VALUES (" + this.axdr.aas(string, true) + this.axdr.aas(string2, true) + this.axdr.aas(String.valueOf(sFSize.W), true) + this.axdr.aas(String.valueOf(sFSize.H), true) + this.axdr.aas(String.valueOf(sFPoint.X), true) + this.axdr.aas(String.valueOf(sFPoint.Y), true) + this.axdr.aas(String.valueOf(f), true) + this.axdr.aas(String.valueOf(bl), true) + this.axdr.aas(String.valueOf(bl2), true) + this.axdr.bfq(String.valueOf(bl3)) + ");";
        nhv.aav(2, this.getClass().getSimpleName(), "SQL: " + string3);
        if (this.axdr.acc(string3, "Windows")) {
            nhv.aav(2, this.getClass().getSimpleName(), string + " successfully saved.");
        }
    }

    public List ojl() {
        ArrayList arrayList = ner.rzj();
        String string = "SELECT * FROM ActiveSkins";
        List list = this.axdr.acd(string, "ActiveSkins");
        if (list == null) {
            return arrayList;
        }
        if (list.isEmpty()) {
            return arrayList;
        }
        for (HashMap hashMap : list) {
            String string2 = (String)hashMap.get("SkinResource");
            String string3 = (String)hashMap.get("SkinTier");
            int n = Integer.valueOf((String)hashMap.get("SkinID"));
            nmo nmo2 = new nmo();
            nmo2.setResourceName(string2);
            nmo2.bsu(string3);
            nmo2.dyp(n);
            arrayList.add(nmo2);
        }
        return arrayList;
    }

    public void aae(String string, String string2, int n) {
        String string3 = "INSERT OR REPLACE INTO ActiveSkins (SkinResource,SkinTier,SkinID) values('" + string + "','" + string2 + "'," + n + ")";
        if (!this.axdr.acc(string3, "ActiveSkins")) {
            // empty if block
        }
    }

    public void abo(String string, String string2) {
        String string3 = "DELETE FROM ActiveSkins WHERE SkinResource = '" + string + "' AND SkinTier = '" + string2 + "'";
        if (!this.axdr.acc(string3, "ActiveSkins")) {
            // empty if block
        }
    }
}

