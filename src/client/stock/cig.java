// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class cig
extends cgf
implements cgj {
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private int gbx = -2147483647;
    private int gby = -2147483647;
    private int gbz = -2147483647;
    private String pgn = null;
    private String pgo = null;
    private String pgp = null;
    private double gcg;
    private SFSpecialEffect2DTextAtom pgq = null;
    private static final int pgr = 800;
    private static final int pgs = 10;
    private static final int pgt = 1;
    private static final boolean pgu = false;
    private static final String pgv = "Times New Roman";
    private final SFColorRGBA pgw = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private final SFColorRGBA pgx = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.6f);
    private final SFColorRGBA pgy = this.pgw;
    private final SFColorRGBA pgz = new SFColorRGBA(1.0f, 0.2f, 0.2f, 1.0f);
    private float pha = 5.0f;
    private float phb = 0.5f;
    private SFColorRGBA phc = this.pgw;
    private SFColorRGBA phd = this.pgx;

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

    private boolean fyo() {
        double d = this.gcg - this.MessageDelegator.fcs().TotalTime;
        this.pgn = SFGameTime.getFormattedDateStringFromSeconds(d);
        return true;
    }

    private void createText() {
        this.pgq = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
        this.pgq.setGUID(this.MessageDelegator.kbu());
        this.pgq.setFontWeight(800);
        this.pgq.setFontSize(10);
        this.pgq.setFontPitch(1);
        this.pgq.setTheFont(pgv);
        this.pgq.setItalic(false);
        this.fyo();
        String string = this.pgp + this.pgn + this.pgo;
        this.pgq.setText(string);
        this.pgq.setZPos(2.0f);
        this.pgq.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.pgq.setDisplayMethod(32);
        this.pgq.setPosition(new SFVector2(0.0f, 0.0f));
        this.pgq.setRectStop(new SFVector2(SFDarkfallConfig.bpja, 20.0f));
        this.pgq.setUsePostClippingRectangle(false);
        this.MessageDelegator.aaa(this.pgq);
    }

    private void updateText() {
        if (this.fyo()) {
            String string = this.pgp + this.pgn + this.pgo;
            this.pgq.setText(string);
        }
        if (this.fyp()) {
            this.pgq.setColor(this.fyq());
        } else {
            this.pgq.setColor(SFColorRGBA.BRIGHT_WHITE);
        }
    }

    private boolean fyp() {
        return true;
    }

    private SFColorRGBA fyq() {
        boolean bl = false;
        if (this.gbx == 0 && this.gby == 0 && this.gbz <= 10) {
            bl = true;
        } else if (this.gbx == 0 && this.gbz == 0) {
            switch (this.gby) {
                case 1: 
                case 5: 
                case 10: 
                case 15: 
                case 30: {
                    bl = true;
                    break;
                }
                default: {
                    bl = false;
                }
            }
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        if (!bl) {
            d /= (double)this.pha * 2.0;
            this.phc = this.pgw;
            this.phd = this.pgx;
        } else {
            d /= (double)this.phb * 2.0;
            this.phc = this.pgy;
            this.phd = this.pgz;
        }
        d = Math.abs(Math.sin(d));
        d = nhd.aae(d, 0.0, 1.0);
        return SFColorRGBA.newLerp(this.phc, this.phd, (float)d);
    }

    private void removeText() {
        if (this.pgq != null) {
            this.MessageDelegator.aoi(this.pgq.getGUID());
            this.pgq = null;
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

    public String fyc() {
        return this.pgo;
    }

    public void amo(String string) {
        this.pgo = string;
    }

    public String fyb() {
        return this.pgp;
    }

    public void amp(String string) {
        this.pgp = string;
    }

    public double fyr() {
        return this.gcg;
    }

    public void adz(double d) {
        this.gcg = d;
    }
}

