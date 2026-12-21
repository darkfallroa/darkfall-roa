// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mid
extends mfr {
    protected SFGUID bkvk = null;
    protected boolean njs = false;

    mid() {
        this.clt(1792);
    }

    public SFGUID reb() {
        return this.bkvk;
    }

    public void bmg(SFGUID sFGUID) {
        this.bkvk = sFGUID;
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    @Override
    public String dny(int n) {
        switch (n) {
            case 1793: {
                return "SFFOGREQUEST";
            }
            case 1794: {
                return "SFGLOBALLINEARFOGREQUEST";
            }
            case 1795: {
                return "SFGLOBALPHYSICSENVIRONMENTREQUEST";
            }
            case 1796: {
                return "SFGLOBALRENDEROBJECTREQUEST";
            }
            case 1798: {
                return "SFENVIRONMENT_GLOBAL_ATMOSPHERE_REQUEST";
            }
            case 1799: {
                return "SFENVIRONMENT_GLOBAL_HEMISPHERE_REQUEST";
            }
            case 1800: {
                return "SFENVIRONMENT_GLOBAL_PLANET_REQUEST";
            }
            case 1801: {
                return "SFENVIRONMENT_GLOBAL_SUN_REQUEST";
            }
            case 1802: {
                return "SFENVIRONMENT_GLOBAL_WIND_REQUEST";
            }
            case 1804: {
                return "SFENVIRONMENT_GLOBAL_HAZE_REQUEST";
            }
            case 1805: {
                return "SFENVIRONMENT_GLOBAL_ENVIRONMENTMAP_REQUEST";
            }
            case 1807: {
                return "SFENVIRONMENT_GLOBAL_SEASTORM_REQUEST";
            }
        }
        assert (false) : n;
        return super.dny(n);
    }
}

