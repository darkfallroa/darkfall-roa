// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class huc {
    public final boolean aonk;
    public final int aonl;
    public final SFGUID aonm;
    public final hry aonn;
    public nkh aono;
    public int aigi = 0;
    public nkh chak;
    public ndd aonp;
    private final nfo aonq = new nfo();
    private final nfo aonr = new nfo();
    private final SFVector2 aons = new SFVector2();
    private final SFVector3 aont = new SFVector3();
    private final SFVector2 aonu = new SFVector2();
    private nlg ahxs = nly.bube;
    private nlg ahxv = null;
    private nlg[] aonv = null;
    private String[] ahxu = null;
    private String[] aonw = null;
    private int[] afnv = null;
    private int dnv = 0;
    private float Rotation = 0.0f;
    private SFVector3[] dns;
    private String dnm;
    private SFRaceAlliance dnn;
    private dea[] pkk;
    public int cquh = 0;
    public static final String crqe = "gui//mapindicator//mm_marker_party_waypoint_grey.dds";
    public static final nkh crqf = new nkh(16, 16, "gui//mapindicator//mm_marker_party_waypoint_grey.dds");

    public huc(boolean bl, int n, SFGUID sFGUID, hry hry2) {
        this.aonk = bl;
        this.aonl = n;
        this.aonm = sFGUID;
        this.aonn = hry2;
        String[] stringArray = this.aonn.fja().btxv.split("gui//mapindicator//");
        if (stringArray != null && stringArray.length > 1) {
            this.aono = new nkh(SFPoint.ZERO, new SFSize(20, 84), "gui//mapindicator//hud_" + stringArray[1], true, true);
            this.aonp = nlf.btj("texture\\dds\\gui\\mapindicator\\hud_" + stringArray[1].replace(".dds", "") + "_s.bmp");
        } else {
            nhv.aav(5, "SFMarker", "ResourceClass() : " + this.aonn.toString());
            nhv.aav(5, "SFMarker", "ResourceClass texture name: " + this.aonn.fja().btxv);
            nhv.aav(5, "SFMarker", "ResourceType: " + this.aonn.Type);
            nhv.aav(5, "SFMarker", "Resource name: " + SFGamelogicInfo.sby().dww(this.aonn.Type));
            this.aono = new nkh(0, 0, "");
        }
    }

    public huc(boolean bl, int n, SFGUID sFGUID, hry hry2, String string) {
        this(bl, n, sFGUID, hry2, string, null);
    }

    public huc(boolean bl, int n, SFGUID sFGUID, hry hry2, int n2) {
        this.aonk = bl;
        this.aonl = n;
        this.aonm = sFGUID;
        this.aonn = hry2;
        this.dnn = SFRaceAlliance.getRaceAllianceFromOrdinal(n2);
        String string = "gui//mapindicator//";
        String[] stringArray = this.aonn.fja().btxv.split(string);
        if (stringArray != null && stringArray.length > 1) {
            this.aono = new nkh(SFPoint.ZERO, new SFSize(20, 84), string + "hud_" + stringArray[1]);
            this.aonp = nlf.btj(string + "hud_" + stringArray[1] + "_s.bmp");
        } else {
            nhv.aav(5, "SFMarker 2", "ResourceClass() : " + this.aonn.toString());
            nhv.aav(5, "SFMarker", "ResourceClass texture name: " + this.aonn.fja().btxv);
            nhv.aav(5, "SFMarker", "ResourceType: " + this.aonn.Type);
            nhv.aav(5, "SFMarker", "Resource name: " + SFGamelogicInfo.sby().dww(this.aonn.Type));
            this.aono = new nkh(0, 0, "");
        }
    }

    public huc(boolean bl, int n, SFGUID sFGUID, hry hry2, String string, nkh nkh2) {
        this.aonk = bl;
        this.aonl = n;
        this.aonm = sFGUID;
        this.aonn = hry2;
        this.dnm = string;
        if (nkh2 != null) {
            this.aono = nkh2;
            if (nkh2.btxv != null && nkh2.btxv.contains("mapindicator")) {
                this.chak = nkh2;
            }
            this.aonp = null;
        } else {
            String string2 = "gui//mapindicator//";
            String[] stringArray = this.aonn.fja().btxv.split(string2);
            this.aono = new nkh(SFPoint.ZERO, new SFSize(20, 84), string2 + "hud_" + stringArray[1]);
            this.aonp = nlf.btj(string2 + "hud_" + stringArray[1] + "_s.bmp");
        }
    }

    public final ndi mnj() {
        return this.aonq;
    }

    public final ndi mnk() {
        return this.aonr;
    }

    public boolean azd(String string) {
        if (this.aze(string)) {
            return true;
        }
        if (this.azf(string)) {
            return true;
        }
        if (this.azg(string)) {
            return true;
        }
        return this.azh(string);
    }

    private boolean aze(String string) {
        return this.ahxs.fjh().toLowerCase().contains(string);
    }

    private boolean azf(String string) {
        if (this.mnp() == null) {
            return false;
        }
        for (String string2 : this.mnp()) {
            if (!string2.toLowerCase().contains(string)) continue;
            return true;
        }
        return false;
    }

    private boolean azg(String string) {
        if (this.mno() == null) {
            return false;
        }
        for (String string2 : this.mno()) {
            if (!string2.toLowerCase().contains(string)) continue;
            return true;
        }
        return false;
    }

    private boolean azh(String string) {
        if (this.mno() == null || SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.crkk == null) {
            return false;
        }
        sfv sfv2 = SFGuiManagerDarkfall.aoff.crkk;
        for (String string2 : this.mno()) {
            for (String string3 : sfv.aji(sfv2.cqs(string2))) {
                if (!string3.toLowerCase().contains(string)) continue;
                return true;
            }
        }
        return false;
    }

    public final nlg mnl() {
        return this.ahxs;
    }

    public final void aaf(nlg nlg2) {
        if (nlg2.aal(this.ahxs)) {
            return;
        }
        this.ahxs = nlg2;
        this.aonr.say();
    }

    public nlg mnm() {
        return this.ahxv;
    }

    public final void aag(nlg nlg2) {
        if (this.ahxv == null && nlg2 == null) {
            return;
        }
        if (this.ahxv != null && nlg2 != null && this.ahxv.aal(nlg2)) {
            return;
        }
        this.ahxv = nlg2;
        this.aonr.say();
    }

    public nlg[] mnn() {
        return this.aonv;
    }

    public final void aac(nlg[] nlgArray) {
        this.aonv = nlgArray;
    }

    public String[] mno() {
        return this.ahxu;
    }

    public void abn(String[] stringArray) {
        this.ahxu = stringArray;
    }

    public String[] mnp() {
        return this.aonw;
    }

    public void abo(String[] stringArray) {
        this.aonw = stringArray;
    }

    public void aah(SFVector3[] sFVector3Array) {
        this.dns = sFVector3Array;
    }

    public SFVector3[] fzy() {
        return this.dns;
    }

    public int[] mnq() {
        return this.afnv;
    }

    public void acd(int[] nArray) {
        this.afnv = nArray;
    }

    public int gac() {
        return this.dnv;
    }

    public void cxt(int n) {
        this.dnv = n;
    }

    public dea[] gad() {
        return this.pkk;
    }

    public void aaa(dea[] deaArray) {
        this.pkk = deaArray;
    }

    public SFVector3 getWorldPosition() {
        return this.aont;
    }

    public final void ahs(SFVector3 sFVector3) {
        this.aont.copyFrom(sFVector3);
    }

    public final SFVector2 mnr() {
        return new SFVector2(this.aons);
    }

    public final void aaf(SFVector2 sFVector2) {
        if (sFVector2.equals(this.aons)) {
            return;
        }
        this.aons.copyFrom(sFVector2);
        this.aonq.say();
    }

    public final float mns() {
        return this.Rotation;
    }

    public final void asv(float f) {
        if (nfu.abs(f, this.Rotation)) {
            return;
        }
        this.Rotation = f;
        this.aonr.say();
    }

    public final SFVector2 mnt() {
        return new SFVector2(this.aonu);
    }

    public final void aag(SFVector2 sFVector2) {
        if (sFVector2.equals(this.aonu)) {
            return;
        }
        this.aonu.copyFrom(sFVector2);
        this.aonr.say();
    }

    public void azi(String string) {
        this.dnm = string;
        this.aonr.say();
    }

    public String mnu() {
        String[] stringArray;
        Object object = "";
        for (String string : stringArray = this.ahxs.fjh().split("\\s+")) {
            object = (String)object + this.azk(string) + " ";
        }
        return ((String)object).trim();
    }

    public String azj(String string) {
        String[] stringArray;
        Object object = "";
        for (String string2 : stringArray = string.split("\\s+")) {
            object = (String)object + this.azk(string2) + " ";
        }
        return ((String)object).trim();
    }

    private String azk(String string) {
        if (string != null && !string.isEmpty()) {
            return Character.toUpperCase(string.charAt(0)) + string.substring(1);
        }
        return string;
    }

    public final String toString() {
        return null;
    }

    public void aad(SFRaceAlliance sFRaceAlliance) {
        if (sFRaceAlliance == this.dnn) {
            return;
        }
        this.dnn = sFRaceAlliance;
        this.aonr.say();
    }

    public SFRaceAlliance eae() {
        return this.dnn;
    }

    public String mnv() {
        nlg nlg2 = this.mnw();
        if (nlg2 == null) {
            return null;
        }
        return nlg2.fjh();
    }

    public nlg mnw() {
        if (this.dnm != null && !this.dnm.isEmpty()) {
            return new nly(this.dnm);
        }
        if (this.dnn != null && this.dnn != SFRaceAlliance.UNKNOWN) {
            return this.dnn.getDisplayUtterance();
        }
        return null;
    }

    public boolean xwc() {
        return smv.ehp(this.cquh);
    }

    public boolean mnx() {
        return smv.fsn(this.cquh);
    }

    public SFColorRGBA flj(int n) {
        return smv.ase(this.cquh, n);
    }
}

