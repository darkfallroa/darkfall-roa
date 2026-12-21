// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class lcn
extends esw
implements lct {
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private int bln = -2147483647;
    private int blo = -2147483647;
    private int blp = -2147483647;
    private String kUV = null;
    private String kUW = null;
    private String kUX = null;
    private double aDn;
    private SFSpecialEffect2DTextAtom dJp = null;
    private static final int dJy = 800;
    private static final int dJz = 10;
    private static final int dJA = 1;
    private static final boolean dJB = false;
    private static final String dJC = "Times New Roman";
    private final SFColorRGBA dJs = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private final SFColorRGBA dJt = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.6f);
    private final SFColorRGBA dJu = this.dJs;
    private final SFColorRGBA dJv = new SFColorRGBA(1.0f, 0.2f, 0.2f, 1.0f);
    private float dJq = 5.0f;
    private float dJr = 0.5f;
    private SFColorRGBA dJw = this.dJs;
    private SFColorRGBA dJx = this.dJt;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.updateText();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.createText();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.removeText();
    }

    private boolean agk() {
        double d2 = this.aDn - this.MessageDelegator.yx().TotalTime;
        this.kUV = SFGameTime.getFormattedDateStringFromSeconds(d2);
        return true;
    }

    private void createText() {
        this.dJp = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
        this.dJp.setGUID(this.MessageDelegator.DT());
        this.dJp.setFontWeight(800);
        this.dJp.setFontSize(10);
        this.dJp.setFontPitch(1);
        this.dJp.setTheFont(dJC);
        this.dJp.setItalic(false);
        this.agk();
        String string = this.kUX + this.kUV + this.kUW;
        this.dJp.setText(string);
        this.dJp.setZPos(2.0f);
        this.dJp.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.dJp.setDisplayMethod(32);
        this.dJp.setPosition(new SFVector2(0.0f, 0.0f));
        this.dJp.setRectStop(new SFVector2(hip.idk, 20.0f));
        this.dJp.setUsePostClippingRectangle(false);
        this.MessageDelegator.a(this.dJp);
    }

    private void updateText() {
        if (this.agk()) {
            String string = this.kUX + this.kUV + this.kUW;
            this.dJp.setText(string);
        }
        if (this.agl()) {
            this.dJp.setColor(this.agm());
        } else {
            this.dJp.setColor(SFColorRGBA.BRIGHT_WHITE);
        }
    }

    private boolean agl() {
        return true;
    }

    private SFColorRGBA agm() {
        boolean bl2 = false;
        if (this.bln == 0 && this.blo == 0 && this.blp <= 10) {
            bl2 = true;
        } else if (this.bln == 0 && this.blp == 0) {
            switch (this.blo) {
                case 1: 
                case 5: 
                case 10: 
                case 15: 
                case 30: {
                    bl2 = true;
                    break;
                }
                default: {
                    bl2 = false;
                }
            }
        }
        double d2 = this.MessageDelegator.yx().TotalTime;
        if (!bl2) {
            d2 /= (double)this.dJq * 2.0;
            this.dJw = this.dJs;
            this.dJx = this.dJt;
        } else {
            d2 /= (double)this.dJr * 2.0;
            this.dJw = this.dJu;
            this.dJx = this.dJv;
        }
        d2 = Math.abs(Math.sin(d2));
        d2 = izc.d(d2, 0.0, 1.0);
        return SFColorRGBA.newLerp(this.dJw, this.dJx, (float)d2);
    }

    private void removeText() {
        if (this.dJp != null) {
            this.MessageDelegator.bv(this.dJp.getGUID());
            this.dJp = null;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    public String aOZ() {
        return this.kUW;
    }

    public void rr(String string) {
        this.kUW = string;
    }

    public String aOY() {
        return this.kUX;
    }

    public void rs(String string) {
        this.kUX = string;
    }

    public double xP() {
        return this.aDn;
    }

    public void B(double d2) {
        this.aDn = d2;
    }
}

