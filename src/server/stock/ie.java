// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer$SFAITimerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ie
extends esw
implements lct {
    private static final double ne = 45.0;
    private static final double nf = 60.0;
    private static final ie ng = new ie();
    private static int nh;
    private final Map ni = kvs.cgz();
    private final cir nj = new cir();

    public static ie fF() {
        return ng;
    }

    private ie() {
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.nj.clear();
        this.ni.clear();
    }

    public int a(int n2, SFVector3 sFVector3, jei jei2) {
        if (sFVector3 == null) {
            return -1;
        }
        if (jei2 == null) {
            return -1;
        }
        SFGUID sFGUID = bvd.i(bvd.cWP, bvd.cVV.getNodeID());
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.GUID, sFGUID);
        lkj2.j(++nh);
        lkj2.ResourceType = n2;
        lkj2.dBb = null;
        lkj2.dBa = true;
        lkj2.Position = sFVector3.createCopy();
        lkj2.Rotation = new jei(jei2);
        lkj2.lmJ = 60.0;
        this.MessageDelegator.w(lkj2);
        this.ni.put(nh, null);
        return nh;
    }

    public void a(int n2, int n3, SFVector3 sFVector3, jei jei2) {
        if (sFVector3 == null) {
            return;
        }
        if (jei2 == null) {
            return;
        }
        if (this.ni.containsKey(n2)) {
            return;
        }
        SFGUID sFGUID = bvd.i(bvd.cWP, bvd.cVV.getNodeID());
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.GUID, sFGUID);
        lkj2.j(n2);
        lkj2.ResourceType = n3;
        lkj2.dBb = null;
        lkj2.dBa = true;
        lkj2.Position = sFVector3.createCopy();
        lkj2.Rotation = new jei(jei2);
        lkj2.lmJ = 60.0;
        this.MessageDelegator.w(lkj2);
        this.ni.put(n2, null);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.j(sFGameTime.TotalTime);
    }

    public SFGUID ah(int n2) {
        return (SFGUID)this.ni.get(n2);
    }

    public boolean ai(int n2) {
        return this.ni.get(n2) != null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.nj.a(45.0, lzj.a(SFAITimer$SFAITimerType.UPDATE_GPO, false));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25346: {
                this.a((dh)sFMessageBase);
                break;
            }
            case 12548: {
                this.a((kpu)sFMessageBase);
            }
        }
    }

    public void fG() {
        for (SFGUID sFGUID : this.ni.values()) {
            this.t(sFGUID);
        }
        this.ni.clear();
    }

    public void aj(int n2) {
        this.t((SFGUID)this.ni.remove(n2));
    }

    private void j(double d2) {
        List list = this.nj.W(d2);
        if (list == null) {
            return;
        }
        for (hkg hkg2 : list) {
            switch (hkg2.brR()) {
                case UPDATE_GPO: {
                    this.k(d2);
                }
            }
        }
    }

    private void a(kpu kpu2) {
        kcj kcj2 = kpu2.kGu;
        if (kcj2 == null) {
            return;
        }
        int n2 = kcj2.Type;
        switch (n2) {
            case 5: {
                Iterator iterator = this.ni.entrySet().iterator();
                while (iterator.hasNext()) {
                    Map.Entry entry = iterator.next();
                    if (!((SFGUID)entry.getValue()).equals(kcj2.TargetObjectGUID)) continue;
                    this.t((SFGUID)entry.getValue());
                    iterator.remove();
                    return;
                }
                break;
            }
        }
    }

    private void a(dh dh2) {
        this.ni.put(dh2.ac(), dh2.fo);
        sg sg2 = (sg)this.MessageDelegator.a(12545, this.GUID, dh2.fo);
        sg2.NP = this.GUID;
        sg2.NQ = new int[]{5};
        this.MessageDelegator.w(sg2);
    }

    private void t(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = bvd.i(bvd.cWP, bvd.cVV.getNodeID());
        kdc kdc2 = (kdc)this.MessageDelegator.a(25347, this.GUID, sFGUID2);
        kdc2.apc = false;
        kdc2.fo = sFGUID;
        this.MessageDelegator.w(kdc2);
    }

    private void k(double d2) {
        this.nj.a(d2 + 45.0, lzj.a(SFAITimer$SFAITimerType.UPDATE_GPO, false));
        SFGUID sFGUID = bvd.i(bvd.cWP, bvd.cVV.getNodeID());
        for (SFGUID sFGUID2 : this.ni.values()) {
            if (sFGUID2 == null) continue;
            jju jju2 = (jju)this.MessageDelegator.a(25348, this.GUID, sFGUID);
            jju2.jGQ = 60.0;
            jju2.fo = sFGUID2;
            this.MessageDelegator.w(jju2);
        }
    }
}

