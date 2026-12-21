// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ciw {
    private double pkl = 60.0;
    private SFGUID pjv;
    private SFVector3 Position;
    private int ResourceType;
    private String DisplayName;
    private String dno;
    private int dnp = -1;
    private double dnq = -1.0;
    private int qzf = -1;
    private double Duration;
    private double dnr;
    private StringBuffer gca = new StringBuffer();
    private int[] gcc = new int[3];
    private boolean pkm = false;
    private boolean pkn = true;
    private boolean pko = false;
    private boolean pkp = true;

    public ciw(SFGUID sFGUID, SFVector3 sFVector3, int n, String string, double d, double d2, double d3) {
        this(sFGUID, sFVector3, n, string, null, -1, -1.0, d, d2, d3);
    }

    public ciw(SFGUID sFGUID, SFVector3 sFVector3, int n, String string, String string2, int n2, double d, double d2, double d3, double d4) {
        this(sFGUID, sFVector3, n, string, string2, n2, d, -1, d2, d3, d4);
    }

    public ciw(SFGUID sFGUID, SFVector3 sFVector3, int n, String string, String string2, int n2, double d, int n3, double d2, double d3, double d4) {
        this.ResourceType = n;
        this.DisplayName = string;
        this.dno = string2;
        this.dnp = n2;
        this.dnq = d;
        this.qzf = n3;
        this.Duration = d2;
        this.Position = sFVector3;
        this.dnr = d3;
        this.pjv = sFGUID;
        this.pko = true;
        this.aax(d4);
    }

    private boolean upk() {
        if (this.dno == null || this.dno.length() == 0) {
            return true;
        }
        String string = SFClientStateInfo.kaj().awc();
        return string != null && string.equalsIgnoreCase(this.dno);
    }

    private boolean gae() {
        return this.ResourceType == SFResourceConstants.uoy || this.ResourceType == SFResourceConstants.uoz || this.ResourceType == SFResourceConstants.upa;
    }

    private boolean gaf() {
        return this.ResourceType == SFResourceConstants.uoy;
    }

    private nlg gag() {
        if (this.ResourceType == SFResourceConstants.uoy) {
            return nfb.brqt;
        }
        if (this.ResourceType == SFResourceConstants.uoz) {
            return nfb.brqu;
        }
        if (this.ResourceType == SFResourceConstants.upa) {
            return nfb.brqv;
        }
        return null;
    }

    public String gah() {
        Object object = this.gae() && this.dnp == 0 ? (this.DisplayName != null ? this.DisplayName : "") : this.gal();
        if (this.qzf >= 0 && this.upk()) {
            object = (String)object + " [" + this.qzf + "%]";
        }
        if (!this.gae()) {
            return object;
        }
        String string = this.gai();
        if (string == null || string.length() == 0) {
            return object;
        }
        return (String)object + " (" + string + ")";
    }

    private String gai() {
        if (this.dno != null && this.dno.length() > 0) {
            return this.dno;
        }
        if (this.dnq > -1.0) {
            return nfb.brqy.fjh();
        }
        return null;
    }

    public nlg gaj() {
        return null;
    }

    public nlg[] aed(double d) {
        if (this.gae()) {
            return this.aee(d);
        }
        return null;
    }

    private nlg[] aee(double d) {
        boolean bl;
        nlg nlg2 = this.gag();
        if (this.gaf()) {
            nlg[] nlgArray;
            if (nlg2 == null) {
                nlgArray = null;
            } else {
                nlg[] nlgArray2 = new nlg[1];
                nlgArray = nlgArray2;
                nlgArray2[0] = nlg2;
            }
            return nlgArray;
        }
        ArrayList<nlg> arrayList = new ArrayList<nlg>(4);
        if (nlg2 != null) {
            arrayList.add(nlg2);
        }
        boolean bl2 = bl = this.dnq > -1.0;
        if (this.dno != null && this.dno.length() > 0) {
            arrayList.add(nfb.brqw.aad(new nly(this.dno)));
        } else if (bl) {
            arrayList.add(nfb.brqx);
        }
        if (bl) {
            double d2 = this.dnq - (d - this.dnr);
            arrayList.add(nfb.brra.aad(new nly(this.aef(d2))));
        }
        if (this.dnp == 0) {
            arrayList.add(nfb.brqz.aad(new nly(this.gak())));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.toArray(new nlg[arrayList.size()]);
    }

    private String aef(double d) {
        String string;
        if (d < 0.0) {
            d = 0.0;
        }
        if ((string = SFGameTime.getFormattedDateStringFromSeconds(d)).length() >= 3) {
            return string.substring(0, string.length() - 3);
        }
        return string;
    }

    private String gak() {
        if (this.pkm) {
            return "-";
        }
        if (this.pkl == 60.0) {
            double d = (double)this.gcc[0] * 3600.0 + (double)this.gcc[1] * 60.0;
            String string = SFGameTime.getFormattedDateStringFromSeconds(d);
            if (string.length() >= 3) {
                return string.substring(0, string.length() - 3);
            }
            return string;
        }
        if (this.gcc[2] < 10) {
            return "0" + this.gcc[2];
        }
        return Integer.toString(this.gcc[2]);
    }

    public boolean aax(double d) {
        if (this.pkm) {
            return false;
        }
        double d2 = this.Duration - (d - this.dnr);
        int n = SFGameTime.getNumberOfHours(d2);
        int n2 = SFGameTime.getNumberOfMinutes(d2 -= (double)n * 3600.0);
        int n3 = (int)(d2 -= (double)n2 * 60.0);
        if (n <= 0 && n2 <= 0 && n3 <= 0) {
            this.pkm = true;
            return false;
        }
        this.gcc[0] = n;
        this.gcc[1] = n2;
        this.gcc[2] = n3;
        if (this.pkl != 1.0 && this.gcc[0] == 0 && this.gcc[1] == 0) {
            this.pkl = 1.0;
        }
        this.pko = this.gcc[1] == 0 || this.pkp || this.gcc[2] == 0;
        if (this.pkp) {
            this.pkp = false;
        }
        return true;
    }

    public String gal() {
        if (this.pkm) {
            return this.DisplayName != null ? this.DisplayName : "";
        }
        this.gca.setLength(0);
        this.gca.append(this.DisplayName + " [");
        if (this.pkl == 60.0) {
            double d = (double)this.gcc[0] * 3600.0 + (double)this.gcc[1] * 60.0;
            this.gca.append(SFGameTime.getFormattedDateStringFromSeconds(d));
            this.gca.delete(this.gca.length() - 3, this.gca.length());
        } else if (this.pkl == 1.0) {
            if (this.gcc[2] < 10) {
                this.gca.append("0" + this.gcc[2]);
            } else {
                this.gca.append(this.gcc[2]);
            }
        }
        this.gca.append("]");
        return this.gca.toString();
    }

    public SFGUID fzv() {
        return this.pjv;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public int upl() {
        return this.qzf;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public double gam() {
        return this.dnr;
    }

    public boolean gan() {
        return this.pkm;
    }

    public boolean gao() {
        return this.pkn;
    }

    public void alx(boolean bl) {
        this.pkn = bl;
    }

    public double gap() {
        return this.pkl;
    }

    public boolean gaq() {
        return this.pko;
    }
}

