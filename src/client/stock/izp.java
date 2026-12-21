// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

abstract class izp {
    private boolean amkw;
    protected final int aswq;
    protected final kvo aswr;
    protected final SFComponentText asws;
    protected final SFComponentText aswt;
    protected kvo aswu;
    protected final SFComponentText aswv;
    protected cbi asww;
    static final /* synthetic */ boolean aswx;
    final /* synthetic */ izn aswy;

    public izp(izn izn2, int n, kwy kwy2, kwy kwy3) {
        this.aswy = izn2;
        this.aswq = n;
        this.aswr = new kvo(izn2.axfv, null, SFPoint.ZERO, SFSize.btwg, nkh.btxu);
        izn2.aal(this.aswr);
        this.asws = new SFComponentText(izn2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy2, "");
        izn2.aal(this.asws);
        this.aswt = new SFComponentText(izn2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy3, "");
        izn2.aal(this.aswt);
        this.aswv = new SFComponentText(izn2.axfv, null, SFPoint.ZERO, SFSize.btwg, izn2.aswj.asxg, "");
        izn2.aal(this.aswv);
        this.amkw = true;
    }

    public void dispose() {
        if (!aswx && !this.amkw) {
            throw new AssertionError();
        }
        this.aswv.ous();
        this.aswr.ous();
        this.aswu.ous();
        this.asws.ous();
        this.aswt.ous();
        this.amkw = false;
    }

    public final void aaa(cbi cbi2, int n, int n2, int n3, int[] nArray, int n4, int n5) {
        if (!aswx && !this.amkw) {
            throw new AssertionError();
        }
        if (!aswx && !nfe.dwt(n)) {
            throw new AssertionError();
        }
        if (!nle.aaj(cbi2, this.asww)) {
            this.asww = cbi2;
            CharSequence charSequence = SFGamelogicInfo.sby().dww(this.asww.fjb());
            if (SFGamelogicInfo.sby().adz(this.asww.fjb(), SFResourceConstants.unl)) {
                // empty if block
            }
            if (cbi2.fjf() != null && !cbi2.fjf().equals("")) {
                try {
                    charSequence = new StringBuffer();
                    long l = Long.valueOf(cbi2.fjf());
                    int n6 = (int)(l / 3600000L);
                    long l2 = l - (long)n6 * 3600000L;
                    int n7 = (int)(l2 / 60000L);
                    int n8 = (int)((l - (long)n7 * 60000L - (long)n6 * 3600000L) / 1000L);
                    if (n6 < 10) {
                        ((StringBuffer)charSequence).append("0" + n6);
                    } else {
                        ((StringBuffer)charSequence).append(n6);
                    }
                    ((StringBuffer)charSequence).append(":");
                    if (n7 < 10) {
                        ((StringBuffer)charSequence).append("0" + n7);
                    } else {
                        ((StringBuffer)charSequence).append(n7);
                    }
                    ((StringBuffer)charSequence).append(":");
                    if (n8 < 10) {
                        ((StringBuffer)charSequence).append("0" + n8);
                    } else {
                        ((StringBuffer)charSequence).append(n8);
                    }
                    String string = ((StringBuffer)charSequence).toString();
                    this.asws.bdx(cbi2.fiw().fjh() + " (" + string + ")");
                }
                catch (NumberFormatException numberFormatException) {
                    this.asws.bdx(cbi2.fiw().fjh());
                }
            } else {
                this.asws.bdx(cbi2.fiw().fjh());
            }
            this.aswt.bdx(cbi2.fix().fjh());
            if (this.aswu != null) {
                this.aswu.ous();
            }
            float f = 64.0f;
            SFSize sFSize = new SFSize((int)f, (int)f);
            nkh nkh2 = this.aswy.aaa(this.asww, "gui/quest_tab/questtab_icon_");
            this.aswu = new kvo((kbr)this.aswy.nqy(), null, SFPoint.ZERO, sFSize, nkh2);
            if (nkh2.btxx.W > (int)f) {
                float f2 = f / (float)nkh2.btxx.W;
                float f3 = f / (float)nkh2.btxx.H;
                this.aswu.abi(f2, f3);
            }
            if (this instanceof izq) {
                this.aswu.aag(nkh.btxu);
            }
            this.aswy.aal(this.aswu);
        }
        ndu ndu2 = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.aswy.prl() == cbi2) {
            ndu2 = ndu2.newShiftedBy(this.aswy.aswj.asxi);
        }
        this.abh((SFColorRGBA)ndu2);
        ndu2 = new SFRectangle(n2, n3, n4, n5);
        this.aae((SFRectangle)ndu2);
        int n9 = 12;
        ((SFRectangle)ndu2).X -= n9;
        ((SFRectangle)ndu2).W += n9;
        this.aswr.aai((SFRectangle)ndu2);
        if (this instanceof izr) {
            n9 = 18;
            ((SFRectangle)ndu2).X -= n9;
            ((SFRectangle)ndu2).W += n9;
            this.aswr.aai((SFRectangle)ndu2);
            this.aswr.aag(this.aswy.prk() == cbi2 ? this.aswy.aswj.asxh : jze.awqn);
            ((SFRectangle)ndu2).W = 0;
            for (int i = 0; i < nArray.length; ++i) {
                ((SFRectangle)ndu2).X += 6;
                ((SFRectangle)ndu2).Y += 10;
                ((SFRectangle)ndu2).W = nArray[i];
                this.aaa(i, new SFRectangle((SFRectangle)ndu2));
            }
            return;
        }
        this.aswr.aag(cbi2.fja());
        ((SFRectangle)ndu2).W = 0;
        for (int i = 0; i < nArray.length; ++i) {
            ((SFRectangle)ndu2).X += 140;
            ((SFRectangle)ndu2).Y += 5;
            ((SFRectangle)ndu2).W = nArray[i];
            this.aaa(i, new SFRectangle((SFRectangle)ndu2));
        }
    }

    protected final void abh(SFColorRGBA sFColorRGBA) {
        if (!aswx && !this.amkw) {
            throw new AssertionError();
        }
        this.aswr.abw(sFColorRGBA);
        this.aswu.abw(sFColorRGBA);
        this.asws.abw(sFColorRGBA);
        this.aswt.abw(sFColorRGBA);
    }

    protected void aae(SFRectangle sFRectangle) {
        if (!aswx && !this.amkw) {
            throw new AssertionError();
        }
        if (!aswx && !nfe.ahn(sFRectangle)) {
            throw new AssertionError();
        }
    }

    protected abstract void aaa(int var1, SFRectangle var2);

    static {
        aswx = !izn.class.desiredAssertionStatus();
    }
}

