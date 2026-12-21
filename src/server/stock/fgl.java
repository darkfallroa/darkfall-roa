// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fgl
extends ww {
    private SFGUID aJi = null;
    private String gbQ = null;
    private String gbR = null;
    private int gbS = 0;
    private int gbT = 0;
    private int amn = 0;
    private String[] gbU = null;
    private int amo = 0;
    private int kS = 0;
    private int gbV = 0;
    private int gbW = 0;

    public fgl(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        super(string, sFGUID, sFGUID2);
    }

    public SFGUID zT() {
        return this.aJi;
    }

    public void c(iiy iiy2) {
        this.Name = iiy2.oP();
        this.aJi = iiy2.CV();
        this.amn = iiy2.bEY();
        this.gbU = iiy2.CQ();
        this.amo = iiy2.bEZ();
        this.kS = iiy2.Df();
        this.gbV = iiy2.Dh();
        this.gbW = iiy2.Dg();
    }

    public void e(aem aem2) {
        this.gbQ = aem2.us();
        this.gbR = aem2.ut();
        this.gbS = aem2.uw();
        this.gbT = aem2.uy();
        this.VA = true;
    }

    @Override
    public String[] oQ() {
        String string = "";
        for (int i2 = 0; i2 < 50; ++i2) {
            string = string + "=";
        }
        String string2 = "";
        if (this.VA) {
            for (int i3 = 0; i3 < this.gbU.length; ++i3) {
                string2 = string2 + this.gbU[i3] + (i3 == this.gbU.length - 1 ? "" : ", ");
            }
        }
        String[] stringArray = new String[]{string, "Clan Overview Information for '" + this.Name + "':", " - " + (this.VA ? "Founder: " + igs.U(this.gbQ, this.gbR) + " {" + igs.Cy(this.gbT) + " " + igs.Cq(this.gbS) + "}" : "*Founder Unknown*"), " - " + (this.VA ? "Members: " + this.amn + " {Races: " + string2 + "}" : "*Members Unknown*"), " - " + (this.VA ? "Holdings: " + this.amo : "*Holdings Unknown*"), " - " + (this.VA ? "Alignment: " + this.kS + " {" + igs.Cr(this.kS) + "}" : "*Alignment Unknown*"), " - " + (this.VA ? "Relations Score: " + this.gbV : "*Relations Unknown*"), " - " + (this.VA ? "Popularity Score: " + this.gbW : "*Popularity Unknown*"), string};
        return stringArray;
    }

    @Override
    public String toString() {
        return "Clan Overview Information for '" + this.Name + " - " + super.toString();
    }
}

