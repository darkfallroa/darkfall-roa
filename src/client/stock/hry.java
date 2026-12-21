// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiItemClass$Kind;
import spenefett.gui.darkfall.SFStore;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hry
extends SFGuiItemClass {
    public static final hrx aoci = new hrx();
    public static final hry aocj = hry.cxk(SFResourceConstants.ukv);
    public static final hry aock = hry.cxk(SFResourceConstants.vaj);
    public static final hry aocl = hry.cxk(SFResourceConstants.ucs);
    public static final hry aocm = hry.cxk(SFResourceConstants.uci);
    public static final hry aocn = hry.cxk(SFResourceConstants.ugx);
    public static final hry aoco = hry.cxk(SFResourceConstants.utb);
    public static final hry aocp = hry.cxk(SFResourceConstants.uph);
    public static final hry aocq = hry.cxk(SFResourceConstants.upi);
    public static final hry aocr = hry.cxk(SFResourceConstants.upj);
    public static final hry aocs = hry.cxk(SFResourceConstants.upk);
    public static final hry aoct = hry.cxk(SFResourceConstants.upl);
    public static final hry aocu = hry.cxk(SFResourceConstants.upm);
    public static final hry aocv = hry.cxk(SFResourceConstants.upn);
    public static final hry aocw = hry.cxk(SFResourceConstants.upo);
    public static final hry aocx = hry.cxk(SFResourceConstants.upq);
    public static final hry aocy = hry.cxk(SFResourceConstants.ups);
    public static final hry aocz = hry.cxk(SFResourceConstants.unr);
    public static final hry aoda = hry.cxk(SFResourceConstants.upt);
    public static final hry aodb = hry.cxk(SFResourceConstants.upu);
    public static final hry aodc = hry.cxk(SFResourceConstants.upv);
    public static final hry aodd = hry.cxk(SFResourceConstants.unm);
    public static final hry aode = hry.cxk(SFResourceConstants.uno);
    public static final hry aodf = hry.cxk(SFResourceConstants.unp);
    public static final hry aodg = hry.cxk(SFResourceConstants.unq);
    public static final hry aodh = hry.cxk(SFResourceConstants.uor);
    public static final hry aodi = hry.cxk(SFResourceConstants.uns);
    public static final hry aodj = hry.cxk(SFResourceConstants.uof);
    public static final hry aodk = hry.cxk(SFResourceConstants.uoi);
    public static final hry aodl = hry.cxk(SFResourceConstants.uol);
    public static final hry aodm = hry.cxk(SFResourceConstants.unt);
    public static final hry aodn = hry.cxk(SFResourceConstants.unu);
    public static final hry aodo = hry.cxk(SFResourceConstants.unv);
    public static final hry aodp = hry.cxk(SFResourceConstants.unw);
    public static final hry aodq = hry.cxk(SFResourceConstants.unx);
    public static final hry aodr = hry.cxk(SFResourceConstants.uny);
    public static final hry aods = hry.cxk(SFResourceConstants.unz);
    public static final hry aodt = hry.cxk(SFResourceConstants.uoa);
    public static final hry aodu = hry.cxk(SFResourceConstants.uob);
    public static final hry aodv = hry.cxk(SFResourceConstants.upz);
    public static final hry aodw = hry.cxk(SFResourceConstants.uqa);
    public static final hry aodx = hry.cxk(SFResourceConstants.uqb);
    public static final hry aody = hry.cxk(SFResourceConstants.uqc);
    public static final hry aodz = hry.cxk(SFResourceConstants.uqd);
    public static final hry aoea = hry.cxk(SFResourceConstants.uqe);
    public static final hry aoeb = hry.cxk(SFResourceConstants.uqf);
    public static final hry crkg = hry.cxk(SFResourceConstants.cooh);
    public static final hry crkh = hry.cxk(SFResourceConstants.cooi);

    public static hry cxk(int n) {
        assert (SFGamelogicInfo.sby().dxh(n));
        return (hry)hry.aab(n, SFGuiItemClass$Kind.Resource);
    }

    public hry(int n) {
        super(n);
    }

    protected hry(int n, boolean bl) {
        super(n, bl);
    }

    @Override
    public SFGuiItemClass$Kind min() {
        return SFGuiItemClass$Kind.Resource;
    }

    public final deh cxl(int n) {
        return this.mjq().bde(n);
    }

    public final SFPaperdollConstants$LayerTypes mja() {
        return this.mjq().fnn();
    }

    public final boolean mjb() {
        return this.mjq().ftx();
    }

    public final boolean mjc() {
        return this.mjq().fnz();
    }

    public final boolean mjd() {
        njb njb2 = this.mjq();
        if (njb2 == null) {
            return false;
        }
        return njb2.fnx();
    }

    public final boolean mje() {
        njb njb2 = this.mjq();
        return njb2 != null && njb2.mje();
    }

    public final boolean mjf() {
        njb njb2 = this.mjq();
        return njb2 != null && njb2.sjk();
    }

    public final boolean mjg() {
        njb njb2 = this.mjq();
        return njb2 != null && njb2.sjl();
    }

    public final boolean mjh() {
        return this.mjf() && this.mjq().mjh();
    }

    public final boolean mji() {
        njb njb2 = this.mjq();
        return njb2 != null && njb2.mji();
    }

    public final nkh mjj() {
        return this.mjq().ftz();
    }

    public final afm[] mjk() {
        return nlf.dyn(this.Type);
    }

    public final boolean aaa(htr htr2, htr htr3, boolean bl, SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes) {
        assert (htr2 != null);
        return SFInventoryConstants.aaa(htr2.aolx.aoma, htr2.aoma, htr3 == null ? SFInventoryConstants$InventoryType.INVENTORY_NONE : htr3.aolx.aoma, htr3 == null ? SFInventoryConstants$InventoryType.INVENTORY_NONE : htr3.aoma, bl, this.Type, sFAttributeTypes$DropTypes);
    }

    public final float mjl() {
        return this.mjq().sjg();
    }

    public final int mjm() {
        return this.mjq().mjm();
    }

    public final void cxm(int n) {
        this.mjq().cxm(n);
    }

    public final int mjn() {
        return this.mjq().mjn();
    }

    public final void cxn(int n) {
        this.mjq().cxn(n);
    }

    public final hry mjo() {
        return (hry)this.mio();
    }

    @Override
    public nkh fja() {
        if (this.mjq() == null || this.mjq().fja() == null) {
            nhv.aav(5, "SFGuiItemClassResource", "getTexture() : " + this.toString());
            return hpj.ammt;
        }
        return this.mjq().fja();
    }

    @Override
    public nkh mis() {
        return hpj.ammt;
    }

    @Override
    public boolean ftt() {
        return this.mjq().ftt();
    }

    public boolean mjp() {
        return this.mjq().mjp();
    }

    @Override
    public nei ftv() {
        return this.mjq().ftv();
    }

    @Override
    public SFRectangle ftw() {
        return this.mjq().ftw();
    }

    @Override
    public SFRectangle miu() {
        return this.mjq().miu();
    }

    @Override
    public boolean aga(int n, int n2) {
        SFRectangle sFRectangle = this.ftw();
        SFSize sFSize = iow.aab(this.Type, sFRectangle.getSize());
        if (sFRectangle.W > 0 && sFSize.W > 0 && sFSize.W != sFRectangle.W) {
            n = n * sFRectangle.W / sFSize.W;
        }
        if (sFRectangle.H > 0 && sFSize.H > 0 && sFSize.H != sFRectangle.H) {
            n2 = n2 * sFRectangle.H / sFSize.H;
        }
        nkh nkh2 = this.fja();
        if ((n += sFRectangle.X) < 0 || (n2 += sFRectangle.Y) < 0 || n >= nkh2.btxx.W || n2 >= nkh2.btxx.H) {
            return true;
        }
        return this.ftv().ajn(n, n2);
    }

    @Override
    public hrv aaa(SFStore sFStore, SFGUID sFGUID) {
        return new hsc(sFStore, sFGUID, this);
    }

    @Override
    public SFGuiItemClass cxj(int n) {
        return new hry(n);
    }

    @Override
    public SFListItemTree mix() {
        return SFGamelogicInfo.sby();
    }

    private njb mjq() {
        return (njb)SFGamelogicInfo.sby().dxj(this.Type);
    }
}

