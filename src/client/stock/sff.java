// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class sff
extends kay {
    private static final int[][] cveh = new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private final List bvpm = new ArrayList();
    private final List cvei = new ArrayList();
    private boolean cvej;
    private String cvek = null;
    private String cvel = null;
    private boolean cvem;

    void adl(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA == null && !this.cvej) {
            return;
        }
        this.cvej = sFColorRGBA != null;
        for (SFComponentText sFComponentText : this.cvei) {
            sFComponentText.abw(sFColorRGBA != null ? sFColorRGBA : SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
    }

    sff(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1));
    }

    @Override
    public boolean agi(int n, int n2) {
        return false;
    }

    void aaa(String string, String string2, boolean bl, int n, int n2, SFSize sFSize) {
        this.ahl(n, n2);
        this.aak(sFSize);
        if (string.equals(this.cvek) && string2.equals(this.cvel) && bl == this.cvem) {
            return;
        }
        this.cvek = string;
        this.cvel = string2;
        this.cvem = bl;
        for (SFComponentText sFComponentText : this.bvpm) {
            sFComponentText.ous();
        }
        this.bvpm.clear();
        this.cvei.clear();
        this.cvej = false;
        kbp kbp2 = ((SFGuiDarkfall)this.axfv).awtk.awie;
        int n3 = sey.aav((SFGuiDarkfall)this.axfv);
        this.aaa(string, 1, kbp2, n3, sFSize.W, bl);
        if (string2.length() > 0) {
            this.aaa(string2, 1 + n3, kbp2, n3, sFSize.W, bl);
        }
    }

    private void aaa(String string, int n, kbp kbp2, int n2, int n3, boolean bl) {
        kxa kxa2 = new kxa(kbp2, sjj.cwct, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        kxa kxa3 = new kxa(kbp2, bl ? sjj.cwcs : sjj.cwcr, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        for (int[] nArray : cveh) {
            this.aaa(string, 1 + nArray[0], n + nArray[1], n3, n2, kxa2);
        }
        this.cvei.add(this.aaa(string, 1, n, n3, n2, kxa3));
    }

    private SFComponentText aaa(String string, int n, int n2, int n3, int n4, kwy kwy2) {
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), kwy2, string);
        this.aal(sFComponentText);
        this.bvpm.add(sFComponentText);
        return sFComponentText;
    }
}

