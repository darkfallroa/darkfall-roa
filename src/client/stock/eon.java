// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class eon
extends epb
implements ekp {
    private int nhn = -1;
    private SFGUID esz = null;
    private SFGUID lms = null;
    private boolean afsd = false;
    private int kvh = -1;
    private String gql = null;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private int pfw;
    private int pfv;
    private String qaf = null;
    private int afse = -1;
    private int afsf = SFRaceAlliance.UNKNOWN.ordinal();
    private boolean czj = false;
    private int cdqm = 0;
    private String cdqn = null;
    private int cdqo = 0;

    eon() {
        super(17416);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public boolean kqb() {
        return this.afsd;
    }

    public void avm(boolean bl) {
        this.afsd = bl;
    }

    public int dxg() {
        return this.kvh;
    }

    public void atu(int n) {
        this.kvh = n;
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    public void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public final float kqc() {
        return this.gqo;
    }

    public final void ark(float f) {
        this.gqo = f;
    }

    public final int kqd() {
        return this.pfw;
    }

    public final void cis(int n) {
        this.pfw = n;
    }

    public final int kqe() {
        return this.pfv;
    }

    public final void cit(int n) {
        this.pfv = n;
    }

    public String erb() {
        return this.qaf;
    }

    public void akb(String string) {
        this.qaf = string;
    }

    public void aaa(SFCityType sFCityType) {
        this.afse = sFCityType == null ? -1 : sFCityType.ordinal();
    }

    public SFCityType dxi() {
        if (this.afse == -1) {
            return null;
        }
        return SFCityType.getValueByOrdinal(this.afse);
    }

    public void aad(SFRaceAlliance sFRaceAlliance) {
        this.afsf = sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN.ordinal() : sFRaceAlliance.ordinal();
    }

    public SFRaceAlliance eae() {
        return SFRaceAlliance.getRaceAllianceFromOrdinal(this.afsf);
    }

    public boolean isLawful() {
        return this.czj;
    }

    public void avu(boolean bl) {
        this.czj = bl;
    }

    public int urz() {
        return this.cdqm;
    }

    public void egt(int n) {
        this.cdqm = n;
    }

    public String usa() {
        return this.cdqn;
    }

    public void cbg(String string) {
        this.cdqn = string;
    }

    public int usb() {
        return this.cdqo;
    }

    public void egu(int n) {
        this.cdqo = n;
    }
}

