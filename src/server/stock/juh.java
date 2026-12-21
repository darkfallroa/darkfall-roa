// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class juh
extends fse {
    public static final String jRf = "MarkersQuest";
    public static final String jRg = "MarkersBindstone";
    public static final String jRh = "MarkersGreaterstone";
    public static final String jRi = "MarkersChaosstone";
    public static final String jRj = "MarkersAnnotation";
    public static final String jRk = "MarkersConquest";
    public static final String jRl = "MarkersPartyPlayer";
    public static final String jRm = "MarkersPartyWaypoint";
    public static final String jRn = "MarkersVendor";
    public static final String jRo = "MarkersCity";
    public static final String jRp = "MarkersClanMembers";
    public static final String jRq = "MarkersHousing";
    public static final String jRr = "MarkersControlPoints";
    public static final String jRs = "MarkersTradeRoute";
    public static final String jRt = "MarkersFortress";
    public static final String jRu = "MarkersPlayers";
    public static final String jRv = "MarkersSiegestone";
    public static final String jRw = "MarkersPlayerDeployedObjects";
    public static final String jRx = "MarkersFunFlags";

    public juh() {
        super(itm.jga);
    }

    protected juh(itm itm2) {
        super(itm2);
    }

    public jt pT(String string) {
        return (jt)this.hx(string);
    }

    public String pU(String string) {
        if (string.equals(jRf)) {
            return "Quest Markers";
        }
        if (string.equals(jRg)) {
            return "Bindstone Markers";
        }
        if (string.equals(jRh)) {
            return "Greaterstone Markers";
        }
        if (string.equals(jRi)) {
            return "Chaosstone Markers";
        }
        if (string.equals(jRj)) {
            return "Annotation Markers";
        }
        if (string.equals(jRk)) {
            return "Conquest Markers";
        }
        if (string.equals(jRl)) {
            return "Party Markers";
        }
        if (string.equals(jRm)) {
            return "Party Waypoint Markers";
        }
        if (string.equals(jRn)) {
            return "Vendor Markers";
        }
        if (string.equals(jRo)) {
            return "City Markers";
        }
        if (string.equals(jRp)) {
            return "Clan Member Markers";
        }
        if (string.equals(jRq)) {
            return "Housing Markers";
        }
        if (string.equals(jRr)) {
            return "Control Point Markers";
        }
        if (string.equals(jRs)) {
            return "Traderoute Markers";
        }
        if (string.equals(jRt)) {
            return "Fortress Markers";
        }
        if (string.equals(jRu)) {
            return "Player Death Markers";
        }
        if (string.equals(jRv)) {
            return "Siege Stone Markers";
        }
        if (string.equals(jRw)) {
            return "Player Deployed Objects";
        }
        if (string.equals(jRx)) {
            return "Player Deployed Fun Flags";
        }
        return string;
    }
}

