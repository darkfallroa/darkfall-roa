// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorStateConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hiq
extends key
implements hht {
    private final SFSize alfg = new SFSize(250, 65);
    private final SFSize alfh = new SFSize(0, 75);
    private final SFSize alfi = new SFSize(15, 20);
    private static final int alfj = 4;
    niv dcm;
    let alfk;
    let alfl;
    int apt;
    int apu;
    boolean Initialized;
    private final ndk alfm = new hir(this);
    private final ndn alfn = new his(this);
    private final ndk alfo = new hit(this);
    private final ndk alfp = new hiu(this);
    private final ndk alfq = new hiv(this);
    private final ndk alfr = new hiw(this);
    private final ndk alfs = new hix(this);

    void vij() {
        adu[] aduArray = new adu[2];
        adu adu2 = new adu();
        adu2.aaa(SFCharacterCreatorStateConstants.ato);
        adu2.aad(this.lxr());
        aduArray[0] = adu2;
        adu adu3 = new adu();
        adu3.aaa(SFCharacterCreatorStateConstants.atp);
        adu3.aad(this.lxs());
        aduArray[1] = adu3;
        etk etk2 = (etk)this.lwp().bcbv.bcar.btqa.atl(14341);
        etk2.cjw(1286);
        etk2.aab(aduArray);
        etk2.bfa(net.bpgp);
        this.lwp().bcbv.bcar.btqb.aah(etk2);
    }

    public hiq(hib hib2, SFPoint sFPoint) {
        super(hib2, "", sFPoint, new SFSize(hii.alek.btxx.W, hib.aaa(hib2, hii.alek)), hiq.lxt());
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        int n = this.alfg.W;
        int n2 = this.alfg.H;
        int n3 = this.alfh.H;
        int n4 = 150;
        int n5 = 24;
        Object object = new SFSize(280, 50);
        Object object2 = new SFPoint(140, 12);
        Object object3 = new SFComponentText(this.axfv, "", (SFPoint)object2, (SFSize)object, ((hib)this.axfv).alax, nfa.bqdf.fjh());
        this.aal((SFComponent)object3);
        object = ((hib)this.axfv).aay(5, true);
        ((hhr)object).aaa(this);
        this.lxu().albq.aal((SFComponent)object);
        object2 = null;
        object3 = new SFSize(150, 50);
        SFPoint sFPoint = new SFPoint(n, n2);
        SFComponent sFComponent = new SFComponentText(this.axfv, "", sFPoint, (SFSize)object3, ((hib)this.axfv).alaw, nfa.bqbp.fjh());
        this.aal(sFComponent);
        object3 = this.lwp().axag.bbrj.bbrq.bbrx;
        int n6 = ((kkv)object3).pin() + ((kkv)object3).pip();
        object2 = new SFRectangle(n, n2 + this.alfi.H, n4, 16 + n6);
        this.alfk = new let(this.axfv, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), this.lwp().axag, 15);
        this.aal(this.alfk);
        n = n + 4 + 15;
        object2 = new SFRectangle(n, (n2 += 26) + this.alfi.H, n4 - 30, n5);
        sFComponent = new lfp(this.axfv, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), SFControlButton$Mode.Click, this.lwp().awyy, nfa.bqbr.fjh());
        ((SFControlButton)sFComponent).pti().aaa(true, this.alfp);
        this.aal(sFComponent);
        n = this.alfg.W;
        object3 = new SFSize(200, 50);
        SFPoint sFPoint2 = new SFPoint(n, n2 += n3);
        sFComponent = new SFComponentText(this.axfv, "", sFPoint2, (SFSize)object3, ((hib)this.axfv).alaw, nfa.bqbq.fjh());
        this.aal(sFComponent);
        object3 = this.lwp().axag.bbrj.bbrq.bbrx;
        int n7 = ((kkv)object3).pin() + ((kkv)object3).pip();
        object2 = new SFRectangle(n, n2 + this.alfi.H, n4, 16 + n7);
        this.alfl = new let(this.axfv, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), this.lwp().axag, 15);
        this.aal(this.alfl);
        n = n + 4 + 15;
        object2 = new SFRectangle(n, (n2 += 26) + this.alfi.H, n4 - 30, n5);
        sFComponent = new lfp(this.axfv, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), SFControlButton$Mode.Click, this.lwp().awyy, nfa.bqbr.fjh());
        ((SFControlButton)sFComponent).pti().aaa(true, this.alfo);
        this.aal(sFComponent);
        n = this.alfg.W;
        n2 = n2 + n3 - 20;
        object2 = new SFRectangle(n, n2 + this.alfi.H, n4, n5);
        object3 = new lfp(this.axfv, "", ((SFRectangle)object2).getLocation(), ((SFRectangle)object2).getSize(), SFControlButton$Mode.Click, this.lwp().awyy, nfa.bqbs.fjh());
        ((SFControlButton)object3).pti().aaa(true, this.alfm);
        this.aal((SFComponent)object3);
        this.bal(true);
    }

    public String lxr() {
        return this.alfk.pvj().mvl();
    }

    public void ayi(String string) {
        this.alfk.pvj().bao(string);
    }

    public String lxs() {
        return this.alfl.pvj().mvl();
    }

    public void ayj(String string) {
        this.alfl.pvj().bao(string);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    hib lwp() {
        return (hib)this.axfv;
    }

    private static kez lxt() {
        return new kez(hii.alek, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    private void bal(boolean bl) {
        this.ovg().aaa(bl, this.alfq);
        this.aaa(bl, this.alfn, 9, SFKeyModifier.SetOfNone);
        this.alfl.ova().aaa(bl, this.alfr);
        this.alfk.ova().aaa(bl, this.alfs);
    }

    public void aaa(niv niv2) {
        this.dcm = niv2;
    }

    public void cwr(int n) {
        this.apu = n;
    }

    public void cws(int n) {
        this.apt = n;
    }

    @Override
    public void cwl(int n) {
        Object object;
        adu[] aduArray = null;
        if ((n & 0xFF) == 4) {
            aduArray = new adu[2];
            object = new adu();
            ((adu)object).aaa(SFCharacterCreatorStateConstants.ato);
            ((adu)object).aad(this.lxr());
            aduArray[0] = object;
            adu adu2 = new adu();
            adu2.aaa(SFCharacterCreatorStateConstants.atp);
            adu2.aad(this.lxs());
            aduArray[1] = adu2;
            String string = null;
            switch (SFCharacterCreatorUtility.aaa(this.lxr(), this.lxs(), SFDarkfallConfig.dep, null)) {
                case AlreadyInUse: {
                    string = nfa.bqco.fjh();
                    break;
                }
                case ContainsReservedWord: {
                    string = nfa.bqcn.fjh();
                    break;
                }
                case InvalidCharacters: {
                    string = nfa.bqck.fjh();
                    break;
                }
                case NotLongEnough: {
                    string = nfa.bqcl.fjh();
                    break;
                }
                case ServerError: {
                    string = nfa.bqcq.fjh();
                    break;
                }
                case TooLong: {
                    string = nfa.bqcm.fjh();
                    break;
                }
                case TooManyDigits: {
                    string = nfa.bqcp.fjh();
                    break;
                }
            }
            if (string != null) {
                this.lwp().ayh(string);
                return;
            }
        }
        object = (etk)this.lwp().bcbv.bcar.btqa.atl(14341);
        ((etk)object).cjw(n);
        ((etk)object).aab(aduArray);
        ((SFMessageBase)object).bfa(net.bpgp);
        this.lwp().bcbv.bcar.btqb.aah(object);
    }

    protected final hib lxu() {
        return (hib)this.axfv;
    }
}

