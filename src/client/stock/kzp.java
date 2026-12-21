// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.framework.colors.SFColorFactory;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

class kzp {
    private boolean baxm;
    private final int baxn;
    private final kvo baxo;
    private final SFComponentText baxp;
    private final SFComponentText baxq = null;
    private final SFComponentText baxr;
    private kvo baxs;
    private hry baxt;
    private hsc baxu;
    private final ndk baxv = new kzq(this);
    final /* synthetic */ kzo baxw;

    public kzp(kzo kzo2, int n) {
        this.baxw = kzo2;
        this.baxn = n;
        this.baxo = new kvo(kzo2.axfv, null, SFPoint.ZERO, SFSize.btwg, kzo2.baxj.baye);
        kzo2.aal(this.baxo);
        this.baxp = new SFComponentText(kzo2.anzq, null, SFPoint.ZERO, SFSize.btwg, kzo2.anzq.awtt, "");
        kzo2.aal(this.baxp);
        this.baxr = new SFComponentText(kzo2.anzq, null, SFPoint.ZERO, SFSize.btwg, kzo2.anzq.awub, "");
        kzo2.aal(this.baxr);
        this.baxm = true;
    }

    public void dispose() {
        if (this.baxu != null) {
            this.bgk(false);
            this.baxu = null;
        }
        this.baxp.ous();
        if (this.baxq != null) {
            this.baxq.ous();
        }
        this.baxr.ous();
        this.baxs.ous();
        this.baxo.ous();
        this.baxm = false;
    }

    private void bgk(boolean bl) {
        this.baxu.mih().aaa(bl, this.baxv);
    }

    public final void aaa(hrv hrv2, int n, int n2, int n3, int[] nArray, int n4, int n5) {
        Object object;
        if (!nle.aaj(hrv2, this.baxt)) {
            if (this.baxu != null) {
                this.bgk(false);
            }
            this.baxt = (hry)hrv2.aobs;
            this.baxu = (hsc)hrv2;
            this.bgk(true);
            object = SFGamelogicInfo.sby().dxj(this.baxu.aobs.Type);
            String string = SFResourceConstants.brt(((ngx)object).getType());
            if (string == null) {
                string = "";
            }
            this.baxp.bdx(string);
            if (this.baxq != null) {
                String string2 = ((ngx)object).getDescription();
                if (string2 == null) {
                    string2 = "";
                }
                this.baxq.bdx(string2);
            }
            if (this.baxt.mjc()) {
                this.baxr.bdx("x " + this.baxu.mjz());
            } else {
                this.baxr.bdx("");
            }
            if (this.baxs != null) {
                this.baxs.ous();
            }
            float f = 32.0f;
            SFSize sFSize = new SFSize((int)f, (int)f);
            this.baxs = new kvo((kbr)this.baxw.anzq, null, SFPoint.ZERO, sFSize, this.baxt.fja());
            if (this.baxt.fja().btxx.W > (int)f) {
                float f2 = f / (float)this.baxt.fja().btxx.W;
                float f3 = f / (float)this.baxt.fja().btxx.H;
                this.baxs.abi(f2, f3);
            }
            this.baxw.aal(this.baxs);
        }
        object = new SFRectangle(n2, n3, n4, n5);
        ((SFRectangle)object).Y -= 2;
        this.baxo.aai((SFRectangle)object);
        boolean bl = false;
        if (this.baxw.prk() != null && this.baxw.prk() == hrv2) {
            bl = true;
        }
        this.baxo.abw(bl ? sjj.cwck : SFColorRGBA.BLACK);
        ((SFRectangle)object).W = 0;
        for (int i = 0; i < nArray.length; ++i) {
            ((SFRectangle)object).X += ((SFRectangle)object).W + 16;
            ((SFRectangle)object).Y += 0;
            ((SFRectangle)object).W = nArray[i];
            this.aaa(i, new SFRectangle((SFRectangle)object));
        }
    }

    public void lzu() {
        if (this.baxo.ovv().contains(this.baxw.ovk())) {
            LinkedList linkedList = new LinkedList();
            this.baxw.anzq.aaa(this.baxu, this.baxt, linkedList);
            this.baxw.anzq.aaa(this.baxt.fja(), linkedList);
        }
    }

    public void lxy() {
    }

    private final void abz(SFColorRGBA sFColorRGBA) {
        this.baxo.abw(sFColorRGBA);
        this.baxs.abw(sFColorRGBA);
        this.baxp.abw(sFColorRGBA);
        this.baxr.abw(sFColorRGBA);
    }

    private void aaa(int n, SFRectangle sFRectangle) {
        int n2 = (sFRectangle.H - this.baxs.ovu()) / 2;
        sFRectangle.Y += n2;
        sFRectangle.H -= n2 * 2;
        sFRectangle.X += n2;
        sFRectangle.W -= n2;
        switch (n) {
            case 0: {
                SFColor sFColor;
                agi agi2;
                if (SFGamelogicInfo.sby().adz(this.baxu.aobs.Type, SFResourceConstants.ulc) && (agi2 = this.baxu.adl(12560)) != null && (sFColor = SFColorFactory.bcw(agi2.aqc())) != null) {
                    this.baxs.abw(new SFColorRGBA(sFColor.getColorObject()));
                }
                this.baxs.abk(sFRectangle.getLocation());
                this.baxs.aak(new SFSize(32, 32));
                int n3 = this.baxs.ovt() + n2;
                sFRectangle.X += n3;
                sFRectangle.Y += 8;
                sFRectangle.W -= n3;
                this.baxp.aai(sFRectangle);
                this.baxw.aal(this.baxp);
                sFRectangle.W = 350;
                if (this.baxq != null) {
                    this.baxq.aai(sFRectangle);
                }
                sFRectangle.W = 100;
                sFRectangle.X = 300;
                this.baxr.aai(sFRectangle);
                break;
            }
        }
    }

    public void aao(SFSize sFSize) {
        int n = this.baxw.ovj().ovt();
        this.baxo.ddw(n);
        if (this.baxq != null) {
            int n2 = this.baxq.ovn() + this.baxq.ovt() + 150;
            this.baxq.bew(n <= n2);
        }
    }
}

