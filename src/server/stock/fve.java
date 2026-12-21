// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class fve {
    private static dux ResourceTree = hsj.bvJ();

    public boolean d(cex cex2) {
        if (!cex2.acY()) {
            return false;
        }
        if (ResourceTree.isDescendant(cex2.getType(), lft.lcu)) {
            return true;
        }
        if (ResourceTree.isDescendant(cex2.getType(), lft.kZU)) {
            return this.e(cex2);
        }
        if (ResourceTree.isDescendant(cex2.getType(), lft.lah)) {
            return this.e(cex2);
        }
        if (ResourceTree.isDescendant(cex2.getType(), lft.lcN)) {
            return true;
        }
        if (ResourceTree.isDescendant(cex2.getType(), lft.kZo)) {
            return true;
        }
        if (ResourceTree.isDescendant(cex2.getType(), lft.kZp)) {
            return true;
        }
        if (cex2.zr() == SFPaperdollConstants$LayerTypes.LAYER_NONE) {
            return true;
        }
        return !cex2.bv().equalsIgnoreCase("NULL");
    }

    public void a(String string, List list) {
        this.b(string, 0, list);
    }

    public void b(String string, int n2, List list) {
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFResourceTypeChecker", "checkPartialName() PartialName is invalid.");
            return;
        }
        if (n2 < 0) {
            dkh.c(5, "SFResourceTypeChecker", "checkPartialName() Quantity is invalid.");
            return;
        }
        if (list == null) {
            dkh.c(5, "SFResourceTypeChecker", "checkPartialName() EquipmentItems is null.");
            return;
        }
        fcv fcv2 = ResourceTree.awh();
        if (fcv2 == null) {
            dkh.c(5, "SFResourceTypeChecker", "checkPartialName() RootNode is null.");
            return;
        }
        this.a(fcv2, string.toLowerCase(), n2, list);
    }

    public void a(cex cex2, List list, int n2, boolean bl2, int n3) {
        assert (cex2 != null);
        assert (list != null);
        assert (n2 >= 0);
        assert (n3 >= 0);
        cex cex3 = (cex)ResourceTree.d(cex2);
        while (cex3 != null) {
            if (this.d(cex3)) {
                ft ft2 = new ft();
                ft2.ResourceType = cex3.getType();
                ft2.jX = bl2;
                if (n2 > 0 && cex3.zu()) {
                    ft2.jW = n2;
                }
                if (!ft2.jX) {
                    ft2.jY = n3;
                }
                list.add(ft2);
                if (n2 > 0 && !cex2.zu()) {
                    for (int i2 = 1; i2 < n2; ++i2) {
                        list.add(ft2.ef());
                    }
                }
            }
            this.a(cex3, list, n2, bl2, n3);
            cex3 = (cex)ResourceTree.e(cex3);
        }
    }

    public void a(int n2, int n3, boolean bl2, List list) {
        this.a(n2, n3, bl2, 0, list);
    }

    public void a(int n2, int n3, boolean bl2, int n4, List list) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceTypeChecker", "checkResourceType() ResourceType is invalid.");
            return;
        }
        if (n3 < 0) {
            dkh.c(5, "SFResourceTypeChecker", "checkResourceType() Quantity is invalid.");
            return;
        }
        if (list == null) {
            dkh.c(5, "SFResourceTypeChecker", "checkResourceType() EquipmentItems list is null.");
            return;
        }
        boolean bl3 = false;
        bl3 = ResourceTree.isDescendant(n2, lft.lau);
        cex cex2 = (cex)ResourceTree.pi(n2);
        ft ft2 = null;
        if (bl3) {
            if (this.d(cex2)) {
                ft2 = new ft();
                ft2.ResourceType = n2;
                ft2.jX = bl2;
                if (n3 > 0 && cex2.zu()) {
                    ft2.jW = n3;
                }
                if (!ft2.jX) {
                    ft2.jY = n4;
                }
                list.add(ft2);
                if (n3 > 0 && !cex2.zu()) {
                    for (int i2 = 1; i2 < n3; ++i2) {
                        list.add(ft2.ef());
                    }
                }
            }
            if (ResourceTree.d(cex2) != null) {
                this.a(cex2, list, n3, bl2, n4);
            }
        } else {
            ft2 = new ft();
            ft2.ResourceType = n2;
            ft2.jX = bl2;
            if (n3 > 0 && cex2.zu()) {
                ft2.jW = n3;
            }
            if (!ft2.jX) {
                ft2.jY = n4;
            }
            list.add(ft2);
            if (n3 > 0 && !cex2.zu()) {
                for (int i3 = 1; i3 < n3; ++i3) {
                    list.add(ft2.ef());
                }
            }
        }
    }

    private void a(fcv fcv2, String string, int n2, List list) {
        cex cex2 = (cex)ResourceTree.d(fcv2);
        while (cex2 != null) {
            if (cex2.getName().toLowerCase().indexOf(string) >= 0) {
                this.a(cex2.getType(), n2, false, list);
            }
            this.a(cex2, string, n2, list);
            cex2 = (cex)ResourceTree.e(cex2);
        }
    }

    private boolean e(cex cex2) {
        Map map2 = hsj.AL(lft.kYQ);
        return map2.containsKey(new irl(cex2.getType()));
    }
}

