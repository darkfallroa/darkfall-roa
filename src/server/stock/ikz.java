// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

abstract class ikz {
    private boolean bO;
    protected final int cDg;
    protected final att cDh;
    protected final dck cDi;
    protected final dck cDj;
    protected att cDk;
    protected final dck cDl;
    protected ffu iVq;
    static final /* synthetic */ boolean s;
    final /* synthetic */ ffp bab;

    public ikz(ffp ffp2, int n2, evp evp2, evp evp3) {
        this.bab = ffp2;
        this.cDg = n2;
        this.cDh = new att(ffp2.fvt, (String)null, SFPoint.ZERO, SFSize.llm, lzk.lEn);
        ffp2.c(this.cDh);
        this.cDi = new dck(ffp2.fvt, null, SFPoint.ZERO, SFSize.llm, evp2, "");
        ffp2.c(this.cDi);
        this.cDj = new dck(ffp2.fvt, null, SFPoint.ZERO, SFSize.llm, evp3, "");
        ffp2.c(this.cDj);
        this.cDl = new dck(ffp2.fvt, null, SFPoint.ZERO, SFSize.llm, ffp.a((ffp)ffp2).ao, "");
        ffp2.c(this.cDl);
        this.bO = true;
    }

    public void dispose() {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        this.cDl.remove();
        this.cDh.remove();
        this.cDk.remove();
        this.cDi.remove();
        this.cDj.remove();
        this.bO = false;
    }

    public final void a(ffu ffu2, int n2, int n3, int n4, int[] nArray, int n5, int n6) {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        if (!s && !kax.Gm(n2)) {
            throw new AssertionError();
        }
        if (!eoq.f(ffu2, this.iVq)) {
            this.iVq = ffu2;
            CharSequence charSequence = hsj.bvJ().getName(this.iVq.aOz());
            if (hsj.bvJ().isDescendant(this.iVq.aOz(), lft.lbr)) {
                // empty if block
            }
            if (ffu2.aOC() != null && !ffu2.aOC().equals("")) {
                try {
                    charSequence = new StringBuffer();
                    long l2 = Long.valueOf(ffu2.aOC());
                    int n7 = (int)(l2 / 3600000L);
                    long l3 = l2 - (long)n7 * 3600000L;
                    int n8 = (int)(l3 / 60000L);
                    int n9 = (int)((l2 - (long)n8 * 60000L - (long)n7 * 3600000L) / 1000L);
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
                    ((StringBuffer)charSequence).append(":");
                    if (n9 < 10) {
                        ((StringBuffer)charSequence).append("0" + n9);
                    } else {
                        ((StringBuffer)charSequence).append(n9);
                    }
                    String string = ((StringBuffer)charSequence).toString();
                    this.cDi.D(ffu2.aOu().h() + " (" + string + ")");
                }
                catch (NumberFormatException numberFormatException) {
                    this.cDi.D(ffu2.aOu().h());
                }
            } else {
                this.cDi.D(ffu2.aOu().h());
            }
            this.cDj.D(ffu2.aOv().h());
            if (this.cDk != null) {
                this.cDk.remove();
            }
            float f2 = 64.0f;
            SFSize sFSize = new SFSize((int)f2, (int)f2);
            lzk lzk2 = ffp.a(this.bab, this.iVq, "gui/quest_tab/questtab_icon_");
            this.cDk = new att((hnf)this.bab.cM(), (String)null, SFPoint.ZERO, sFSize, lzk2);
            if (lzk2.ang.W > (int)f2) {
                float f3 = f2 / (float)lzk2.ang.W;
                float f4 = f2 / (float)lzk2.ang.H;
                this.cDk.d(f3, f4);
            }
            if (this instanceof asg) {
                this.cDk.b(lzk.lEn);
            }
            this.bab.c(this.cDk);
        }
        djv djv2 = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.bab.Ah() == ffu2) {
            djv2 = djv2.newShiftedBy(ffp.a((ffp)this.bab).aq);
        }
        this.b((SFColorRGBA)djv2);
        djv2 = new SFRectangle(n3, n4, n5, n6);
        this.a((SFRectangle)djv2);
        int n10 = 12;
        ((SFRectangle)djv2).X -= n10;
        ((SFRectangle)djv2).W += n10;
        this.cDh.j((SFRectangle)djv2);
        if (this instanceof maq) {
            n10 = 18;
            ((SFRectangle)djv2).X -= n10;
            ((SFRectangle)djv2).W += n10;
            this.cDh.j((SFRectangle)djv2);
            this.cDh.b(this.bab.getSelectedItem() == ffu2 ? ffp.a((ffp)this.bab).ap : agd.atB);
            ((SFRectangle)djv2).W = 0;
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                ((SFRectangle)djv2).X += 6;
                ((SFRectangle)djv2).Y += 10;
                ((SFRectangle)djv2).W = nArray[i2];
                this.a(i2, new SFRectangle((SFRectangle)djv2));
            }
            return;
        }
        this.cDh.b(ffu2.kS());
        ((SFRectangle)djv2).W = 0;
        for (int i3 = 0; i3 < nArray.length; ++i3) {
            ((SFRectangle)djv2).X += 140;
            ((SFRectangle)djv2).Y += 5;
            ((SFRectangle)djv2).W = nArray[i3];
            this.a(i3, new SFRectangle((SFRectangle)djv2));
        }
    }

    protected final void b(SFColorRGBA sFColorRGBA) {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        this.cDh.b(sFColorRGBA);
        this.cDk.b(sFColorRGBA);
        this.cDi.b(sFColorRGBA);
        this.cDj.b(sFColorRGBA);
    }

    protected void a(SFRectangle sFRectangle) {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        if (!s && !kax.bz(sFRectangle)) {
            throw new AssertionError();
        }
    }

    protected abstract void a(int var1, SFRectangle var2);

    static {
        s = !ffp.class.desiredAssertionStatus();
    }
}

