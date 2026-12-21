// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class avr
extends avt {
    private boolean gst = false;

    public avr() {
        super(4);
        this.gyt = SFStateObjectConstants$StateObjectTypes.MOUNT_OBJECT;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 3: {
                return "MountDied";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        if (hec2 instanceof hej) {
            super.aaa(hec2, n);
            return;
        }
        if (!(hec2 instanceof hee)) {
            nhv.aav(5, "SFMountObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        boolean bl = false;
        hee hee2 = (hee)hec2;
        if ((hee2.afnn & 1) > 0) {
            if (this.gst == hee2.gst) {
                return;
            }
            this.gst = hee2.gst;
            this.abo(3, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
        } else {
            nhv.aav(5, "SFMountObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + String.valueOf(this.GUID));
        }
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 3: {
                asf asf2 = new asf();
                asf2.dhv = n;
                asf2.cxf = this.gst;
                return asf2;
            }
        }
        return super.abi(n, n2);
    }
}

