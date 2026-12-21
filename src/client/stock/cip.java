// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class cip
extends cgf
implements cgj {
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private SFSpecialEffect2DTextAtom pje = null;
    private SFSpecialEffect2DTextAtom pjf = null;
    private static final int pjg = 800;
    private static final int pjh = 20;
    private static final int pji = 1;
    private static final boolean pjj = false;
    private static final String pjk = "Times New Roman";
    private final SFColorRGBA pjl = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private final SFColorRGBA pjm = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.6f);
    private final SFColorRGBA pjn = this.pjl;
    private final SFColorRGBA pjo = new SFColorRGBA(1.0f, 0.2f, 0.2f, 1.0f);
    private float phb = 0.5f;
    private double pjp;
    private double ezv;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.fzm();
        this.fzn();
    }

    private void fzm() {
        if (this.pje == null) {
            return;
        }
        this.pjp -= this.MessageDelegator.fcs().FrameTime;
        if (this.pjp < 0.0) {
            this.pjp = 0.0;
        }
        String string = SFGameTime.getFormattedDateStringFromSeconds(this.pjp);
        this.pje.setText(string);
        if (this.pjp > 0.0 && this.pjp < 120.0) {
            double d = this.MessageDelegator.fcs().TotalTime;
            double d2 = Math.abs(Math.sin(d * (double)this.phb));
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.pjn, this.pjo, (float)d2);
        }
    }

    private void fzn() {
        if (this.pjf == null) {
            return;
        }
        this.ezv -= this.MessageDelegator.fcs().FrameTime;
        if (this.ezv < 0.0) {
            this.ezv = 0.0;
        }
        String string = SFGameTime.getFormattedDateStringFromSeconds(this.ezv);
        this.pjf.setText(string);
        this.fzs();
    }

    public void fzo() {
        if (this.pjf != null) {
            return;
        }
        this.pjf = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
        this.pjf.setGUID(this.MessageDelegator.kbu());
        this.pjf.setFontWeight(800);
        this.pjf.setFontSize(20);
        this.pjf.setFontPitch(1);
        this.pjf.setTheFont(pjk);
        this.pjf.setItalic(false);
        String string = SFGameTime.getFormattedDateStringFromSeconds(this.ezv);
        this.pjf.setText(string);
        this.pjf.setZPos(2.0f);
        this.pjf.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.pjf.setDisplayMethod(32);
        this.pjf.setPosition(new SFVector2(0.0f, (float)SFDarkfallConfig.bpjb / 2.0f - 1.0f));
        this.pjf.setRectStop(new SFVector2(SFDarkfallConfig.bpja, SFDarkfallConfig.bpjb));
        this.pjf.setUsePostClippingRectangle(false);
        this.MessageDelegator.aaa(this.pjf);
    }

    public void fzp() {
        if (this.pje != null) {
            return;
        }
        this.pje = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
        this.pje.setGUID(this.MessageDelegator.kbu());
        this.pje.setFontWeight(800);
        this.pje.setFontSize(20);
        this.pje.setFontPitch(1);
        this.pje.setTheFont(pjk);
        this.pje.setItalic(false);
        String string = SFGameTime.getFormattedDateStringFromSeconds(this.pjp);
        this.pje.setText(string);
        this.pje.setZPos(2.0f);
        this.pje.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.pje.setDisplayMethod(8);
        this.pje.setPosition(new SFVector2(0.0f, 0.0f));
        this.pje.setRectStop(new SFVector2(SFDarkfallConfig.bpja, 40.0f));
        this.pje.setUsePostClippingRectangle(false);
        this.MessageDelegator.aaa(this.pje);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.removeText();
    }

    public void removeText() {
        this.fzq();
        this.fzr();
    }

    public void fzq() {
        if (this.pje != null) {
            this.MessageDelegator.aoi(this.pje.getGUID());
            this.pje = null;
        }
    }

    public void fzr() {
        if (this.pjf != null) {
            this.MessageDelegator.aoi(this.pjf.getGUID());
            this.pjf = null;
        }
    }

    private void updateText() {
    }

    private void fzs() {
        if (this.pjf == null) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        double d2 = Math.abs(Math.sin(d * (double)this.phb));
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.pjn, this.pjo, (float)d2);
        this.pjf.setColor(sFColorRGBA);
    }

    public final double fzt() {
        return this.pjp;
    }

    public final void aeb(double d) {
        this.pjp = d;
    }

    public final double fzu() {
        return this.ezv;
    }

    public final void aec(double d) {
        this.ezv = d;
    }
}

