// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.util.SFGUID;

public class ctu
extends ctx {
    private SFGUID fxu = null;
    private String ril = null;
    private String rim = null;
    private int rin = 0;
    private int rio = 0;
    private int rip = 0;
    private String[] riq = null;
    private int rir = 0;
    private int dak = 0;
    private int ris = 0;
    private int rit = 0;
    private int lat = -1;

    public ctu(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        super(string, sFGUID, sFGUID2);
    }

    public SFGUID hdh() {
        return this.fxu;
    }

    public void aaf(fah fah2) {
        this.Name = fah2.awc();
        this.fxu = fah2.ees();
        this.rip = fah2.kus();
        this.riq = fah2.eel();
        this.rir = fah2.kut();
        this.dak = fah2.eff();
        this.ris = fah2.efh();
        this.rit = fah2.efg();
        this.lat = fah2.efj();
    }

    public void aae(erz erz2) {
        this.ril = erz2.avw();
        this.rim = erz2.avy();
        this.rin = erz2.axu();
        this.rio = erz2.axw();
        this.rji = true;
    }

    @Override
    public String[] hdg() {
        Object object = "";
        for (int i = 0; i < 50; ++i) {
            object = (String)object + "=";
        }
        Object object2 = "";
        if (this.rji) {
            for (int i = 0; i < this.riq.length; ++i) {
                object2 = (String)object2 + this.riq[i] + (i == this.riq.length - 1 ? "" : ", ");
            }
        }
        String[] stringArray = new String[]{object, "Clan Overview Information for '" + this.Name + "':", " - " + (String)(this.rji ? "Founder: " + SFDarkfallConstants.aac(this.ril, this.rim) + " {" + SFDarkfallConstants.aav(this.rio).fjh() + " " + SFDarkfallConstants.aal(this.rin) + "}" : "*Founder Unknown*"), " - " + (String)(this.rji ? "Members: " + this.rip + " {Races: " + (String)object2 + "}" : "*Members Unknown*"), " - " + (String)(this.rji ? "Holdings: " + this.rir : "*Holdings Unknown*"), " - " + (String)(this.rji ? "Alignment: " + this.dak + " {" + SFDarkfallConstants.aam(this.dak) + "}" : "*Alignment Unknown*"), " - " + (String)(this.rji ? "Relations Score: " + this.ris : "*Relations Unknown*"), " - " + (String)(this.rji ? "Popularity Score: " + this.rit : "*Popularity Unknown*"), " - " + (this.rji && this.lat != -1 ? this.hdi() : "Invulnerability window unknown"), object};
        return stringArray;
    }

    private String hdi() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, this.lat);
        calendar.set(13, 0);
        calendar.set(12, 0);
        DateFormat dateFormat = SimpleDateFormat.getTimeInstance(3);
        return String.format("Invulnerable starting at %s UTC", dateFormat.format(calendar.getTime()));
    }

    @Override
    public String toString() {
        return "Clan Overview Information for '" + this.Name + " - " + super.toString();
    }
}

