// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.Objects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFRectangle;

class jar
extends jap {
    static final /* synthetic */ boolean atbe;
    final /* synthetic */ jam atbf;

    public jar(jam jam2, int n) {
        this.atbf = jam2;
        super(jam2, n, jam2.atag.atbk, jam2.atag.atbm);
    }

    @Override
    protected void aae(SFRectangle sFRectangle) {
        int n = sFRectangle.H;
        Objects.requireNonNull(this.atbf.nrl().annr);
        Objects.requireNonNull(this.atbf.nrl().annr);
        if (n != 40 + 10) {
            // empty if block
        }
        int n2 = sFRectangle.Y;
        Objects.requireNonNull(this.atbf.nrl().annr);
        sFRectangle.Y = n2 + 10;
        int n3 = sFRectangle.H;
        Objects.requireNonNull(this.atbf.nrl().annr);
        sFRectangle.H = n3 - 10;
    }

    @Override
    protected void aaa(int n, SFRectangle sFRectangle) {
        int n2 = sFRectangle.H;
        Objects.requireNonNull(this.atbf.nrl().annr);
        if (n2 != 40) {
            // empty if block
        }
        Objects.requireNonNull(this.atbf.nrl().annr);
        int n3 = (40 - this.atbf.nrl().annr.aniu) / 2;
        sFRectangle.Y += n3;
        sFRectangle.H = Math.max(0, sFRectangle.H - n3 * 2);
        sFRectangle.X += n3;
        sFRectangle.W -= n3;
        switch (n) {
            case 0: {
                nkh nkh2 = (nkh)this.atbf.cfqi.get(this.atax);
                if (nkh2 != null) {
                    this.aqxh.arik.aag(nkh2);
                } else {
                    nkh2 = this.atax.fja();
                }
                this.aqxh.abk(sFRectangle.getLocation());
                this.aqxh.aak(nkh2.btxx);
                if (this.atbf.cfqj.containsKey(this.atax)) {
                    this.aqxh.abf((SFColorRGBA)this.atbf.cfqj.get(this.atax));
                }
                int n4 = this.aqxh.ovt() + this.atbf.atag.atbj;
                sFRectangle.X += n4;
                sFRectangle.W -= n4;
                this.atas.aai(sFRectangle);
                break;
            }
            case 1: {
                this.ataw.bew(true);
                this.atau.bdx("");
                if (this.atay == null && this.atbf.atai) {
                    this.atau.aai(sFRectangle);
                    this.atau.bdx(this.aas(this.atax));
                    this.atau.abw(new SFColorRGBA(new Color(171, 8, 0)));
                } else if (!SFSkillConstants.bwx(this.atax.Type)) {
                    this.atau.aai(sFRectangle);
                    float f = this.atay == null ? 0.0f : this.atay.mkp();
                    nme nme2 = new nme(f);
                    this.atau.bdx(((nlg)nme2).fjh());
                    this.atau.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
                } else {
                    this.atau.bdx("");
                }
                this.atau.ddw(250);
                this.atau.ddu(this.atar.ovn() + 365);
                this.atau.aab(this.atas.pqp());
                if (this.atay != null) break;
                this.atau.aai(sFRectangle);
                String string = this.aas(this.atax);
                this.atau.bdx(string);
                if (string.length() <= 0) break;
                this.atau.abw(new SFColorRGBA(new Color(171, 8, 0)));
                this.atau.ddu(this.atar.ovn() + 200);
                break;
            }
            default: {
                if (!atbe) {
                    throw new AssertionError();
                }
                break;
            }
        }
    }

    static {
        atbe = !jam.class.desiredAssertionStatus();
    }
}

