// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kxi {
    public hcz gfa = new dns(this);
    public hcz kOU = new dnu(this);
    public hcz kOV = new dnh(this);
    public hcz kOW = new dnj(this);
    public hcz kOX = new dnn(this);
    public final String ffw;
    public final em ffv;
    ArrayList kOY = kvs.cgy();
    private final kar kOZ;
    public final irm kPa;
    private String Title;
    private egc kPb;
    private eap kPc;
    private boolean kPd = false;
    String kPe;
    private joa kPf = null;

    kxi(em em2, SFPersistence sFPersistence) {
        this.ffv = em2;
        this.kOZ = new kar(this);
        this.kPa = new irm(100);
        this.ffw = sFPersistence.persist("Identifier", "").toLowerCase();
        this.Title = sFPersistence.persist("Title", this.Title);
        this.kPe = sFPersistence.persist("ActiveViewID", "").toLowerCase().replaceAll(" ", "_");
        this.kPd = sFPersistence.persist("Visible", false);
        if (this.kPe.equals("")) {
            this.kPe = null;
        }
        this.kPa.persistentPersist(sFPersistence.newScope("Editor"));
        this.kOZ.persistentPersist(sFPersistence.newScope("Factory"));
        if (this.ffw.isEmpty()) {
            throw new iyg("Invalid chat window persistence: No identifier");
        }
        if (this.Title.isEmpty()) {
            throw new iyg("Invalid chat window persistence: No title");
        }
    }

    kxi(em em2, String string) {
        this.ffv = em2;
        this.kOZ = new kar(this);
        this.kPa = new irm(100);
        this.ffw = string.toLowerCase();
        this.Title = string;
    }

    void aAK() {
        this.setVisible(this.kPd);
    }

    void e(SFPersistence sFPersistence) {
        sFPersistence.persist("Identifier", this.ffw);
        sFPersistence.persist("Title", this.Title);
        sFPersistence.persist("ActiveViewID", this.kPe == null ? "" : this.kPe);
        sFPersistence.persist("Visible", this.aGQ());
        this.kPa.persistentPersist(sFPersistence.newScope("Editor"));
        this.kOZ.persistentPersist(sFPersistence.newScope("Factory"));
    }

    void d(ecy ecy2) {
        assert (this.rc(ecy2.ffw) == ecy2);
        if (this.aGQ()) {
            this.kPc.d(ecy2);
        }
    }

    ecy rc(String string) {
        for (ecy ecy2 : this.kOY) {
            if (!ecy2.ffw.equalsIgnoreCase(string)) continue;
            return ecy2;
        }
        return null;
    }

    void a(ecy ecy2, boolean bl2, int n2) {
        assert (this.rc(ecy2.ffw) == null);
        this.kOY.add(n2, ecy2);
        if (bl2 || this.kPe == null) {
            this.kPe = ecy2.ffw;
        }
        if (this.aGQ()) {
            this.kPc.azq();
        } else if (this.ffv.hj.mZ(this.ffw)) {
            this.setVisible(true);
        }
    }

    void f(ecy ecy2) {
        this.kPe = ecy2.ffw;
        if (this.aGQ()) {
            this.kPc.azq();
        }
    }

    void a(ecy ecy2, boolean bl2) {
        assert (this.rc(ecy2.ffw) == null);
        this.kOY.add(ecy2);
        if (bl2 || this.kPe == null) {
            this.kPe = ecy2.ffw;
        }
        if (this.aGQ()) {
            this.kPc.azq();
        } else if (this.ffv.hj.mZ(this.ffw)) {
            this.setVisible(true);
        }
    }

    void g(ecy ecy2) {
        int n2 = this.kOY.indexOf(ecy2);
        if (n2 == -1) {
            assert (false);
            return;
        }
        this.kOY.remove(n2);
        if (this.kPe != null && this.kPe.equals(ecy2.ffw)) {
            if (n2 >= this.kOY.size()) {
                --n2;
            }
            this.kPe = n2 >= 0 ? ((ecy)this.kOY.get((int)n2)).ffw : null;
        }
        if (this.kPe == null && this.aGQ()) {
            this.aGT();
            this.ffv.u(this.ffw);
        } else if (this.aGQ()) {
            this.kPc.azq();
        }
    }

    public String cig() {
        return this.kPe;
    }

    public int cih() {
        if (this.kPe == null) {
            return -1;
        }
        for (int i2 = 0; i2 < this.kOY.size(); ++i2) {
            if (!((ecy)this.kOY.get((int)i2)).ffw.equals(this.kPe)) continue;
            return i2;
        }
        return -1;
    }

    public int getViewCount() {
        return this.kOY.size();
    }

    public ecy Iu(int n2) {
        return (ecy)this.kOY.get(n2);
    }

    public void h(ecy ecy2) {
        this.kPe = ecy2 == null ? null : ecy2.ffw;
    }

    public void a(ecy ecy2, int n2) {
        int n3 = this.kOY.indexOf(ecy2);
        assert (n3 >= 0);
        this.kOY.remove(n3);
        if (n2 > n3) {
            --n2;
        }
        this.kOY.add(n2, ecy2);
        this.kPe = ecy2.ffw;
        if (this.aGQ()) {
            this.kPc.azq();
        }
    }

    public void b(ecy ecy2, int n2) {
        this.ffv.b(ecy2, this, n2);
    }

    public void cii() {
        this.ffv.w(this.ffw);
    }

    public void N(SFPoint sFPoint) {
        if (!this.aGQ()) {
            return;
        }
        SFPoint sFPoint2 = new SFPoint(sFPoint.X - 20, sFPoint.Y - 10);
        this.kPb.x(sFPoint2);
        this.ffv.aK.bAF.a((eqi)this.kPb, 3000.0f);
    }

    private void aGT() {
        if (!this.aGQ()) {
            return;
        }
        this.kOZ.aGT();
    }

    public boolean aGQ() {
        return this.kOZ.aGQ();
    }

    public void Iv(int n2) {
        if (this.kPe == null) {
            return;
        }
        ecy ecy2 = this.rc(this.kPe);
        if (ecy2 == null) {
            assert (false);
            return;
        }
        ecy2.kl(n2);
    }

    public String getTitle() {
        return this.Title;
    }

    void setVisible(boolean bl2) {
        this.kOZ.hA(bl2);
    }

    void D(boolean bl2) {
        if (!this.aGQ()) {
            this.setVisible(true);
        }
        this.kPc.D(bl2);
    }

    public void rd(String string) {
        if (!(string = string.trim()).isEmpty()) {
            if (string.charAt(0) == '/') {
                string = string.substring(1);
            } else {
                String string2 = "say";
                if (this.kPe != null) {
                    ecy ecy2 = this.rc(this.kPe);
                    if (ecy2 == null) {
                        assert (false);
                        this.kPe = null;
                    } else {
                        string2 = ecy2.aAP();
                    }
                }
                string = string2 + " '" + ivk.b(string, '\'') + "'";
            }
            this.ffv.aK.cN().d(string, null, this.kPe == null ? "" : this.kPe);
        }
    }

    public egc jT() {
        assert (this.kPb == null);
        assert (this.kPc == null);
        fkr fkr2 = this.ffv.aK.byJ;
        SFSize sFSize = kcc.kaK;
        SFPoint sFPoint = this.ffv.aK.e(this.ffw.equalsIgnoreCase("system") ? kcc.kaN : kcc.kaO, sFSize);
        int n2 = (this.ffv.aK.iqK.getWidth() - sFSize.W) / 2;
        sFPoint = new SFPoint(n2, sFPoint.Y);
        this.kPb = new egc(this.ffv.aK, this.ffw, sFPoint, sFSize, fkr2, new et(kcc.kaM, kcc.kaL), new kfn(eab.eUA), new coz(this.gfa), new pi(true), new kwl(this.kOZ.alS()), new itv(this.kOU));
        this.kPb.e(new fsj(this.Title));
        SFSize sFSize2 = this.kPb.getSize().i(this.kPb.aBW().ggb.iWk.Tl.bIy());
        this.kPc = new eap(this, SFPoint.ZERO, sFSize2);
        this.kPb.y(this.kPc);
        this.gD(true);
        return this.kPb;
    }

    private void gD(boolean bl2) {
        this.kPb.aFQ().a(bl2, this.kOW);
        this.kPb.aFO().a(bl2, this.kOV);
        this.kPb.aFU().a(bl2, this.kOX);
    }

    public boolean a(SFPersistence sFPersistence) {
        return false;
    }

    private void cij() {
        this.aGT();
    }

    private void cik() {
        this.aAR();
    }

    private void cil() {
        this.gD(false);
        this.kPc = null;
        this.kPb = null;
    }

    private void cim() {
    }

    private void cin() {
    }

    void cX() {
        if (this.kPb != null) {
            String string;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.Title);
            if (this.ffv.aK.bAJ.sy().getValue()) {
                stringBuilder.append(" - FPS: ");
                string = "" + hip.axc;
                while (string.length() < 3) {
                    string = " " + string;
                }
                stringBuilder.append(string);
            }
            if (this.ffv.aK.bAJ.sz().getValue()) {
                stringBuilder.append(" - Ping: ");
                string = "" + hip.ids;
                while (string.length() < 3) {
                    string = " " + string;
                }
                stringBuilder.append(string);
            }
            if (this.ffv.aK.cN().aHE.ceE().getValue()) {
                stringBuilder.append(" - Bandwidth: ");
                string = "" + (hip.idt + hip.idu);
                while (string.length() < 4) {
                    string = " " + string;
                }
                stringBuilder.append(string);
                stringBuilder.append(" (In: ");
                string = "" + hip.idt;
                while (string.length() < 4) {
                    string = " " + string;
                }
                stringBuilder.append(string);
                stringBuilder.append("/ Out: ");
                string = "" + hip.idu;
                while (string.length() < 4) {
                    string = " " + string;
                }
                stringBuilder.append(string);
                stringBuilder.append(")");
            }
            this.kPb.e(new fsj(stringBuilder.toString()));
        }
    }

    void re(String string) {
        if (this.Title.equals(string = string.trim())) {
            return;
        }
        this.Title = string;
        if (this.aGQ()) {
            this.kPb.e(new fsj(this.Title));
        }
    }

    void aAR() {
        if (this.kPf == null) {
            this.kPf = new joa(this);
        }
        this.kPf.hA(true);
    }

    public egc cio() {
        fkr fkr2 = this.ffv.aK.byJ;
        SFSize sFSize = this.ffv.aK.byg.khf;
        SFPoint sFPoint = this.ffv.aK.e(this.ffv.aK.byg.khe, sFSize);
        egc egc2 = new egc(this.ffv.aK, (String)null, sFPoint, sFSize, fkr2, new et(this.ffv.aK.byg.khg, this.ffv.aK.byg.khh), new kfn(eab.eSp.a(new fsj(this.getTitle()))), new coz(this.kPf.dem), new pi(true), new kwl(true));
        kzw kzw2 = new kzw((hnf)this.ffv.aK, (String)null, SFPoint.ZERO, egc2.bWC(), this.ffv.aK.kEA, true, true, true, true, this.kPf.dem, eab.eVL.h());
        this.ffv.aK.byg.getClass();
        iva iva2 = new iva(this, kzw2, SFPoint.ZERO, 464);
        egc2.y(kzw2);
        kzw2.a(iva2);
        kzw2.a(iva2);
        return egc2;
    }

    static /* synthetic */ void b(kxi kxi2) {
        kxi2.cij();
    }

    static /* synthetic */ void c(kxi kxi2) {
        kxi2.cik();
    }

    static /* synthetic */ void d(kxi kxi2) {
        kxi2.cil();
    }

    static /* synthetic */ void e(kxi kxi2) {
        kxi2.cim();
    }

    static /* synthetic */ void f(kxi kxi2) {
        kxi2.cin();
    }
}

