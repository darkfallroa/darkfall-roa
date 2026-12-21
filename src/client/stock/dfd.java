// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.dynamicloot.SFDynamicLootConstraint;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dfd {
    private int ResourceType;
    private int vme;
    private float vmf;
    private float vmg;
    private SFDynamicLootConstraint qaj;
    private float qak = 0.0f;
    private float qal = 0.0f;
    private boolean qam = false;
    private String qaf = "N/A";
    private int qan;
    private float qao;
    private float qap;
    private float qaq;
    private float qar;
    private float qas;
    private float qat;
    public int vmh = 0;

    public final float ihl() {
        return this.qaq;
    }

    public final float ihm() {
        return this.qar;
    }

    public final float ihn() {
        return this.qas;
    }

    public final float iho() {
        return this.qat;
    }

    public final void ake(float f) {
        this.qaq = f;
    }

    public final void akf(float f) {
        this.qar = f;
    }

    public final void akg(float f) {
        this.qas = f;
    }

    public final void akh(float f) {
        this.qat = f;
    }

    public final int ihp() {
        return this.ResourceType;
    }

    public final String ihq() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public final void bvo(int n) {
        this.ResourceType = n;
    }

    public final int ihr() {
        return this.vme;
    }

    public final void bvp(int n) {
        this.vmh = n;
        this.vme = n;
    }

    public final int ihs() {
        if (this.vmh <= 0) {
            return 0;
        }
        int n = this.vme / 50;
        if (n < 5) {
            n = 5;
        }
        if (this.vmh > n) {
            this.vmh -= n;
            return n;
        }
        n = this.vmh;
        this.vmh = 0;
        return n;
    }

    public final float iht() {
        return this.vmf;
    }

    public final void aki(float f) {
        this.vmf = f;
    }

    public final void akj(float f) {
        this.vmf = f * 60.0f;
    }

    public final float ihu() {
        return this.vmg;
    }

    public final void akk(float f) {
        this.vmg = f;
    }

    public final void akl(float f) {
        this.vmg = f * 60.0f;
    }

    public float gji() {
        return this.qak;
    }

    public void aix(float f) {
        this.qak = f;
    }

    public float gjj() {
        return this.qal;
    }

    public void aiy(float f) {
        this.qal = f;
    }

    public boolean gjk() {
        return this.qam;
    }

    public void ann(boolean bl) {
        this.qam = bl;
    }

    public final SFDynamicLootConstraint ihv() {
        return this.qaj;
    }

    public final void aqm(String string) {
        this.qaf = string;
    }

    public String erb() {
        return this.qaf;
    }

    public final void bvq(int n) {
        this.qan = n;
    }

    public final int ihw() {
        return this.qan;
    }

    public final void akm(float f) {
        this.qao = f;
    }

    public final float ihx() {
        return this.qao;
    }

    public final void akn(float f) {
        this.qap = f;
    }

    public final float ihy() {
        return this.qap;
    }

    public boolean aab(float f, SFVector3 sFVector3) {
        boolean bl = this.qaj.isConstraintSatisfied(f, sFVector3, this.ihw(), this.ihx(), this.ihy());
        return bl;
    }

    public final void aaa(SFDynamicLootConstraint sFDynamicLootConstraint) {
        assert (sFDynamicLootConstraint != null);
        this.qaj = sFDynamicLootConstraint;
        if (this.qaj == null) {
            this.qaj = SFDynamicLootConstraint.CUSTOM;
        }
    }
}

