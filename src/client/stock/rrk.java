// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;

public final class rrk {
    public static final rrm cqhx = new rrl();
    public boolean cqhy;
    public SFGUID hnr;
    public SFGUID ahvy;
    public boolean ajnr;
    public boolean cqhz;
    public boolean cqia;
    public int cqib;
    public String cqic = "";
    public int ahwe;
    public SFRaceAlliance auup = SFRaceAlliance.UNKNOWN;
    public boolean cqid;
    private final int cqie;
    private final rrm cqif;

    public rrk() {
        this(SFResourceConstants.uci, cqhx);
    }

    public rrk(int n, rrm rrm2) {
        this.cqie = n;
        this.cqif = rrm2 == null ? cqhx : rrm2;
    }

    public boolean fnf() {
        return this.ahwe != this.cqie && !this.cqid;
    }

    public boolean goe() {
        return this.cqic != null && !this.cqic.isEmpty();
    }

    public boolean xpy() {
        return this.cqib > SFPlayerAccessLevelType.PLAYER.ordinal();
    }

    public boolean bxu(boolean bl) {
        return this.cqhy && this.fnf() && !this.goe() && !this.cqia && (!bl || !this.xpy());
    }

    public void aal(int n, Object object) {
        switch (n) {
            case 9840: {
                SFGUID sFGUID = object instanceof SFGUID ? (SFGUID)object : null;
                this.hnr = sFGUID == null || sFGUID.equals(SFGUID.DUMMY_GUID) ? null : sFGUID;
                break;
            }
            case 9844: {
                SFGUID sFGUID = object instanceof SFGUID ? (SFGUID)object : null;
                this.ahvy = sFGUID == null || sFGUID.equals(SFGUID.DUMMY_GUID) ? null : sFGUID;
                break;
            }
            case 11120: {
                this.ajnr = Boolean.TRUE.equals(object);
                break;
            }
            case 1312: {
                this.cqhz = Boolean.TRUE.equals(object);
                break;
            }
            case 1344: {
                this.cqia = Boolean.TRUE.equals(object);
                if (!this.cqia) break;
                this.cqid = false;
                break;
            }
            case 1136: {
                if (!(object instanceof Number)) break;
                this.cqib = ((Number)object).intValue();
                break;
            }
            case 12320: {
                this.cqic = object instanceof String ? (String)object : "";
                break;
            }
            case 10944: {
                SFRaceAlliance sFRaceAlliance;
                if (!(object instanceof Number)) break;
                this.ahwe = ((Number)object).intValue();
                if (this.ahwe == this.cqie || (sFRaceAlliance = this.cqif.fke(this.ahwe)) == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) break;
                this.auup = sFRaceAlliance;
                break;
            }
        }
    }

    public void fkd(int n) {
        switch (n) {
            case 5: 
            case 7: 
            case 17: {
                this.cqid = true;
                break;
            }
            case 9: {
                this.cqid = false;
                break;
            }
        }
    }

    public String toString() {
        return "ready=" + this.cqhy + " clan=" + (this.hnr == null ? "-" : Long.toString(this.hnr.getGUID())) + " party=" + (this.ahvy == null ? "-" : Long.toString(this.ahvy.getGUID())) + " lawful=" + this.ajnr + " suspicious=" + this.cqhz + " invulnerable=" + this.cqia + " access=" + this.cqib + " mount='" + this.cqic + "' resType=" + this.ahwe + " race=" + String.valueOf((Object)this.auup) + " dying=" + this.cqid;
    }
}

