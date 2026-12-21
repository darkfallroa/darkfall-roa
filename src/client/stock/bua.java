// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;

public class bua
extends bte {
    public static final String nbv = "persistence_set";
    public static final String nbw = "persistence_get";

    private Integer aaa(Map map2, String string) {
        String string2 = (String)map2.get(string.toLowerCase());
        if (string2 == null) {
            return null;
        }
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            throw new acf(string + " is not a valid integer");
        }
    }

    private Double aab(Map map2, String string) {
        String string2 = (String)map2.get(string.toLowerCase());
        if (string2 == null) {
            return null;
        }
        try {
            return Double.parseDouble(string2);
        }
        catch (NumberFormatException numberFormatException) {
            throw new acf(string + " is not a valid float");
        }
    }

    private Boolean aac(Map map2, String string) {
        String string2 = (String)map2.get(string.toLowerCase());
        if (string2 == null) {
            return null;
        }
        if (string2.equalsIgnoreCase("true")) {
            return true;
        }
        if (string2.equalsIgnoreCase("false")) {
            return false;
        }
        throw new acf(string + " is not a valid boolean");
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.jqk.equals(nbv)) {
            this.ezr();
        } else if (this.jqk.equals(nbw)) {
            this.ezs();
        } else {
            this.akq("Invalid command");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7215: 
            case 7217: {
                this.aaa((gih)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ezr() {
        gjc gjc2 = (gjc)this.MessageDelegator.aap(7214, this.getGUID(), net.tzr);
        gjc2.Flags = 0;
        Map map2 = ner.rzk();
        for (Object object : this.naq.keySet()) {
            map2.put(((String)object).toLowerCase(), (String)this.naq.get(object));
        }
        try {
            Double d;
            Object object;
            Object object2 = this.aac(map2, "SchedulerEnabled");
            if (object2 != null) {
                gjc2.Flags |= 1;
                gjc2.fqh = (Boolean)object2;
            }
            if ((object2 = this.aac(map2, "PeriodicSavingEnabled")) != null) {
                gjc2.Flags |= 0x8000;
                gjc2.fdc = (Boolean)object2;
            }
            if ((d = this.aab(map2, "PeriodicSavingInterval")) != null) {
                gjc2.Flags |= 0x10000;
                gjc2.ajem = d;
            }
            if ((object2 = this.aac(map2, "ScheduledExportEnabled")) != null) {
                gjc2.Flags |= 2;
                gjc2.ajdy = (Boolean)object2;
            }
            if ((d = this.aab(map2, "ExportScanInterval")) != null) {
                gjc2.Flags |= 4;
                gjc2.ajdz = d;
            }
            if ((object = this.aaa(map2, "MaxExportPerScan")) != null) {
                gjc2.Flags |= 8;
                gjc2.ajea = (Integer)object;
            }
            if ((object2 = this.aac(map2, "ScheduledImportEnabled")) != null) {
                gjc2.Flags |= 0x10;
                gjc2.ajeb = (Boolean)object2;
            }
            if ((d = this.aab(map2, "ImportScanInterval")) != null) {
                gjc2.Flags |= 0x20;
                gjc2.ajec = d;
            }
            if ((object = this.aaa(map2, "MaxImportPerScan")) != null) {
                gjc2.Flags |= 0x40;
                gjc2.ajed = (Integer)object;
            }
            if ((object2 = this.aac(map2, "ScheduledRestoreEnabled")) != null) {
                gjc2.Flags |= 0x1000;
                gjc2.ajej = (Boolean)object2;
            }
            if ((d = this.aab(map2, "RestoreScanInterval")) != null) {
                gjc2.Flags |= 0x2000;
                gjc2.ajek = d;
            }
            if ((object = this.aaa(map2, "MaxRestorePerScan")) != null) {
                gjc2.Flags |= 0x4000;
                gjc2.ajel = (Integer)object;
            }
            if ((object2 = this.aac(map2, "ScheduledExpiryEnabled")) != null) {
                gjc2.Flags |= 0x80;
                gjc2.ajee = (Boolean)object2;
            }
            if ((d = this.aab(map2, "ExpiryScanInterval")) != null) {
                gjc2.Flags |= 0x100;
                gjc2.ajef = d;
            }
            if ((object = this.aaa(map2, "MaxExpiryPerScan")) != null) {
                gjc2.Flags |= 0x800;
                gjc2.ajei = (Integer)object;
            }
            if ((object = this.aaa(map2, "DeletedCharactersExpiryThreshold")) != null) {
                gjc2.Flags |= 0x200;
                gjc2.ajeg = (Integer)object;
            }
            if ((object = this.aaa(map2, "DisabledAccountsExpiryThreshold")) != null) {
                gjc2.Flags |= 0x400;
                gjc2.ajeh = (Integer)object;
            }
            if ((object2 = this.aac(map2, "ScheduledMeditationScanEnabled")) != null) {
                gjc2.Flags |= 0x20000;
                gjc2.ajen = (Boolean)object2;
            }
            if ((d = this.aab(map2, "MeditationScanInterval")) != null) {
                gjc2.Flags |= 0x40000;
                gjc2.ajeo = d;
            }
        }
        catch (acf acf2) {
            this.akq(acf2.getMessage());
            return;
        }
        if (gjc2.Flags == 0) {
            this.akq("Expected at least one property");
            return;
        }
        this.MessageDelegator.abc(gjc2);
    }

    private void ezs() {
        ghn ghn2 = (ghn)this.MessageDelegator.aap(7216, this.getGUID(), net.tzr);
        ghn2.Flags = -1;
        this.MessageDelegator.abc(ghn2);
    }

    private void aaa(gih gih2) {
        TreeMap treeMap = ner.rzt();
        if ((gih2.Flags & 1) != 0) {
            treeMap.put("SchedulerEnabled", "" + gih2.fqh);
        }
        if ((gih2.Flags & 0x8000) != 0) {
            treeMap.put("PeriodicSavingEnabled", "" + gih2.fdc);
        }
        if ((gih2.Flags & 0x10000) != 0) {
            treeMap.put("PeriodicSavingInterval", "" + gih2.ajem);
        }
        if ((gih2.Flags & 2) != 0) {
            treeMap.put("ScheduledExportEnabled", "" + gih2.ajdy);
        }
        if ((gih2.Flags & 4) != 0) {
            treeMap.put("ExportScanInterval", "" + gih2.ajdz);
        }
        if ((gih2.Flags & 8) != 0) {
            treeMap.put("MaxExportPerScan", "" + gih2.ajea);
        }
        if ((gih2.Flags & 0x10) != 0) {
            treeMap.put("ScheduledImportEnabled", "" + gih2.ajeb);
        }
        if ((gih2.Flags & 0x20) != 0) {
            treeMap.put("ImportScanInterval", "" + gih2.ajec);
        }
        if ((gih2.Flags & 0x40) != 0) {
            treeMap.put("MaxImportPerScan", "" + gih2.ajed);
        }
        if ((gih2.Flags & 0x1000) != 0) {
            treeMap.put("ScheduledRestoreEnabled", "" + gih2.ajej);
        }
        if ((gih2.Flags & 0x2000) != 0) {
            treeMap.put("RestoreScanInterval", "" + gih2.ajek);
        }
        if ((gih2.Flags & 0x4000) != 0) {
            treeMap.put("MaxRestorePerScan", "" + gih2.ajel);
        }
        if ((gih2.Flags & 0x80) != 0) {
            treeMap.put("ScheduledExpiryEnabled", "" + gih2.ajee);
        }
        if ((gih2.Flags & 0x100) != 0) {
            treeMap.put("ExpiryScanInterval", "" + gih2.ajef);
        }
        if ((gih2.Flags & 0x800) != 0) {
            treeMap.put("MaxExpiryPerScan", "" + gih2.ajei);
        }
        if ((gih2.Flags & 0x200) != 0) {
            treeMap.put("DeletedCharactersExpiryThreshold", "" + gih2.ajeg);
        }
        if ((gih2.Flags & 0x400) != 0) {
            treeMap.put("DisabledAccountsExpiryThreshold", "" + gih2.ajeh);
        }
        if ((gih2.Flags & 0x20000) != 0) {
            treeMap.put("ScheduledMeditationScanEnabled", "" + gih2.ajen);
        }
        if ((gih2.Flags & 0x40000) != 0) {
            treeMap.put("MeditationScanInterval", "" + gih2.ajeo);
        }
        this.aal(treeMap);
        this.ezk();
    }
}

