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

public class cix
extends cgf
implements cgj {
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private SFSpecialEffect2DTextAtom pgq = null;
    private float pha = 5.0f;
    private float phb = 0.5f;
    private final SFColorRGBA pkq = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private final SFColorRGBA pkr = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.6f);
    private final SFColorRGBA pks = this.pkq;
    private final SFColorRGBA pkt = new SFColorRGBA(1.0f, 0.2f, 0.2f, 1.0f);
    private SFColorRGBA phc = this.pkq;
    private SFColorRGBA phd = this.pkr;
    private static final int pku = 600;
    private static final int pkv = 12;
    private static final int pkw = 1;
    private static final boolean pkx = false;
    private static final String pky = "Aerial";
    private int gbx = -2147483647;
    private int gby = -2147483647;
    private int gbz = -2147483647;
    private String khc;
    private StringBuffer gca = new StringBuffer();
    private SFGameTime dut;
    private double gcg;
    private boolean pkz;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dut == null) {
            this.dut = sFGameTime;
        } else if (sFGameTime.TotalTime - this.dut.TotalTime >= 1.0) {
            this.dut = sFGameTime;
            this.updateText();
        }
    }

    private boolean fyo() {
        double d = this.gcg - this.MessageDelegator.fcs().TotalTime;
        int n = SFGameTime.getNumberOfHours(d);
        int n2 = SFGameTime.getNumberOfMinutes(d -= (double)n * 3600.0);
        int n3 = (int)(d -= (double)n2 * 60.0);
        if (n == this.gbx && n2 == this.gby && n3 == this.gbz) {
            return false;
        }
        if (n <= 0 && n2 <= 0 && n3 <= 0) {
            return false;
        }
        this.gbx = n;
        this.gby = n2;
        this.gbz = n3;
        this.gca.setLength(0);
        this.gca.append(this.khc + "\n");
        if (this.gbx > 0) {
            if (this.gbx < 10) {
                this.gca.append("0" + this.gbx);
            } else {
                this.gca.append(this.gbx);
            }
        }
        if (this.gby > 0 || this.gbx > 0) {
            if (this.gby < 10) {
                if (this.gbx > 0) {
                    this.gca.append(":0" + this.gby);
                } else {
                    this.gca.append("0" + this.gby);
                }
            } else if (this.gbx > 0) {
                this.gca.append(":" + this.gby);
            } else {
                this.gca.append(this.gby);
            }
        }
        if (this.gbz < 10) {
            if (this.gbx > 0 || this.gby > 0) {
                this.gca.append(":0" + this.gbz);
            } else {
                this.gca.append("0" + this.gbz);
            }
        } else if (this.gbx > 0 || this.gby > 0) {
            this.gca.append(":" + this.gbz);
        } else {
            this.gca.append(this.gbz);
        }
        if (this.pkz) {
            this.gca.append(" before you can deliver the quest.");
        } else {
            this.gca.append(" before your quest fails.");
        }
        return true;
    }

    public void adz(double d) {
        this.gcg = d;
    }

    private void createText() {
        this.pgq = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
        this.pgq.setGUID(this.MessageDelegator.kbu());
        this.pgq.setFontWeight(600);
        this.pgq.setFontSize(12);
        this.pgq.setFontPitch(1);
        this.pgq.setTheFont(pky);
        this.pgq.setItalic(false);
        this.fyo();
        this.pgq.setText(this.gca.toString());
        this.pgq.setZPos(2.0f);
        this.pgq.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.pgq.setDisplayMethod(4);
        this.pgq.setPosition(new SFVector2(5.0f, (float)SFDarkfallConfig.bpjb - 36.0f));
        this.pgq.setRectStop(new SFVector2(SFDarkfallConfig.bpja, SFDarkfallConfig.bpjb));
        this.pgq.setUsePostClippingRectangle(false);
        this.MessageDelegator.aaa(this.pgq);
    }

    private void updateText() {
        if (this.fyo()) {
            this.pgq.setText(this.gca.toString());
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
            this.phc = this.pkq;
            this.phd = this.pkr;
        } else {
            d /= (double)this.phb * 2.0;
            this.phc = this.pks;
            this.phd = this.pkt;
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

    public void alh(String string) {
        this.khc = string;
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

    public void aly(boolean bl) {
        this.pkz = bl;
    }
}

