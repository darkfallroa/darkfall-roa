// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public class awc
extends awr {
    private SFGUID gym = null;
    private SFGUID gyn = null;

    public awc() {
        super(3);
        this.gyt = SFStateObjectConstants$StateObjectTypes.RELATION;
    }

    public awc(int n) {
        super(n);
        this.gyt = SFStateObjectConstants$StateObjectTypes.RELATION;
    }

    public SFGUID ccb() {
        return this.gym;
    }

    public void aiq(SFGUID sFGUID) {
        this.gym = sFGUID;
    }

    public SFGUID ccc() {
        return this.gyn;
    }

    public void air(SFGUID sFGUID) {
        this.gyn = sFGUID;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "StartPoint";
            }
            case 2: {
                return "EndPoint";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
    }

    public boolean cam() {
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" StartPoint=");
        stringBuilder.append(this.gym);
        stringBuilder.append(" EndPoint=");
        stringBuilder.append(this.gyn);
        stringBuilder.append(" Type=");
        stringBuilder.append(this.cck());
        return stringBuilder.toString();
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asm asm2 = new asm();
                asm2.dhv = n;
                asm2.cxr = this.gym;
                return asm2;
            }
            case 2: {
                asm asm3 = new asm();
                asm3.dhv = n;
                asm3.cxr = this.gyn;
                return asm3;
            }
        }
        return super.abi(n, n2);
    }
}

