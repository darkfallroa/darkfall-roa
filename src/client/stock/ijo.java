// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ijo
extends kpb {
    private final SFGUID aqnc;
    private final kvo aqnd;
    private final kvo aqne;
    private final kuh aqnf;
    private final kuh aqng;
    private final SFComponentText aqnh;
    private final SFComponentText aqni;
    private final lfp aqnj;
    private final lfp aqnk;
    private final SFSize aqnl = new SFSize(200, 8);
    private final int aqnm = 9;
    public boolean aqnn = true;
    private final ndk aqno = new ijp(this);
    private final ndk aqnp = new ijq(this);
    private final ndk aqnq = new ijr(this);
    private final ndf aqnr = new ijs(this);
    private boolean Initialized;
    private final lev aqns;
    private List aqnt = ner.rzj();
    Map aqnu;
    private List aqnv = ner.rzj();
    private ijw aqnw;
    private ijw aqnx;

    private static kpe aaa(SFGuiDarkfall sFGuiDarkfall) {
        return new kpe(sFGuiDarkfall.anqw, SFPoint.ZERO, SFPoint.ZERO, SFSize.btwg);
    }

    public ijo(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, ijo.aaa(sFGuiDarkfall));
        assert (sFGUID != null);
        this.aqnc = sFGUID;
        int n = sFSize.W - 2;
        kuh kuh2 = new kuh(sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(n, 495), sFGuiDarkfall.axar);
        this.aal(kuh2);
        this.aqnd = new kvo(this.axfv, null, new SFPoint(0, 0), null, sFGuiDarkfall.annr.amob);
        this.aal(this.aqnd);
        int n2 = 100;
        this.aqns = new lev(this.axfv, null, new SFPoint(0, n2), SFSize.btwg, sFGuiDarkfall.axaf);
        this.aqnf = new kpb((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(n - 20, 480), sFGuiDarkfall.axat);
        n2 = 492;
        this.aqns.pvk().ouf().aaa(this.aqnf);
        this.aal(this.aqns);
        this.aar(this.aqns);
        ltk ltk2 = new ltk();
        int n3 = -1;
        try {
            n3 = SFClientStateInfo.kaj().axs();
            if (n3 < 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "SFComponentInteractionBarber() : Char Type is invalid.");
                assert (false);
            }
            String string2 = SFGamelogicInfo.sby().dww(n3);
            this.aqnt = ltk2.bhk(string2);
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        int n4 = 8;
        int n5 = 8;
        int n6 = 42;
        int n7 = 140;
        int n8 = 32;
        int n9 = 0;
        assert (n3 != -1);
        n9 = SFDarkfallConstants.aar(n3);
        Object object = SFDarkfallConstants.amj[n9];
        Object object22 = hii.aldx[n9];
        this.aqnw = new ijw(this, 3, SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR);
        this.aaa(n4, n5, n7 + 30, n8, nfb.brye.fjh(), this.aqnw, (String)object, (nkh)object22);
        object = SFDarkfallConstants.ami[n9];
        object22 = hii.aldw[n9];
        this.aqnx = new ijw(this, 4, SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR);
        this.aaa(n4, n5 += n6, n7, n8, nfb.bryf.fjh(), this.aqnx, (String)object, (nkh)object22);
        n5 += n6;
        for (Object object22 : this.aqnt) {
            Object object3 = new SFPoint(n4, n5);
            Object object4 = new kvo(this.axfv, "", (SFPoint)object3, null, this.nay().annr.amoa);
            this.aqnf.aal((SFComponent)object4);
            object3 = new SFSize(180, 50);
            object4 = new SFPoint(n4 + 10, n5 + 9);
            Object object5 = new SFComponentText(this.axfv, "", (SFPoint)object4, (SFSize)object3, this.nay().awub, ((nft)object22).bszu);
            this.aqnf.aal((SFComponent)object5);
            object3 = null;
            float f = 0.0f;
            if (((nft)object22).arxk >= 0 && ((nft)object22).arxk < ((nft)object22).bszt.length && (object5 = (njb)SFGamelogicInfo.sby().brf(((nft)object22).bszt[((nft)object22).arxk])) != null) {
                f = this.aae((njb)object5);
            }
            object5 = new nlv(f);
            SFSize sFSize2 = new SFSize(180, 50);
            SFPoint sFPoint2 = new SFPoint(n4 + 375, n5 + 9);
            object3 = new SFComponentText(this.axfv, "", sFPoint2, sFSize2, this.nay().awub, ((nlg)object5).fjh());
            this.aqnf.aal((SFComponent)object3);
            object4 = new ijv(this, (nft)object22, true, (SFComponentText)object3);
            object5 = new ijv(this, (nft)object22, false, (SFComponentText)object3);
            int n10 = ((nft)object22).bszt.length;
            int n11 = ((nft)object22).arxk;
            SFRectangle sFRectangle = new SFRectangle(n4 + this.aqnl.W, n5 + this.aqnl.H, n7, n8);
            hhz hhz2 = new hhz(this.nay(), sFRectangle, (ndk)object5, (ndk)object4, this.aft(n11, n10), false);
            ((ijv)object4).aaa(hhz2);
            ((ijv)object5).aaa(hhz2);
            hhz2.cwm(n11);
            hhz2.cwn(n10);
            this.aqnf.aal(hhz2);
            this.aqnv.add(object4);
            ijt ijt2 = new ijt(this, (ijv)object4);
            SFPoint sFPoint3 = new SFPoint(n4 + 155, n5 + 10);
            lft lft2 = new lft(this.axfv, null, sFPoint3, this.nay().annr.amoc.btyc, SFControlButton$Mode.Click, this.nay().awyr, this.nay().annr.amoc);
            lft2.pti().aaa(true, ijt2);
            this.aqnf.aal(lft2);
            ((ijv)object4).aqoj = lft2;
            ((ijv)object5).aqoj = lft2;
            n5 += n6;
        }
        this.aqne = new kvo(this.axfv, null, new SFPoint(0, n2), new SFSize(n, 4), sFGuiDarkfall.annr.amrg);
        this.aal(this.aqne);
        this.aqng = new kuh(this.axfv, null, new SFPoint(0, n2 += this.aqne.ovl().H), new SFSize(n, 40), sFGuiDarkfall.axar);
        this.aal(this.aqng);
        this.aqnh = new SFComponentText(this.axfv, null, new SFPoint(10, 10), new SFSize(148, 32), sFGuiDarkfall.awub, nfb.bqms.fjh());
        this.aqng.aal(this.aqnh);
        this.aqni = new SFComponentText(this.axfv, null, new SFPoint(140, 2), new SFSize(66, 32), sFGuiDarkfall.awwc, nfb.bqlm.fjh());
        this.aqng.aal(this.aqni);
        this.aqnj = new lfp(this.axfv, null, new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqmx.fjh());
        this.aqnj.pti().aaa(true, this.aqno);
        this.aqng.aal(this.aqnj);
        this.aqnk = new lfp(this.axfv, null, new SFPoint(258, 4), new SFSize(64, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqmy.fjh());
        this.aqnk.pti().aaa(true, this.aqnp);
        this.aqng.aal(this.aqnk);
    }

    float aae(njb njb2) {
        float f = 0.0f;
        f = njb2.sjg() == 0.0f ? 150.0f : njb2.sjg();
        return f;
    }

    private void aaa(int n, int n2, int n3, int n4, String string, ijw ijw2, String string2, nkh nkh2) {
        Object object = new SFPoint(n, n2);
        Object object2 = new kvo(this.axfv, "", (SFPoint)object, null, this.nay().annr.amoa);
        this.aqnf.aal((SFComponent)object2);
        object = new SFSize(180, 50);
        object2 = new SFPoint(n + 10, n2 + 9);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, "", (SFPoint)object2, (SFSize)object, this.nay().awub, string);
        this.aqnf.aal(sFComponentText);
        object = new ldz(new ldx(this.nay().awym, SFDimension.HORIZONTAL, this.nay().awtk.awjp, nkh2, this.nay().awtk.awjr, SFColorRGBA.COLORSHIFT_NEUTRAL, this.nay().awtk.awjt, this.nay().awtk.awju), jzh.bcr(string2));
        object2 = new ldy(this.axfv, "", new SFPoint(n + this.aqnl.W, n2), new SFSize(144, 42), (ldz)object, new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f), ijw2);
        ijw2.aaa((ldy)object2);
        this.aqnf.aal((SFComponent)object2);
        float f = 150.0f;
        Object object3 = new nlv(f);
        Object object4 = new SFSize(180, 50);
        SFPoint sFPoint = new SFPoint(n + 375, n2 + 9);
        SFComponentText sFComponentText2 = new SFComponentText(this.axfv, "", sFPoint, (SFSize)object4, this.nay().awub, ((nlg)object3).fjh());
        this.aqnf.aal(sFComponentText2);
        ijw2.aqon = sFComponentText2;
        iju iju2 = new iju(this, ijw2);
        object3 = new SFPoint(n + 155, n2 + 10);
        object4 = new lft(this.axfv, null, (SFPoint)object3, this.nay().annr.amoc.btyc, SFControlButton$Mode.Click, this.nay().awyr, this.nay().annr.amoc);
        ((SFControlButton)object4).pti().aaa(true, iju2);
        this.aqnf.aal((SFComponent)object4);
        ijw2.aqoj = object4;
    }

    String aft(int n, int n2) {
        String string = n + 1 + " " + nfa.bqdc.fjh() + " " + n2;
        return string;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.nbc();
        int n = this.ovu() - 140;
        this.aqns.ahm(this.ovt(), n);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    public boolean cww(int n) {
        boolean bl = this.aqns.ddz(n);
        return true;
    }

    protected final SFGuiDarkfall nay() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall naz() {
        return this.nay().mfz();
    }

    private float nba() {
        float f = 0.0f;
        for (nft nft2 : this.aqnt) {
            njb njb2;
            float f2;
            if (nft2.arxk == -1) continue;
            String string = nft2.bszt[nft2.arxk];
            if (string.length() == 0 && nft2.arxk != this.aaa(nft2)) {
                f += 150.0f;
                continue;
            }
            ngx ngx2 = SFGamelogicInfo.sby().brf(string);
            if (ngx2 == null || !(ngx2 instanceof njb) || (f2 = this.aae(njb2 = (njb)ngx2)) == 0.0f) continue;
            if (f2 < 0.0f) {
                nhv.aav(5, this.getClass().getSimpleName(), "calculateTotal() : BaseCost is below zero: " + f2);
                continue;
            }
            if (nft2.arxk == this.aaa(nft2)) {
                f2 = 0.0f;
            }
            f += f2;
        }
        if (this.aqnw.nbh() && this.aqnw.alfd != null && this.aqnu.get((Object)SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) != null) {
            f += 150.0f;
        }
        if (this.aqnx.nbh() && this.aqnx.alfd != null && this.aqnu.get((Object)SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) != null) {
            f += 150.0f;
        }
        return f;
    }

    void nbb() {
        Object object;
        int n;
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (nft nft2 : this.aqnt) {
            cpf cpf2;
            SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes;
            if (nft2.arxk == -1) continue;
            String string = nft2.bszt[nft2.arxk];
            n = SFGamelogicInfo.sby().arm(string);
            if (n == -1 && !string.equals("")) continue;
            if (string.equals("")) {
                string = nft2.bszt[1];
                n = SFGamelogicInfo.sby().arm(string);
                sFPaperdollConstants$LayerTypes = this.getLayerType(n);
                cpf2 = (cpf)this.aqnu.get((Object)sFPaperdollConstants$LayerTypes);
                if (sFPaperdollConstants$LayerTypes == null || cpf2 == null) continue;
                arrayList.add(sFPaperdollConstants$LayerTypes.ordinal());
                arrayList2.add(nft2.arxk);
                continue;
            }
            sFPaperdollConstants$LayerTypes = this.getLayerType(n);
            cpf2 = (cpf)this.aqnu.get((Object)sFPaperdollConstants$LayerTypes);
            if (cpf2 != null && cpf2.ResourceType == n) continue;
            arrayList.add(sFPaperdollConstants$LayerTypes.ordinal());
            arrayList2.add(nft2.arxk);
        }
        if (this.aqnw.nbh() && this.aqnw.alfd != null && this.aqnu.get((Object)SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) != null) {
            object = (cpe)this.aqnu.get((Object)SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR);
            if (!this.aqnw.alfd.pvg().equals(((cpe)object).Color)) {
                arrayList.add(SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR.ordinal());
                arrayList2.add(new Integer((int)this.aqnw.alfd.puv()));
            }
        }
        if (this.aqnx.nbh() && this.aqnx.alfd != null && this.aqnu.get((Object)SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) != null) {
            object = (cpe)this.aqnu.get((Object)SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR);
            if (!this.aqnx.alfd.pvg().equals(((cpe)object).Color)) {
                arrayList.add(SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR.ordinal());
                arrayList2.add(new Integer((int)this.aqnx.alfd.puv()));
            }
        }
        if (arrayList2.size() != arrayList.size()) {
            nhv.aav(5, this.getClass().getSimpleName(), "buyButtonPressed() : Indexes.size (" + arrayList2.size() + ") != LayerTypes.size (" + arrayList.size() + ")");
            assert (false) : "WTF";
            return;
        }
        if (arrayList2.size() == 0) {
            return;
        }
        this.cyw(3);
        object = new int[arrayList2.size()];
        int n2 = arrayList2.size();
        for (int i = 0; i < n2; ++i) {
            object[i] = (Integer)arrayList2.get(i);
        }
        int[] nArray = new int[arrayList.size()];
        n = arrayList.size();
        for (n2 = 0; n2 < n; ++n2) {
            nArray[n2] = (Integer)arrayList.get(n2);
        }
        fun fun2 = (fun)this.nay().bcby.chs(11781);
        fun2.bfa(this.aqnc);
        fun2.aal(net.bpct);
        fun2.afvh = (int[])object;
        fun2.afvg = nArray;
        fun2.dqd = this.naz().aofz.aumn;
        this.naz().aofz.abz(fun2);
    }

    private SFPaperdollConstants$LayerTypes getLayerType(int n) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        if (njb2 == null) {
            return null;
        }
        return njb2.fnn();
    }

    void nbc() {
        float f = this.nba();
        nlv nlv2 = new nlv(f);
        this.aqni.bdx(((nlg)nlv2).fjh());
        boolean bl = this.naz().aofz.bca(Float.toString(f));
        this.aqnj.bga(!bl);
        for (ijv ijv2 : this.aqnv) {
            ijv2.nbf();
        }
        this.aqnw.nbf();
        this.aqnx.nbf();
    }

    private void bal(boolean bl) {
        if (bl) {
            this.cyw(1);
            this.nbd();
        } else {
            this.cyw(2);
            this.nbe();
        }
        this.naz().aofx.aaa(this.aqnr, bl);
        this.naz().aofz.aumq.mma().aaa(bl, this.aqnq);
    }

    void cyw(int n) {
        gps gps2 = (gps)this.nay().bcby.chs(7686);
        gps2.bfa(this.naz().aofz.aumn);
        gps2.aal(net.bpct);
        gps2.Type = n;
        this.naz().aofz.abz(gps2);
    }

    public int aaa(nft nft2) {
        int n = 0;
        if (this.aqnu == null) {
            return n;
        }
        int n2 = SFGamelogicInfo.sby().arm(nft2.bszt[1]);
        if (n2 < 0) {
            return n;
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = this.getLayerType(n2);
        cpf cpf2 = (cpf)this.aqnu.get((Object)sFPaperdollConstants$LayerTypes);
        if (cpf2 == null) {
            return n;
        }
        String string = cpf2.gqv();
        for (int i = 0; i < nft2.bszt.length; ++i) {
            if (!nft2.bszt[i].equalsIgnoreCase(string)) continue;
            n = i;
            return n;
        }
        return n;
    }

    void lws() {
        if (this.aqnv == null || this.aqnv.isEmpty()) {
            return;
        }
        this.aqnn = false;
        for (ijv ijv2 : this.aqnv) {
            ijv2.nbg();
        }
        this.aqnw.reset();
        this.aqnx.reset();
        this.aqnn = true;
    }

    protected final void aaa(int n, int n2, SFColorRGBA sFColorRGBA) {
        if (!this.aqnn) {
            return;
        }
        if (n == 3 || n == 4 ? !aqny && sFColorRGBA == null : !aqny && n2 <= 0) {
            throw new AssertionError();
        }
        foz foz2 = (foz)this.nay().bcby.chs(9241);
        foz2.bfa(this.naz().aofz.aumn);
        foz2.aal(net.bpct);
        foz2.hig = SFFunctionConstants.nik;
        foz2.SourceObjectGUID = this.naz().aofz.aumn;
        foz2.TargetObjectGUID = this.naz().aofz.aumn;
        foz2.rjq = n;
        foz2.ResourceType = n2;
        foz2.Color = sFColorRGBA;
        this.naz().aofz.abz(foz2);
    }

    private void nbd() {
        eqr eqr2 = (eqr)this.nay().bcby.chs(2052);
        eqr2.bfa(net.bpbh);
        eqr2.aal(net.bpct);
        eqr2.afuq = SFCameraManager$CameraControllerTypes.BARBER_CAM;
        eqr2.ConfigType = 1;
        eqr2.afur = false;
        this.naz().aofz.abz(eqr2);
    }

    private void nbe() {
        eqr eqr2 = (eqr)this.nay().bcby.chs(2052);
        eqr2.bfa(net.bpbh);
        eqr2.aal(net.bpct);
        eqr2.ConfigType = 2;
        eqr2.afur = true;
        eqr2.afus = SFCameraManager$CameraControllerTypes.BARBER_CAM;
        this.naz().aofz.abz(eqr2);
    }
}

