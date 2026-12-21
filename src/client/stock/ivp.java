// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ivp
extends kay {
    private SFGuiDarkfall amkp;
    private final int ashk = 3;
    private static final int cunq = 4;

    public ivp(kbr kbr2, SFPoint sFPoint, SFSize sFSize, SFSize sFSize2, int n, int n2) {
        super(kbr2, null, sFPoint, sFSize);
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        this.amkp = (SFGuiDarkfall)kbr2;
        hry hry2 = hry.cxk(ngx2.getType());
        nlg nlg2 = hry2.miq();
        if (n2 > 0) {
            nlg2 = new nlx(n2);
        }
        String string = nlg2.fjh();
        this.aae(sFSize2);
        this.aaa(hry2, sFSize2);
        if (n != SFResourceConstants.ulm) {
            this.aaa(string, sFSize2);
        }
    }

    private void aae(SFSize sFSize) {
        this.aal(new kvo((kbr)this.amkp, null, SFPoint.ZERO, sFSize, new nkh(32, 32, "gui/hotbar_tile.dds", true, true)));
    }

    private void aaa(SFGuiItemClass sFGuiItemClass, SFSize sFSize) {
        this.aal(new iot(this.amkp, null, new SFPoint(4, 4), new SFSize(sFSize.W - 8, sFSize.H - 8), null, sFGuiItemClass, false, false, true));
    }

    private void aaa(String string, SFSize sFSize) {
        kwy kwy2 = this.amkp.awwg;
        int n = this.ovt() - 6;
        int n2 = this.amkp.aaa(kwy2.bapz, string, true, n, true);
        kyo kyo2 = new kyo(this.amkp, null, new SFPoint(3, sFSize.H - (3 + n2)), new SFSize(n, n2), this.amkp.awvg, string);
        this.aal(kyo2);
        kyo2.ovx();
    }
}

