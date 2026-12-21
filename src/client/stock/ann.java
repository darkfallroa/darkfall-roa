// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class ann
extends amn {
    private SFGUID fid;
    private Map fky;
    private mbl fkz;
    private aqe fla;
    private apr flb;

    public ann() {
        super(SFPersistenceWorkerType.LOAD_ONE_CITY);
    }

    public void ahh(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneCity", "setPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.fid = sFGUID;
    }

    public void aag(Map map2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneCity", "setCitiesFromFile: Can't set city map while working");
            assert (false);
            return;
        }
        this.fky = map2;
    }

    public SFGUID bod() {
        if (this.fkz == null) {
            return null;
        }
        return this.fkz.lms;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fla = (aqe)this.aaj(new aqe());
        this.flb = (apr)this.aaj(new apr());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fla);
        this.aai(this.flb);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            return;
        }
        if (amt2 == this.fla) {
            this.fkz = (mbl)this.fla.bsz();
            bml bml2 = (bml)this.fky.remove(this.fkz.bjbp.dxa().toLowerCase());
            if (bml2 == null) {
                nhv.aav(3, "SFPersistenceWorkerLoadOneCity", "childWorkerCompleted() City '" + this.fkz.bjbp.dxa() + "' is not in this run's city list (tile not hosted by the active zone config) - skipping.");
                this.adx(null);
                return;
            }
            this.aaa(this.fkz, bml2);
            this.flb.aac(this.fkz, this.fid);
            this.flb.ahl(net.acu(net.bpcc, this.fkz.lms.getNodeID()));
            this.aaa(this.flb);
        } else if (amt2 == this.flb) {
            this.adx(null);
        } else {
            nhv.aav(5, "SFPersistenceWorkerLoadOneCity", "resetWorker: Unhandled worker " + String.valueOf(amt2));
            assert (false);
            return;
        }
    }

    @Override
    protected void bmk() {
        this.fkz = null;
    }

    @Override
    protected void bmj() {
        if (this.fid == null) {
            this.adx("No persistence GUID set");
            assert (false);
            return;
        }
        if (this.fky == null) {
            this.adx("CitiesFromFile not set");
            return;
        }
        this.fla.aaa(mbl.class, this.fid);
        this.aaa(this.fla);
    }

    private void aaa(mbl mbl2, bml bml2) {
        int n;
        Object object;
        bml bml3 = mbl2.qsh().aggw;
        int n2 = 0;
        boolean bl = false;
        List list = bml3.dzu();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            object = (bmk)iterator.next();
            boolean bl2 = false;
            for (bmk bmk2 : bml2.dzu()) {
                if (((bmk)object).dzm() == null) {
                    if (!bmk2.dyy().equals(((bmk)object).dyy()) || !bmk2.getPosition().equalsEpsilon(((bmk)object).getPosition()) || !bmk2.getRotation().shq().equalsEpsilon(((bmk)object).getRotation().shq())) continue;
                    ((bmk)object).aka(bmk2.dzm());
                    bl2 = true;
                    break;
                }
                if (!((bmk)object).dzm().equals(bmk2.dzm())) continue;
                ((bmk)object).setPosition(bmk2.getPosition());
                ((bmk)object).setRotation(bmk2.getRotation());
                ann.aaa((bmk)object, bmk2, list, bml3.dxa());
                bl2 = true;
                break;
            }
            if (bl2) {
                ++n2;
                continue;
            }
            iterator.remove();
            bl = true;
        }
        object = ner.rzj();
        for (Object object2 : bml2.dzu()) {
            boolean bl3 = false;
            for (bmk bmk3 : bml3.dzu()) {
                if (bmk3.dzm() == null) {
                    if (!((bmk)object2).dyy().equals(bmk3.dyy()) || !((bmk)object2).getPosition().equalsEpsilon(bmk3.getPosition()) || !((bmk)object2).getRotation().shq().equalsEpsilon(bmk3.getRotation().shq())) continue;
                    bl3 = true;
                    break;
                }
                if (!bmk3.dzm().equals(((bmk)object2).dzm())) continue;
                bl3 = true;
                break;
            }
            if (bl3) continue;
            ((bmk)object2).dyt();
            object.add(object2);
        }
        if (!object.isEmpty()) {
            list.addAll(object);
            bl = true;
        }
        if (bl) {
            bml3.abk(list);
        }
        mbl2.bjbp = new mbp(bml3);
        int n3 = bml2.dzu().size();
        if (n3 != (n = bml3.dzu().size()) || n3 != n2 || n != n2) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneCity", "modifyCity: Element counts are different! MatchingElementsCount: " + n2 + ". Elements from File: " + bml2.dzu().size() + ". Elements from Persistence: " + bml3.dzu().size() + ".  City = [" + bml3.dxa() + "]");
        }
    }

    public static boolean aaa(bmk bmk2, bmk bmk3, List list, String string) {
        String string2 = bmk3.dyy();
        String string3 = bmk2.dyy();
        if (string2 == null || string2.equalsIgnoreCase(string3)) {
            return false;
        }
        Object object = null;
        int n = SFGamelogicInfo.sby().arm(string2);
        if (n <= 0) {
            object = "is not in the resource tree";
        } else if (bmk3.dyw().ordinal() != bmk2.dzr()) {
            object = "is in " + String.valueOf((Object)bmk3.dyw()) + ", but the plot is saved in category " + bmk2.dzr();
        } else if (bmk2.dyv() || SFGamelogicInfo.sby().adz(n, SFResourceConstants.urw)) {
            object = "is a bindstone change, and the stone decides the kind of city";
        } else {
            bmk bmk4 = ann.aaa(bmk2, list);
            if (bmk4 != null) {
                object = "would strand [" + bmk4.dyy() + "] " + String.valueOf(bmk4.dzm()) + ", which requires [" + string3 + "]";
            }
        }
        if (object != null) {
            nhv.aav(4, "SFPersistenceWorkerLoadOneCity", "adoptStructureFromFile() City [" + string + "] plot " + String.valueOf(bmk2.dzm()) + ": the city file names [" + string2 + "], which " + (String)object + ". Keeping [" + string3 + "].");
            return false;
        }
        int n2 = bmk2.dxx();
        bmk2.ajl(string2);
        bmk2.aub(n);
        bmk2.clj();
        if (bmk2.dxx() > bmk2.dya()) {
            bmk2.aue(bmk2.dya());
        }
        nhv.aav(4, "SFPersistenceWorkerLoadOneCity", "adoptStructureFromFile() City [" + string + "] plot " + String.valueOf(bmk2.dzm()) + ": structure [" + string3 + "] -> [" + string2 + "] from the city file, level " + n2 + " -> " + bmk2.dxx() + ".");
        return true;
    }

    private static bmk aaa(bmk bmk2, List list) {
        int n = bmk2.dyx();
        String string = bmk2.dyy();
        for (bmk bmk3 : list) {
            Object object;
            int n2;
            Object[] objectArray;
            if (bmk3 == bmk2) continue;
            int[] nArray = bmk3.dzn();
            if (nArray != null && n > 0) {
                objectArray = nArray;
                int n3 = objectArray.length;
                for (n2 = 0; n2 < n3; ++n2) {
                    object = objectArray[n2];
                    if (object != n) continue;
                    return bmk3;
                }
            }
            if ((objectArray = bmk3.dzp()) == null || string == null) continue;
            Object[] objectArray2 = objectArray;
            n2 = objectArray2.length;
            for (object = 0; object < n2; ++object) {
                String string2 = objectArray2[object];
                if (!string.equalsIgnoreCase(string2)) continue;
                return bmk3;
            }
        }
        return null;
    }
}

