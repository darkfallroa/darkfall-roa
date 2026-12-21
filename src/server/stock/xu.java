// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class xu
extends liu {
    private final ibt[] Xm;
    private LinkedList aY = kvs.cgD();
    private LinkedList Xn = kvs.cgD();
    private Set Xo = kvs.cgA();
    private boolean ba;
    private String ml;
    private int Xp = -1;

    public xu(ibt[] ibtArray) {
        super(SFPersistenceWorkerType.LOAD_ALL_FORTRESSES);
        this.Xm = ibtArray;
    }

    public void b(Collection collection) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadAllFortresses", "setFortressGUIDs: Can't set fortress GUIDs while working");
            assert (false);
            return;
        }
        this.aY.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i2 = 0; i2 < 5; ++i2) {
            this.Xn.add(this.c(new gym()));
        }
    }

    @Override
    public void cleanUp() {
        for (gym gym2 : this.Xn) {
            this.b(gym2);
        }
        this.Xn.clear();
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
            if (jqk2 instanceof gym) {
                gym gym2 = (gym)jqk2;
                this.Xn.add(gym2);
            }
        } else {
            gym gym3 = (gym)jqk2;
            SFGUID sFGUID = gym3.Z();
            if (sFGUID == null) {
                dkh.c(5, "SFPersistenceWorkerLoadAllFortresses", "childWorkerCompleted: FortressGUID is null in fortress loaded by " + gym3);
            }
            this.Xn.add(gym3);
        }
        this.z();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24834: {
                this.a((jux)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private int pZ() {
        int n2 = this.Xm[this.Xp].iIX.NodeID;
        ++this.Xp;
        if (this.Xp >= this.Xm.length) {
            this.Xp = 0;
        }
        return n2;
    }

    @Override
    protected void x() {
        this.Xo.clear();
        this.ba = false;
        this.ml = null;
        this.Xp = new Random().nextInt(this.Xm.length);
    }

    @Override
    protected void y() {
        if (!this.qa()) {
            this.pI("Could not load fortresses from file");
            return;
        }
        this.z();
    }

    private boolean qa() {
        hef hef2 = new hef();
        List list = hef2.nj();
        for (String string : list) {
            this.Xo.add(string.toLowerCase());
        }
        return true;
    }

    private final void z() {
        if (!this.ba) {
            while (!this.Xn.isEmpty() && !this.aY.isEmpty()) {
                gym gym2 = (gym)this.Xn.pollFirst();
                gym2.aK((SFGUID)this.aY.pollFirst());
                gym2.p(this.Xo);
                gym2.yh(this.pZ());
                this.d(gym2);
            }
        }
        if (this.ba) {
            if (this.Xn.size() == 5) {
                this.pI("Child Error");
            }
            return;
        }
        if (!this.aY.isEmpty()) {
            return;
        }
        if (this.Xn.size() < 5) {
            return;
        }
        if (this.Xo.isEmpty()) {
            this.pI(null);
            return;
        }
        for (String string : this.Xo) {
            int n2 = this.pZ();
            hss hss2 = (hss)this.MessageDelegator.a(24833, this.getGUID(), bvd.i(bvd.cWN, n2));
            hss2.iyy = string;
            this.MessageDelegator.w(hss2);
        }
    }

    private void a(jux jux2) {
        boolean bl2 = this.Xo.remove(jux2.iyy);
        if (!bl2) {
            dkh.c(5, "SFPersistenceWorkerLoadAllFortresses", "handleFortressSystemCreateResponse: Response for unknown file " + jux2.iyy);
            if (this.ml == null) {
                this.ml = "Fortress create response for unknown fortress " + jux2.iyy;
            }
        } else if (!jux2.fm) {
            dkh.c(5, "SFPersistenceWorkerLoadAllFortresses", "handleFortressSystemCreateResponse: Failed to create fortress " + jux2.iyy);
            if (this.ml == null) {
                this.ml = "Fortress create failed for fortress " + jux2.iyy;
            }
        }
        if (this.Xo.isEmpty()) {
            this.pI(this.ml);
        }
    }
}

