// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ite
extends kay
implements jzw {
    private final boolean aryr;
    private final duf arys;
    private final kvo aryt;
    private final SFGuiDarkfall aryu;
    private final itf aryv;
    private final kyo aryw;
    private final hry aryx;

    public ite(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, duf duf2, itf itf2, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.aryu = sFGuiDarkfall;
        this.arys = duf2;
        this.aryx = hry.cxk(this.arys.getResourceType());
        this.aryv = itf2;
        this.aryr = bl;
        this.aryt = new kvo((kbr)sFGuiDarkfall, "Sprite", SFPoint.ZERO, SFSize.btwg, this.aryx.fja());
        this.aal(this.aryt);
        if (this.aryx.mjc()) {
            this.aryw = new kyo(sFGuiDarkfall, "Quantity", SFPoint.ZERO, SFSize.btwg, this.aryu.awvg, "" + duf2.byd());
            this.aal(this.aryw);
        } else {
            this.aryw = null;
        }
        this.nlh();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.nlh();
    }

    @Override
    public void lzu() {
        Object object;
        afu afu2;
        super.lzu();
        ArrayList arrayList = ner.rzj();
        this.aryu.aaa(null, this.aryx, (List)arrayList);
        if (this.arys.byd() != 1) {
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(nfb.bqea, new nlx(this.arys.byd())).fjh()));
        }
        if ((afu2 = this.adb(1104)) != null) {
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(nfb.bqec, new nmf(afu2.aom())).fjh()));
        }
        Object object2 = this.adb(1232);
        Object object3 = this.adb(1234);
        if (object2 != null && object3 != null) {
            object = nfb.bqej.aad(new nme(((afu)object2).aom()), new nme(((afu)object3).aom()));
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(new nlg[]{nfb.bqei, object}).fjh()));
        }
        if ((object2 = this.adb(1088)) != null) {
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(nfb.bqek, new nme(((afu)object2).aom())).fjh()));
        }
        if ((object2 = this.adl(1360)) != null) {
            object3 = new nly(((agi)object2).aqc());
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(new nlg[]{nfb.bqeb, object3}).fjh()));
        }
        if ((object2 = (dex)SFGamelogicInfo.scr().get(this.arys.getResourceName())) != null) {
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(nfb.bqen, new nme(((dex)object2).vkr)).fjh()));
        }
        if ((object2 = this.adb(640)) != null) {
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(nfb.bqem, new nme(((afu)object2).aom())).fjh()));
        }
        if ((object2 = this.adb(624)) != null) {
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(nfb.bqeo, new nme(((afu)object2).aom())).fjh()));
        }
        if ((object2 = this.adb(768)) != null && ((afu)object2).aom() > 0.0f) {
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(new nly(((afm)object2).anh()), new nme(((afu)object2).aom())).fjh()));
        }
        if (SFGamelogicInfo.sby().adz(this.arys.getResourceType(), SFResourceConstants.vak)) {
            object3 = this.adl(9632);
            object = object3 == null ? "" : ((agi)object3).aqc();
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(nfb.bqeg, new nly((String)object)).fjh()));
            Object object4 = this.adi(1248);
            int n = object4 == null ? 0 : ((afx)object4).aop();
            arrayList.add(new kdu(this.aryu.axba, nfb.bqzf.aad(nfb.bqfj, new nls(n)).fjh()));
        }
        if (this.nlm()) {
            arrayList.add(new kdu(this.aryu.axbn, new nly(" ").fjh()));
            arrayList.add(new kdu(this.aryu.axbo, new nly("Protections:").fjh()));
            arrayList.add(new kdu(this.aryu.axbo, new nly("-------------").fjh()));
            object3 = this.aryu.axba;
            object2 = this.adb(1680);
            if (object2 != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqer, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(1744)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqfb, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(6416)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqfd, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(1936)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqes, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(2096)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqet, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(2704)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqeu, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(3248)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqev, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(3280)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqew, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(4464)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqfe, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(3536)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqex, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(3568)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqff, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(4016)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqfc, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(4496)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqey, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(4912)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqez, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(5536)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqfa, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
            if ((object2 = this.adb(4208)) != null && ((afu)object2).aom() != 0.0f) {
                object = nfb.bqzf.aad(nfb.bqfg, new nme(((afu)object2).aom()));
                arrayList.add(new kdu((kdv)object3, ((nlg)object).fjh()));
            }
        }
        int n = 0;
        for (Object object4 : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
            kdv kdv2 = this.aryu.axba;
            aft aft2 = this.cxr(((SFEnchantmentConstants$EnchantmentType)((Object)object4)).AttributeType);
            if (aft2 == null || aft2.getEnchantmentInfo() == null) continue;
            if (n == 0) {
                arrayList.add(new kdu(this.aryu.axbn, new nly(" ").fjh()));
                arrayList.add(new kdu(this.aryu.axbo, new nly("Enchantments:").fjh()));
                arrayList.add(new kdu(this.aryu.axbo, new nly("----------------").fjh()));
            }
            ++n;
            nln nln2 = new nln(aft2.getEnchantmentName(), aft2.aog());
            arrayList.add(new kdu(kdv2, ((nlg)nln2).fjh()));
        }
        this.aryu.aaa(this.aryt.pph(), arrayList);
    }

    @Override
    public SFCursor mpq() {
        return this.aryu.axkp;
    }

    private afx adi(int n) {
        if (this.arys == null || this.arys.bpj() == null) {
            return null;
        }
        for (int i = 0; i < this.arys.bpj().length; ++i) {
            if (this.arys.bpj()[i].getType() != n || !(this.arys.bpj()[i] instanceof afx)) continue;
            return (afx)this.arys.bpj()[i];
        }
        return null;
    }

    private agi adl(int n) {
        if (this.arys == null || this.arys.bpj() == null) {
            return null;
        }
        for (int i = 0; i < this.arys.bpj().length; ++i) {
            if (this.arys.bpj()[i].getType() != n || !(this.arys.bpj()[i] instanceof agi)) continue;
            return (agi)this.arys.bpj()[i];
        }
        return null;
    }

    private afu adb(int n) {
        if (this.arys == null || this.arys.bpj() == null) {
            return null;
        }
        for (int i = 0; i < this.arys.bpj().length; ++i) {
            if (this.arys.bpj()[i].getType() != n || !(this.arys.bpj()[i] instanceof afu)) continue;
            return (afu)this.arys.bpj()[i];
        }
        return null;
    }

    private aft cxr(int n) {
        if (this.arys == null || this.arys.bpj() == null) {
            return null;
        }
        for (int i = 0; i < this.arys.bpj().length; ++i) {
            if (this.arys.bpj()[i].getType() != n || !(this.arys.bpj()[i] instanceof aft)) continue;
            return (aft)this.arys.bpj()[i];
        }
        return null;
    }

    private boolean nlm() {
        if (this.adb(1680) != null) {
            return true;
        }
        if (this.adb(1744) != null) {
            return true;
        }
        if (this.adb(6416) != null) {
            return true;
        }
        if (this.adb(1936) != null) {
            return true;
        }
        if (this.adb(2096) != null) {
            return true;
        }
        if (this.adb(2704) != null) {
            return true;
        }
        if (this.adb(3248) != null) {
            return true;
        }
        if (this.adb(3280) != null) {
            return true;
        }
        if (this.adb(4464) != null) {
            return true;
        }
        if (this.adb(3536) != null) {
            return true;
        }
        if (this.adb(3568) != null) {
            return true;
        }
        if (this.adb(4016) != null) {
            return true;
        }
        if (this.adb(4496) != null) {
            return true;
        }
        if (this.adb(4912) != null) {
            return true;
        }
        if (this.adb(5536) != null) {
            return true;
        }
        return this.adb(4208) != null;
    }

    private void nlh() {
        int n = this.ovt();
        int n2 = this.ovu();
        if (n > 4 && n2 > 4) {
            int n3 = this.aryt.pph().btxx.W;
            int n4 = this.aryt.pph().btxx.H;
            float f = 1.0f;
            if (n3 > n || n3 > n2) {
                float f2 = (float)n / (float)n3;
                float f3 = (float)n2 / (float)n4;
                f = f2 < f3 ? f2 : f3;
                n3 = (int)((float)n3 * f);
                n4 = (int)((float)n4 * f);
            }
            int n5 = (n - n3) / 2;
            int n6 = (n2 - n4) / 2;
            this.aryt.aaj(n5, n6, n3, n4);
            this.aryt.abi(f, f);
            if (this.aryw != null) {
                this.aryw.aaj(n - 48, n2 - 12, 48, 12);
            }
        }
    }

    @Override
    public void lyq() {
        super.lyq();
        if (!this.axfv.paf()) {
            this.aryu.anuw.aaa(this, this.aryu.ozi());
        }
    }

    @Override
    public void lyn() {
    }

    @Override
    public void lyp() {
        this.aryt.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    @Override
    public boolean aaa(kay kay2, boolean bl) {
        if (!this.aryr) {
            return false;
        }
        if (!(kay2 instanceof SFComponentInventory)) {
            return false;
        }
        SFComponentInventory sFComponentInventory = (SFComponentInventory)kay2;
        if (sFComponentInventory.aqzq.aoma != SFInventoryConstants$InventoryType.INVENTORY_BACKPACK) {
            return false;
        }
        if (bl) {
            return true;
        }
        this.aryv.aae(this.arys);
        return false;
    }

    @Override
    public void lyo() {
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.aryu.anuw.otu() && !this.aryu.anuw.oto()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.aryu.annr.amrb);
        }
        this.aryt.abw(sFColorRGBA);
    }
}

