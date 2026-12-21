// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaSize;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsTier;

public class qvf {
    private SFBeneathTheRootsTier cjfh;
    private SFBeneathTheRootsArenaSize cjbz;
    private int cjfs;
    private int cjft;
    private float cjfu = 0.1f;
    private int zjn;
    private int zjo;
    private int cjfv = 10;
    private int zli;
    private int zlj;
    private int cjfw;
    private int cjfx = 5;
    private int cjfy;
    private int cjfz;
    private final List cjga = ner.rzj();

    public SFBeneathTheRootsTier vrp() {
        return this.cjfh;
    }

    public void aab(SFBeneathTheRootsTier sFBeneathTheRootsTier) {
        this.cjfh = sFBeneathTheRootsTier;
    }

    public SFBeneathTheRootsArenaSize vns() {
        return this.cjbz;
    }

    public void aaa(SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize) {
        this.cjbz = sFBeneathTheRootsArenaSize;
    }

    public int vsa() {
        return this.cjfs;
    }

    public void eom(int n) {
        this.cjfs = n;
    }

    public int vsb() {
        return this.cjft;
    }

    public void eon(int n) {
        this.cjft = n;
    }

    public float vsc() {
        return this.cjfu;
    }

    public void bdx(float f) {
        this.cjfu = f;
    }

    public int jpq() {
        return this.zjn;
    }

    public void cej(int n) {
        this.zjn = n;
    }

    public int jpr() {
        return this.zjo;
    }

    public void cek(int n) {
        this.zjo = n;
    }

    public int vsd() {
        return this.cjfv;
    }

    public void eoo(int n) {
        this.cjfv = n;
    }

    public int jqo() {
        return this.zli;
    }

    public void ceq(int n) {
        this.zli = n;
    }

    public int jqp() {
        return this.zlj;
    }

    public void cer(int n) {
        this.zlj = n;
    }

    public int vse() {
        return this.cjfw;
    }

    public void eop(int n) {
        this.cjfw = n;
    }

    public int vsf() {
        return this.cjfx;
    }

    public void eoq(int n) {
        this.cjfx = n;
    }

    public int vsg() {
        return this.cjfy;
    }

    public void eor(int n) {
        this.cjfy = n;
    }

    public int vsh() {
        return this.cjfz;
    }

    public void eos(int n) {
        this.cjfz = n;
    }

    public List vsi() {
        return this.cjga;
    }

    public void eot(int n) {
        if (n > 0) {
            this.cjga.add(n);
        }
    }

    public int[] vsj() {
        if (this.cjfw > 0 && this.zli > 0) {
            return new int[]{this.zli, this.cjfw};
        }
        if (this.zli > 0) {
            return new int[]{this.zli};
        }
        return new int[0];
    }

    public int eou(int n) {
        if (this.cjft <= 0 || n <= this.cjft) {
            return n;
        }
        return this.cjft + (int)(this.cjfu * (float)(n - this.cjft));
    }

    public int jqf() {
        if (this.zjo <= this.zjn) {
            return this.zjn;
        }
        return this.zjn + (int)(Math.random() * (double)(this.zjo - this.zjn + 1));
    }
}

