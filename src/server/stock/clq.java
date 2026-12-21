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

public class clq
extends esw
implements lct {
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private SFSpecialEffect2DTextAtom dJp = null;
    private float dJq = 5.0f;
    private float dJr = 0.5f;
    private final SFColorRGBA dJs = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private final SFColorRGBA dJt = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.6f);
    private final SFColorRGBA dJu = this.dJs;
    private final SFColorRGBA dJv = new SFColorRGBA(1.0f, 0.2f, 0.2f, 1.0f);
    private SFColorRGBA dJw = this.dJs;
    private SFColorRGBA dJx = this.dJt;
    private static final int dJy = 600;
    private static final int dJz = 12;
    private static final int dJA = 1;
    private static final boolean dJB = false;
    private static final String dJC = "Aerial";
    private int bln = -2147483647;
    private int blo = -2147483647;
    private int blp = -2147483647;
    private String aAN;
    private StringBuffer blq = new StringBuffer();
    private SFGameTime dJD;
    private double aDn;
    private boolean aAP;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dJD == null) {
            this.dJD = sFGameTime;
        } else if (sFGameTime.TotalTime - this.dJD.TotalTime >= 1.0) {
            this.dJD = sFGameTime;
            this.updateText();
        }
    }

    private boolean agk() {
        double d2 = this.aDn - this.MessageDelegator.yx().TotalTime;
        int n2 = SFGameTime.getNumberOfHours(d2);
        int n3 = SFGameTime.getNumberOfMinutes(d2 -= (double)n2 * 3600.0);
        int n4 = (int)(d2 -= (double)n3 * 60.0);
        if (n2 == this.bln && n3 == this.blo && n4 == this.blp) {
            return false;
        }
        if (n2 <= 0 && n3 <= 0 && n4 <= 0) {
            return false;
        }
        this.bln = n2;
        this.blo = n3;
        this.blp = n4;
        this.blq.setLength(0);
        this.blq.append(this.aAN + "\n");
        if (this.bln > 0) {
            if (this.bln < 10) {
                this.blq.append("0" + this.bln);
            } else {
                this.blq.append(this.bln);
            }
        }
        if (this.blo > 0 || this.bln > 0) {
            if (this.blo < 10) {
                if (this.bln > 0) {
                    this.blq.append(":0" + this.blo);
                } else {
                    this.blq.append("0" + this.blo);
                }
            } else if (this.bln > 0) {
                this.blq.append(":" + this.blo);
            } else {
                this.blq.append(this.blo);
            }
        }
        if (this.blp < 10) {
            if (this.bln > 0 || this.blo > 0) {
                this.blq.append(":0" + this.blp);
            } else {
                this.blq.append("0" + this.blp);
            }
        } else if (this.bln > 0 || this.blo > 0) {
            this.blq.append(":" + this.blp);
        } else {
            this.blq.append(this.blp);
        }
        if (this.aAP) {
            this.blq.append(" before you can deliver the quest.");
        } else {
            this.blq.append(" before your quest fails.");
        }
        return true;
    }

    public void B(double d2) {
        this.aDn = d2;
    }

    private void createText() {
        this.dJp = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
        this.dJp.setGUID(this.MessageDelegator.DT());
        this.dJp.setFontWeight(600);
        this.dJp.setFontSize(12);
        this.dJp.setFontPitch(1);
        this.dJp.setTheFont(dJC);
        this.dJp.setItalic(false);
        this.agk();
        this.dJp.setText(this.blq.toString());
        this.dJp.setZPos(2.0f);
        this.dJp.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.dJp.setDisplayMethod(4);
        this.dJp.setPosition(new SFVector2(5.0f, (float)hip.idl - 36.0f));
        this.dJp.setRectStop(new SFVector2(hip.idk, hip.idl));
        this.dJp.setUsePostClippingRectangle(false);
        this.MessageDelegator.a(this.dJp);
    }

    private void updateText() {
        if (this.agk()) {
            this.dJp.setText(this.blq.toString());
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

    public void fm(String string) {
        this.aAN = string;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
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

    public void ez(boolean bl2) {
        this.aAP = bl2;
    }
}

