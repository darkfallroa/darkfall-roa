// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class gjz
extends esw
implements lct {
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private SFSpecialEffect2DTextAtom hqi = null;
    private SFSpecialEffect2DTextAtom hqj = null;
    private static final int dJy = 800;
    private static final int dJz = 20;
    private static final int dJA = 1;
    private static final boolean dJB = false;
    private static final String dJC = "Times New Roman";
    private final SFColorRGBA dJs = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private final SFColorRGBA dJt = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.6f);
    private final SFColorRGBA dJu = this.dJs;
    private final SFColorRGBA dJv = new SFColorRGBA(1.0f, 0.2f, 0.2f, 1.0f);
    private float dJr = 0.5f;
    private double hqk;
    private double ekC;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.beV();
        this.beW();
    }

    private void beV() {
        if (this.hqi == null) {
            return;
        }
        this.hqk -= this.MessageDelegator.yx().FrameTime;
        if (this.hqk < 0.0) {
            this.hqk = 0.0;
        }
        String string = SFGameTime.getFormattedDateStringFromSeconds(this.hqk);
        this.hqi.setText(string);
        if (this.hqk > 0.0 && this.hqk < 120.0) {
            double d2 = this.MessageDelegator.yx().TotalTime;
            double d3 = Math.abs(Math.sin(d2 * (double)this.dJr));
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.dJu, this.dJv, (float)d3);
        }
    }

    private void beW() {
        if (this.hqj == null) {
            return;
        }
        this.ekC -= this.MessageDelegator.yx().FrameTime;
        if (this.ekC < 0.0) {
            this.ekC = 0.0;
        }
        String string = SFGameTime.getFormattedDateStringFromSeconds(this.ekC);
        this.hqj.setText(string);
        this.bfb();
    }

    public void beX() {
        if (this.hqj != null) {
            return;
        }
        this.hqj = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
        this.hqj.setGUID(this.MessageDelegator.DT());
        this.hqj.setFontWeight(800);
        this.hqj.setFontSize(20);
        this.hqj.setFontPitch(1);
        this.hqj.setTheFont(dJC);
        this.hqj.setItalic(false);
        String string = SFGameTime.getFormattedDateStringFromSeconds(this.ekC);
        this.hqj.setText(string);
        this.hqj.setZPos(2.0f);
        this.hqj.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.hqj.setDisplayMethod(32);
        this.hqj.setPosition(new SFVector2(0.0f, (float)hip.idl / 2.0f - 1.0f));
        this.hqj.setRectStop(new SFVector2(hip.idk, hip.idl));
        this.hqj.setUsePostClippingRectangle(false);
        this.MessageDelegator.a(this.hqj);
    }

    public void beY() {
        if (this.hqi != null) {
            return;
        }
        this.hqi = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
        this.hqi.setGUID(this.MessageDelegator.DT());
        this.hqi.setFontWeight(800);
        this.hqi.setFontSize(20);
        this.hqi.setFontPitch(1);
        this.hqi.setTheFont(dJC);
        this.hqi.setItalic(false);
        String string = SFGameTime.getFormattedDateStringFromSeconds(this.hqk);
        this.hqi.setText(string);
        this.hqi.setZPos(2.0f);
        this.hqi.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.hqi.setDisplayMethod(8);
        this.hqi.setPosition(new SFVector2(0.0f, 0.0f));
        this.hqi.setRectStop(new SFVector2(hip.idk, 40.0f));
        this.hqi.setUsePostClippingRectangle(false);
        this.MessageDelegator.a(this.hqi);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.removeText();
    }

    public void removeText() {
        this.beZ();
        this.bfa();
    }

    public void beZ() {
        if (this.hqi != null) {
            this.MessageDelegator.bv(this.hqi.getGUID());
            this.hqi = null;
        }
    }

    public void bfa() {
        if (this.hqj != null) {
            this.MessageDelegator.bv(this.hqj.getGUID());
            this.hqj = null;
        }
    }

    private void updateText() {
    }

    private void bfb() {
        if (this.hqj == null) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime;
        double d3 = Math.abs(Math.sin(d2 * (double)this.dJr));
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.dJu, this.dJv, (float)d3);
        this.hqj.setColor(sFColorRGBA);
    }

    public final double bfc() {
        return this.hqk;
    }

    public final void aB(double d2) {
        this.hqk = d2;
    }

    public final double bfd() {
        return this.ekC;
    }

    public final void aC(double d2) {
        this.ekC = d2;
    }
}

