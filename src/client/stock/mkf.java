// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class mkf
extends mkn {
    public static final int blmv = 1;
    public static final int blmw = 2;
    public static final int blmx = 4;
    public static final int blmy = 8;
    public static final int blmz = 16;
    public static final int blna = 32;
    public static final int blnb = 64;
    public static final int blnc = 128;
    public static final int blnd = 256;
    public int blne = 0;
    public boolean njs = false;
    public boolean Active = true;
    public nez blnf = null;
    public nhp blng = null;
    public njv blnh = null;
    public SFVector3 ForceDirection = null;
    public float DirectionalAcceleration = 1.0f;
    public float RadialAcceleration = 1.0f;
    public int afol = SFGamelogicInfo$TileRating.CAPITAL.ordinal();
    public SFGUID SourceObjectGUID = null;
    public int CauseObjectRaceAlliance = SFRaceAlliance.UNKNOWN.ordinal();
    public boolean CauseObjectAlignmentSuspicious = false;
    public boolean CauseObjectLawful = false;
    public SFGUID blni = SFGUID.RESERVED_GUID;

    public mkf() {
        this.clt(3340);
    }

    public void aaa(mkf mkf2) {
        this.blne = mkf2.blne;
        this.njs = mkf2.njs;
        this.Active = mkf2.Active;
        this.blnf = mkf2.blnf;
        this.blng = mkf2.blng;
        this.blnh = mkf2.blnh;
        this.ForceDirection = mkf2.ForceDirection;
        this.DirectionalAcceleration = mkf2.DirectionalAcceleration;
        this.RadialAcceleration = mkf2.RadialAcceleration;
        super.aaa(mkf2);
    }
}

