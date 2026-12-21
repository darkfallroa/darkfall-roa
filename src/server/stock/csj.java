// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;

public class csj
extends awl {
    public static final String dYE = "persistence_set";
    public static final String dYF = "persistence_get";

    private Integer c(Map map2, String string) {
        String string2 = (String)map2.get(string.toLowerCase());
        if (string2 == null) {
            return null;
        }
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            throw new iyg(string + " is not a valid integer");
        }
    }

    private Double d(Map map2, String string) {
        String string2 = (String)map2.get(string.toLowerCase());
        if (string2 == null) {
            return null;
        }
        try {
            return Double.parseDouble(string2);
        }
        catch (NumberFormatException numberFormatException) {
            throw new iyg(string + " is not a valid float");
        }
    }

    private Boolean e(Map map2, String string) {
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
        throw new iyg(string + " is not a valid boolean");
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.bmM.equals(dYE)) {
            this.ajo();
        } else if (this.bmM.equals(dYF)) {
            this.ajp();
        } else {
            this.cU("Invalid command");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7215: 
            case 7217: {
                this.a((baw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ajo() {
        dsd dsd2 = (dsd)this.MessageDelegator.a(7214, this.getGUID(), bvd.cEh);
        dsd2.Flags = 0;
        Map map2 = kvs.cgz();
        for (Object object : this.bmO.keySet()) {
            map2.put(((String)object).toLowerCase(), this.bmO.get(object));
        }
        try {
            Double d2;
            Object object;
            Object object2 = this.e(map2, "SchedulerEnabled");
            if (object2 != null) {
                dsd2.Flags |= 1;
                dsd2.btD = (Boolean)object2;
            }
            if ((object2 = this.e(map2, "PeriodicSavingEnabled")) != null) {
                dsd2.Flags |= 0x8000;
                dsd2.btS = (Boolean)object2;
            }
            if ((d2 = this.d(map2, "PeriodicSavingInterval")) != null) {
                dsd2.Flags |= 0x10000;
                dsd2.btT = d2;
            }
            if ((object2 = this.e(map2, "ScheduledExportEnabled")) != null) {
                dsd2.Flags |= 2;
                dsd2.btE = (Boolean)object2;
            }
            if ((d2 = this.d(map2, "ExportScanInterval")) != null) {
                dsd2.Flags |= 4;
                dsd2.btF = d2;
            }
            if ((object = this.c(map2, "MaxExportPerScan")) != null) {
                dsd2.Flags |= 8;
                dsd2.btG = (Integer)object;
            }
            if ((object2 = this.e(map2, "ScheduledImportEnabled")) != null) {
                dsd2.Flags |= 0x10;
                dsd2.btH = (Boolean)object2;
            }
            if ((d2 = this.d(map2, "ImportScanInterval")) != null) {
                dsd2.Flags |= 0x20;
                dsd2.btI = d2;
            }
            if ((object = this.c(map2, "MaxImportPerScan")) != null) {
                dsd2.Flags |= 0x40;
                dsd2.btJ = (Integer)object;
            }
            if ((object2 = this.e(map2, "ScheduledRestoreEnabled")) != null) {
                dsd2.Flags |= 0x1000;
                dsd2.btP = (Boolean)object2;
            }
            if ((d2 = this.d(map2, "RestoreScanInterval")) != null) {
                dsd2.Flags |= 0x2000;
                dsd2.btQ = d2;
            }
            if ((object = this.c(map2, "MaxRestorePerScan")) != null) {
                dsd2.Flags |= 0x4000;
                dsd2.btR = (Integer)object;
            }
            if ((object2 = this.e(map2, "ScheduledExpiryEnabled")) != null) {
                dsd2.Flags |= 0x80;
                dsd2.btK = (Boolean)object2;
            }
            if ((d2 = this.d(map2, "ExpiryScanInterval")) != null) {
                dsd2.Flags |= 0x100;
                dsd2.btL = d2;
            }
            if ((object = this.c(map2, "MaxExpiryPerScan")) != null) {
                dsd2.Flags |= 0x800;
                dsd2.btO = (Integer)object;
            }
            if ((object = this.c(map2, "DeletedCharactersExpiryThreshold")) != null) {
                dsd2.Flags |= 0x200;
                dsd2.btM = (Integer)object;
            }
            if ((object = this.c(map2, "DisabledAccountsExpiryThreshold")) != null) {
                dsd2.Flags |= 0x400;
                dsd2.btN = (Integer)object;
            }
            if ((object2 = this.e(map2, "ScheduledMeditationScanEnabled")) != null) {
                dsd2.Flags |= 0x20000;
                dsd2.lHh = (Boolean)object2;
            }
            if ((d2 = this.d(map2, "MeditationScanInterval")) != null) {
                dsd2.Flags |= 0x40000;
                dsd2.lHi = d2;
            }
        }
        catch (iyg iyg2) {
            this.cU(iyg2.getMessage());
            return;
        }
        if (dsd2.Flags == 0) {
            this.cU("Expected at least one property");
            return;
        }
        this.MessageDelegator.d(dsd2);
    }

    private void ajp() {
        jqe jqe2 = (jqe)this.MessageDelegator.a(7216, this.getGUID(), bvd.cEh);
        jqe2.Flags = -1;
        this.MessageDelegator.d(jqe2);
    }

    private void a(baw baw2) {
        TreeMap treeMap = kvs.cgJ();
        if ((baw2.Flags & 1) != 0) {
            treeMap.put("SchedulerEnabled", "" + baw2.btD);
        }
        if ((baw2.Flags & 0x8000) != 0) {
            treeMap.put("PeriodicSavingEnabled", "" + baw2.btS);
        }
        if ((baw2.Flags & 0x10000) != 0) {
            treeMap.put("PeriodicSavingInterval", "" + baw2.btT);
        }
        if ((baw2.Flags & 2) != 0) {
            treeMap.put("ScheduledExportEnabled", "" + baw2.btE);
        }
        if ((baw2.Flags & 4) != 0) {
            treeMap.put("ExportScanInterval", "" + baw2.btF);
        }
        if ((baw2.Flags & 8) != 0) {
            treeMap.put("MaxExportPerScan", "" + baw2.btG);
        }
        if ((baw2.Flags & 0x10) != 0) {
            treeMap.put("ScheduledImportEnabled", "" + baw2.btH);
        }
        if ((baw2.Flags & 0x20) != 0) {
            treeMap.put("ImportScanInterval", "" + baw2.btI);
        }
        if ((baw2.Flags & 0x40) != 0) {
            treeMap.put("MaxImportPerScan", "" + baw2.btJ);
        }
        if ((baw2.Flags & 0x1000) != 0) {
            treeMap.put("ScheduledRestoreEnabled", "" + baw2.btP);
        }
        if ((baw2.Flags & 0x2000) != 0) {
            treeMap.put("RestoreScanInterval", "" + baw2.btQ);
        }
        if ((baw2.Flags & 0x4000) != 0) {
            treeMap.put("MaxRestorePerScan", "" + baw2.btR);
        }
        if ((baw2.Flags & 0x80) != 0) {
            treeMap.put("ScheduledExpiryEnabled", "" + baw2.btK);
        }
        if ((baw2.Flags & 0x100) != 0) {
            treeMap.put("ExpiryScanInterval", "" + baw2.btL);
        }
        if ((baw2.Flags & 0x800) != 0) {
            treeMap.put("MaxExpiryPerScan", "" + baw2.btO);
        }
        if ((baw2.Flags & 0x200) != 0) {
            treeMap.put("DeletedCharactersExpiryThreshold", "" + baw2.btM);
        }
        if ((baw2.Flags & 0x400) != 0) {
            treeMap.put("DisabledAccountsExpiryThreshold", "" + baw2.btN);
        }
        if ((baw2.Flags & 0x20000) != 0) {
            treeMap.put("ScheduledMeditationScanEnabled", "" + baw2.lHh);
        }
        if ((baw2.Flags & 0x40000) != 0) {
            treeMap.put("MeditationScanInterval", "" + baw2.lHi);
        }
        this.c(treeMap);
        this.FS();
    }
}

