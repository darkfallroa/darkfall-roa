// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class des {
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public boolean aac(njb njb2) {
        if (!njb2.sjf()) {
            return false;
        }
        if (ResourceTree.adz(njb2.getType(), SFResourceConstants.uro)) {
            return true;
        }
        if (ResourceTree.adz(njb2.getType(), SFResourceConstants.ujb)) {
            return this.aad(njb2);
        }
        if (ResourceTree.adz(njb2.getType(), SFResourceConstants.uka)) {
            return this.aad(njb2);
        }
        if (ResourceTree.adz(njb2.getType(), SFResourceConstants.utb)) {
            return true;
        }
        if (ResourceTree.adz(njb2.getType(), SFResourceConstants.ugp)) {
            return true;
        }
        if (ResourceTree.adz(njb2.getType(), SFResourceConstants.ugq)) {
            return true;
        }
        if (njb2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_NONE) {
            return true;
        }
        return !njb2.kfe().equalsIgnoreCase("NULL");
    }

    public void aab(String string, List list) {
        this.aaa(string, 0, list);
    }

    public void aaa(String string, int n, List list) {
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFResourceTypeChecker", "checkPartialName() PartialName is invalid.");
            return;
        }
        if (n < 0) {
            nhv.aav(5, "SFResourceTypeChecker", "checkPartialName() Quantity is invalid.");
            return;
        }
        if (list == null) {
            nhv.aav(5, "SFResourceTypeChecker", "checkPartialName() EquipmentItems is null.");
            return;
        }
        ngx ngx2 = ResourceTree.sgl();
        if (ngx2 == null) {
            nhv.aav(5, "SFResourceTypeChecker", "checkPartialName() RootNode is null.");
            return;
        }
        this.aaa(ngx2, string.toLowerCase(), n, list);
    }

    public void aaa(njb njb2, List list, int n, boolean bl, int n2) {
        assert (njb2 != null);
        assert (list != null);
        assert (n >= 0);
        assert (n2 >= 0);
        njb njb3 = (njb)ResourceTree.aag(njb2);
        while (njb3 != null) {
            if (this.aac(njb3)) {
                ddr ddr2 = new ddr();
                ddr2.ResourceType = njb3.getType();
                ddr2.twr = bl;
                if (n > 0 && njb3.fnz()) {
                    ddr2.gjm = n;
                }
                if (!ddr2.twr) {
                    ddr2.tws = n2;
                }
                list.add(ddr2);
                if (n > 0 && !njb2.fnz()) {
                    for (int i = 1; i < n; ++i) {
                        list.add(ddr2.ifo());
                    }
                }
            }
            this.aaa(njb3, list, n, bl, n2);
            njb3 = (njb)ResourceTree.aah(njb3);
        }
    }

    public void aaa(int n, int n2, boolean bl, List list) {
        this.aaa(n, n2, bl, 0, list);
    }

    public void aaa(int n, int n2, boolean bl, int n3, List list) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceTypeChecker", "checkResourceType() ResourceType is invalid.");
            return;
        }
        if (n2 < 0) {
            nhv.aav(5, "SFResourceTypeChecker", "checkResourceType() Quantity is invalid.");
            return;
        }
        if (list == null) {
            nhv.aav(5, "SFResourceTypeChecker", "checkResourceType() EquipmentItems list is null.");
            return;
        }
        boolean bl2 = false;
        bl2 = ResourceTree.adz(n, SFResourceConstants.uky);
        njb njb2 = (njb)ResourceTree.dxj(n);
        ddr ddr2 = null;
        if (bl2) {
            if (this.aac(njb2)) {
                ddr2 = new ddr();
                ddr2.ResourceType = n;
                ddr2.twr = bl;
                if (n2 > 0 && njb2.fnz()) {
                    ddr2.gjm = n2;
                }
                if (!ddr2.twr) {
                    ddr2.tws = n3;
                }
                list.add(ddr2);
                if (n2 > 0 && !njb2.fnz()) {
                    for (int i = 1; i < n2; ++i) {
                        list.add(ddr2.ifo());
                    }
                }
            }
            if (ResourceTree.aag(njb2) != null) {
                this.aaa(njb2, list, n2, bl, n3);
            }
        } else {
            ddr2 = new ddr();
            ddr2.ResourceType = n;
            ddr2.twr = bl;
            if (n2 > 0 && njb2.fnz()) {
                ddr2.gjm = n2;
            }
            if (!ddr2.twr) {
                ddr2.tws = n3;
            }
            list.add(ddr2);
            if (n2 > 0 && !njb2.fnz()) {
                for (int i = 1; i < n2; ++i) {
                    list.add(ddr2.ifo());
                }
            }
        }
    }

    private void aaa(ngx ngx2, String string, int n, List list) {
        njb njb2 = (njb)ResourceTree.aag(ngx2);
        while (njb2 != null) {
            if (njb2.getName().toLowerCase().indexOf(string) >= 0) {
                this.aaa(njb2.getType(), n, false, list);
            }
            this.aaa(njb2, string, n, list);
            njb2 = (njb)ResourceTree.aah(njb2);
        }
    }

    private boolean aad(njb njb2) {
        Map map2 = SFGamelogicInfo.dxa(SFResourceConstants.uew);
        return map2.containsKey(new cpp(njb2.getType()));
    }
}

