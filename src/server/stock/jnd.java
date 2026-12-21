// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.util.SFGUID;

public class jnd
extends awl {
    public static krk boi = null;

    @Override
    public void initialize() {
        super.initialize();
        assert (boi != null);
        if (this.bmM.equalsIgnoreCase("streamplayers_param")) {
            String string = (String)this.bmO.get("ai");
            String string2 = (String)this.bmO.get("player");
            String string3 = (String)this.bmO.get("frequency");
            if (string == null && string2 == null && string3 == null) {
                this.cU("Required parameter missing (should be human or ai or frequency)");
                return;
            }
            if (string != null) {
                if (string.equalsIgnoreCase("true")) {
                    jnd.boi.kID = true;
                } else if (string.equalsIgnoreCase("false")) {
                    jnd.boi.kID = false;
                } else {
                    this.cU("Invalid value for parameter ai: " + string + " (should be true or false)");
                    return;
                }
            }
            if (string2 != null) {
                if (string2.equalsIgnoreCase("true")) {
                    jnd.boi.kIE = true;
                } else if (string2.equalsIgnoreCase("false")) {
                    jnd.boi.kIE = false;
                } else {
                    this.cU("Invalid value for parameter player: " + string + " (should be true or false)");
                    return;
                }
            }
            if (string3 != null) {
                jnd.boi.kIF = Double.parseDouble(string3);
            }
            this.FS();
        } else if (this.bmM.equalsIgnoreCase("streamplayers_start")) {
            boi.mi(this.getGUID());
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("guid", this.getGUID().toOutString());
            this.c(treeMap);
        } else if (this.bmM.equalsIgnoreCase("streamplayers_stop")) {
            String string = (String)this.bmO.get("guid");
            if (string == null) {
                this.cU("Required parameter guid is missing");
                return;
            }
            SFGUID sFGUID = SFGUID.fromString("[" + string.replaceAll("[.]", ",") + "]");
            if (sFGUID == null) {
                this.cU("Could not parse guid " + string);
                return;
            }
            kof kof2 = this.MessageDelegator.br(sFGUID);
            if (kof2 == null) {
                this.cU("Could not find object with guid " + sFGUID);
                return;
            }
            if (!(kof2 instanceof jnd)) {
                this.cU("Could not find stream players with guid " + sFGUID);
                return;
            }
            boi.mj(sFGUID);
            this.MessageDelegator.bv(sFGUID);
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("guid", sFGUID.toOutString());
            this.c(treeMap);
            this.FS();
        }
    }

    public void a(bmq bmq2) {
        if (!this.bmM.equalsIgnoreCase("streamplayers_start")) {
            return;
        }
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("PlayerGUID", bmq2.SE().toOutString());
        treeMap.put("PlayerPosition", bmq2.xf().toString());
        this.c(treeMap);
    }

    public void b(bmq bmq2) {
        if (bmq2 == null) {
            return;
        }
        if (!this.bmM.equalsIgnoreCase("streamplayers_start")) {
            return;
        }
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("RemoveGUID", bmq2.SE().toOutString());
        this.c(treeMap);
    }

    @Override
    protected void FR() {
        if (this.bmM.equalsIgnoreCase("streamplayers_start")) {
            boi.mj(this.getGUID());
        }
        this.cU("");
    }

    @Override
    public void cleanUp() {
        if (this.bmM.equalsIgnoreCase("streamplayers_start")) {
            boi.mj(this.getGUID());
        }
        super.cleanUp();
    }
}

