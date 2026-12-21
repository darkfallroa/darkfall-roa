// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;

public abstract class irc
extends kkd {
    public final irm aroq;
    private final ndk aror = new ird(this);
    boolean Initialized;
    private SFVector2 aros;
    private float Scale;

    public irc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, irm irm2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, false);
        this.aroq = irm2;
        this.aaa(this.aroq);
    }

    public final void aaa(SFVector2 sFVector2, SFPoint sFPoint) {
        SFPoint sFPoint2 = this.aroq.aak(sFVector2);
        this.aaa(sFPoint2, sFPoint);
    }

    public final boolean asz(float f) {
        if (nfu.abs(f, this.Scale)) {
            return false;
        }
        this.Scale = f;
        this.nhq();
        return true;
    }

    public final void aab(ndc ndc2) {
        this.aroq.aac(ndc2);
    }

    public final void aaa(float f, ndc ndc2, SFPoint sFPoint) {
        this.aroq.bcp(false);
        SFVector2 sFVector2 = sFPoint == null ? null : this.aar(sFPoint);
        this.asz(f);
        this.aab(ndc2);
        if (sFPoint != null) {
            this.aaa(sFVector2, sFPoint);
        }
        this.aroq.bcp(true);
    }

    public final SFVector2 aar(SFPoint sFPoint) {
        SFPoint sFPoint2 = this.abw(sFPoint);
        SFVector2 sFVector2 = this.aroq.aas(sFPoint2);
        return sFVector2;
    }

    public final SFPoint aah(SFVector2 sFVector2) {
        SFPoint sFPoint = this.aroq.aak(sFVector2);
        SFPoint sFPoint2 = this.abv(sFPoint);
        return sFPoint2;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        super.lyq();
        if (this.aby(this.aaa(this.ovk(), SFComponent.class)) && this.nhn()) {
            this.nhu();
        }
    }

    @Override
    public void lxy() {
        assert (this.Initialized);
        super.lxy();
        if (this.nht()) {
            this.nhv();
        }
    }

    @Override
    public void lxz() {
        assert (this.Initialized);
        super.lxz();
        if (this.nht()) {
            this.nhw();
        }
    }

    @Override
    public void mgl() {
        assert (this.Initialized);
        super.mgl();
        if (this.nht()) {
            this.nhw();
        }
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        if (this.nhn()) {
            return this.axfv.axla;
        }
        return super.mpq();
    }

    protected boolean nhn() {
        return false;
    }

    protected boolean aby(SFComponent sFComponent) {
        return sFComponent == this.aroq;
    }

    protected void nho() {
        assert (this.Initialized);
        this.aroq.njd();
    }

    protected void nhp() {
        assert (this.Initialized);
        this.aroq.nje();
    }

    protected void nhq() {
        this.aroq.ata(this.Scale);
    }

    protected final SFGuiDarkfall nhr() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nhs() {
        return this.nhr().mfz();
    }

    private boolean nht() {
        return this.aros != null;
    }

    private void nhu() {
        assert (!this.nht());
        this.oxc();
        this.aros = this.aar(this.ovk());
        assert (this.nht());
    }

    private void nhv() {
        assert (this.nht());
        this.aaa(this.aros, this.ovk());
        assert (this.nht());
    }

    private void nhw() {
        assert (this.nht());
        this.aros = null;
        if (this.oxe()) {
            this.oxd();
        }
        assert (!this.nht());
    }

    protected final void aai(SFVector2 sFVector2) {
        SFPoint sFPoint = this.aroq.aak(sFVector2);
        int n = sFPoint.X - this.ovt() / 2;
        int n2 = sFPoint.Y - this.ovu() / 2;
        this.aroq.ahl(-n, -n2);
    }

    private void bal(boolean bl) {
        this.nhs().aofz.oas().aaa(bl, this.aror);
    }
}

