// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qkf
extends kay
implements jzv {
    private final SFGuiDarkfall cfky;
    private final Runnable cfkz;
    SFGUID cfla;
    private hsc cflb;
    private String cflc;
    private kvo aynv;
    private kvo cfld;
    private SFComponentText audk;
    private boolean yug;
    private String Caption;
    private qkh cfle;
    private final qlv cflf = new qkg(this);

    public void aaa(qkh qkh2) {
        this.cfle = qkh2;
    }

    public qkf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, Runnable runnable) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.cfky = sFGuiDarkfall;
        this.cfkz = runnable;
        nkh nkh2 = new nkh(64, 64, "gui/paperdoll/placeholder_64x64_2.dds", true, true);
        nkh nkh3 = new nkh(64, 64, "gui/paperdoll/lootbag2.dds", true, true);
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.ovl().W, this.ovl().W), nkh2);
        this.aal(kvo2);
        this.cfld = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(this.ovl().W, this.ovl().W), nkh3);
        this.aal(this.cfld);
    }

    @Override
    public void cnd() {
        this.cfky.mfz().cezi.aaa(this.cflf);
        super.cnd();
    }

    @Override
    public void cne() {
        this.cfky.mfz().cezi.aab(this.cflf);
        super.cne();
    }

    void uzu() {
        if (this.cfla == null || this.aynv == null) {
            return;
        }
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        linkedList.add(new kdu(this.cfky.axba, this.cflc));
        linkedList.add(new kdu(this.cfky.axbn, " "));
        qlt qlt2 = this.cfky.mfz().cezi;
        String[] stringArray = qlt2.bqb(this.cfla);
        if (stringArray != null) {
            for (String string : stringArray) {
                linkedList.add(new kdu(this.cfky.axba, string));
            }
        } else {
            linkedList.add(new kdu(this.cfky.axbq, "..."));
        }
        if (this.Caption != null) {
            linkedList.add(new kdu(this.cfky.axbn, " "));
            linkedList.add(new kdu(this.cfky.axbq, "For " + this.Caption));
        }
        this.cfky.aaa(this.aynv.pph(), linkedList);
        qlt2.abu(this.cflb);
    }

    @Override
    public void lzu() {
        super.lzu();
        this.uzu();
    }

    public hsc yeg() {
        return this.cflb;
    }

    public String yeh() {
        return this.cflc;
    }

    public SFGUID uzv() {
        return this.cfla;
    }

    public void clear() {
        this.cfla = null;
        this.cflb = null;
        this.cflc = null;
        if (this.aynv != null) {
            this.aynv.ous();
            this.aynv = null;
        }
        if (this.audk != null) {
            this.audk.ous();
            this.audk = null;
        }
        if (this.cfld != null) {
            this.cfld.bew(false);
        }
        this.yei();
        if (this.cfkz != null) {
            this.cfkz.run();
        }
    }

    public void cpv(String string) {
        this.Caption = string;
        this.yei();
    }

    public void aaa(SFGUID sFGUID, String string, nkh nkh2, hsc hsc2) {
        this.cfla = sFGUID;
        this.cflb = hsc2;
        this.cflc = string;
        if (this.cfld != null) {
            this.cfld.bew(true);
        }
        if (this.aynv != null) {
            this.aynv.ous();
        }
        this.aynv = new kvo((kbr)this.cfky, null, SFPoint.ZERO, new SFSize(this.ovl().W, this.ovl().W), nkh2);
        this.aal(this.aynv);
        this.yei();
        if (this.cfkz != null) {
            this.cfkz.run();
        }
    }

    private void yei() {
        String string;
        if (this.audk != null) {
            this.audk.ous();
            this.audk = null;
        }
        String string2 = string = this.Caption != null ? this.Caption : this.cflc;
        if (string == null) {
            return;
        }
        this.audk = new SFComponentText(this.cfky, null, new SFPoint(0, this.ovl().W), new SFSize(this.ovl().W, this.ovl().H - this.ovl().W), this.cfky.awvu, string);
        this.aal(this.audk);
    }

    public void aus(boolean bl) {
        this.yug = bl;
    }

    public boolean aaa(ipi ipi2, boolean bl) {
        if (this.yug) {
            return false;
        }
        if (ipi2.aric == null || !ipi2.nga().mjd()) {
            return false;
        }
        if (SFGamelogicInfo.sby().adz(ipi2.nga().Type, SFResourceConstants.urt)) {
            return false;
        }
        if (this.cfle != null && !this.cfle.aaa(ipi2.ngb().aobr, this)) {
            return false;
        }
        if (bl) {
            return true;
        }
        this.cfla = ipi2.ngb().aobr;
        this.cflb = ipi2.ngb();
        String string = this.cflc = ipi2.aric.mii() != null ? ipi2.aric.mii().fjh() : ipi2.nga().miq().fjh();
        if (this.cfld != null) {
            this.cfld.bew(true);
        }
        if (this.aynv != null) {
            this.aynv.ous();
        }
        this.aynv = new kvo((kbr)this.cfky, null, SFPoint.ZERO, new SFSize(this.ovl().W, this.ovl().W), ipi2.arik.pph());
        this.aal(this.aynv);
        this.yei();
        if (this.cfkz != null) {
            this.cfkz.run();
        }
        return false;
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        if (this.yug) {
            return false;
        }
        if (!(sFComponent instanceof ipi)) {
            return false;
        }
        ipi ipi2 = (ipi)sFComponent;
        return ipi2.nga() != null && ipi2.nga().mjd();
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }
}

