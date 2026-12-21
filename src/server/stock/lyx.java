// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lyx
extends jad {
    protected SFGUID lCn = null;
    protected boolean V = false;

    lyx() {
        this.cd(1792);
    }

    public SFGUID csh() {
        return this.lCn;
    }

    public void nf(SFGUID sFGUID) {
        this.lCn = sFGUID;
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    @Override
    public String lD(int n2) {
        switch (n2) {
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
        }
        assert (false) : n2;
        return super.lD(n2);
    }
}

