// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class ksy
extends liu {
    private final ibt[] Xm;
    private LinkedList aY = kvs.cgD();
    private LinkedList Xn = kvs.cgD();
    private Map hQZ;
    private Set kJP = kvs.cgK();
    private boolean ba;

    public ksy(ibt[] ibtArray) {
        super(SFPersistenceWorkerType.LOAD_ALL_CITIES);
        this.Xm = ibtArray;
    }

    public void p(Collection collection) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadAllCities", "setCityGUIDs: Can't set city GUIDs while working");
        }
        this.aY.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i2 = 0; i2 < 10; ++i2) {
            this.Xn.add(this.c(new hax()));
        }
    }

    @Override
    public void cleanUp() {
        for (hax hax2 : this.Xn) {
            this.b(hax2);
        }
        this.Xn.clear();
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
            if (jqk2 instanceof hax) {
                hax hax2 = (hax)jqk2;
                this.Xn.add(hax2);
            }
        } else {
            hax hax3 = (hax)jqk2;
            SFGUID sFGUID = hax3.el();
            if (sFGUID == null) {
                dkh.c(5, "SFPersistenceWorkerLoadAllCities", "childWorkerCompleted: CityGUID is null in city loaded by " + hax3);
            } else {
                this.kJP.add(hax3.el());
            }
            this.Xn.add(hax3);
        }
        this.z();
    }

    @Override
    protected void x() {
        this.hQZ = null;
        this.ba = false;
        this.kJP.clear();
    }

    @Override
    protected void y() {
        if (!this.cfZ()) {
            this.pI("Could not load cities from file");
            return;
        }
        this.z();
    }

    private boolean cfZ() {
        this.hQZ = kvs.cgz();
        jkb jkb2 = new jkb();
        aie aie2 = new aie();
        List list = jkb2.nj();
        for (String string : list) {
            alr alr2 = aie2.cd(string);
            if (alr2 == null) {
                dkh.c(5, "SFPersistenceWorkerLoadAllCities", "loadCitiesFromFile: Could not parse " + string);
                this.hQZ = null;
                return false;
            }
            if (this.hQZ.containsKey(alr2.pe().toLowerCase())) {
                dkh.c(5, "SFPersistenceWorkerLoadAllCities", "loadCitiesFromFile: City " + alr2.pe() + " already found");
                this.hQZ = null;
                return false;
            }
            alr2.cp(string);
            this.hQZ.put(alr2.pe().toLowerCase(), alr2);
        }
        return true;
    }

    private final void z() {
        Object object;
        if (!this.ba) {
            while (!this.Xn.isEmpty() && !this.aY.isEmpty()) {
                object = (hax)this.Xn.pollFirst();
                ((hax)object).aK((SFGUID)this.aY.pollFirst());
                ((hax)object).s(this.hQZ);
                this.d((jqk)object);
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
        if (this.hQZ.isEmpty()) {
            this.pI(null);
            return;
        }
        object = kvs.cgz();
        for (ibt ibt2 : this.Xm) {
            object.put(ibt2.iIX.NodeID, 0);
        }
        for (SFGUID sFGUID : this.kJP) {
            object.put(sFGUID.getNodeID(), (Integer)object.get(sFGUID.getNodeID()) + 1);
        }
        for (alr alr2 : this.hQZ.values()) {
            int n2 = Integer.MAX_VALUE;
            int n3 = -1;
            for (Map.Entry entry : object.entrySet()) {
                if ((Integer)entry.getValue() >= n2) continue;
                n2 = (Integer)entry.getValue();
                n3 = (Integer)entry.getKey();
            }
            if (n3 == -1) {
                dkh.c(5, "SFPersistenceWorkerLoadAllCities", "loadMore: No GL servers?");
                this.pI("Internal Error");
                return;
            }
            dup dup2 = (dup)this.MessageDelegator.a(22278, this.getGUID(), bvd.i(bvd.cWe, n3));
            dup2.aHa = alr2.zo();
            this.MessageDelegator.d(dup2);
            object.put(n3, (Integer)object.get(n3) + 1);
        }
        this.pI(null);
    }
}

