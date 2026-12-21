// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jwp
extends hpd {
    private final ndk awbt = new jwq(this);
    private final ndk awbu = new jwr(this);
    private final ndk awbv = new jws(this);
    private final ndk awbw = new jwt(this);
    private final ndk awbx = new jwu(this);
    private final ndk awby = new jwv(this);
    private final ndk awbz = new jww(this);
    private final ndk awca = new jwx(this);
    private final ndk awcb = new jwy(this);
    private final ndk cvzp = new qxn(this);
    private final ndk cvzq = new six(this);
    private final ndk cicv = new siy(this);
    private final ndk awcc = new hpi(this);

    public jwp(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "OPTIONS", 286, lll.bdcz);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        ArrayList<isl> arrayList = new ArrayList<isl>();
        arrayList.add(new isl(this.awbt, nfb.bqnc, new nkh(64, 64, "gui/icons/menu/gm_help.dds", true, true)));
        arrayList.add(new isl(this.awbu, nfb.bqnd, new nkh(64, 64, "gui/icons/menu/input_options.dds", true, true)));
        arrayList.add(new isl(this.awbv, nfb.bqne, new nkh(64, 64, "gui/icons/menu/input_bindings.dds", true, true)));
        arrayList.add(new isl(this.awbw, nfb.bqnf, new nkh(64, 64, "gui/icons/menu/video_options.dds", true, true)));
        arrayList.add(new isl(this.awbx, nfb.bqng, new nkh(64, 64, "gui/icons/menu/audio_options.dds", true, true)));
        arrayList.add(new isl(this.awby, nfb.bqnh, new nkh(64, 64, "gui/icons/menu/gui_options.dds", true, true)));
        arrayList.add(new isl(this.awbz, nfb.bqnk, new nkh(64, 64, "gui/icons/menu/chat_options.dds", true, true)));
        arrayList.add(new isl(this.cvzq, nfb.cxjq, new nkh(64, 64, "gui/icons/menu/crosshair.dds", true, true)));
        arrayList.add(new isl(this.awcb, nfb.bqnj, new nkh(64, 64, "gui/icons/menu/tutorial.dds", true, true)));
        arrayList.add(new isl(this.cvzp, nfb.cxjp, new nkh(64, 64, "gui/icons/menu/arrange_hud.dds", true, true)));
        arrayList.add(new isl(this.cicv, nfb.ciek, new nkh(64, 64, "gui/icons/menu/save_settings.dds", true, true)));
        arrayList.add(new isl(this.awcc, nfb.bqli, new nkh(64, 64, "gui/icons/menu/close.dds", true, true)));
        isj isj2 = new isj(this.amlx, null, SFPoint.ZERO, this.amlx.anou, this.amlx.annr.angl, arrayList, this.awcc);
        isj2.bzl(true);
        SFSize sFSize = hvf2.aorp.axdw.axud.piq();
        SFSize sFSize2 = isj2.ovl().aau(sFSize);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angk, sFSize2);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize2, hvf2, new hvc(nfb.bqte), new ked(new SFSize(Math.round((float)isj2.ovt() * 0.75f), Math.round((float)isj2.ovu() * 0.75f)).aau(sFSize), new SFSize(Math.round((float)isj2.ovt() * 2.5f), Math.round((float)isj2.ovu() * 2.5f)).aau(sFSize)), new kec(this.awcc), new hvd(true), new hva(this.cxe(256)));
        hus2.aaz(isj2);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers$EVENT.OPTIONS.triggerEvent();
    }

    static /* synthetic */ SFGuiDarkfall aaa(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aac(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aad(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aae(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aaf(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aag(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aah(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aai(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aaj(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aak(jwp jwp2) {
        return jwp2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aal(jwp jwp2) {
        return jwp2.amlx;
    }
}

