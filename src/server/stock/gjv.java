// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gjv {
    public static final boolean bX = false;
    private final exv MessageDelegator;
    private boolean hqa = false;
    private int hqb;
    private static dux ResourceTree = hsj.bvJ();
    private static hdl hqc = new hdl(true);
    public static final String hqd = "paperdoll_container";
    public static final String hqe = "dynamic_container";
    public static final String hqf = "enchantment_container";
    public static final String hqg = "root_container";
    private static final String[] hqh = new String[]{"paperdoll_container", "dynamic_container", "enchantment_container", "root_container"};

    public static boolean kB(String string) {
        for (String string2 : hqh) {
            if (!string2.equals(string)) continue;
            return true;
        }
        return false;
    }

    public gjv(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public void a(lwx lwx2, hty hty2) {
        if (hty2 == null || lwx2 == null) {
            return;
        }
        lwx2.a(null);
        gxu gxu2 = (gxu)hty2.eR().rK();
        this.a(gxu2.ccW().api().xA(), lwx2, gxu2);
    }

    public void a(lwx lwx2, kna kna2) {
        if (kna2 == null || lwx2 == null) {
            return;
        }
        this.a(kna2.ccW().api().xA(), lwx2, kna2);
    }

    private void a(jyq jyq2, lwx lwx2, kna kna2) {
        lwx[] lwxArray = lwx2.lAa;
        if (lwxArray == null) {
            return;
        }
        for (lwx lwx3 : lwxArray) {
            dsy[] dsyArray;
            Object object;
            if (lwx3.lzY != null && lwx3.lzY.equals(hqd)) {
                this.a(kna2.ccW().apg(), lwx3, kna2);
                continue;
            }
            if (lwx3.lzY != null && lwx3.lzY.equals(hqf)) {
                this.a(kna2.ccW().api().xA(), lwx3, kna2);
                continue;
            }
            if (lwx3.lzY != null && lwx3.lzY.equals(hqe)) {
                this.a(kna2.ccW().api().xA(), lwx3, kna2);
                continue;
            }
            buk buk2 = new buk();
            buk2.jq(lwx3.cRt);
            buk2.aa(lwx3.jW);
            buk2.S(ResourceTree.getType(lwx3.lzY));
            buk2.dG(true);
            buk2.jo(lwx3.ka);
            buk2.setGUID(this.MessageDelegator.DT());
            cex cex2 = (cex)hsj.bvJ().pi(buk2.br());
            if (cex2 == null) {
                if (kna2 instanceof bp) {
                    object = ((jua)kna2).ccW().apg().bVU().xA();
                    this.a((jyq)object, lwx3, kna2);
                    continue;
                }
                dkh.c(5, this.getClass().getSimpleName(), "addItemToInventory() : Inventory is not SFInventoryPlayer. *NOT SUPPORTED*");
                continue;
            }
            buk2.a(cex2.zr());
            object = hqc.E(buk2.br(), true);
            ((kof)object).setGUID(buk2.getGUID());
            if (!lft.Kg(cex2.getType()) && (dsyArray = lwx3.jZ) != null && dsyArray.length > 0) {
                Map map2 = ((gcu)object).aup().getAttributeMap();
                for (dsy dsy2 : dsyArray) {
                    dsy dsy3 = (dsy)map2.get(dsy2.getType());
                    if (dsy3 == null) {
                        dsy2.a(null);
                        ((gcu)object).aup().d(dsy2);
                        continue;
                    }
                    dsy3.setValue(dsy2.getValue());
                }
            }
            if (buk2.eo() > 1) {
                ((gcu)object).aa(buk2.eo());
                ((gcu)object).bbh();
            }
            this.MessageDelegator.a((kof)object);
            boolean bl2 = kna2.a(buk2, jyq2.bVU());
            this.a(buk2, lwx3, kna2);
        }
    }

    public lwx a(kna kna2, int n2, boolean bl2) {
        return this.a(kna2, n2, 55, bl2);
    }

    public lwx a(hty hty2, int n2, boolean bl2) {
        return this.a(hty2, n2, 56, bl2);
    }

    public lwx b(hty hty2, int n2, boolean bl2) {
        return this.a(hty2, n2, 57, bl2);
    }

    public lwx c(hty hty2, int n2, boolean bl2) {
        return this.a(hty2, n2, 65, bl2);
    }

    private lwx a(hty hty2, int n2, int n3, boolean bl2) {
        if (hty2 == null) {
            return null;
        }
        kna kna2 = hty2.eR().rK();
        lwx lwx2 = this.a(kna2, n2, n3, bl2);
        return lwx2;
    }

    private lwx a(kna kna2, int n2, int n3, boolean bl2) {
        this.hqb = 0;
        aji aji2 = kna2.ccW().api();
        jyq jyq2 = aji2.xA();
        if (!(jyq2 instanceof agl)) {
            // empty if block
        }
        assert (jyq2 instanceof agl);
        agl agl2 = (agl)jyq2;
        lwx lwx2 = new lwx();
        lwx2.Mb = agl2.getGUID();
        lwx2.lzY = hqg;
        if (aji2.xz() == null) {
            return null;
        }
        this.a(aji2, lwx2, n2, n3, bl2);
        return lwx2;
    }

    private void a(aji aji2, lwx lwx2, int n2, int n3, boolean bl2) {
        Object object;
        Object object2;
        Object object3;
        List list = aji2.xz();
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = kvs.Il(list.size());
        Map map2 = kvs.cgz();
        for (Object object4 : list) {
            Object object5;
            object3 = ((aji)object4).xA();
            if (((jyq)object3).getGUID() == null) continue;
            if (!(object3 instanceof buk)) {
                if (object3 instanceof ewq) {
                    object2 = new lwx();
                    ((lwx)object2).Mb = ((jyq)object3).getGUID();
                    ((lwx)object2).lzY = hqd;
                    this.a((aji)object4, (lwx)object2, n2, n3, bl2);
                    arrayList.add(object2);
                    continue;
                }
                if (object3 instanceof lnh) {
                    object2 = new lwx();
                    ((lwx)object2).Mb = ((jyq)object3).getGUID();
                    ((lwx)object2).lzY = hqf;
                    this.a((aji)object4, (lwx)object2, n2, n3, bl2);
                    arrayList.add(object2);
                    continue;
                }
                if (object3 instanceof lbi) {
                    object2 = new lwx();
                    ((lwx)object2).Mb = ((jyq)object3).getGUID();
                    ((lwx)object2).lzY = hqe;
                    this.a((aji)object4, (lwx)object2, n2, n3, bl2);
                    arrayList.add(object2);
                    continue;
                }
                assert (false);
                continue;
            }
            object2 = (buk)object3;
            object = new lwx();
            ((lwx)object).Mb = ((jyq)object2).getGUID();
            ((lwx)object).cRt = ((buk)object2).WS();
            ((lwx)object).ka = ((buk)object2).WQ();
            ((lwx)object).jW = ((buk)object2).eo();
            ((lwx)object).lzY = ((buk)object2).getResourceName();
            ((lwx)object).cRu = true;
            this.a((aji)object4, (lwx)object, n2, n3, bl2);
            arrayList.add(object);
            if (((buk)object2).zu()) {
                ((lwx)object).jZ = new dsy[0];
                continue;
            }
            if (bl2 && ((jyq)object2).getGUID().getNodeID() != bvd.cSg) {
                object5 = (List)map2.get(((jyq)object2).getGUID().getNodeID());
                if (object5 == null) {
                    object5 = kvs.cgy();
                    map2.put(((jyq)object2).getGUID().getNodeID(), object5);
                }
                object5.add(((jyq)object2).getGUID());
                continue;
            }
            object5 = ((guv)this.MessageDelegator).bkz().br(((jyq)object2).getGUID());
            if (object5 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "getInventoryItemChildNodes() : Could not find resource for Item [" + ((buk)object2).getResourceName() + "], with GUID = " + ((jyq)object2).getGUID());
                continue;
            }
            ((lwx)object).jZ = gjv.w((kof)object5);
        }
        if (!map2.isEmpty() && n2 != 0) {
            for (Object object4 : map2.keySet()) {
                object2 = (List)map2.get(object4);
                object3 = bvd.i(bvd.cEh, (Integer)object4);
                object = (cgg)this.MessageDelegator.a(7197, bvd.cEh, (SFGUID)object3);
                ((cgg)object).cKp = object2.toArray(new SFGUID[object2.size()]);
                ((cgg)object).dCM = new SFGUID[object2.size()];
                int n4 = object2.size();
                for (int i2 = 0; i2 < n4; ++i2) {
                    ((cgg)object).dCM[i2] = new SFGUID(n3, n2, this.hqb);
                    ++this.hqb;
                }
                this.MessageDelegator.d((SFMessageBase)object);
            }
        }
        lwx2.lAa = arrayList.toArray(new lwx[arrayList.size()]);
    }

    public static dsy[] w(kof kof2) {
        assert (kof2 instanceof gcu) : "Obj is not SFPhysicalObject! Classname = " + kof2.getClass().getName();
        gcu gcu2 = (gcu)kof2;
        Map map2 = gcu2.aup().getAttributeMap();
        ArrayList arrayList = kvs.Il(map2.size());
        block3: for (dsy dsy2 : map2.values()) {
            switch (dsy2.getType()) {
                case 704: 
                case 1328: 
                case 1568: {
                    continue block3;
                }
            }
            arrayList.add(dsy2);
        }
        dsy[] dsyArray = arrayList.toArray(new dsy[arrayList.size()]);
        return dsyArray;
    }

    public void a(int n2, jis jis2) {
        ft[] ftArray = null;
        if (jis2.bRw() != null) {
            switch (jis2.bRw()) {
                case ADMIN: 
                case GAME_MASTER_01: 
                case GAME_MASTER_02: 
                case GAME_MASTER_03: 
                case GAME_MASTER_04: 
                case GAME_MASTER_05: 
                case GAME_MASTER_06: 
                case GAME_MASTER_07: 
                case GAME_MASTER_08: 
                case GAME_MASTER_09: 
                case GAME_MASTER_10: 
                case GAME_MASTER_11: 
                case GAME_MASTER_12: 
                case GAME_MASTER_13: 
                case GAME_MASTER_14: 
                case GAME_MASTER_15: {
                    break;
                }
            }
            ftArray = (ft[])hsj.bwo().get("new_char");
        } else {
            ftArray = (ft[])hsj.bwo().get("new_char");
        }
        if (ftArray == null || ftArray.length <= 0) {
            return;
        }
        arw arw2 = jis2.bQR().yg();
        arw2.a(ftArray);
    }

    public void ko(boolean bl2) {
        this.hqa = bl2;
    }
}

