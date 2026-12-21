// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class awu
extends awv {
    private String gpx = null;
    private List gpy = ner.dwb(5);
    private List gpz = ner.dwb(2);

    public awu() {
        super(9);
        this.gyt = SFStateObjectConstants$StateObjectTypes.STREAMING_ANIMATED_MESH;
    }

    public final void aey(String string) {
        this.gpx = string;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 6: {
                return "AnimationFileName";
            }
            case 7: {
                return "AnimationData";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        if (hec2.kor() == 12041) {
            super.aaa(hec2, n);
            return;
        }
        if (hec2.kor() != 12033) {
            nhv.aav(5, "SFStreamingAnimatedMeshStateObject", "handleUpdateMessage() Invalid updatemessage received: " + hec2.getClass().getName());
            return;
        }
        hdl hdl2 = (hdl)hec2;
        boolean bl = false;
        if ((hdl2.afnn & 1) > 0) {
            asd asd2 = new asd();
            asd2.glg = hdl2.glg;
            asd2.glh = hdl2.glh;
            asd2.gli = n;
            asd2.glj = hdl2.glj;
            this.gpy.add(asd2);
            this.abo(7, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
        }
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 6: {
                asu asu2 = new asu();
                asu2.dhv = n;
                asu2.Value = this.gpx;
                return asu2;
            }
            case 7: {
                ase ase2 = new ase();
                ase2.dhv = n;
                ase2.glk = this.ale(n2);
                return ase2;
            }
        }
        return super.abi(n, n2);
    }

    private asd[] ale(int n) {
        this.gpz.clear();
        int n2 = this.gpy.size();
        boolean bl = false;
        Iterator iterator = this.gpy.iterator();
        while (iterator.hasNext()) {
            asd asd2 = (asd)iterator.next();
            if (bl) {
                this.gpz.add(asd2.bzi());
                continue;
            }
            if (n2 > 3 && asd2.gli < n - 100) {
                iterator.remove();
                continue;
            }
            if (asd2.gli <= n) continue;
            bl = true;
            this.gpz.add(asd2.bzi());
        }
        return this.gpz.toArray(new asd[this.gpz.size()]);
    }
}

