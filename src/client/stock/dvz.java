// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class dvz
extends cgf {
    public static final int zuu = 1;
    public static final int zuv = 2;
    public static final int zuw = 3;
    private String zux = "shaderdefault.xml";
    private SFVector3 zuy = new SFVector3(0.0f, 1500.0f, 0.0f);
    private dwc zuz = null;
    private dwc zva = null;
    private dwc zvb = null;
    private boolean zvc = true;
    private SFGUID zvd = null;
    private int zve = 1;

    @Override
    public void initialize() {
        if (!this.Initialized && this.MessageDelegator != null) {
            this.jvs();
            this.Initialized = true;
        }
    }

    private boolean jvs() {
        if (SFWorldbuilderGlobals.bvxh) {
            this.zuz = new dwa();
            this.zuz.setGUID(this.MessageDelegator.kbu());
            this.zuz.asb(this.zux);
            this.zuz.setObjectDescriptionFilename("gizmos\\gizmo_arrows01.xml");
            this.zuz.setPosition(this.zuy);
            this.zuz.aab(new SFVector3());
            this.zuz.setVisible(false);
            this.MessageDelegator.aaa(this.zuz);
            this.zva = new dwb();
            this.zva.setGUID(this.MessageDelegator.kbu());
            this.zva.asb(this.zux);
            this.zva.setObjectDescriptionFilename("gizmos\\gizmo_rotate01.xml");
            this.zva.setPosition(this.zuy);
            this.zva.aab(new SFVector3());
            this.zva.setVisible(false);
            this.MessageDelegator.aaa(this.zva);
        }
        return true;
    }

    public void bdu(SFGUID sFGUID) {
        if (this.zvd == null) {
            if (sFGUID != null) {
                this.auz(sFGUID);
            }
        } else if (sFGUID == null) {
            this.bdv(this.zvd);
            this.aty(false);
        } else if (!this.zvd.equals(sFGUID)) {
            this.bdv(this.zvd);
            this.auz(sFGUID);
        }
        this.zvd = sFGUID;
    }

    public void cfh(int n) {
        int n2 = 0;
        switch (n) {
            case 1: {
                n2 = n;
                break;
            }
            case 2: {
                n2 = n;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        if (n2 != 0 && SFWorldbuilderGlobals.zvd != null) {
            this.bdv(SFWorldbuilderGlobals.zvd);
            this.zve = n2;
            this.auz(SFWorldbuilderGlobals.zvd);
        }
    }

    private void auz(SFGUID sFGUID) {
        dwc dwc2 = this.jvw();
        if (dwc2 != null) {
            dwc2.bdw(sFGUID);
            dwc2.setVisible(true);
            mja mja2 = (mja)this.MessageDelegator.aae(1027);
            mja2.blaj = 3;
            mja2.ahm(sFGUID);
            mja2.blu(dwc2.getGUID());
            mja2.bjk(true);
            this.MessageDelegator.aaa(mja2);
        }
    }

    private void bdv(SFGUID sFGUID) {
        dwc dwc2 = this.jvw();
        if (dwc2 != null) {
            dwc2.bdv(sFGUID);
            dwc2.setVisible(false);
        }
    }

    public boolean jvt() {
        return this.zvc;
    }

    public void aty(boolean bl) {
        this.zvc = bl;
    }

    public SFGUID jvu() {
        dwc dwc2 = this.jvw();
        if (dwc2 != null) {
            return dwc2.getGUID();
        }
        return null;
    }

    public int jvv() {
        return this.zve;
    }

    private dwc jvw() {
        switch (this.zve) {
            case 1: {
                return this.zuz;
            }
            case 2: {
                return this.zva;
            }
            case 3: {
                return this.zvb;
            }
        }
        assert (false) : "Active Gizmo type [" + this.zve + "] not found!";
        return null;
    }
}

