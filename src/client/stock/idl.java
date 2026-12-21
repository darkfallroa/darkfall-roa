// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class idl
extends kpb {
    private static final SFPoint apsk = new SFPoint(16, 16);
    private static final SFSize apsl = new SFSize(64, 28);
    private static final SFSize apsm = new SFSize(10, 10);
    final ndk apsn;
    private final ldj apso;
    private final lfp apsp;
    private final lfp apsq;
    private final lfp apsr;
    private final List apss = new ArrayList();
    private final ndn apst = new idm(this);
    private final ndk apsu = new idn(this);
    private final ndk apsv = new ido(this);
    private final ndk apsw = new idp(this);
    private final ndk apsx = new idq(this);
    private final ndk apsy = new idr(this);
    private boolean Initialized;

    public idl(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axat);
        this.apso = new ldj(sFGuiDarkfall, null, apsk, SFSize.btwg, sFGuiDarkfall.axdc, this.apss);
        this.aal(this.apso);
        this.apsp = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, apsl, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brdu.fjh());
        this.apsp.pti().aaa(true, this.apsu);
        this.aal(this.apsp);
        this.apsq = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, apsl, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brdv.fjh());
        this.apsq.pti().aaa(true, this.apsv);
        this.aal(this.apsq);
        this.apsr = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, apsl, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brdw.fjh());
        this.apsr.pti().aaa(true, this.apsw);
        this.aal(this.apsr);
        this.apsn = ndk2;
        this.map();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        super.lyq();
        jzy jzy2 = this.apso.puo().otx();
        if (jzy2 != null) {
            if (this.axfv.paf()) {
                this.aaa(SFCityBuildingOperationType.Build);
            } else {
                ids ids2 = (ids)jzy2;
                this.mxj().aogm.aac(ids2.apth);
            }
        }
    }

    @Override
    protected void lzv() {
        assert (this.Initialized);
        this.map();
        super.lzv();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mag();
    }

    private void map() {
        List list = this.mxi().mfz().aogm.ofx();
        this.apss.clear();
        for (hkh hkh2 : list) {
            this.apss.add(new ids(this.mxi(), hkh2));
        }
        if (this.Initialized) {
            this.apso.puo().imx();
        }
        ids ids2 = (ids)this.apso.puo().otx();
        assert (ids2 == null || this.apss.contains(ids2));
        this.apsq.bga(ids2 == null || !ids2.apth.almp.contains((Object)SFCityBuildingOperationType.Build));
        this.apsr.bga(ids2 == null || !ids2.apth.almp.contains((Object)SFCityBuildingOperationType.Upgrade));
        this.mag();
    }

    private void mag() {
        SFSize sFSize = this.ovl();
        int n = Math.max(0, sFSize.H - idl.apsk.X * 2 - idl.apsm.H - idl.apsl.H);
        int n2 = Math.max(0, sFSize.W - idl.apsk.Y * 2);
        this.apso.ahm(n2, n);
        int n3 = sFSize.W - idl.apsk.X - idl.apsl.W;
        int n4 = sFSize.H - idl.apsk.Y - idl.apsl.H;
        this.apsr.ahl(n3, n4);
        this.apsq.ahl(n3 -= idl.apsl.W + idl.apsm.W, n4);
        this.apsp.ahl(idl.apsk.X, n4);
    }

    protected final SFGuiDarkfall mxi() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall mxj() {
        return this.mxi().mfz();
    }

    void aaa(SFCityBuildingOperationType sFCityBuildingOperationType) {
        jzy jzy2 = this.apso.puo().otx();
        if (jzy2 == null) {
            return;
        }
        ids ids2 = (ids)jzy2;
        hkh hkh2 = ids2.apth;
        this.mxj().aogm.aaa(hkh2, sFCityBuildingOperationType);
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.apst, 27, SFKeyModifier.SetOfNone);
        this.apso.puo().otw().aaa(bl, this.apsx);
        this.mxj().aogm.oft().aaa(bl, this.apsy);
    }
}

