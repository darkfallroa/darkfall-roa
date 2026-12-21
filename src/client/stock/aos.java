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

public class aos
extends amn {
    private final amx[] fsq;
    private LinkedList fsr = ner.rzo();
    private LinkedList fss = ner.rzo();
    private Map fky;
    private Set fst = ner.rzu();
    private boolean fkj;

    public aos(amx[] amxArray) {
        super(SFPersistenceWorkerType.LOAD_ALL_CITIES);
        this.fsq = amxArray;
    }

    public void aae(Collection collection) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllCities", "setCityGUIDs: Can't set city GUIDs while working");
        }
        this.fsr.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i = 0; i < 10; ++i) {
            this.fss.add((ann)this.aaj(new ann()));
        }
    }

    @Override
    public void cleanUp() {
        for (ann ann2 : this.fss) {
            this.aai(ann2);
        }
        this.fss.clear();
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
            if (amt2 instanceof ann) {
                ann ann2 = (ann)amt2;
                this.fss.add(ann2);
            }
        } else {
            ann ann3 = (ann)amt2;
            SFGUID sFGUID = ann3.bod();
            if (sFGUID == null) {
                nhv.aav(5, "SFPersistenceWorkerLoadAllCities", "childWorkerCompleted: CityGUID is null in city loaded by " + String.valueOf(ann3));
            } else {
                this.fst.add(ann3.bod());
            }
            this.fss.add(ann3);
        }
        this.brm();
    }

    @Override
    protected void bmk() {
        this.fky = null;
        this.fkj = false;
        this.fst.clear();
    }

    @Override
    protected void bmj() {
        if (!this.brl()) {
            this.adx("Could not load cities from file");
            return;
        }
        this.brm();
    }

    private boolean brl() {
        this.fky = ner.rzk();
        lts lts2 = new lts();
        ltt ltt2 = new ltt();
        List list = lts2.qop();
        for (String string : list) {
            bml bml2 = ltt2.bhr(string);
            if (bml2 == null) {
                nhv.aav(5, "SFPersistenceWorkerLoadAllCities", "loadCitiesFromFile: Could not parse " + string);
                this.fky = null;
                return false;
            }
            if (this.fky.containsKey(bml2.dxa().toLowerCase())) {
                nhv.aav(5, "SFPersistenceWorkerLoadAllCities", "loadCitiesFromFile: City " + bml2.dxa() + " already found");
                this.fky = null;
                return false;
            }
            bml2.ajn(string);
            this.fky.put(bml2.dxa().toLowerCase(), bml2);
        }
        return true;
    }

    private final void brm() {
        Object object;
        if (!this.fkj) {
            while (!this.fss.isEmpty() && !this.fsr.isEmpty()) {
                object = (ann)this.fss.pollFirst();
                ((ann)object).ahh((SFGUID)this.fsr.pollFirst());
                ((ann)object).aag(this.fky);
                this.aaa((amt)object);
            }
        }
        if (this.fkj) {
            if (this.fss.size() == 10) {
                this.adx("Child Error");
            }
            return;
        }
        if (!this.fsr.isEmpty()) {
            return;
        }
        if (this.fss.size() < 10) {
            return;
        }
        if (this.fky.isEmpty()) {
            this.adx(null);
            return;
        }
        object = ner.rzk();
        for (amx amx2 : this.fsq) {
            object.put(amx2.fgj.NodeID, 0);
        }
        for (SFGUID sFGUID : this.fst) {
            object.put(sFGUID.getNodeID(), (Integer)object.get(sFGUID.getNodeID()) + 1);
        }
        for (bml bml2 : this.fky.values()) {
            int n = Integer.MAX_VALUE;
            int n2 = -1;
            for (Map.Entry entry : object.entrySet()) {
                if ((Integer)entry.getValue() >= n) continue;
                n = (Integer)entry.getValue();
                n2 = (Integer)entry.getKey();
            }
            if (n2 == -1) {
                nhv.aav(5, "SFPersistenceWorkerLoadAllCities", "loadMore: No GL servers?");
                this.adx("Internal Error");
                return;
            }
            fjp fjp2 = (fjp)this.MessageDelegator.aap(22278, this.getGUID(), net.acu(net.dob, n2));
            fjp2.kxo = bml2.eaa();
            this.MessageDelegator.abc(fjp2);
            object.put(n2, (Integer)object.get(n2) + 1);
        }
        this.adx(null);
    }
}

