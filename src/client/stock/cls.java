// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.dynamicloot.SFDynamicLootConstraint;
import spenefett.util.SFVector3;

public class cls {
    private String qaf = "N/A";
    private int qag = 0;
    private boolean qah = false;
    private List hmh;
    public static final int qai = -1;
    private SFDynamicLootConstraint qaj = SFDynamicLootConstraint.NONE;
    private float qak = 0.0f;
    private float qal = 0.0f;
    private boolean qam = false;
    private int qan;
    private float qao;
    private float qap;
    private float qaq;
    private float qar;
    private float qas;
    private float qat;

    public boolean aab(float f, SFVector3 sFVector3) {
        return this.qaj.isConstraintSatisfied(f, sFVector3, this.gjm(), this.gjn(), this.gjo());
    }

    public int aap(Map map2) {
        List list = this.aaq(map2);
        if (list.isEmpty()) {
            return -1;
        }
        int n = niu.six().ajx(0, list.size() - 1);
        return (Integer)list.get(n);
    }

    private List aaq(Map map2) {
        if (this.qah) {
            return this.hmh;
        }
        return this.aar(map2);
    }

    private List aar(Map map2) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Integer n : this.hmh) {
            Integer n2 = (Integer)map2.get(n);
            if (n2 != null && n2 <= 0) continue;
            arrayList.add(n);
        }
        return arrayList;
    }

    public int gjc() {
        return this.qag;
    }

    public void bfb(int n) {
        this.qag = n;
    }

    public boolean gjd() {
        return this.qah;
    }

    public void anm(boolean bl) {
        this.qah = bl;
    }

    public List ckj() {
        return this.hmh;
    }

    public void aci(List list) {
        this.hmh = list;
    }

    public final float gje() {
        return this.qaq;
    }

    public final float gjf() {
        return this.qar;
    }

    public final float gjg() {
        return this.qas;
    }

    public final float gjh() {
        return this.qat;
    }

    public final void ait(float f) {
        this.qaq = f;
    }

    public final void aiu(float f) {
        this.qar = f;
    }

    public final void aiv(float f) {
        this.qas = f;
    }

    public final void aiw(float f) {
        this.qat = f;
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

    public final SFDynamicLootConstraint gjl() {
        return this.qaj;
    }

    public final void anm(String string) {
        this.qaf = string;
    }

    public String erb() {
        return this.qaf;
    }

    public final void bfc(int n) {
        this.qan = n;
    }

    public final int gjm() {
        return this.qan;
    }

    public final void aiz(float f) {
        this.qao = f;
    }

    public final float gjn() {
        return this.qao;
    }

    public final void aja(float f) {
        this.qap = f;
    }

    public final float gjo() {
        return this.qap;
    }
}

