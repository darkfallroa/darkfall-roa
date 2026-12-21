// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.framework.SFDragDropServer;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iot
extends iox {
    public final hrv aric;
    public final boolean arid;
    private final ndk arie = new iou(this);
    private final ndk arif = new iov(this);
    boolean Initialized;

    public iot(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hrv hrv2, SFGuiItemClass sFGuiItemClass, boolean bl, boolean bl2, boolean bl3) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiItemClass, bl, bl2);
        assert (hrv2 == null || hrv2.aobs.aac(sFGuiItemClass));
        this.aric = hrv2;
        this.arid = bl3;
        if (hrv2 instanceof hsc && sFGuiItemClass instanceof hry && ((hry)sFGuiItemClass).mjd()) {
            sFGuiDarkfall.mfz().cezi.abu((hsc)hrv2);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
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
        assert (this.Initialized);
        super.lyq();
        if (this.axfv.paf() && this.aric != null) {
            if (this.arip.ftt()) {
                this.nft().aofz.aav(this.aric);
            } else {
                this.axfv.aaa(this.nfs().awtk.awkg);
            }
        }
    }

    @Override
    public void lyr() {
        super.lyr();
    }

    @Override
    protected void adl(List list) {
        this.nfs().aaa(this.aric, this.arip, list);
    }

    @Override
    protected boolean yeb() {
        if (this.arip instanceof hry && ((hry)this.arip).mjd()) {
            return true;
        }
        return this.arip != null && rnv.fex(this.arip.Type) > 0;
    }

    @Override
    public String toString() {
        return null;
    }

    protected void nfj() {
        assert (this.Initialized);
        SFDragDropServer sFDragDropServer = this.nfs().anuw;
        if (sFDragDropServer.otu() && sFDragDropServer.otn() == this) {
            sFDragDropServer.otm();
        }
        if (this.arid) {
            this.ous();
        }
    }

    protected void nfk() {
        assert (this.Initialized);
        this.nfu();
        this.mrg();
    }

    private void bal(boolean bl) {
        if (this.aric != null) {
            this.aric.mig().aaa(bl, this.arie);
            this.aric.mih().aaa(bl, this.arif);
        }
    }
}

