// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaSize;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsTier;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class qve {
    private List cjfc = ner.rzj();
    private List cjfd = ner.rzj();
    private int cjfe;
    private int cjff;
    private int cjfg;
    private SFBeneathTheRootsTier cjfh;
    private String cjfi = "";
    private SFBeneathTheRootsArenaSize cjbz;
    private SFGamelogicInfo$TileRating cjfj;
    private SFVector3 cjfk;
    private double cjfl;
    private double cjfm;
    private int cjfn;
    private boolean cjfo;

    public qve(int n) {
        this.cjfe = n;
    }

    public List vrk() {
        return this.cjfc;
    }

    public void awn(SFGUID sFGUID) {
        this.cjfc.add(sFGUID);
    }

    public List vrl() {
        return this.cjfd;
    }

    public void brt(SFGUID sFGUID) {
        this.cjfd.add(sFGUID);
    }

    public int vrm() {
        return this.cjfe;
    }

    public int vrn() {
        return this.cjff;
    }

    public void eok(int n) {
        this.cjff = n;
    }

    public int vro() {
        return this.cjfg;
    }

    public void eol(int n) {
        this.cjfg = n;
    }

    public SFBeneathTheRootsTier vrp() {
        return this.cjfh;
    }

    public void aab(SFBeneathTheRootsTier sFBeneathTheRootsTier) {
        this.cjfh = sFBeneathTheRootsTier;
    }

    public String vrq() {
        return this.cjfi != null ? this.cjfi : "";
    }

    public void cfc(String string) {
        this.cjfi = string != null ? string : "";
    }

    public SFBeneathTheRootsArenaSize vns() {
        return this.cjbz;
    }

    public void aaa(SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize) {
        this.cjbz = sFBeneathTheRootsArenaSize;
    }

    public SFGamelogicInfo$TileRating vrr() {
        return this.cjfj;
    }

    public void aai(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        this.cjfj = sFGamelogicInfo$TileRating;
    }

    public SFVector3 vrs() {
        return this.cjfk;
    }

    public void ama(SFVector3 sFVector3) {
        this.cjfk = sFVector3;
    }

    public double vrt() {
        return this.cjfl;
    }

    public void alj(double d) {
        this.cjfl = d;
    }

    public double vru() {
        return this.cjfm;
    }

    public void alk(double d) {
        this.cjfm = d;
    }

    public int vrv() {
        return this.cjfn;
    }

    public void vrw() {
        ++this.cjfn;
    }

    public boolean vrx() {
        return this.cjfo;
    }

    public void buf(boolean bl) {
        this.cjfo = bl;
    }

    public int vry() {
        return this.cjfc.size();
    }

    public void reset() {
        this.cjfc.clear();
        this.cjfd.clear();
        this.cjff = 0;
        this.cjfg = 0;
        this.cjfh = null;
        this.cjbz = null;
        this.cjfj = null;
        this.cjfk = null;
        this.cjfl = 0.0;
        this.cjfm = 0.0;
        this.cjfn = 0;
        this.cjfo = false;
    }
}

