// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class gnf
extends ggb
implements bba,
gwr,
hnr {
    private final SFGUID hut;
    private final boolean cNQ;
    private hw eAF;
    private final bcs aK;
    private iaq huu;
    private gki huv;
    private bua huw;
    private bua hux;
    private bua huy;
    private dck huz;
    private hxm huA;
    private hjk huB;
    private hdz huC;
    private Map huD;
    private Map huE;
    private Map huF = kvs.cgJ();
    private Map huG = kvs.cgJ();
    private hcz huH = new gaf(this);
    private hcz huI = new gah(this);
    private hcz huJ = new gao(this);
    private hcz huK = new gap(this);
    public static final int huL = 40;
    public static final int huM = 10;

    public gnf(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID, boolean bl2) {
        super(bcs2, string, sFPoint, sFSize, bcs2.kEy);
        this.aK = bcs2;
        this.hut = sFGUID;
        this.cNQ = bl2;
        this.eAF = new hw(this);
        SFRectangle sFRectangle = this.bgo();
        this.huu = new iaq(this.aK, sFRectangle.getLocation(), sFRectangle.getSize(), this.cNQ, this);
        this.c(this.huu);
        sFRectangle = this.bgp();
        this.huv = new gki(this.aK, sFRectangle.getLocation(), sFRectangle.getSize(), this.cNQ, this);
        this.c(this.huv);
        if (!this.cNQ) {
            this.huw = new bua(this.aK, "Button Buy", SFPoint.ZERO, SFSize.llm, SFControlButton$Mode.Click, this.aK.kDZ, "Buy");
            this.c(this.huw);
            this.hux = new bua(this.aK, "Button Cancel", SFPoint.ZERO, SFSize.llm, SFControlButton$Mode.Click, this.aK.kDZ, "Buy from bank");
            this.c(this.hux);
            this.huw.eB().a(true, this.huH);
            this.hux.eB().a(true, this.huI);
        } else {
            this.huy = new bua(this.aK, "Button Withdraw Gold", SFPoint.ZERO, SFSize.llm, SFControlButton$Mode.Click, this.aK.kDZ, "Withdraw gold");
            this.c(this.huy);
            this.huy.eB().a(true, this.huJ);
        }
        this.huz = new dck(bcs2, "Summary", SFPoint.ZERO, SFSize.llm, this.aK.kDo, "");
        this.c(this.huz);
        this.Ck();
        if (this.cNQ) {
            this.huC = new hdz(this.aK.cvq, true);
            this.huC.bpa().a(true, this.huK);
            this.huC.aM(0.5);
            this.huD = kvs.cgz();
            this.huE = kvs.cgz();
        }
    }

    private SFRectangle bgo() {
        SFSize sFSize = iaq.cNR.ang;
        return new SFRectangle(0, 0, sFSize.W + this.aK.kEk.esS.ang.W, sFSize.H);
    }

    private SFRectangle bgp() {
        SFSize sFSize = gki.cNR.ang;
        SFRectangle sFRectangle = this.bgo();
        return new SFRectangle(0, sFRectangle.getY2(), sFRectangle.W, sFSize.H);
    }

    private SFRectangle bgq() {
        SFRectangle sFRectangle = this.bgp();
        return new SFRectangle(0, sFRectangle.getY2(), sFRectangle.W, this.getHeight() - sFRectangle.getY2());
    }

    private SFRectangle bgr() {
        SFRectangle sFRectangle = this.bgq();
        int n2 = 5;
        int n3 = 120;
        int n4 = sFRectangle.H - 2 * n2;
        int n5 = this.getWidth() - n3 - 5;
        return new SFRectangle(n5, sFRectangle.Y + n2, n3, n4);
    }

    private SFRectangle bgs() {
        SFRectangle sFRectangle = this.bgr();
        int n2 = sFRectangle.Y;
        int n3 = 100;
        int n4 = sFRectangle.H;
        int n5 = sFRectangle.X - n3 - 5;
        return new SFRectangle(n5, n2, n3, n4);
    }

    private void Ck() {
        this.huu.j(this.bgo());
        this.huv.j(this.bgp());
        if (this.hux != null) {
            this.hux.j(this.bgr());
        }
        if (this.huw != null) {
            this.huw.j(this.bgs());
        }
        if (this.huy != null) {
            this.huy.j(this.bgr());
        }
        if (this.cNQ) {
            SFRectangle sFRectangle = this.bgq();
            SFRectangle sFRectangle2 = this.bgr();
            sFRectangle.W = sFRectangle2.X - sFRectangle.X;
            this.huz.f(sFRectangle.X + 5, sFRectangle.Y + 2, sFRectangle.W - 10, sFRectangle.H - 4);
        } else {
            SFRectangle sFRectangle = this.bgq();
            SFRectangle sFRectangle3 = this.bgs();
            sFRectangle.W = sFRectangle3.X - sFRectangle.X;
            this.huz.f(sFRectangle.X + 5, sFRectangle.Y + 2, sFRectangle.W - 10, sFRectangle.H - 4);
        }
    }

    @Override
    protected boolean ar(int n2) {
        SFRectangle sFRectangle;
        if (super.ar(n2)) {
            return true;
        }
        SFPoint sFPoint = this.fvt.aFW();
        SFRectangle sFRectangle2 = this.huu.i(new SFRectangle(SFPoint.ZERO, this.huu.getSize()));
        if (sFRectangle2.contains(sFPoint)) {
            this.huu.ar(n2);
            return true;
        }
        if (this.huv != null && (sFRectangle = this.huv.i(new SFRectangle(SFPoint.ZERO, this.huv.getSize()))).contains(sFPoint)) {
            this.huv.ar(n2);
            return true;
        }
        return false;
    }

    @Override
    public void cL() {
        super.cL();
        this.Ck();
    }

    @Override
    public void A() {
        super.A();
        this.eAF.fA();
        fda fda2 = (hls)this.eAF.getMessageDelegator().a(11798, this.eAF.getGUID(), this.hut);
        fda2.ioR = true;
        this.eAF.getMessageDelegator().w(fda2);
        fda2 = (gbu)this.eAF.getMessageDelegator().a(11796, this.eAF.getGUID(), this.hut);
        ((gbu)fda2).bvf = 5;
        if (this.cNQ) {
            ((gbu)fda2).bvf |= 0xA;
        }
        this.eAF.getMessageDelegator().w(fda2);
    }

    @Override
    public void B() {
        if (this.cNQ) {
            this.huC.stop();
            this.huC.bpa().a(false, this.huK);
            this.huC = null;
            this.bgy();
        }
        if (this.huw != null) {
            this.huw.eB().a(false, this.huH);
        }
        if (this.hux != null) {
            this.hux.eB().a(false, this.huI);
        }
        hls hls2 = (hls)this.eAF.getMessageDelegator().a(11798, this.eAF.getGUID(), this.hut);
        hls2.ioR = false;
        this.eAF.getMessageDelegator().w(hls2);
        this.eAF.fB();
        super.B();
    }

    private jyq hY(SFGUID sFGUID) {
        jyq jyq2;
        if (sFGUID == null) {
            return null;
        }
        if (this.huA != null && (jyq2 = this.huA.fo(sFGUID)) != null) {
            return jyq2;
        }
        return null;
    }

    private void bgt() {
        if (this.cNQ) {
            if (this.huy == null) {
                return;
            }
            this.huy.pv(this.huB.bre() == 0);
        } else {
            if (this.huw == null && this.hux == null) {
                return;
            }
            boolean bl2 = false;
            for (int i2 = 0; i2 < 20; ++i2) {
                if (!this.huv.wp(i2)) continue;
                bl2 = true;
            }
            this.huw.pv(!bl2);
            this.hux.pv(!bl2);
        }
    }

    private long r(long l2) {
        long l3 = l2 / 10L;
        if (l2 % 10L != 0L) {
            ++l3;
        }
        return l3;
    }

    private void bgu() {
        if (this.cNQ) {
            String string;
            long l2 = 0L;
            long l3 = 0L;
            for (int i2 = 0; i2 < 10; ++i2) {
                for (int i3 = 0; i3 < 20; ++i3) {
                    ixa ixa2 = this.huB.c(new gzx(i2, i3));
                    if (ixa2 == null) continue;
                    int n2 = Math.max(0, ixa2.bLg());
                    if (ixa2.zu()) {
                        l2 += (long)ixa2.eo();
                        l3 += (long)(n2 * ixa2.eo());
                        continue;
                    }
                    ++l2;
                    l3 += (long)n2;
                }
            }
            if (l2 == 0L) {
                string = "No items for sale.";
            } else {
                string = "Items for sale: " + l2 + "\n";
                string = "Total price: " + this.r(l3);
            }
            if (this.huB.bre() > 0) {
                string = string + "\nThere's " + this.huB.bre() + " gold for you to withdraw";
            }
            this.huz.D(string);
        } else {
            String string;
            int n3 = this.huu.getSelectedIndex();
            long l4 = 0L;
            long l5 = 0L;
            if (n3 >= 0) {
                for (int i4 = 0; i4 < 20; ++i4) {
                    ixa ixa3;
                    if (!this.huv.wp(i4) || (ixa3 = this.huB.c(new gzx(n3, i4))) == null) continue;
                    l4 += (long)this.huv.wq(i4);
                    l5 += (long)(this.huv.wq(i4) * ixa3.bLg());
                }
            }
            if (l4 == 0L) {
                string = "No items selected";
            } else {
                long l6 = this.r(l5);
                long l7 = kfd.z(l6);
                string = "Items selected: " + l4 + "\n";
                string = string + "Total price: " + l6 + "\n";
                string = string + "Buy from bank price: " + (l6 + l7);
            }
            this.huz.D(string);
        }
    }

    private void kx(boolean bl2) {
        int n2 = this.huu.getSelectedIndex();
        int n3 = 0;
        if (n2 >= 0) {
            for (int i2 = 0; i2 < 20; ++i2) {
                if (!this.huv.wp(i2) || this.huv.wq(i2) <= 0) continue;
                ++n3;
            }
        }
        if (n3 == 0) {
            this.bgt();
            this.bgu();
            return;
        }
        epd epd2 = (epd)this.eAF.getMessageDelegator().a(11799, this.eAF.getGUID(), this.hut);
        epd2.fuF = bl2;
        epd2.fuG = new gzx[n3];
        epd2.fuH = new int[n3];
        epd2.aMt = new int[n3];
        epd2.ResourceTypes = new int[n3];
        int n4 = 0;
        for (int i3 = 0; i3 < 20; ++i3) {
            if (!this.huv.wp(i3) || this.huv.wq(i3) <= 0) continue;
            gzx gzx2 = new gzx(n2, i3);
            ixa ixa2 = this.huB.c(gzx2);
            if (ixa2 == null) {
                this.bgt();
                this.bgu();
                return;
            }
            epd2.fuG[n4] = gzx2;
            epd2.fuH[n4] = ixa2.bLg();
            epd2.aMt[n4] = this.huv.wq(i3);
            epd2.ResourceTypes[n4] = ixa2.br();
            ++n4;
        }
        if (n4 != n3) {
            return;
        }
        this.eAF.getMessageDelegator().d(epd2);
    }

    private void bgv() {
        this.kx(false);
    }

    private void bgw() {
        this.kx(true);
    }

    private void bgx() {
        eyw eyw2 = (eyw)this.eAF.getMessageDelegator().a(11801, this.eAF.getGUID(), this.hut);
        this.eAF.getMessageDelegator().w(eyw2);
    }

    private void z(int n2, String string) {
        if (!this.cNQ) {
            assert (false);
            return;
        }
        this.huD.put(n2, string);
    }

    private void a(gzx gzx2, int n2) {
        if (!this.cNQ) {
            assert (false);
            return;
        }
        this.huE.put(gzx2, n2);
    }

    private void bgy() {
        Integer n2;
        bru bru2;
        if (!this.cNQ) {
            assert (false);
            return;
        }
        if (!this.huE.isEmpty()) {
            for (Comparable comparable : this.huE.keySet()) {
                bru2 = (bru)this.eAF.getMessageDelegator().a(11792, this.eAF.getGUID(), this.hut);
                bru2.RV = 5;
                bru2.bkg = comparable;
                bru2.bkh = (Integer)this.huE.get(comparable);
                this.eAF.getMessageDelegator().w(bru2);
                n2 = (Integer)this.huF.get(comparable);
                if (n2 == null) {
                    n2 = 0;
                }
                this.huF.put(comparable, n2 + 1);
            }
            this.huE.clear();
        }
        if (!this.huD.isEmpty()) {
            for (Comparable comparable : this.huD.keySet()) {
                bru2 = (bru)this.eAF.getMessageDelegator().a(11792, this.eAF.getGUID(), this.hut);
                bru2.RV = 1;
                bru2.bkd = (Integer)comparable;
                bru2.bke = (String)this.huD.get(comparable);
                this.eAF.getMessageDelegator().w(bru2);
                n2 = (Integer)this.huG.get(bru2.bkd);
                if (n2 == null) {
                    n2 = 0;
                }
                this.huG.put(bru2.bkd, n2 + 1);
            }
            this.huD.clear();
        }
    }

    private void bgz() {
        this.bgy();
    }

    private void bgA() {
        this.huv.wn(0);
        this.huu.wn(10);
        for (int i2 = 0; i2 < 10; ++i2) {
            this.huu.E(i2, this.huB.zr(i2));
            this.huu.F(i2, this.cNQ || this.huB.zq(i2));
        }
        this.bgB();
    }

    private void bgB() {
        int n2 = this.huu.getSelectedIndex();
        this.huv.fv(0);
        if (n2 < 0) {
            this.huv.wn(0);
        } else {
            this.huv.wn(20);
            for (int i2 = 0; i2 < 20; ++i2) {
                ixa ixa2 = this.huB.c(new gzx(n2, i2));
                if (ixa2 == null) {
                    this.huv.wo(i2);
                } else {
                    this.huv.c(ixa2);
                }
                this.huv.x(i2, false);
            }
        }
        this.bgt();
        this.Ck();
        this.bgu();
    }

    private void A(int n2, String string) {
        this.huB.C(n2, string);
        if (!this.huG.containsKey(n2)) {
            this.huu.E(n2, string);
        }
    }

    private void w(String string, int n2) {
        this.huB.B(string, n2);
    }

    private void a(gzx gzx2, int n2, dsy[] dsyArray, int n3, int n4) {
        this.a(gzx2);
        ixa ixa2 = new ixa(n2, dsyArray, n3, gzx2, n4);
        this.huB.e(ixa2);
        this.huv.c(ixa2);
        this.bgu();
    }

    private void a(gzx gzx2) {
        this.huB.d(gzx2);
        if (this.cNQ) {
            this.huF.remove(gzx2);
            this.huE.remove(gzx2);
        }
        if (gzx2.aF == this.huu.getSelectedIndex()) {
            this.huv.wo(gzx2.hPH);
        }
        this.bgu();
    }

    private void a(gzx gzx2, int n2, int n3) {
        this.huB.b(gzx2, n2, n3);
        if (gzx2.aF == this.huu.getSelectedIndex()) {
            this.huv.bj(gzx2.hPH, n2);
        }
        if (!this.huF.containsKey(gzx2)) {
            this.huv.bi(gzx2.hPH, n3);
        }
        this.bgu();
    }

    private void a(fgu fgu2) {
        this.huB = new hjk();
        this.huB.b(fgu2);
        kof kof2 = this.eAF.getMessageDelegator().aKm().bkz().br(fgu2.gce);
        if (kof2 != null && kof2 instanceof hxm) {
            this.huA = (hxm)kof2;
        }
        this.bgA();
    }

    private void a(frj frj2) {
        switch (frj2.RV) {
            case 1: {
                this.A(frj2.bkd, frj2.bke);
                break;
            }
            case 2: {
                this.w(frj2.ResourceName, frj2.bkf);
                break;
            }
            case 3: {
                this.a(frj2.bkg, frj2.ResourceType, frj2.jZ, frj2.jW, frj2.bkh);
                break;
            }
            case 4: {
                this.a(frj2.bkg);
                break;
            }
            case 5: {
                this.a(frj2.bkg, frj2.jW, frj2.bkh);
            }
        }
    }

    private void a(bcz bcz2) {
        if (bcz2.Jp() == SFOwnedVendorError.OK) {
            this.huB.zs(0);
            this.bgt();
            this.bgu();
        }
    }

    private void a(evt evt2) {
        if (evt2.RV == 1) {
            Integer n2 = (Integer)this.huG.get(evt2.bkd);
            if (n2 == null) {
                dkh.c(5, "SFComponentInteractionOwnedVendor", "handleInteractionOwnedVendorUpdateResponseMessage(): Unexpected response for category " + evt2.bkd);
                return;
            }
            if (n2 > 1) {
                this.huG.put(evt2.bkd, n2 - 1);
                return;
            }
            this.huG.remove(evt2.bkd);
            if (!this.huB.zr(evt2.bkd).equals(evt2.bke)) {
                dkh.c(5, "SFComponentInteractionOwnedVendor", "handleInteractionOwnedVendorUpdateResponseMessage(): OVI CatName=" + this.huB.zr(evt2.bkd) + " Message.CatName=" + evt2.bke);
            }
            this.huu.E(evt2.bkd, this.huB.zr(evt2.bkd));
        } else if (evt2.RV != 2 && evt2.RV != 3 && evt2.RV != 4 && evt2.RV == 5) {
            Integer n3 = (Integer)this.huF.get(evt2.bkg);
            if (n3 == null) {
                dkh.c(5, "SFComponentInteractionOwnedVendor", "handleInteractionOwnedVendorUpdateResponseMessage(): Unexpected response for location " + evt2.bkg);
                return;
            }
            if (n3 > 1) {
                this.huF.put(evt2.bkg, n3 - 1);
                return;
            }
            this.huF.remove(evt2.bkg);
        }
    }

    @Override
    public boolean a(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean b(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11797: {
                this.a((fgu)sFMessageBase);
                return true;
            }
            case 11794: {
                this.a((frj)sFMessageBase);
                return true;
            }
            case 11793: {
                this.a((evt)sFMessageBase);
                return true;
            }
            case 11802: {
                this.a((bcz)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean a(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean a(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResponseBase sFResponseBase) {
        return false;
    }

    @Override
    public void B(int n2, String string) {
        if (string.equals(this.huB.zr(n2))) {
            return;
        }
        this.z(n2, string);
    }

    @Override
    public void wF(int n2) {
        this.bgB();
    }

    @Override
    public void b(ixa ixa2, int n2) {
        this.bgu();
        this.bgt();
    }

    @Override
    public void b(ixa ixa2, boolean bl2) {
        this.bgu();
        this.bgt();
    }

    @Override
    public void d(ixa ixa2, int n2) {
        bru bru2 = (bru)this.eAF.getMessageDelegator().a(11792, this.eAF.getGUID(), this.hut);
        bru2.RV = 2;
        bru2.ResourceName = ixa2.getResourceName();
        bru2.bkf = n2;
        this.eAF.getMessageDelegator().w(bru2);
        this.w(ixa2.getResourceName(), n2);
    }

    @Override
    public void a(ixa ixa2) {
        bru bru2 = (bru)this.eAF.getMessageDelegator().a(11792, this.eAF.getGUID(), this.hut);
        bru2.RV = 4;
        bru2.bkg = ixa2.bLf();
        this.eAF.getMessageDelegator().w(bru2);
    }

    @Override
    public void l(int n2, SFGUID sFGUID) {
        bru bru2 = (bru)this.eAF.getMessageDelegator().a(11792, this.eAF.getGUID(), this.hut);
        bru2.RV = 3;
        bru2.bkg = new gzx(this.huu.getSelectedIndex(), n2);
        bru2.Mb = sFGUID;
        jyq jyq2 = this.hY(sFGUID);
        if (jyq2 != null && jyq2 instanceof buk) {
            String string = ((buk)jyq2).getResourceName();
            bru2.bkh = this.huB.lN(string);
        } else {
            bru2.bkh = 0;
        }
        this.eAF.getMessageDelegator().w(bru2);
    }

    @Override
    public void c(ixa ixa2, int n2) {
        this.a(ixa2.bLf(), n2);
    }

    @Override
    public void d(ixa ixa2) {
    }

    static /* synthetic */ void a(gnf gnf2) {
        gnf2.bgv();
    }

    static /* synthetic */ void b(gnf gnf2) {
        gnf2.bgw();
    }

    static /* synthetic */ void c(gnf gnf2) {
        gnf2.bgx();
    }

    static /* synthetic */ void d(gnf gnf2) {
        gnf2.bgz();
    }
}

