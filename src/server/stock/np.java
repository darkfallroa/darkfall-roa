// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFVector3;

class np {
    List HI = kvs.cgy();
    SFVector3 Position = null;
    SFVector3 Rotation = null;
    final /* synthetic */ fhm HJ;

    private np(fhm fhm2) {
        this.HJ = fhm2;
    }

    public void saveState() {
        if (this.HI.size() > 0) {
            this.HI.clear();
        }
        gqn gqn2 = lvd.c(this.HJ.LC).Pq();
        for (cxw cxw2 : gqn2.bib()) {
            this.HI.add(cxw2);
        }
        this.Position = gqn2.getPosition();
        this.Rotation = gqn2.getRotation().bPb();
    }

    public void restoreState() {
        kof kof2;
        SFObjectSpaceManager sFObjectSpaceManager = lvd.a(this.HJ.LC);
        gqn gqn2 = lvd.c(this.HJ.LC).Pq();
        lvd.c(this.HJ.LC).b(gqn2.getGUID(), "shaderdefault.xml", true);
        ArrayList arrayList = kvs.cgy();
        while (gqn2.bih().size() > 0) {
            Iterator iterator = (kof)gqn2.bih().get(0);
            arrayList.add(iterator);
            gqn2.bv(((kof)((Object)iterator)).getGUID());
        }
        gqn2.bim();
        for (Object object : this.HI) {
            kof2 = sFObjectSpaceManager.br(((cxw)object).alC());
            gqn2.a(kof2, false);
            gqn2.a(((cxw)object).alC(), ((cxw)object).alD(), ((cxw)object).alE());
            arrayList.remove(kof2);
        }
        if (gqn2.getGUID().equals(act.sS())) {
            lvd.c(this.HJ.LC).b(gqn2.getGUID(), "ShaderSelected.xml", false);
        }
        gqn2.i(this.Position, this.Rotation);
        for (Object object : arrayList) {
            if (!(object instanceof izh)) continue;
            kof2 = (izh)object;
            ((izh)kof2).i(((izh)kof2).getPosition(), ((izh)kof2).getRotation().bPb());
        }
    }

    /* synthetic */ np(fhm fhm2, ltf ltf2) {
        this(fhm2);
    }
}

