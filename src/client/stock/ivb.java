// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ivb
extends kay {
    public final now asfn;
    public final now asfo;
    public final SFComponentText asfp;
    public final SFComponentText asfq;
    public final nlg asfr;
    public final nlg asfs;
    public final int asft;
    private boolean Initialized;
    private final ndk asfu = new ivc(this);
    private static final int culb = 11;

    public ivb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, int n, int n2, iva iva2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        Object object;
        String string2 = iva2.asfm.auuh;
        this.asfn = this.nnj().aofz.auoo.btz(string2);
        this.asfo = this.nnj().aofz.auon.btz(string2);
        this.asfr = iva2.asfm.auuj;
        this.asfs = iva2.asfm.auuk;
        this.asft = iva2.asfm.auum;
        nkh nkh2 = SFGuiDarkfall.eiz(this.asft);
        if (nkh2 != null) {
            object = new kvo(this.axfv, null, new SFPoint(0, (sFSize.H - 11) / 2), new SFSize(11, 11), nkh2);
            if (nkh2.btxx.W > 0 && nkh2.btxx.H > 0) {
                ((kvo)object).abi(11.0f / (float)nkh2.btxx.W, 11.0f / (float)nkh2.btxx.H);
            }
            this.aal((SFComponent)object);
        }
        this.asfp = new SFComponentText(this.axfv, null, new SFPoint(14, 0), new SFSize(n - 11 - 3, sFSize.H), this.nni().awtr, this.asfr.fjh());
        this.aal(this.asfp);
        object = sjj.crb(string2);
        if (object != null) {
            this.asfp.aab(sjj.aaa(this.nni().awtr, (SFColorRGBA)object));
        }
        this.asfq = new SFComponentText(this.axfv, null, new SFPoint(n + n2, 0), new SFSize(sFSize.W - (n + n2), sFSize.H), this.nni().awtq, nly.bube.fjh());
        this.aal(this.asfq);
        if (ivb.fow(this.asft)) {
            int n3 = 60;
            this.asfp.ddw(n3 - 11 - 3);
            this.asfq.aaj(n3, 0, Math.max(1, sFSize.W - n3), sFSize.H);
        }
        this.imx();
    }

    public String nnh() {
        return this.asfr.fjh();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.ahp(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        assert (this.own());
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        linkedList.add(new kdu(this.nni().axbn, this.asfr.fjh()));
        linkedList.add(new kdu(this.nni().axbq, this.asfs.fjh()));
        if (ivb.fow(this.asft)) {
            linkedList.add(new kdu(this.nni().axba, nfb.cydv.aad(new nly(ivb.bha(this.yhq())), new nly(ivb.bha(this.yhr()))).fjh()));
        }
        nkh nkh2 = null;
        this.axfv.aaa(nkh2, linkedList);
    }

    protected final SFGuiDarkfall nni() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nnj() {
        return this.nni().mfz();
    }

    void imx() {
        SFColorRGBA sFColorRGBA;
        String string;
        float f;
        if (this.asfn instanceof nqs) {
            f = ((nqs)this.asfn).sta();
            float f2 = ((nqs)this.asfo).sta();
            string = new nme(f).fjh();
            sFColorRGBA = (double)f < (double)f2 - 0.01 ? this.nni().annr.amzm : ((double)f > (double)f2 + 0.01 ? this.nni().annr.amzn : SFColorRGBA.COLORSHIFT_NEUTRAL);
        } else {
            string = this.asfn.sqy();
            sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        }
        if (ivb.fow(this.asft) && this.asfn instanceof nqs) {
            f = ((nqs)this.asfn).sta();
            if (f <= 0.005f) {
                string = nfb.cydu.aad(new nly(ivb.bha(this.yhq()))).fjh();
                sFColorRGBA = sjj.cwcf;
            } else {
                sFColorRGBA = this.nni().annr.amzm;
            }
        }
        this.asfq.abw(sFColorRGBA);
        this.asfq.bdx(string);
    }

    private static boolean fow(int n) {
        return n == 752 || n == 736 || n == 720;
    }

    private float yhq() {
        SFManagerForCharacter sFManagerForCharacter = this.nnj().aofz;
        if (this.asft == 752) {
            return sFManagerForCharacter.dby(SFSkillConstants.wgq) + 50.0f;
        }
        if (this.asft == 736) {
            return sFManagerForCharacter.dby(SFSkillConstants.wgs) / 5.0f;
        }
        return 60.0f;
    }

    private float yhr() {
        now now2 = this.nnj().aofz.auoo.btz(SFManagerForCharacter.aulm.auuh);
        return now2 instanceof nqs ? ((nqs)now2).sta() : 0.0f;
    }

    private static String bha(float f) {
        float f2 = (float)Math.round(f * 10.0f) / 10.0f;
        return f2 == (float)Math.round(f2) ? String.valueOf(Math.round(f2)) : String.valueOf(f2);
    }

    private void ahp(boolean bl) {
        this.asfn.sqw().aaa(bl, this.asfu);
        if (ivb.fow(this.asft)) {
            this.nnj().aofz.auoo.btz(SFManagerForCharacter.aulm.auuh).sqw().aaa(bl, this.asfu);
        }
    }
}

