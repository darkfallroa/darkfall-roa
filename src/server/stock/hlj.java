// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class hlj
extends hcc {
    private boolean ioB = false;

    public hlj() {
        super(4);
        this.hdM = SFStateObjectConstants$StateObjectTypes.MOUNT_OBJECT;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 3: {
                return "MountDied";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        if (cps2 instanceof awd) {
            super.a(cps2, n2);
            return;
        }
        if (!(cps2 instanceof jne)) {
            dkh.c(5, "SFMountObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        boolean bl2 = false;
        jne jne2 = (jne)cps2;
        if ((jne2.RV & 1) > 0) {
            if (this.ioB == jne2.ioB) {
                return;
            }
            this.ioB = jne2.ioB;
            this.bg(3, n2);
            bl2 = true;
        }
        if (bl2) {
            this.baU();
        } else {
            dkh.c(5, "SFMountObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + this.GUID);
        }
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 3: {
                hkz hkz2 = new hkz();
                hkz2.tj = n2;
                hkz2.dYy = this.ioB;
                return hkz2;
            }
        }
        return super.h(n2, n3);
    }
}

