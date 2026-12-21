// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentTargeting;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class iih
extends iif
implements ndg {
    private static final DecimalFormat aqjr = nfe.bqt("#####0.0");
    private static final DecimalFormat aqjs = nfe.bqt("0.000");
    final ryg ctjf;
    private final kyo[] aqju = new kyo[4];
    private final SFComponentTargeting aqjv;
    private final ndk aqjw = new iii(this);
    private final ndk aqjx = new iij(this);
    private final ndk aqjy = new iik(this);
    private final ndk aqjz = new iil(this);
    private final ndk ctjg = new rzc(this);
    boolean Initialized;
    private kyo aqka;
    private kyo aqkb;
    private boolean aqkc;

    private void nan() {
        assert (this.aqka != null);
        SFManagerForCharacter sFManagerForCharacter = this.nam().aofz;
        SFVector3 sFVector3 = sFManagerForCharacter.obb();
        SFVector3 sFVector32 = sFManagerForCharacter.obc();
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        String string = SFDarkfallConfig.aag(ngk2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Position: [");
        stringBuilder.append(aqjr.format(sFVector3.x));
        stringBuilder.append(", ");
        stringBuilder.append(aqjr.format(sFVector3.y));
        stringBuilder.append(", ");
        stringBuilder.append(aqjr.format(sFVector3.z));
        stringBuilder.append("]");
        stringBuilder.append("    Rotation: ");
        stringBuilder.append(aqjs.format(sFVector32.getY()));
        stringBuilder.append("    Tile=" + String.valueOf(ngk2) + "   (" + string + ")");
        if (nju.apq != null) {
            stringBuilder.append("    Camera: [");
            stringBuilder.append(aqjr.format(nju.apq.x));
            stringBuilder.append(", ");
            stringBuilder.append(aqjr.format(nju.apq.y));
            stringBuilder.append(", ");
            stringBuilder.append(aqjr.format(nju.apq.z));
            stringBuilder.append("]");
        }
        this.aqka.bdy(stringBuilder.toString());
    }

    public iih(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string);
        SFRectangle sFRectangle = this.ovw();
        this.ctjf = new ryg(sFGuiDarkfall, null, sFRectangle.getPointToCenter(ryg.ctee), ryg.ctee);
        this.ctjf.aac(sFGuiDarkfall.crih.xsc());
        this.aal(this.ctjf);
        SFPoint sFPoint = sFRectangle.getPointToCenter(sFGuiDarkfall.annr.amsx);
        sFPoint = sFPoint.newTranslated(sFGuiDarkfall.annr.amsy);
        this.aqjv = new SFComponentTargeting(sFGuiDarkfall, null, sFPoint, new SFSize(475, 400));
        this.aal(this.aqjv);
    }

    @Override
    public void baz(String string) {
        assert (this.Initialized);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.nap();
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    private void nao() {
    }

    void nap() {
        boolean bl = this.nam().mlg();
        if (bl != this.aqkc) {
            this.aqkc = bl;
            this.nao();
        }
    }

    void naq() {
        boolean bl = this.nal().mgd();
        boolean bl2 = this.nal().crhy != null && this.nal().crhy.mfm();
        this.ctjf.byy(bl && !bl2);
    }

    private void bal(boolean bl) {
        this.nam().aofz.oas().aaa(bl, this.aqjw);
        this.nam().aofn.sqw().aaa(bl, this.aqjy);
        this.nam().bcal.rym().aaa(bl, this.aqjx);
        this.nal().mgb().aaa(bl, this.aqjz);
        this.nal().crih.crcd.aaa(bl, this.ctjg);
        this.nal().crih.crce.aaa(bl, this.aqjz);
    }
}

