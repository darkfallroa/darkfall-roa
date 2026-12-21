// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class iea
extends bph {
    private String jF = null;
    private List iMd = kvs.Il(5);
    private List dCz = kvs.Il(2);

    public iea() {
        super(7);
        this.hdM = SFStateObjectConstants$StateObjectTypes.ANIMATED_MESH;
    }

    public final void B(String string) {
        this.jF = string;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 5: {
                return "AnimationFileName";
            }
            case 6: {
                return "AnimationData";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        if (cps2.caC() == 12041) {
            super.a(cps2, n2);
            return;
        }
        if (cps2.caC() != 12033) {
            dkh.c(5, "SFAnimatedMeshStateObject", "handleUpdateMessage() Invalid updatemessage received: " + cps2.getClass().getName());
            return;
        }
        bza bza2 = (bza)cps2;
        boolean bl2 = false;
        if ((bza2.RV & 1) > 0) {
            aad aad2 = new aad();
            aad2.UL = bza2.UL;
            aad2.abQ = bza2.abQ;
            aad2.wb = n2;
            this.iMd.add(aad2);
            this.bg(6, n2);
            bl2 = true;
        }
        if (bl2) {
            this.baU();
        }
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 5: {
                cho cho2 = new cho();
                cho2.tj = n2;
                cho2.Value = this.jF;
                return cho2;
            }
            case 6: {
                kes kes2 = new kes();
                kes2.tj = n2;
                kes2.knI = this.BL(n3);
                return kes2;
            }
        }
        return super.h(n2, n3);
    }

    private aad[] BL(int n2) {
        this.dCz.clear();
        int n3 = this.iMd.size();
        boolean bl2 = false;
        Iterator iterator = this.iMd.iterator();
        while (iterator.hasNext()) {
            aad aad2 = (aad)iterator.next();
            if (bl2) {
                this.dCz.add(aad2.ra());
                continue;
            }
            if (n3 > 3 && aad2.wb < n2 - 100) {
                iterator.remove();
                continue;
            }
            if (aad2.wb <= n2) continue;
            bl2 = true;
            this.dCz.add(aad2.ra());
        }
        return this.dCz.toArray(new aad[this.dCz.size()]);
    }
}

