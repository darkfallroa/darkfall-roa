// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public class cut {
    private static SFMovementSpeedInfo rpd = null;
    private cud rpe;
    private boolean rpf = false;
    private nmm rpg = null;
    private int hal = -1;
    private int rph = 1;
    private float rpi = 0.0f;
    private float rpj = 0.0f;
    private gck rpk = null;
    public static final int rpl = 0;
    public static final int rpm = 1;
    public static final int rpn = 2;
    public static final int rpo = 3;
    public static final int rpp = 4;
    public static final int rpq = 5;

    public cut(cud cud2) {
        if (rpd == null) {
            rpd = dho.bye(SFResourceConstants.ucs);
            assert (rpd != null);
        }
        this.rpe = cud2;
    }

    public int aab(gck gck2) {
        if (!this.rpf) {
            return 0;
        }
        if (gck2.pql == null) {
            return 0;
        }
        if (this.rpg == null) {
            this.hal = gck2.pql.btmc;
            return 0;
        }
        this.rpk = gck2;
        css css2 = this.rpe.gzu();
        if (css2 == null) {
            return 0;
        }
        if (css2.hah() == null) {
            return 0;
        }
        cnw cnw2 = css2.hah().goy();
        if (cnw2 == null) {
            return 0;
        }
        this.rph = this.rpk.pql.btmc - this.hal;
        this.rpj = this.rpi / (float)this.rph;
        this.hal = this.rpk.pql.btmc;
        if (cnw2.gni() == 3) {
            switch (cnw2.gnm()) {
                case 6: {
                    return this.aaf(cnw2);
                }
                case 3: {
                    return this.aag(cnw2);
                }
                case 7: {
                    return this.aah(cnw2);
                }
                case 2: {
                    return this.aai(cnw2);
                }
            }
        }
        cux cux2 = (cux)css2;
        return 0;
    }

    private int aaf(cnw cnw2) {
        switch (cnw2.gnl()) {
            default: 
        }
        return 0;
    }

    private int aag(cnw cnw2) {
        return 0;
    }

    private int aah(cnw cnw2) {
        return 0;
    }

    private int aai(cnw cnw2) {
        return 0;
    }
}

