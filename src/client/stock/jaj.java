// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class jaj
extends jah {
    static final /* synthetic */ boolean aszt;
    final /* synthetic */ jaf aszu;

    public jaj(jaf jaf2, int n) {
        this.aszu = jaf2;
        super(jaf2, n, jaf2.aszd.aszz, jaf2.aszd.atab);
    }

    @Override
    protected void aae(SFRectangle sFRectangle) {
        if (sFRectangle.H != 37) {
            // empty if block
        }
        sFRectangle.Y += 5;
        sFRectangle.H -= 5;
    }

    @Override
    protected void aaa(int n, SFRectangle sFRectangle) {
        if (sFRectangle.H != 32) {
            // empty if block
        }
        int n2 = 4;
        sFRectangle.Y += n2;
        sFRectangle.H -= n2 * 2;
        sFRectangle.X += n2;
        sFRectangle.W -= n2;
        switch (n) {
            case 0: {
                this.aswu.abk(sFRectangle.getLocation());
                this.aswu.aak(this.apyr.fja().btxx);
                int n3 = this.aswu.ovt() + this.aszu.aszd.aszy;
                sFRectangle.W -= n3;
                sFRectangle.Y += 4;
                this.aszl.aai(sFRectangle);
                break;
            }
            case 1: {
                this.aszn.aai(sFRectangle);
                this.aszn.bdx(nly.bube.fjh());
                break;
            }
            default: {
                if (!aszt) {
                    throw new AssertionError();
                }
                break;
            }
        }
    }

    static {
        aszt = !jaf.class.desiredAssertionStatus();
    }
}

