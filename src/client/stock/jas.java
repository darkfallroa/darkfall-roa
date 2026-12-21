// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFRectangle;

class jas
extends jap {
    static final /* synthetic */ boolean atbg;
    final /* synthetic */ jam atbh;

    public jas(jam jam2, int n) {
        this.atbh = jam2;
        super(jam2, n, jam2.atag.atbl, jam2.atag.atbm);
    }

    @Override
    public void dispose() {
        super.dispose();
    }

    @Override
    protected void aaa(int n, SFRectangle sFRectangle) {
        if (sFRectangle.H != this.atbh.nrl().annr.aniv) {
            // empty if block
        }
        int n2 = (sFRectangle.H - this.aqxh.ovu()) / 2;
        sFRectangle.Y += n2;
        sFRectangle.H -= n2 * 2;
        sFRectangle.X += n2;
        sFRectangle.W -= n2;
        String string = "";
        switch (n) {
            case 0: {
                Object object;
                nkh nkh2 = (nkh)this.atbh.cfqi.get(this.atax);
                if (nkh2 != null) {
                    this.aqxh.arik.aag(nkh2);
                } else {
                    nkh2 = this.atax.fja();
                }
                this.aqxh.abk(sFRectangle.getLocation());
                this.aqxh.aak(nkh2.btxx);
                if (this.atbh.cfqj.containsKey(this.atax)) {
                    this.aqxh.abf((SFColorRGBA)this.atbh.cfqj.get(this.atax));
                }
                int n3 = this.aqxh.ovt() + n2;
                sFRectangle.X += n3 - 5;
                sFRectangle.Y -= 4;
                sFRectangle.W -= n3;
                this.atas.aai(sFRectangle);
                sFRectangle.Y += 14;
                sFRectangle.W = 300;
                this.atat.aai(sFRectangle);
                sFRectangle.Y += 5;
                sFRectangle.X += 305;
                sFRectangle.W = 24;
                this.aqxd.aai(sFRectangle);
                Object object2 = null;
                Map map2 = this.atbh.nrm().aofz.oet();
                if (map2 != null) {
                    object2 = object = (SFSkillExtension)map2.get(this.atax.Type);
                }
                if (object2 != null) {
                    object = object2.xqw;
                    if (((SFSkillExtension$ExtensionType[])object).length == 1) {
                        nkh nkh3 = this.atbh.aal(object[0]);
                        this.aqxd.aag(nkh3);
                        break;
                    }
                    nhv.aav(5, this.getClass().getSimpleName(), "onRenderColumn() : Nr of skillextensions [" + ((SFSkillExtension$ExtensionType[])object).length + "] is invalid:  " + String.valueOf(object2));
                    this.aqxd.aag(nkh.btxu);
                    if (!atbg) {
                        throw new AssertionError();
                    }
                    break;
                }
                this.aqxd.aag(nkh.btxu);
                break;
            }
            case 1: {
                if (this.atay == null) {
                    String[] stringArray;
                    string = this.aas(this.atax);
                    this.atau.aai(sFRectangle);
                    this.atau.bdx(string);
                    this.atau.abw(new SFColorRGBA(new Color(171, 8, 0)));
                    this.atau.ddw(200);
                    this.atau.ddu(sFRectangle.X + sFRectangle.W - 162);
                    this.ataw.bew(true);
                    if (this.atbh.atai) {
                        this.aay(sFRectangle);
                    }
                    int n4 = (stringArray = string.split("\r\n|\r|\n")).length > 1 && !this.atbh.atai ? Math.max(2, sFRectangle.Y + sFRectangle.H - 43) : sFRectangle.Y + sFRectangle.H - 32;
                    if (this.cuxl != Integer.MIN_VALUE) {
                        n4 = Math.max(n4, this.cuxl + 11);
                    }
                    this.atau.ddv(n4);
                    break;
                }
                if (!SFSkillConstants.bwx(this.atax.Type)) {
                    int n5 = this.atay == null ? 0 : (int)this.atay.mkr();
                    this.ataw.bew(false);
                    this.ataw.aai(sFRectangle);
                    this.ataw.abh(0.0f, 1.0f);
                    this.ataw.ahn(this.atay.mko());
                    this.atau.bdx(n5 + " / " + jam.fpn(this.atax.Type));
                    this.ataw.ddv(sFRectangle.Y - 6);
                    this.atau.aai(sFRectangle);
                    this.atau.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
                    this.atau.ddw(200);
                    int n6 = this.atau.ovt() / 10;
                    this.atau.ddu(this.ataw.ovn() + this.ataw.ovt() / 2 - n6);
                    this.atau.ddv(sFRectangle.Y - 6);
                    break;
                }
                this.atau.bdx("");
                this.atav.bdx("");
                this.ataw.bew(true);
                break;
            }
            default: {
                if (!atbg) {
                    throw new AssertionError(n);
                }
                break;
            }
        }
    }

    static {
        atbg = !jam.class.desiredAssertionStatus();
    }
}

