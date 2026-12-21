// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public class lzu
extends fli {
    private SFGUID wc = null;
    private SFGUID wd = null;

    public lzu() {
        super(3);
        this.hdM = SFStateObjectConstants$StateObjectTypes.RELATION;
    }

    public lzu(int n2) {
        super(n2);
        this.hdM = SFStateObjectConstants$StateObjectTypes.RELATION;
    }

    public SFGUID rG() {
        return this.wc;
    }

    public void aI(SFGUID sFGUID) {
        this.wc = sFGUID;
    }

    public SFGUID rH() {
        return this.wd;
    }

    public void aJ(SFGUID sFGUID) {
        this.wd = sFGUID;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "StartPoint";
            }
            case 2: {
                return "EndPoint";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
    }

    public boolean gX() {
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" StartPoint=");
        stringBuilder.append(this.wc);
        stringBuilder.append(" EndPoint=");
        stringBuilder.append(this.wd);
        stringBuilder.append(" Type=");
        stringBuilder.append(this.Ae());
        return stringBuilder.toString();
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                lxk lxk2 = new lxk();
                lxk2.tj = n2;
                lxk2.jxj = this.wc;
                return lxk2;
            }
            case 2: {
                lxk lxk3 = new lxk();
                lxk3.tj = n2;
                lxk3.jxj = this.wd;
                return lxk3;
            }
        }
        return super.h(n2, n3);
    }
}

