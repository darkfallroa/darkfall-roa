// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class hax
extends liu {
    private SFGUID jR;
    private Map hQZ;
    private fdt hRa;
    private man hRb;
    private aor hRc;

    public hax() {
        super(SFPersistenceWorkerType.LOAD_ONE_CITY);
    }

    public void aK(SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadOneCity", "setPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.jR = sFGUID;
    }

    public void s(Map map2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadOneCity", "setCitiesFromFile: Can't set city map while working");
            assert (false);
            return;
        }
        this.hQZ = map2;
    }

    public SFGUID el() {
        if (this.hRa == null) {
            return null;
        }
        return this.hRa.kb;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hRb = (man)this.c(new man());
        this.hRc = (aor)this.c(new aor());
    }

    @Override
    public void cleanUp() {
        this.b(this.hRb);
        this.b(this.hRc);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Child Error");
            return;
        }
        if (jqk2 == this.hRb) {
            this.hRa = (fdt)this.hRb.cuP();
            alr alr2 = (alr)this.hQZ.remove(this.hRa.fXT.pe().toLowerCase());
            if (alr2 == null) {
                this.pI("Could not find city '" + this.hRa.fXT.pe() + "' in config city list");
                return;
            }
            this.a(this.hRa, alr2);
            this.hRc.a(this.hRa, this.jR);
            this.hRc.bA(bvd.i(bvd.cXs, this.hRa.kb.getNodeID()));
            this.d(this.hRc);
        } else if (jqk2 == this.hRc) {
            this.pI(null);
        } else {
            dkh.c(5, "SFPersistenceWorkerLoadOneCity", "resetWorker: Unhandled worker " + jqk2);
            assert (false);
            return;
        }
    }

    @Override
    protected void x() {
        this.hRa = null;
    }

    @Override
    protected void y() {
        if (this.jR == null) {
            this.pI("No persistence GUID set");
            assert (false);
            return;
        }
        if (this.hQZ == null) {
            this.pI("CitiesFromFile not set");
            return;
        }
        this.hRb.a(fdt.class, this.jR);
        this.d(this.hRb);
    }

    private void a(fdt fdt2, alr alr2) {
        int n2;
        Object object;
        alr alr3 = fdt2.aNz().fXY;
        int n3 = 0;
        boolean bl2 = false;
        List list = alr3.zk();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            object = (gfh)iterator.next();
            boolean bl3 = false;
            for (gfh gfh2 : alr2.zk()) {
                if (((gfh)object).bdb() == null) {
                    if (!gfh2.bcM().equals(((gfh)object).bcM()) || !gfh2.getPosition().equalsEpsilon(((gfh)object).getPosition()) || !gfh2.getRotation().bPb().equalsEpsilon(((gfh)object).getRotation().bPb())) continue;
                    ((gfh)object).hP(gfh2.bdb());
                    bl3 = true;
                    break;
                }
                if (!((gfh)object).bdb().equals(gfh2.bdb())) continue;
                ((gfh)object).setPosition(gfh2.getPosition());
                ((gfh)object).setRotation(gfh2.getRotation());
                bl3 = true;
                break;
            }
            if (bl3) {
                ++n3;
                continue;
            }
            iterator.remove();
            bl2 = true;
        }
        object = kvs.cgy();
        for (Object object2 : alr2.zk()) {
            boolean bl4 = false;
            for (gfh gfh3 : alr3.zk()) {
                if (gfh3.bdb() == null) {
                    if (!((gfh)object2).bcM().equals(gfh3.bcM()) || !((gfh)object2).getPosition().equalsEpsilon(gfh3.getPosition()) || !((gfh)object2).getRotation().bPb().equalsEpsilon(gfh3.getRotation().bPb())) continue;
                    bl4 = true;
                    break;
                }
                if (!gfh3.bdb().equals(((gfh)object2).bdb())) continue;
                bl4 = true;
                break;
            }
            if (bl4) continue;
            ((gfh)object2).bcH();
            object.add(object2);
        }
        if (!object.isEmpty()) {
            list.addAll(object);
            bl2 = true;
        }
        if (bl2) {
            alr3.v(list);
        }
        fdt2.fXT = new euw(alr3);
        int n4 = alr2.zk().size();
        if (n4 != (n2 = alr3.zk().size()) || n4 != n3 || n2 != n3) {
            dkh.c(5, "SFPersistenceWorkerLoadOneCity", "modifyCity: Element counts are different! MatchingElementsCount: " + n3 + ". Elements from File: " + alr2.zk().size() + ". Elements from Persistence: " + alr3.zk().size() + ".  City = [" + alr3.pe() + "]");
        }
    }
}

