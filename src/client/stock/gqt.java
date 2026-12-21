// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gqt
extends gqy {
    public SFGUID aom = null;
    public SFVector3 ajra = null;
    public SFVector3 Center = null;
    public float xtt = 0.0f;
    public float Radius = 0.0f;
    public SFGUID hjk = null;
    public int ajqy = SFDarkfallConstants$PvpFlag.blue.ordinal();
    public int hjl = -1;
    public boolean CauseObjectLawful = false;
    public boolean CauseObjectAlignmentSuspicious = false;
    public int CauseObjectRaceAlliance = SFRaceAlliance.UNKNOWN.ordinal();
    public azk CauseObjectDuelData = null;

    gqt() {
        super(4621);
    }
}

