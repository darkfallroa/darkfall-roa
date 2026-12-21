// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class imz
extends SFComponentInventory {
    static final SFSize aran = new SFSize(150, 16);
    private static final int arao = 16;
    static final SFSize arap = new SFSize(10, 10);
    private final SFControlButton araq;
    private final lfp arar;
    final hsa aras;
    private final EnumMap arat = new EnumMap(SFEnchantmentConstants$SlotType.class);
    private final EnumMap arau = new EnumMap(SFEnchantmentConstants$EnchantmentType.class);
    private final ndn arav = new ina(this);
    private final ndk araw = new inb(this);
    private final ndk arax = new inc(this);
    private final ndk aray = new ind(this);
    private boolean Initialized;
    private ing araz;
    private final ArrayList arba = new ArrayList();
    private hsc arbb;
    private final int arbc;

    public imz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, htr htr2, hsa hsa2) {
        super(sFGuiDarkfall, string, sFPoint, new SFSize(sFGuiDarkfall.annr.anep, 0), sFGuiDarkfall.anqx, htr2, null);
        this.aras = hsa2;
        this.arbb = null;
        int n = sFGuiDarkfall.annr.anel.H;
        int n2 = (sFGuiDarkfall.annr.anep - this.aaf((SFEnchantmentConstants$EnchantmentSlotTypes)SFEnchantmentConstants$EnchantmentSlotTypes.ITEM).W) / 2;
        this.araz = new ing(this, SFEnchantmentConstants$EnchantmentSlotTypes.ITEM, new SFPoint(n2, n));
        n += this.araz.arbu.ovu();
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(0, n += 2), new SFSize(sFGuiDarkfall.annr.anep, 16), sFGuiDarkfall.awwd, nfb.breb.fjh());
        this.aal(sFComponentText);
        n += 16;
        n += imz.arap.H;
        int n3 = sFGuiDarkfall.annr.anel.W;
        n3 += imz.aran.W;
        n3 += imz.arap.W;
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            SFSize sFSize = new SFSize(sFGuiDarkfall.annr.amuq.btxx.W + imz.arap.W, 16);
            SFComponentText sFComponentText2 = new SFComponentText(this.axfv, null, new SFPoint(n3, n), sFSize, this.nde().awwd, imz.aaa(sFEnchantmentConstants$SlotType).fjh());
            this.aal(sFComponentText2);
            this.arat.put(sFEnchantmentConstants$SlotType, sFComponentText2);
            n3 += sFSize.W;
        }
        this.arbc = n;
        n3 = sFGuiDarkfall.annr.aneo.W * 2 + sFGuiDarkfall.annr.anel.W;
        int n4 = (this.ovt() - n3) / 2;
        this.araq = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n4, n += sFGuiDarkfall.annr.anel.H), sFGuiDarkfall.annr.aneo, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqys.fjh());
        this.aal(this.araq);
        this.araq.bga(true);
        n4 += this.araq.ovt();
        this.arar = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n4 += sFGuiDarkfall.annr.anel.W, n), sFGuiDarkfall.annr.aneo, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqlh.fjh());
        this.aal(this.arar);
        n += this.araq.ovu();
        n += sFGuiDarkfall.annr.anel.W;
        this.ndn();
        this.ndm();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.ndm();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        assert (this.Initialized);
        super.lzv();
        this.ndm();
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
    }

    @Override
    public SFPoint aal(hsc hsc2) {
        ing ing2 = this.aao(hsc2);
        if (ing2 == null) {
            return new SFPoint(0, 0);
        }
        return this.aaa(hsc2, ing2);
    }

    @Override
    public boolean aaa(ipi ipi2, boolean bl, boolean bl2, int n) {
        ing ing2;
        Object object;
        assert (n == -1);
        hsc hsc2 = ipi2.ngb();
        if (!bl) {
            Object object2 = object = hsc2.mkd() == null ? "outside" : "at " + String.valueOf(this.aao(hsc2));
        }
        if ((ing2 = this.aaa((SFPoint)(object = this.ovk()), hsc2)) == null) {
            return false;
        }
        if (!ing2.aar(hsc2)) {
            return false;
        }
        return super.aaa(ipi2, bl, bl2, ing2.arbs.ordinal());
    }

    @Override
    public void ndd() {
        Object object;
        hsc hsc2 = null;
        for (Object object2 : this.aqzq.mmo()) {
            if (!(object2 instanceof hsc) || ((hsc)(object = (hsc)object2)).mkd() != SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) continue;
            hsc2 = object;
            break;
        }
        this.aap(hsc2);
        for (Object object2 : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
            object = (inf)this.arau.get(object2);
            if (object == null) continue;
            aft aft2 = this.arbb.cxr(((SFEnchantmentConstants$EnchantmentType)((Object)object2)).AttributeType);
            ((inf)object).aaf(aft2);
        }
        super.ndd();
        this.ndm();
    }

    @Override
    public Collection mmz() {
        ArrayList<hsc> arrayList = new ArrayList<hsc>(super.mmz());
        for (inf inf2 : this.arau.values()) {
            for (ing ing2 : inf2.ndp()) {
                hsc hsc2 = ing2.nds();
                if (hsc2 == null) continue;
                arrayList.add(hsc2);
            }
        }
        return arrayList;
    }

    @Override
    public void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint, int n3) {
        assert (n3 == -1);
        ing ing2 = this.aaa(sFPoint, hsc2);
        if (ing2 == null) {
            return;
        }
        if (!ing2.aar(hsc2)) {
            return;
        }
        super.aaa(hsc2, n, n2, sFPoint, ing2.arbs.ordinal());
    }

    @Override
    public boolean aap(SFPersistence sFPersistence) {
        assert (nfe.ahn(sFPersistence));
        return false;
    }

    @Override
    public boolean aab(hsc hsc2, SFPoint sFPoint) {
        return false;
    }

    private ing aao(hsc hsc2) {
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = hsc2.mkd();
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return null;
        }
        for (ing ing2 : this.arba) {
            if (sFEnchantmentConstants$EnchantmentSlotTypes != ing2.arbs) continue;
            return ing2;
        }
        return null;
    }

    private SFPoint aaa(hsc hsc2, ing ing2) {
        SFRectangle sFRectangle = hsc2.mjw().ftw();
        SFPoint sFPoint = ing2.arbt;
        SFSize sFSize = ing2.arbu.ovl();
        sFPoint = new SFPoint(sFPoint.X + (sFSize.W - sFRectangle.W) / 2, sFPoint.Y + (sFSize.H - sFRectangle.H) / 2);
        return sFPoint;
    }

    void ndm() {
        boolean bl = this.ndf().aofv.ojh();
        boolean bl2 = this.bce(bl);
        this.araq.bga(!bl2);
        this.arar.bga(bl);
        this.arar.setText(nfb.bqli.fjh());
        for (ipi ipi2 : nle.aaa(this.oxp(), ipi.class)) {
            hsc hsc2 = ipi2.ngb();
            ing ing2 = this.aao(hsc2);
            if (ing2 == null) continue;
            SFPoint sFPoint = this.aaa(hsc2, ing2);
            ipi2.aaa(sFPoint, (float)this.axfv.ozj());
        }
    }

    private boolean bce(boolean bl) {
        if (bl) {
            return false;
        }
        for (inf inf2 : this.arau.values()) {
            if (!inf2.ndq()) continue;
            return true;
        }
        return false;
    }

    private ing aaa(SFPoint sFPoint, hsc hsc2) {
        ing ing2 = this.aao(sFPoint);
        if (ing2 != null) {
            return ing2;
        }
        ing2 = this.aaa(sFPoint, hsc2, true);
        if (ing2 != null) {
            return ing2;
        }
        ing2 = this.aaa(sFPoint, hsc2, false);
        return ing2;
    }

    private ing aao(SFPoint sFPoint) {
        for (ing ing2 : this.arba) {
            if (!ing2.arbu.ovv().contains(sFPoint)) continue;
            return ing2;
        }
        return null;
    }

    private ing aaa(SFPoint sFPoint, hsc hsc2, boolean bl) {
        ing ing2 = null;
        int n = 0;
        for (ing ing3 : this.arba) {
            hsc hsc3;
            if (hsc2 != null && !ing3.aar(hsc2) || bl && (ing3.nds() != null || (hsc3 = this.aaa(ing3)) != null && hsc3 != hsc2)) continue;
            int n2 = sFPoint.distanceSq(ing3.ndr());
            if (ing2 != null && n2 >= n) continue;
            ing2 = ing3;
            n = n2;
        }
        return ing2;
    }

    static final nlg aaa(SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType) {
        switch (sFEnchantmentConstants$EnchantmentType) {
            case PREFIX: {
                return nfb.brec;
            }
            case POSTFIX: {
                return nfb.bred;
            }
            case TRANSMUTATION: {
                return nfb.bree;
            }
        }
        assert (false);
        return null;
    }

    private static final nlg aaa(SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType) {
        switch (sFEnchantmentConstants$SlotType) {
            case INGREDIENT_1: {
                return nfb.breg;
            }
            case INGREDIENT_2: {
                return nfb.breh;
            }
            case INGREDIENT_3: {
                return nfb.brei;
            }
            case RARE_INGREDIENT: {
                return nfb.brej;
            }
        }
        assert (false);
        return null;
    }

    private void aap(hsc hsc2) {
        if (hsc2 == this.arbb) {
            return;
        }
        this.arbb = hsc2;
        this.ndn();
    }

    private void ndn() {
        int n = this.arbc;
        for (inf inf2 : this.arau.values()) {
            inf2.ndo();
        }
        this.arau.clear();
        this.arba.clear();
        this.arba.add(this.araz);
        SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray = this.arbb == null ? new SFEnchantmentConstants$EnchantmentType[]{} : SFEnchantmentConstants.aol(this.arbb.aobs.Type);
        boolean bl = sFEnchantmentConstants$EnchantmentTypeArray.length == 0;
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            SFComponentText sFComponentText = (SFComponentText)this.arat.get((Object)sFEnchantmentConstants$SlotType);
            sFComponentText.bew(bl);
        }
        if (sFEnchantmentConstants$EnchantmentTypeArray.length > 0) {
            n += 16;
            n += imz.arap.H;
        }
        for (SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType : sFEnchantmentConstants$EnchantmentTypeArray) {
            int n2 = this.nde().annr.anel.W;
            inf inf3 = new inf(this, sFEnchantmentConstants$EnchantmentType, n2, n);
            this.arau.put(sFEnchantmentConstants$EnchantmentType, inf3);
            this.arba.addAll(inf3.ndp());
            int n3 = inf3.arbm;
            n += n3;
            n += imz.arap.H;
        }
        if (sFEnchantmentConstants$EnchantmentTypeArray.length > 0) {
            n += imz.arap.H;
        }
        int n4 = this.nde().annr.aneo.W * 2 + this.nde().annr.anel.W;
        int n5 = (this.ovt() - n4) / 2;
        this.araq.abk(new SFPoint(n5, n));
        n5 += this.araq.ovt();
        this.arar.abk(new SFPoint(n5 += this.nde().annr.anel.W, n));
        n += this.araq.ovu();
        this.ddx(n += this.nde().annr.anel.W);
    }

    nkh aae(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        switch (sFEnchantmentConstants$EnchantmentSlotTypes) {
            case ITEM: {
                return this.nde().annr.amuo;
            }
        }
        return this.nde().annr.amuq;
    }

    SFSize aaf(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        return this.aae((SFEnchantmentConstants$EnchantmentSlotTypes)sFEnchantmentConstants$EnchantmentSlotTypes).btxx;
    }

    hsc aaa(ing ing2) {
        Collection collection = this.aqzq.mmo();
        for (hrv hrv2 : collection) {
            hsc hsc2;
            if (!(hrv2 instanceof hsc) || (hsc2 = (hsc)hrv2).mkd() != ing2.arbs) continue;
            return hsc2;
        }
        return null;
    }

    private void bal(boolean bl) {
        this.araq.pti().aaa(true, this.arax);
        this.arar.pti().aaa(true, this.araw);
        this.ndf().aofv.ojg().aaa(bl, this.aray);
        this.aaa(bl, this.arav, 27, SFKeyModifier.SetOfNone);
    }
}

