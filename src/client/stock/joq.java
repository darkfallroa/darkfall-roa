// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFPoint;

public class joq
extends jzo {
    public joq(SFManagerForCharacter sFManagerForCharacter) {
        super(sFManagerForCharacter);
    }

    public HashMap aaa(Collection collection, String string, int n, int n2) {
        Object object2;
        if (collection == null || string.isEmpty()) {
            return null;
        }
        if (this.axdr == null) {
            kbr.axki.brp("[" + this.getClass().getSimpleName() + "] getPersistentPositions(): SQLilte manager is null.");
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT X, Y, PersistentID FROM `Inventory` WHERE NameOfRoot = '");
        stringBuilder.append(string);
        stringBuilder.append("' AND PersistentID IN (");
        int n3 = 0;
        for (Object object2 : collection) {
            if (n3 > 0) {
                stringBuilder.append(",");
            } else {
                ++n3;
            }
            stringBuilder.append(this.axdr.bfq(((ipi)object2).ngb().mib().toString()));
        }
        stringBuilder.append(");");
        List list = this.axdr.acd(stringBuilder.toString(), "Inventory");
        if (list.isEmpty()) {
            return null;
        }
        object2 = list.iterator();
        HashMap<String, SFPoint> hashMap = new HashMap<String, SFPoint>();
        while (object2.hasNext()) {
            HashMap hashMap2 = (HashMap)object2.next();
            hashMap.put((String)hashMap2.get("PersistentID"), new SFPoint(Integer.parseInt((String)hashMap2.get("X")), Integer.parseInt((String)hashMap2.get("Y"))));
        }
        return hashMap;
    }

    private SFPoint ahg(int n, int n2) {
        return new SFPoint((int)(Math.random() * (double)n), (int)(Math.random() * (double)n2));
    }

    public boolean aaa(Collection collection, htr htr2) {
        if (this.axdr == null) {
            return false;
        }
        int n = 0;
        String string = htr2.aoma.name();
        String string2 = htr2.aoly.mib().toString();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO `Inventory` (PersistentID, NameOfRoot, ContainerID, Type, ItemUID, Slot, X, Y) VALUES (");
        for (ipi ipi2 : collection) {
            String string3 = ipi2.aric.mib().toString();
            nhv.aav(2, "SFManagerForInventoryPersistence", "-------------------------------------------------------------------------------------------------------");
            nhv.aav(2, "SFManagerForInventoryPersistence", "Get Info For: " + ipi2.aric.mia().fjh());
            nhv.aav(2, "SFManagerForInventoryPersistence", "Get Persistent ID 1: " + ipi2.aric.mib().toString());
            nhv.aav(2, "SFManagerForInventoryPersistence", "Get Persistent ID 2: " + ipi2.ngb().mib().toString());
            if (n > 0) {
                stringBuilder.append(",(");
            }
            stringBuilder.append(this.axdr.aas(string3, true));
            stringBuilder.append(this.axdr.aas(string, true));
            stringBuilder.append(this.axdr.aas(string2, true));
            stringBuilder.append(ipi2.arip.Type);
            stringBuilder.append(", ");
            stringBuilder.append(this.axdr.aas(ipi2.aric.aobr.toString(), true));
            stringBuilder.append(n++);
            stringBuilder.append(", ");
            stringBuilder.append(ipi2.ovn());
            stringBuilder.append(", ");
            stringBuilder.append(ipi2.ovo());
            stringBuilder.append(")");
        }
        stringBuilder.append(";");
        kbr.axki.brq("Insert SQL: " + stringBuilder.toString());
        if (!this.aaf(htr2)) {
            kbr.axki.brq("Inventory Type is not a bank.");
            kbr.axki.brq("DELETE FROM `Inventory` WHERE NameOfRoot = '" + string + "' AND PersistentID = '" + string2 + "';");
            kbr.axki.brq(stringBuilder.toString());
            this.axdr.acc("DELETE FROM `Inventory` WHERE NameOfRoot = '" + string + "' AND ContainerID = '" + string2 + "';", "Inventory");
        } else {
            kbr.axki.brq("Inventory Type is a bank.");
            kbr.axki.brq("DELETE FROM `Inventory` WHERE NameOfRoot = '" + string + "';");
            this.axdr.acc("DELETE FROM `Inventory` WHERE NameOfRoot = '" + string + "';", "Inventory");
        }
        return this.axdr.acc(stringBuilder.toString(), "Inventory");
    }

    private boolean aaf(htr htr2) {
        switch (htr2.aoma) {
            case INVENTORY_BACKPACK: 
            case INVENTORY_BANK: 
            case INVENTORY_BANK_EXTENSION: 
            case INVENTORY_CLAN_VAULT: 
            case INVENTORY_CLAN_VAULT2: 
            case INVENTORY_CLAN_VAULT3: 
            case INVENTORY_CLAN_VAULT4: 
            case INVENTORY_CLAN_VAULT5: 
            case INVENTORY_TRADING_OTHER: 
            case INVENTORY_TRADING_OWN: {
                return true;
            }
        }
        return false;
    }
}

