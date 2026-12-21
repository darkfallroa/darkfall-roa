// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFLawLessTilesConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class mcq
extends esw {
    public static boolean lLt = true;
    private static double lLu = 1.0;
    private final SFLawLessTilesConfig fYs = hsj.cwG();
    private final jis gT;
    private double eky = 0.0;
    private boolean lLx = false;

    public mcq(jis jis2) {
        this.gT = jis2;
        if (this.fYs.getLawLessTiles() == null || this.fYs.getLawLessTiles().isEmpty()) {
            lLt = false;
            return;
        }
        this.eky = 0.0;
        lLt = this.fYs.isSystemEnabled();
        lLu = this.fYs.getSecondsCheckDelay();
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!lLt) {
            return;
        }
        if (!this.gT.bQJ()) {
            return;
        }
        if (this.gT.bQR() == null) {
            return;
        }
        if (this.gT.bRl() == null) {
            return;
        }
        this.eky -= sFGameTime.FrameTime;
        if (this.eky > 0.0) {
            return;
        }
        this.eky = lLu;
        if (this.gT.bQR().bu() == null) {
            return;
        }
        if (this.gT.bQR().bu().Js() == null) {
            return;
        }
        this.aq(this.gT.bQR().bu().Js());
    }

    private void aq(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            dkh.c(5, "SFLawLessTileManager", "checkPosition() TileID POSITION IS NULL!");
            assert (false);
            return;
        }
        String string = hip.ca(sFVector3);
        if (string == null) {
            dkh.c(5, "SFLawLessTileManager", "checkPosition() TileID == null for this position: " + sFVector3);
            return;
        }
        if (this.fYs.getLawLessTiles().contains(string.toLowerCase())) {
            if (!this.lLx) {
                this.gT.bRl().cwM();
                this.lLx = true;
            }
        } else if (this.lLx) {
            this.gT.bRl().cwN();
            this.lLx = false;
        }
    }
}

