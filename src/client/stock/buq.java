// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;

public class buq
extends bte {
    public static bsz dgg = null;

    @Override
    public void initialize() {
        super.initialize();
        assert (dgg != null);
        if (this.jqk.equalsIgnoreCase("streamplayers_param")) {
            String string = (String)this.naq.get("ai");
            String string2 = (String)this.naq.get("player");
            String string3 = (String)this.naq.get("frequency");
            if (string == null && string2 == null && string3 == null) {
                this.akq("Required parameter missing (should be human or ai or frequency)");
                return;
            }
            if (string != null) {
                if (string.equalsIgnoreCase("true")) {
                    buq.dgg.mwy = true;
                } else if (string.equalsIgnoreCase("false")) {
                    buq.dgg.mwy = false;
                } else {
                    this.akq("Invalid value for parameter ai: " + string + " (should be true or false)");
                    return;
                }
            }
            if (string2 != null) {
                if (string2.equalsIgnoreCase("true")) {
                    buq.dgg.mwz = true;
                } else if (string2.equalsIgnoreCase("false")) {
                    buq.dgg.mwz = false;
                } else {
                    this.akq("Invalid value for parameter player: " + string + " (should be true or false)");
                    return;
                }
            }
            if (string3 != null) {
                double d = Double.parseDouble(string3);
                if (d < 1.0) {
                    d = 1.0;
                }
                buq.dgg.mxa = d;
            }
            this.ezk();
        } else if (this.jqk.equalsIgnoreCase("streamplayers_start")) {
            dgg.aou(this.getGUID());
            TreeMap treeMap = ner.rzt();
            treeMap.put("guid", this.getGUID().toOutString());
            this.aal(treeMap);
        } else if (this.jqk.equalsIgnoreCase("streamplayers_stop")) {
            String string = (String)this.naq.get("guid");
            if (string == null) {
                this.akq("Required parameter guid is missing");
                return;
            }
            SFGUID sFGUID = SFGUID.fromString("[" + string.replaceAll("[.]", ",") + "]");
            if (sFGUID == null) {
                this.akq("Could not parse guid " + string);
                return;
            }
            SFObject sFObject = this.MessageDelegator.aad(sFGUID);
            if (sFObject == null) {
                this.akq("Could not find object with guid " + String.valueOf(sFGUID));
                return;
            }
            if (!(sFObject instanceof buq)) {
                this.akq("Could not find stream players with guid " + String.valueOf(sFGUID));
                return;
            }
            dgg.aov(sFGUID);
            this.MessageDelegator.aoi(sFGUID);
            TreeMap treeMap = ner.rzt();
            treeMap.put("guid", sFGUID.toOutString());
            this.aal(treeMap);
            this.ezk();
        }
    }

    public void aae(bsy bsy2) {
        if (!this.jqk.equalsIgnoreCase("streamplayers_start")) {
            return;
        }
        TreeMap treeMap = ner.rzt();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("PlayerGUID", bsy2.eyp().toOutString());
        treeMap.put("PlayerPosition", bsy2.eyr().toString());
        this.aal(treeMap);
    }

    public void aaf(bsy bsy2) {
        if (bsy2 == null) {
            return;
        }
        if (!this.jqk.equalsIgnoreCase("streamplayers_start")) {
            return;
        }
        TreeMap treeMap = ner.rzt();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("RemoveGUID", bsy2.eyp().toOutString());
        this.aal(treeMap);
    }

    @Override
    protected void ezj() {
        if (this.jqk.equalsIgnoreCase("streamplayers_start")) {
            dgg.aov(this.getGUID());
        }
        this.akq("");
    }

    @Override
    public void cleanUp() {
        if (this.jqk.equalsIgnoreCase("streamplayers_start")) {
            dgg.aov(this.getGUID());
        }
        super.cleanUp();
    }
}

