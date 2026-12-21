// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components.duel;

import spenefett.gui.darkfall.components.duel.SFComponentDuelOverlayTeam$Orientation;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentDuelOverlayTeam
extends kay {
    private final nkh atjf = new nkh(250, 60, "gui/duel/overlay_team_background.dds");
    private final kyo atjg;
    private final kyo atjh;
    private final int atji;
    private static final kyp atjj = new kyp(new kbp("Arial", 11, 800, false), jze.awlm, jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
    private static final kyp atjk = new kyp(new kbp("Arial", 14, 800, false), jze.awkw, jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));

    @Override
    public void cnd() {
        super.cnd();
        this.aaa(new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.5f), this.atjf);
    }

    public SFComponentDuelOverlayTeam(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFComponentDuelOverlayTeam$Orientation sFComponentDuelOverlayTeam$Orientation, brf brf2) {
        super(kbr2, string, sFPoint, sFSize);
        this.atji = brf2.cav();
        int n = 4;
        SFSize sFSize2 = new SFSize(28, this.ovu());
        SFSize sFSize3 = new SFSize(this.ovt() - (sFSize2.W + n * 3), this.ovu());
        SFPoint sFPoint2 = new SFPoint(n, 0);
        SFPoint sFPoint3 = new SFPoint(this.ovt() - (n + sFSize2.W), 0);
        if (sFComponentDuelOverlayTeam$Orientation == SFComponentDuelOverlayTeam$Orientation.MIRRORED) {
            sFPoint2 = new SFPoint(this.ovt() - (sFPoint2.X + sFSize3.W), 0);
            sFPoint3 = new SFPoint(this.ovt() - (sFPoint3.X + sFSize2.W), 0);
        }
        this.atjg = new kyo(kbr2, null, sFPoint2, sFSize3, atjj, brf2.getName());
        this.aal(this.atjg);
        this.atjh = new kyo(kbr2, null, sFPoint3, sFSize2, atjk, Integer.toString(brf2.getScore()));
        this.aal(this.atjh);
    }

    public void aab(brf brf2) {
        if (this.atji != brf2.cav()) {
            return;
        }
        this.atjg.bdy(brf2.getName());
        this.atjh.bdy(Integer.toString(brf2.getScore()));
    }

    public int cav() {
        return this.atji;
    }
}

