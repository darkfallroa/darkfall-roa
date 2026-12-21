// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.Locale;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

abstract class jap {
    boolean amkw;
    protected final int ataq;
    protected final kvo atar;
    protected final SFComponentText atas;
    protected final SFComponentText atat;
    protected iqg aqxh;
    protected kvo aqxd;
    protected final SFComponentText atau;
    protected final SFComponentText atav;
    protected static final int cuxj = Integer.MIN_VALUE;
    protected static final int cuxk = 11;
    protected int cuxl = Integer.MIN_VALUE;
    protected iuk ataw;
    protected hsa atax;
    protected hsf atay;
    private final ndk ataz = new jaq(this);
    static final /* synthetic */ boolean atba;
    final /* synthetic */ jam atbb;

    public jap(jam jam2, int n, kwy kwy2, kwy kwy3) {
        this.atbb = jam2;
        this.ataq = n;
        this.atar = new kvo(jam2.axfv, null, SFPoint.ZERO, SFSize.btwg, nkh.btxu);
        jam2.aal(this.atar);
        this.atas = new SFComponentText(jam2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy2, "");
        jam2.aal(this.atas);
        this.atat = new SFComponentText(jam2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy3, "");
        jam2.aal(this.atat);
        ium ium2 = new ium(jam2.nbj().annr.amyh, new SFColorRGBA(new Color(87, 87, 87)), jam2.nbj().annr.amyj, jam2.nbj().annr.amyv);
        this.ataw = new iuk(jam2.nbj(), null, SFPoint.ZERO, new SFSize(128, 15), ium2, 0.0f, 10.0f, 5.0f, new nmc("Progress"));
        jam2.aal(this.ataw);
        this.ataw.bew(true);
        this.atau = new SFComponentText(jam2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy3, "");
        jam2.aal(this.atau);
        this.atav = new SFComponentText(jam2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy3, "");
        jam2.aal(this.atav);
        this.aqxd = new kvo(jam2.axfv, null, SFPoint.ZERO, SFSize.btwg, nkh.btxu);
        jam2.aal(this.aqxd);
        this.amkw = true;
    }

    public void dispose() {
        if (!atba && !this.amkw) {
            throw new AssertionError();
        }
        if (this.atay != null) {
            this.bdh(false);
            this.atay = null;
        }
        this.atau.ous();
        this.atav.ous();
        this.ataw.ous();
        this.atar.ous();
        this.aqxh.ous();
        this.atas.ous();
        this.atat.ous();
        this.aqxd.ous();
        this.amkw = false;
    }

    private void bdh(boolean bl) {
        this.atay.mih().aaa(bl, this.ataz);
    }

    public final void aaa(hsa hsa2, int n, int n2, int n3, int[] nArray, int n4, int n5) {
        boolean bl;
        SFColorRGBA sFColorRGBA;
        if (!atba && !this.amkw) {
            throw new AssertionError();
        }
        if (!atba && !nfe.dwt(n)) {
            throw new AssertionError();
        }
        if (!nle.aaj(hsa2, this.atax)) {
            if (this.atay != null) {
                this.bdh(false);
            }
            this.atax = hsa2;
            if (SFGamelogicInfo.sbz().adz(this.atax.Type, SFSkillConstants.wdl)) {
                int n6 = this.atax.Type;
                if (n6 == SFSkillConstants.wbv) {
                    this.atax = hsa.cxo(SFSkillConstants.wba);
                } else if (n6 == SFSkillConstants.wbs) {
                    this.atax = hsa.cxo(SFSkillConstants.wbb);
                } else if (n6 == SFSkillConstants.wbt) {
                    this.atax = hsa.cxo(SFSkillConstants.wbd);
                } else if (n6 == SFSkillConstants.wbu) {
                    this.atax = hsa.cxo(SFSkillConstants.wbe);
                } else if (n6 == SFSkillConstants.wbo) {
                    this.atax = hsa.cxo(SFSkillConstants.wbf);
                } else if (n6 == SFSkillConstants.wbn) {
                    this.atax = hsa.cxo(SFSkillConstants.wbg);
                } else if (n6 == SFSkillConstants.wbr) {
                    this.atax = hsa.cxo(SFSkillConstants.wbh);
                } else if (n6 == SFSkillConstants.wbp) {
                    this.atax = hsa.cxo(SFSkillConstants.wbj);
                } else if (n6 == SFSkillConstants.wbw) {
                    this.atax = hsa.cxo(SFSkillConstants.wbk);
                } else if (n6 == SFSkillConstants.wbq) {
                    this.atax = hsa.cxo(SFSkillConstants.wbm);
                }
            }
            this.atay = this.atbb.nrm().aofz.aag(this.atax);
            if (this.atay != null) {
                this.bdh(true);
            }
            sFColorRGBA = this.atbb.cfqh == null ? null : (nlg)this.atbb.cfqh.get(hsa2);
            this.atas.bdx(sFColorRGBA != null ? ((nlg)((Object)sFColorRGBA)).fjh() : hsa2.miq().fjh());
            this.atat.bdx(hsa2.mir().fjh());
            if (this.aqxh != null) {
                this.aqxh.ous();
            }
            this.aqxh = new iqg(this.atbb.nrl(), null, SFPoint.ZERO, this.atax, this.atay, this.atay != null, true);
            this.atbb.aal(this.aqxh);
        }
        sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        boolean bl2 = bl = this.atbb.cfqh != null && this.atbb.cfqh.containsKey(this.atax);
        if (this.atay == null && this.atbb.aac(this.atax) && !bl) {
            SFColorRGBA sFColorRGBA2 = sFColorRGBA = this.aao(this.atax) ? sFColorRGBA.newShiftedRGB(1.75f) : sFColorRGBA.newShiftedBy(new SFColorRGBA(new Color(103, 96, 103)));
        }
        if (this.atbb.aar(this.atax)) {
            sFColorRGBA = sfh.aac(this.atbb.axfv.axkj);
        }
        this.abk(sFColorRGBA);
        SFRectangle sFRectangle = new SFRectangle(n2, n3, n4, n5);
        this.aae(sFRectangle);
        sFRectangle.Y -= 5;
        this.atar.aai(sFRectangle);
        if (this instanceof jas) {
            this.atar.aag(this.atbb.prk() == hsa2 ? this.atbb.atag.atbo : this.atbb.nrl().awtk.awmj);
            sFRectangle.W = 0;
            for (int i = 0; i < nArray.length; ++i) {
                sFRectangle.X += sFRectangle.W - 6;
                sFRectangle.Y -= 3;
                sFRectangle.W = nArray[i];
                this.aaa(i, new SFRectangle(sFRectangle));
            }
        } else {
            this.atar.aag(this.atbb.nrl().awtk.awmk);
            sFRectangle.W = 0;
            for (int i = 0; i < nArray.length; ++i) {
                sFRectangle.X += sFRectangle.W + 16;
                sFRectangle.Y += 0;
                sFRectangle.W = nArray[i];
                this.aaa(i, new SFRectangle(sFRectangle));
            }
        }
    }

    protected boolean aao(hsa hsa2) {
        if (hsa2 == null || !this.aae(hsa2)) {
            return false;
        }
        if (this.atbb.nrm().aofz.aag(hsa2) != null) {
            return false;
        }
        return this.aap(hsa2);
    }

    protected boolean aap(hsa hsa2) {
        return this.aas(hsa2).length() == 0;
    }

    protected String aas(hsa hsa2) {
        if (hsa2 == null) {
            return "";
        }
        SFTrainingRule sFTrainingRule = dho.byx(hsa2.Type);
        if (sFTrainingRule == null || sFTrainingRule.Requirements == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (del del2 : sFTrainingRule.Requirements) {
            del del3;
            String string = null;
            if (del2 instanceof SFRequirementForSkill) {
                float f;
                del3 = (SFRequirementForSkill)del2;
                hsa hsa3 = hsa.cxo(SFSkillConstants.aqr(((SFRequirementForSkill)del3).getSkillName()));
                hsf hsf2 = hsa3 == null ? null : this.atbb.nrm().aofz.aag(hsa3);
                float f2 = f = hsf2 == null ? 0.0f : hsf2.mkp();
                if (((SFRequirementForSkill)del3).SkillLevel > f) {
                    String string2 = hsa3 == null ? this.cql(((SFRequirementForSkill)del3).getSkillName()) : hsa3.miq().fjh();
                    string = "Requires " + string2 + " " + (int)((SFRequirementForSkill)del3).SkillLevel;
                }
            } else if (del2 instanceof SFRequirementForAttribute && ((SFRequirementForAttribute)del3).AttributeValue > this.cqm(((SFRequirementForAttribute)(del3 = (SFRequirementForAttribute)del2)).getAttributeName())) {
                string = "Requires " + this.cql(((SFRequirementForAttribute)del3).getAttributeName()) + " " + (int)((SFRequirementForAttribute)del3).AttributeValue;
            }
            if (string == null) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append('\n');
            }
            stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }

    private String cql(String string) {
        return string == null ? "" : string.replace("s_", "");
    }

    private float cqm(String string) {
        if (string == null) {
            return 0.0f;
        }
        now now2 = this.atbb.nrm().aofz.auoo.btz(this.cql(string));
        if (!(now2 instanceof nqs)) {
            return 0.0f;
        }
        return ((nqs)now2).sta();
    }

    protected void aay(SFRectangle sFRectangle) {
        this.atav.bdx("");
        this.cuxl = Integer.MIN_VALUE;
        if (this.atbb.nrm().aofx == null) {
            return;
        }
        htr htr2 = this.atbb.nrm().aofx.okf();
        if (htr2 == null) {
            return;
        }
        Collection collection = htr2.mmo();
        if (collection == null) {
            return;
        }
        for (hrv hrv2 : collection) {
            if (!(hrv2 instanceof hsf) || !hrv2.aobs.aac(this.atax)) continue;
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
            this.atav.aai(sFRectangle);
            this.atav.bdx("Skill Cost: " + numberFormat.format(hrv2.mid()) + " Gold");
            this.atav.abw(this.aao(this.atax) ? SFColorRGBA.COLORSHIFT_NEUTRAL.newShiftedRGB(1.75f) : new SFColorRGBA(new Color(105, 105, 54)));
            this.atav.ddw(200);
            this.atav.ddu(sFRectangle.X + sFRectangle.W - 162);
            this.cuxl = Math.max(2, sFRectangle.Y + sFRectangle.H - 43);
            this.atav.ddv(this.cuxl);
            break;
        }
    }

    protected boolean aae(hsa hsa2) {
        if (this.atbb.nrm().aofx == null || this.atbb.nrm().aofx.okf() == null) {
            return false;
        }
        hrv hrv2 = null;
        Collection collection = this.atbb.nrm().aofx.okf().mmo();
        Collection collection2 = nle.aaa(collection, hsf.class);
        for (hsf hsf2 : collection2) {
            if (!hsf2.aobs.aac(hsa2)) continue;
            hrv2 = hsf2;
        }
        return hrv2 != null && hrv2.mid() > 0.0f;
    }

    protected final void abk(SFColorRGBA sFColorRGBA) {
        if (!atba && !this.amkw) {
            throw new AssertionError();
        }
        this.atar.abw(sFColorRGBA);
        this.aqxh.abf(sFColorRGBA);
        this.atas.abw(sFColorRGBA);
        this.atat.abw(sFColorRGBA);
        this.atav.abw(sFColorRGBA);
    }

    protected void aae(SFRectangle sFRectangle) {
        if (!atba && !this.amkw) {
            throw new AssertionError();
        }
        if (!atba && !nfe.ahn(sFRectangle)) {
            throw new AssertionError();
        }
    }

    protected abstract void aaa(int var1, SFRectangle var2);

    static {
        atba = !jam.class.desiredAssertionStatus();
    }
}

