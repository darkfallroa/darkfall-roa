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

public class dwj
extends liu {
    private final ibt[] Xm;
    private LinkedList aY = kvs.cgD();
    private LinkedList Xn = kvs.cgD();
    private Set eIi = kvs.cgA();
    private boolean ba;
    private String ml;
    private int Xp = -1;

    public dwj(ibt[] ibtArray) {
        super(SFPersistenceWorkerType.LOAD_ALL_PLAYER_VILLAGES);
        this.Xm = ibtArray;
    }

    public void g(Collection collection) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadAllPlayerVillages", "setVillageGUIDs: Can't set village GUIDs while working");
            assert (false);
            return;
        }
        this.aY.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i2 = 0; i2 < 10; ++i2) {
            this.Xn.add(this.c(new llk()));
        }
    }

    @Override
    public void cleanUp() {
        for (llk llk2 : this.Xn) {
            this.b(llk2);
        }
        this.Xn.clear();
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
            if (jqk2 instanceof llk) {
                llk llk2 = (llk)jqk2;
                this.Xn.add(llk2);
            }
        } else {
            llk llk3 = (llk)jqk2;
            SFGUID sFGUID = llk3.asC();
            if (sFGUID == null) {
                dkh.c(5, "SFPersistenceWorkerLoadAllPlayerVillages", "childWorkerCompleted: VillageGUID is null in village loaded by " + llk3);
            }
            this.Xn.add(llk3);
        }
        this.z();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24322: {
                this.a((eym)sFMessageBase);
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
        this.eIi.clear();
        this.ba = false;
        this.ml = null;
        this.Xp = new Random().nextInt(this.Xm.length);
    }

    @Override
    protected void y() {
        if (!this.awD()) {
            this.pI("Could not load villages from file");
            return;
        }
        this.z();
    }

    private boolean awD() {
        bcw bcw2 = new bcw();
        List list = bcw2.nj();
        for (String string : list) {
            this.eIi.add(string.toLowerCase());
        }
        return true;
    }

    private final void z() {
        if (!this.ba) {
            while (!this.Xn.isEmpty() && !this.aY.isEmpty()) {
                llk llk2 = (llk)this.Xn.pollFirst();
                llk2.aK((SFGUID)this.aY.pollFirst());
                llk2.y(this.eIi);
                llk2.yh(this.pZ());
                this.d(llk2);
            }
        }
        if (this.ba) {
            if (this.Xn.size() == 10) {
                this.pI("Child Error");
            }
            return;
        }
        if (!this.aY.isEmpty()) {
            return;
        }
        if (this.Xn.size() < 10) {
            return;
        }
        if (this.eIi.isEmpty()) {
            this.pI(null);
            return;
        }
        for (String string : this.eIi) {
            int n2 = this.pZ();
            iwz iwz2 = (iwz)this.MessageDelegator.a(24321, this.getGUID(), bvd.i(bvd.cWL, n2));
            iwz2.ezq = string;
            this.MessageDelegator.w(iwz2);
        }
    }

    private void a(eym eym2) {
        boolean bl2 = this.eIi.remove(eym2.KJ.toLowerCase());
        if (!bl2) {
            dkh.c(5, "SFPersistenceWorkerLoadAllPlayerVillages", "handlePlayerVillageCreateResponse: Response for unknown file " + eym2.KJ);
            if (this.ml == null) {
                this.ml = "Village create response for unknown village " + eym2.KJ;
            }
        } else if (!eym2.fm) {
            dkh.c(5, "SFPersistenceWorkerLoadAllPlayerVillages", "handlePlayerVillageCreateResponse: Failed to create village " + eym2.KJ);
            if (this.ml == null) {
                this.ml = "Village create failed for village " + eym2.KJ;
            }
        }
        if (this.eIi.isEmpty()) {
            this.pI(this.ml);
        }
    }
}

