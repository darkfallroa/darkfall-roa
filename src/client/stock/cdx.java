// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.CallSite;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions$RuneBookMessage;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.inventory.SFItemBaseManager;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class cdx
extends cec
implements cdv {
    private final ndk opj = new cdy(this);
    private Map opf = ner.aab(SFEnchantmentConstants$EnchantmentSlotTypes.class);
    private Map opk = ner.aab(SFPaperdollConstants$LayerTypes.class);
    private Map opl = ner.rzk();
    private ccv opm = null;
    private cpx opn = null;
    private int opo = 1;
    private boolean opp = false;
    private List opq = ner.rzj();
    private Map opr = ner.rzk();
    private Map ops = ner.rzk();
    private static final int cnlf = 100;

    public cdx() {
        super(105);
        this.setObjectType(55);
        this.aan(this.opf);
        this.opm = new ccv(this);
    }

    public final Map fpm() {
        return this.opk;
    }

    public final cpx fpn() {
        return this.opn;
    }

    public final void aab(cpx cpx2) {
        this.opn = cpx2;
    }

    public final int fpo() {
        return this.opo;
    }

    public final void bce(int n) {
        this.opo = n;
    }

    public boolean fpp() {
        return this.opp;
    }

    public void ali(boolean bl) {
        this.opp = bl;
    }

    public final void aaa(cep cep2) {
        if (cep2 == null) {
            return;
        }
        if (this.opk.containsKey((Object)cep2.hdo)) {
            return;
        }
        this.opk.put(cep2.hdo, cep2);
    }

    @Override
    protected void aaa(cdb cdb2) {
        cdx cdx2 = (cdx)cdb2;
        for (cep cep2 : this.opk.values()) {
            cdx2.aaa(cep2.fsq());
        }
        super.aaa(cdb2);
    }

    @Override
    protected void aaa(fwj fwj2) {
        switch (fwj2.kor()) {
            case 7942: {
                this.aaa((fuu)fwj2);
                break;
            }
            case 7943: {
                this.aaa((fvg)fwj2);
                break;
            }
            case 7947: {
                this.aaa((fxe)fwj2);
                break;
            }
            case 7948: {
                this.aaa((fxq)fwj2);
                break;
            }
            case 7973: {
                this.aaa((fwf)fwj2);
                break;
            }
            case 7975: {
                this.aaa((fvd)fwj2);
                break;
            }
            case 7979: {
                this.aaa((fxc)fwj2);
                break;
            }
            case 7984: {
                this.aaa((fva)fwj2);
                break;
            }
            case 7996: {
                this.aaa((fxn)fwj2);
                break;
            }
            case 7997: {
                this.aaa((fxl)fwj2);
                break;
            }
            case 7961: {
                this.aab((fvx)fwj2);
                break;
            }
            case 8017: {
                this.aaa((qhc)fwj2);
                break;
            }
            default: {
                super.aaa(fwj2);
            }
        }
    }

    private void aaa(qhc qhc2) {
        qhd qhd2 = (qhd)this.MessageDelegator.aap(8018, this.GUID, qhc2.aej());
        qhd2.ahup = qhc2.ahup;
        if (qhc2.ahup == null) {
            qhd2.agf = false;
            qhd2.azam = "Invalid request.";
            this.MessageDelegator.abd(qhd2);
            return;
        }
        SFGUID sFGUID = net.abd(this.GUID.getNodeID(), qhc2.ahup);
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null || !cdi2.fnx()) {
            qhd2.agf = false;
            qhd2.azam = "Container not found.";
            this.MessageDelegator.abd(qhd2);
            return;
        }
        qhd2.agf = true;
        qhd2.cewk = cdx.acp(cdi2);
        this.MessageDelegator.abd(qhd2);
    }

    public static String[] acp(cdi cdi2) {
        cem cem2 = cdi2.fqo();
        if (cem2 == null || cem2.frv() == null || cem2.frv().isEmpty()) {
            return new String[]{"Empty"};
        }
        LinkedHashMap<Long, Integer> linkedHashMap = new LinkedHashMap<Long, Integer>();
        LinkedHashMap<Long, Integer> linkedHashMap2 = new LinkedHashMap<Long, Integer>();
        ArrayList<CallSite> arrayList = new ArrayList<CallSite>();
        int n = 0;
        for (Object object : cem2.frv()) {
            int n2;
            if (!(((cem)object).frw() instanceof cdi)) continue;
            cdi object2 = (cdi)((cem)object).frw();
            if (object2.fnx()) {
                ++n;
                cem n5 = object2.fqo();
                n2 = n5 != null && n5.frv() != null ? n5.frv().size() : 0;
                arrayList.add((CallSite)((Object)(cdx.dfs(object2.getResourceType()) + " (" + n2 + " item" + (n2 == 1 ? "" : "s") + ")")));
                continue;
            }
            ++n;
            int n3 = object2.fnz() ? object2.byd() : 1;
            n2 = object2.wvv();
            long l = (long)object2.getResourceType() << 32 | (long)object2.fnm() << 1 | (n2 != 0 ? 1L : 0L);
            Integer n4 = (Integer)linkedHashMap.get(l);
            if (n4 == null) {
                linkedHashMap2.put(l, object2.getResourceType());
                linkedHashMap.put(l, n3);
                continue;
            }
            linkedHashMap.put(l, n4 + n3);
        }
        ArrayList<CallSite> arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int n5 = (Integer)linkedHashMap2.get(entry.getKey());
            arrayList2.add((CallSite)((Object)(String.valueOf(entry.getValue()) + "x #" + n5 + "|" + cdx.dfs(n5))));
        }
        arrayList2.addAll(arrayList);
        if (arrayList2.isEmpty()) {
            return new String[]{"Empty"};
        }
        if (arrayList2.size() > 100) {
            int n6 = arrayList2.size() - 99;
            arrayList2 = new ArrayList<CallSite>(arrayList2.subList(0, 99));
            arrayList2.add((CallSite)((Object)("+" + n6 + " more kinds (" + n + " items in all)")));
        }
        return arrayList2.toArray(new String[0]);
    }

    private static String dfs(int n) {
        String string;
        nlg nlg2;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return SFResourceConstants.bsl(n);
        }
        ngx ngx2 = sFListItemTree.dxj(n);
        if (ngx2 != null && (nlg2 = ngx2.getNameUtterance()) != null && (string = nlg2.fjh()) != null && string.length() > 0) {
            return string;
        }
        return SFResourceConstants.aam(n, sFListItemTree.dww(n));
    }

    @Override
    protected final void fmp() {
        assert (this.oid != null);
        assert (this.oid.getResourceType() > 0);
        super.fmp();
        cem cem2 = this.oie.fri();
        this.oie.fqu();
        this.fpq();
        this.aaa(cem2, this.oie.fri());
        djf djf2 = ((css)this.oid).hbg();
        if (djf2 != null) {
            djf2.itn().aaa(true, this.opj);
        }
    }

    private void aaa(cem cem2, cem cem3) {
        assert (cem2 != null);
        assert (cem3 != null);
        if (!cem2.frx()) {
            return;
        }
        List list = cem2.frv();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            Object object;
            cem cem4 = (cem)list.get(i);
            if (cem4.frw() instanceof cco) {
                if (!(cem4.frw() instanceof cew)) continue;
                object = this.oie.frh();
                this.aaa(cem4, (cem)object);
                continue;
            }
            if (cem4.frw() instanceof cdi) {
                object = (cdi)cem4.frw();
                this.aaa((cdi)object, cem3, false);
                if (((cdi)object).dpb()) {
                    assert (((ceh)object).fqo().fru().frw() instanceof cew);
                    this.aaa((cdi)object, ((cdi)object).cbj(), false, false);
                } else if (((cdi)object).fny()) {
                    this.aab((cdi)object, ((cdi)object).cbk(), false, false);
                }
                if (!((cdi)object).fnx()) continue;
                cem cem5 = this.oie.atn(((ceh)object).getGUID());
                this.aaa(cem4, cem5);
                continue;
            }
            this.aab(cem4.frw(), cem3);
        }
    }

    private void fpq() {
        for (cep cep2 : this.opk.values()) {
            ceq[] ceqArray = cep2.orl;
            int n = ceqArray.length;
            for (int i = 0; i < n; ++i) {
                ceqArray[i].orn = null;
            }
        }
    }

    @Override
    protected final void asx(SFGUID sFGUID) {
        super.asx(sFGUID);
        if (this.oid instanceof cux) {
            this.opl.remove(sFGUID);
        }
    }

    private void acw(cdi cdi2) {
        boolean bl;
        if (!(this.oid instanceof cux)) {
            return;
        }
        aiq aiq2 = ((cux)this.oid).bes();
        if (aiq2 == null || aiq2.axm() == null) {
            return;
        }
        dio dio2 = aiq2.axm();
        int n = dio2.aot(cdi2.getResourceType(), cdi2.byd());
        if (n <= 0) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_SUPPLY_FULL);
            return;
        }
        int n2 = cdi2.getResourceType();
        ngg ngg2 = this.oig.asp(cdi2.getGUID());
        boolean bl2 = bl = ngg2 != null ? this.aaa(cdi2.getGUID(), ngg2, n) : this.abk(cdi2.getGUID(), n);
        if (bl) {
            dio2.aou(n2, n);
        } else {
            nhv.aav(5, "SFInventoryPlayerServer", "loadResearchSupply() could not take " + n + " of item " + String.valueOf(cdi2.getGUID()));
        }
    }

    private void aaa(fwf fwf2) {
        boolean bl;
        boolean bl2;
        assert (this.Initialized);
        boolean bl3 = true;
        if (fwf2.zbe == null) {
            bl3 = false;
        } else if (fwf2.zbf == null) {
            bl3 = false;
        } else if (fwf2.ili == null) {
            bl3 = false;
        } else if (!this.arx(fwf2.zbe)) {
            bl3 = false;
        } else if (!this.arx(fwf2.zbf)) {
            bl3 = false;
        } else if (!this.arx(fwf2.ili)) {
            bl3 = false;
        }
        if (!bl3) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            return;
        }
        cem cem2 = this.oie.atn(fwf2.zbe);
        assert (cem2 != null);
        cem cem3 = this.oie.atn(fwf2.zbf);
        assert (cem3 != null);
        cdi cdi2 = this.ase(fwf2.ili);
        assert (cdi2 != null);
        if (!cem2.equals(cdi2.fqo().fru())) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            return;
        }
        if (cem3.frw() instanceof cex && cdi2.fnx() && cdi2.fqo().frx()) {
            aiq aiq2;
            aiq aiq3 = aiq2 = this.oid instanceof cux ? ((cux)this.oid).bes() : null;
            if (aiq2 != null) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_BAG_NOT_EMPTY, SFResourceConstants.brs(cdi2.getResourceType()));
            }
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            return;
        }
        if (cdi2.foa() && (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_SHIELD || cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON) && !this.abc(cdi2)) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            return;
        }
        boolean bl4 = cem3.frw() instanceof cew;
        boolean bl5 = cem2.frw() instanceof cew;
        assert (!bl4 || bl4 != bl5);
        boolean bl6 = cem3.frw() instanceof ccu || cem3.frw() instanceof cex;
        boolean bl7 = bl2 = cem2.frw() instanceof ccu || cem2.frw() instanceof cex;
        assert (!bl6 || bl6 != bl2);
        if (bl2 && this.oid instanceof css && ((css)this.oid).hbg().bzl(SFSkillConstants.wdp)) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            return;
        }
        if (bl4 && fwf2.ork >= 0 && this.aam(cdi2, fwf2.ork)) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            return;
        }
        boolean bl8 = cem3.frw() instanceof cct;
        boolean bl9 = cem2.frw() instanceof cct;
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = null;
        if (cem2.frw() instanceof cct) {
            sFGUID2 = this.ate(cdi2.getGUID());
        } else if (cem3.frw() instanceof cct) {
            sFGUID = (bl5 || bl2) && cdi2.fqp() != null ? this.aab(cdi2, cdi2.fqp()) : this.abo(cdi2);
        }
        cem2.aam(cdi2.fqo());
        if (bl4 || bl6) {
            if (!(bl5 || bl2 || bl9)) {
                assert (cem2.frw().fly());
                cdi2.ati(cem2.frw().getGUID());
            }
        } else if (!bl8) {
            cdi2.ati(null);
        }
        cem3.aaj(cdi2.fqo());
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.aad(cdi2.getGUID(), cdi2.cbp(), cdi2.fqp());
        }
        boolean bl10 = true;
        if (bl5) {
            bl = this.aaa(cdi2, false, false);
            if (!bl) {
                // empty if block
            }
            bl10 = bl;
        } else if (bl2) {
            bl = this.aac(cdi2, false, false);
            if (!bl) {
                // empty if block
            }
            bl10 = bl;
        }
        if (!bl10) {
            if (sFGUID != null) {
                this.ate(cdi2.getGUID());
            } else if (sFGUID2 != null) {
                this.aab(cdi2, sFGUID2);
            }
            this.aaa(fwf2.aej(), 12, bl10, fwf2.hqo());
            return;
        }
        if (bl4) {
            bl = this.aaa(cdi2, fwf2.ork, false, false);
            if (!bl) {
                this.opq.add(fwf2);
                this.opr.put(fwf2.ili, System.currentTimeMillis());
                if (bl2) {
                    this.abl(cdi2);
                } else {
                    this.aab(cdi2, cem2);
                }
            }
            bl10 = bl;
        } else if (bl6) {
            bl = this.aab(cdi2, fwf2.ork, false, false);
            if (!bl) {
                boolean bl11;
                this.aab(cdi2, cem2);
                if (bl5 && !(bl11 = this.aaa(cdi2, cdi2.cbj(), false, false))) {
                    this.abl(cdi2);
                }
            }
            bl10 = bl;
        }
        if (!bl10) {
            if (sFGUID != null) {
                this.ate(cdi2.getGUID());
            } else if (sFGUID2 != null) {
                this.aab(cdi2, sFGUID2);
            }
        }
        if (this.opq.contains(fwf2)) {
            return;
        }
        this.aaa(fwf2.aej(), 12, bl10, fwf2.hqo());
    }

    void fpr() {
        if (this.opq.isEmpty()) {
            return;
        }
        fwf fwf2 = (fwf)this.opq.remove(this.opq.size() - 1);
        if (!this.opr.isEmpty() && System.currentTimeMillis() - (Long)this.opr.get(fwf2.ili) > 150L) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
            this.fps();
            return;
        }
        cdi cdi2 = this.ase(fwf2.ili);
        assert (cdi2 != null);
        if (SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ulo)) {
            if (!this.opq.isEmpty()) {
                fwf fwf3 = (fwf)this.opq.remove(this.opq.size() - 1);
                cdi2 = this.ase(fwf3.ili);
                assert (cdi2 != null);
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(cdi2.getResourceType());
                if (SFInventoryConstants$WeaponTypes.isMeleeWeapon(sFInventoryConstants$WeaponTypes) && SFInventoryConstants$WeaponTypes.isOneHandedWeapon(sFInventoryConstants$WeaponTypes)) {
                    this.aaa(fwf3);
                } else {
                    this.aaa(fwf3.aej(), 12, false, fwf3.hqo());
                }
            }
            this.aaa(fwf2);
        } else {
            this.aaa(fwf2);
        }
        this.fps();
    }

    private void fps() {
        if (this.opq.isEmpty()) {
            return;
        }
        for (fwf fwf2 : this.opq) {
            this.aaa(fwf2.aej(), 12, false, fwf2.hqo());
        }
        this.opq.clear();
        this.opr.clear();
    }

    public final boolean fpt() {
        for (SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes : SFPaperdollConstants$LayerTypes.ApparelLayerTypes) {
            boolean bl = this.aag(sFPaperdollConstants$LayerTypes);
            if (bl) continue;
            nhv.aav(5, "SFInventoryPlayerServer", "detachAllApparels() Could not detach item in layer " + String.valueOf((Object)sFPaperdollConstants$LayerTypes));
            return false;
        }
        return true;
    }

    private void aaa(fuu fuu2) {
        assert (this.Initialized);
        if (fuu2.ili == null) {
            nhv.aav(5, "SFInventoryPlayerServer", "handleAttachItemMessage() ItemGUID is null.");
            return;
        }
        boolean bl = true;
        cdi cdi2 = this.ase(fuu2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryPlayerServer", "handleAttachItemMessage() Item " + String.valueOf(fuu2.ili) + " was not found.");
            bl = false;
        } else if (!this.oig.aso(fuu2.ili)) {
            nhv.aav(5, "SFInventoryPlayerServer", "handleAttachItemMessage() Item " + String.valueOf(fuu2.ili) + " can't be locked.");
            bl = false;
        } else if (cdi2.dpb()) {
            nhv.aav(5, "SFInventoryPlayerServer", "handleAttachItemMessage() Item " + String.valueOf(fuu2.ili) + " is already attached.");
            bl = false;
        } else {
            SFGUID sFGUID = cdi2.cbp();
            ceh ceh2 = this.ary(sFGUID);
            if (ceh2 == null) {
                nhv.aav(5, "SFInventoryPlayerServer", "handleAttachItemMessage() ContainerItem " + String.valueOf(sFGUID) + " was not found.");
                bl = false;
            } else if (!this.oig.aso(sFGUID)) {
                nhv.aav(5, "SFInventoryPlayerServer", "handleAttachItemMessage() ContainerItem " + String.valueOf(sFGUID) + " can't be locked.");
                bl = false;
            }
        }
        if (!bl) {
            this.aaa(fuu2.aej(), 3, false, fuu2.nhn);
            return;
        }
        if (fuu2.gpe >= 0 && this.aam(cdi2, fuu2.gpe)) {
            this.aaa(fuu2.aej(), 3, false, fuu2.nhn);
            return;
        }
        boolean bl2 = this.aaa(cdi2, fuu2.gpe, true, false);
        this.aaa(fuu2.aej(), 3, bl2, fuu2.nhn);
    }

    private void aaa(fvg fvg2) {
        assert (this.Initialized);
        if (fvg2.ili == null) {
            return;
        }
        boolean bl = true;
        cdi cdi2 = this.ase(fvg2.ili);
        if (cdi2 == null) {
            bl = false;
        } else if (!this.oig.aso(fvg2.ili)) {
            bl = false;
        } else if (!cdi2.dpb()) {
            bl = false;
        }
        if (!bl) {
            this.aaa(fvg2.aej(), 4, false, fvg2.hqo());
            return;
        }
        boolean bl2 = this.aaa(cdi2, true, false);
        this.aaa(fvg2.aej(), 4, bl2, fvg2.hqo());
    }

    @Override
    protected final boolean aaa(cdi cdi2, int n, boolean bl, boolean bl2) {
        boolean bl3;
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (this.arx(cdi2.getGUID()));
        if (this.opp && ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.uja)) {
            return false;
        }
        ceq ceq2 = null;
        boolean bl4 = false;
        if (n >= 0) {
            ceq2 = this.aaa(cdi2.fnn(), n);
            if (ceq2 == null) {
                nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() LayerSlotNode was not found. ResourceTree.xml might be misconfigured.");
                nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() LayerName='" + cdi2.ciz() + "' LayerSlotNumber=" + n);
                nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() " + String.valueOf(cdi2));
                return false;
            }
            if (ceq2.orn != null) {
                if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON && ceq2.orn.foa()) {
                    SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(cdi2.getResourceType());
                    if (sFInventoryConstants$WeaponTypes == null) {
                        nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() WeaponType of item " + String.valueOf(cdi2.getGUID()) + " is null.");
                        return false;
                    }
                    bl4 = true;
                }
                if (!(bl3 = this.aaa(ceq2.orn, true, bl2))) {
                    nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + String.valueOf(ceq2.orn.getGUID()));
                    return false;
                }
            }
        } else {
            ceq ceq3 = ceq2 = cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK ? this.acy(cdi2) : this.aai(cdi2.fnn());
            if (ceq2 == null) {
                ceq2 = this.aaa(cdi2.fnn(), 0);
                if (ceq2 == null) {
                    nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() LayerSlotNode was not found. ResourceTree.xml might be misconfigured.");
                    nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() LayerName='" + cdi2.ciz() + "' LayerSlotNumber=0");
                    nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() " + String.valueOf(cdi2));
                    return false;
                }
                if (ceq2.orn != null) {
                    if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON && ceq2.orn.foa()) {
                        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(cdi2.getResourceType());
                        if (sFInventoryConstants$WeaponTypes == null) {
                            nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() WeaponType of item " + String.valueOf(cdi2.getGUID()) + " is null.");
                            return false;
                        }
                        bl4 = true;
                    }
                    if (!(bl3 = this.aaa(ceq2.orn, true, bl2))) {
                        nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + String.valueOf(ceq2.orn.getGUID()));
                        return false;
                    }
                }
            }
        }
        if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_SHIELD) {
            ceq ceq4 = this.aaa(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0);
            if (ceq4 == null) {
                nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not find the layerslotnode for layer '" + String.valueOf((Object)SFPaperdollConstants$LayerTypes.LAYER_WEAPON) + "'");
                return false;
            }
            if (ceq4.orn != null) {
                boolean bl5;
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(ceq4.orn.getResourceType());
                if (sFInventoryConstants$WeaponTypes == null) {
                    nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() WeaponType of item " + String.valueOf(ceq4.orn.getGUID()) + " is null.");
                    return false;
                }
                if (!(SFInventoryConstants$WeaponTypes.isOneHandedWeapon(sFInventoryConstants$WeaponTypes) && sFInventoryConstants$WeaponTypes != SFInventoryConstants$WeaponTypes.TOOL || (bl5 = this.aaa(ceq4.orn, true, bl2)))) {
                    nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + String.valueOf(ceq4.orn.getGUID()));
                    return false;
                }
            }
        } else if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(cdi2.getResourceType());
            if (sFInventoryConstants$WeaponTypes == null) {
                nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() WeaponType of item " + String.valueOf(cdi2.getGUID()) + " is null.");
                return false;
            }
            if (!SFInventoryConstants$WeaponTypes.isOneHandedWeapon(sFInventoryConstants$WeaponTypes) || sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.TOOL) {
                boolean bl6;
                ceq ceq5 = this.aaa(SFPaperdollConstants$LayerTypes.LAYER_SHIELD, 0);
                if (ceq5 == null) {
                    nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not find the layerslotnode for layer '" + String.valueOf((Object)SFPaperdollConstants$LayerTypes.LAYER_SHIELD) + "'");
                    return false;
                }
                if (ceq5.orn != null && !(bl6 = this.aaa(ceq5.orn, true, bl2))) {
                    nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + String.valueOf(ceq5.orn.getGUID()));
                    return false;
                }
            }
        } else if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_ROBE) {
            bl3 = this.fpi();
            if (!bl3) {
                nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() All armor could not be detached.");
                return false;
            }
        } else if (SFPaperdollConstants$LayerTypes.isArmorLayer(cdi2.fnn()) && ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.ujb)) {
            boolean bl7;
            ceq ceq6 = this.aaa(SFPaperdollConstants$LayerTypes.LAYER_ROBE, 0);
            if (ceq6 == null) {
                nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not find the layerslotnode for layer '" + String.valueOf((Object)SFPaperdollConstants$LayerTypes.LAYER_ROBE) + "'");
                return false;
            }
            if (ceq6.orn != null && !(bl7 = this.aaa(ceq6.orn, true, bl2))) {
                nhv.aav(5, "SFInventoryPlayerServer", "attachInventoryItem() Could not detach item " + String.valueOf(ceq6.orn.getGUID()));
                return false;
            }
        }
        ceq2.orn = cdi2;
        cdi2.amj(ceq2.gpe);
        if (bl) {
            this.aab(cdi2, this.oie.frg().fqo());
        }
        if (SFInventoryConstants.bbw(this.fmf())) {
            hdz hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
            hdz2.goz = 66;
            hdz2.ili = cdi2.getGUID();
            hdz2.gpe = cdi2.cbj();
            this.MessageDelegator.abc(hdz2);
        }
        this.aab(cdi2, bl2);
        if (bl4) {
            this.aad(cdi2, true);
        }
        this.ops.put(cdi2.getGUID(), this.MessageDelegator.fcs().TotalTime);
        return true;
    }

    public final boolean aba(cdi cdi2) {
        if (cdi2 == null || !cdi2.dpb()) {
            return false;
        }
        return this.aaa(cdi2, true, false);
    }

    @Override
    protected boolean aaa(cdi cdi2, boolean bl, boolean bl2) {
        Object object;
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (this.arx(cdi2.getGUID()));
        if (!cdi2.dpb()) {
            nhv.aav(5, "SFInventoryPlayerServer", "detachInventoryItem() Trying to detach an item that is not attached in inventory " + String.valueOf(this.GUID));
            nhv.aav(5, "SFInventoryPlayerServer", "detachInventoryItem() " + String.valueOf(cdi2));
            nhv.aav(5, "SFInventoryPlayerServer", "detachInventoryItem() " + String.valueOf(cdi2.fqo().fru()));
            this.oie.apu();
            return false;
        }
        boolean bl3 = false;
        if (cdi2.foa()) {
            bl3 = true;
            boolean bl4 = this.aaa(cdi2, true, true, bl2);
            if (!bl4) {
                nhv.aav(5, "SFInventoryPlayerServer", "detachInventoryItem() Failed to sheathe item " + String.valueOf(cdi2.getGUID()) + " before detaching it.");
                return false;
            }
        }
        if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) {
            ceq ceq2 = this.aaa(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0);
            if (ceq2 == null) {
                nhv.aav(5, "SFInventoryPlayerServer", "detachInventoryItem() Could not find the layerslotnode for layer '" + String.valueOf((Object)SFPaperdollConstants$LayerTypes.LAYER_WEAPON) + "'");
                return false;
            }
            if (ceq2.orn != null) {
                boolean bl5;
                object = SFInventoryConstants$WeaponTypes.getWeaponType(ceq2.orn.getResourceType());
                if (object == null) {
                    nhv.aav(5, "SFInventoryPlayerServer", "detachInventoryItem() WeaponType of item " + String.valueOf(ceq2.orn.getGUID()) + " is null.");
                    return false;
                }
                if (object == SFInventoryConstants$WeaponTypes.BOW && ceq2.orn.foa() && !(bl5 = this.aaa(ceq2.orn, true, false, bl2))) {
                    nhv.aav(5, "SFInventoryPlayerServer", "detachInventoryItem() Could not sheathe item " + String.valueOf(ceq2.orn.getGUID()));
                    return false;
                }
            }
        }
        ceq ceq3 = this.aaa(cdi2.fnn(), cdi2.cbj());
        ceq3.orn = null;
        if (bl) {
            this.abk(cdi2);
        }
        if (SFInventoryConstants.bbw(this.fmf())) {
            object = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
            ((hdz)object).goz = 130;
            ((hdz)object).ili = cdi2.getGUID();
            this.MessageDelegator.abc((SFMessageBase)object);
        }
        cdi2.foc();
        this.aac(cdi2, bl3);
        this.ops.put(cdi2.getGUID(), this.MessageDelegator.fcs().TotalTime);
        return true;
    }

    public void wvx() {
        if (SFSkillConstants.copu <= 0) {
            return;
        }
        if (!(this.oid instanceof cux)) {
            return;
        }
        aiq aiq2 = ((cux)this.oid).bes();
        if (aiq2 == null) {
            return;
        }
        if (this.oie == null || this.oie.frh() == null) {
            return;
        }
        List list = this.oie.frh().frv();
        if (list == null) {
            return;
        }
        for (cem cem2 : list) {
            if (cem2 == null || !(cem2.frw() instanceof cdi)) continue;
            aiq2.aaa(SFSkillConstants.copu, ((cdi)cem2.frw()).getResourceType(), (SFVector3)null);
        }
    }

    private void aab(cdi cdi2, boolean bl) {
        cgf cgf2;
        int n = cdi2.getResourceType();
        if (SFSkillConstants.copu > 0 && this.oid instanceof cux) {
            cgf2 = ((cux)this.oid).bes();
            if (cgf2 != null) {
                ((aiq)cgf2).aaa(SFSkillConstants.copu, n, (SFVector3)null);
            }
            if (cgf2 != null && ((aiq)cgf2).uvx() != null && rnv.fes(n)) {
                ((aiq)cgf2).uvx().xid();
            }
        }
        if (ResourceTree.adz(n, SFResourceConstants.ugx)) {
            if (SFPaperdollConstants.aam(cdi2.getResourceType(), true)) {
                this.opn.abw(cdi2);
            }
            this.aaa(cdi2, false, false, bl);
        } else if (ResourceTree.adz(n, SFResourceConstants.ulo)) {
            if (SFPaperdollConstants.aam(cdi2.getResourceType(), true)) {
                this.opn.aah(cdi2, false);
            }
            if (SFResourceConstants.brh(n)) {
                this.opm.aag(cdi2);
            }
        } else if (ResourceTree.adz(n, SFResourceConstants.uja)) {
            if (SFPaperdollConstants$LayerTypes.containsVisuallyAttachedApparels(cdi2.fnn())) {
                this.opn.aah(cdi2, true);
            }
            if (SFResourceConstants.brh(n)) {
                this.opm.aag(cdi2);
            }
            cgf2 = (css)this.oid;
            ((css)cgf2).acb(cdi2);
        } else if (ResourceTree.adz(n, SFResourceConstants.urk)) {
            if (SFPaperdollConstants.aam(cdi2.getResourceType(), true)) {
                this.opn.abw(cdi2);
            }
            this.aaa(cdi2, false, false, bl);
        }
        if (SFResourceConstants.brk(n)) {
            this.oie.frl();
        }
    }

    private void aac(cdi cdi2, boolean bl) {
        int n = cdi2.getResourceType();
        if (ResourceTree.adz(n, SFResourceConstants.ugx)) {
            if (bl) {
                if (SFPaperdollConstants.aam(cdi2.getResourceType(), false)) {
                    this.opn.abx(cdi2);
                }
            } else if (SFPaperdollConstants.aam(cdi2.getResourceType(), true)) {
                this.opn.abx(cdi2);
            }
        } else if (ResourceTree.adz(n, SFResourceConstants.ulo)) {
            assert (!bl);
            if (SFPaperdollConstants.aam(cdi2.getResourceType(), true)) {
                this.opn.abv(cdi2);
            }
            if (SFResourceConstants.brh(n)) {
                this.opm.aah(cdi2);
            }
        } else if (ResourceTree.adz(n, SFResourceConstants.uja)) {
            if (SFPaperdollConstants$LayerTypes.containsVisuallyAttachedApparels(cdi2.fnn())) {
                this.opn.abv(cdi2);
            }
            if (SFResourceConstants.brh(n)) {
                this.opm.aah(cdi2);
            }
            css css2 = (css)this.oid;
            css2.aca(cdi2);
        } else if (ResourceTree.adz(n, SFResourceConstants.urk)) {
            if (bl) {
                if (SFPaperdollConstants.aam(cdi2.getResourceType(), false)) {
                    this.opn.abx(cdi2);
                }
            } else if (SFPaperdollConstants.aam(cdi2.getResourceType(), true)) {
                this.opn.abx(cdi2);
            }
        }
        if (SFResourceConstants.brk(n)) {
            this.oie.frl();
        }
    }

    @Override
    public boolean fpi() {
        int n = SFPaperdollConstants$LayerTypes.ApparelLayerTypes.length;
        for (int i = 0; i < n; ++i) {
            boolean bl = this.aah(SFPaperdollConstants$LayerTypes.ApparelLayerTypes[i]);
            if (bl) continue;
            return false;
        }
        return true;
    }

    public boolean abb(cdi cdi2) {
        if (cdi2 == null || cdi2.fnn() == null) {
            return false;
        }
        return this.aaa(cdi2, -1, true, false);
    }

    @Override
    public int fpj() {
        SFItemBaseManager sFItemBaseManager = this.fmi();
        if (sFItemBaseManager == null) {
            return 0;
        }
        cem cem2 = sFItemBaseManager.frh();
        if (cem2 == null) {
            return 0;
        }
        List list = cem2.frv();
        if (list == null) {
            return 0;
        }
        int n = 0;
        for (cem cem3 : list) {
            if (cem3 == null || !(cem3.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem3.frw();
            int n2 = 0;
            if (!SFPaperdollConstants$LayerTypes.isArmorLayer(cdi2.fnn())) continue;
            njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cdi2.getResourceType());
            float f = cdi2.foh();
            n2 = (int)njb2.sjg();
            n2 = SFResourceConstants.aba(n2, f);
            n += n2;
        }
        return n;
    }

    @Override
    public int fpk() {
        cdi cdi2 = this.fpf();
        if (cdi2 == null) {
            return 0;
        }
        dex dex2 = (dex)SFGamelogicInfo.scr().get(cdi2.getResourceName());
        if (dex2 == null) {
            return 0;
        }
        float f = cdi2.foh();
        float f2 = dex2.vkr;
        int n = SFResourceConstants.akd(f2);
        n = SFResourceConstants.aba(n, f);
        return n;
    }

    @Override
    public int ace(List list) {
        int n = 0;
        for (cem cem2 : list) {
            njb njb2;
            if (cem2 == null || !(cem2.frw() instanceof cdi)) continue;
            int n2 = 0;
            cdi cdi2 = (cdi)cem2.frw();
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            if (sFListItemTree.adz((njb2 = (njb)sFListItemTree.dxj(cdi2.getResourceType())).getType(), SFResourceConstants.ujb)) {
                n2 = (int)((float)n2 + njb2.sjg());
            } else if (sFListItemTree.adz(njb2.getType(), SFResourceConstants.ugx)) {
                dex dex2 = (dex)SFGamelogicInfo.scr().get(njb2.getName());
                if (dex2 == null) {
                    return 0;
                }
                float f = dex2.vkr;
                n2 = SFResourceConstants.akd(f);
            }
            n += n2;
        }
        return n;
    }

    public int aar(Collection collection) {
        int n = 0;
        for (cfh cfh2 : collection) {
            njb njb2;
            int n2 = 0;
            if (cfh2 == null) continue;
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            if (sFListItemTree.adz((njb2 = (njb)sFListItemTree.dxj(((cfl)cfh2).getResourceType())).getType(), SFResourceConstants.ujb) || sFListItemTree.adz(njb2.getType(), SFResourceConstants.ulo)) {
                n2 = Math.round(njb2.sjg());
            } else if (sFListItemTree.adz(njb2.getType(), SFResourceConstants.ugx)) {
                dex dex2 = (dex)SFGamelogicInfo.scr().get(njb2.getName());
                if (dex2 == null) continue;
                float f = dex2.vkr;
                n2 = SFResourceConstants.akd(f);
            }
            n += n2;
        }
        return n;
    }

    @Override
    public int axk() {
        SFItemBaseManager sFItemBaseManager = this.fmi();
        if (sFItemBaseManager == null) {
            return 0;
        }
        int n = 0;
        Collection collection = sFItemBaseManager.fqt().values();
        if (collection != null) {
            n = this.aar(collection);
        }
        return SFResourceConstants.buy(n);
    }

    @Override
    public int fpl() {
        int n = 0;
        int n2 = SFPaperdollConstants$LayerTypes.ArmorLayerTypes.length;
        for (int i = 0; i < n2; ++i) {
            boolean bl = this.aae(SFPaperdollConstants$LayerTypes.ArmorLayerTypes[i]);
            if (!bl) continue;
            ++n;
        }
        return n;
    }

    public boolean fpu() {
        int n = SFPaperdollConstants$LayerTypes.ArmorLayerTypes.length;
        for (int i = 0; i < n; ++i) {
            boolean bl = this.aae(SFPaperdollConstants$LayerTypes.ArmorLayerTypes[i]);
            if (!bl) continue;
            return true;
        }
        return false;
    }

    private boolean aae(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        ceq ceq2 = this.aaa(sFPaperdollConstants$LayerTypes, 0);
        if (ceq2 == null) {
            return false;
        }
        if (ceq2.orn == null) {
            return false;
        }
        return !ResourceTree.adz(ceq2.orn.getResourceType(), SFResourceConstants.uka);
    }

    private boolean aaf(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        ceq ceq2 = this.aaa(sFPaperdollConstants$LayerTypes, 0);
        if (ceq2 == null) {
            return false;
        }
        if (ceq2.orn == null) {
            return true;
        }
        if (ResourceTree.adz(ceq2.orn.getResourceType(), SFResourceConstants.uka)) {
            return true;
        }
        boolean bl = this.aaa(ceq2.orn, true, false);
        if (!bl) {
            // empty if block
        }
        return bl;
    }

    private boolean aag(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        ceq ceq2 = this.aaa(sFPaperdollConstants$LayerTypes, 0);
        if (ceq2 == null) {
            nhv.aav(5, "SFInventoryPlayerServer", "detachItemInLayer() Could not find the layerslotnode for layer " + String.valueOf((Object)sFPaperdollConstants$LayerTypes));
            return false;
        }
        if (ceq2.orn == null) {
            return true;
        }
        boolean bl = this.aaa(ceq2.orn, true, false);
        if (!bl) {
            nhv.aav(5, "SFInventoryPlayerServer", "detachItemInLayer() Could not detach item " + String.valueOf(ceq2.orn));
        }
        return bl;
    }

    private boolean aah(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        for (int i = 0; i < ((cep)this.opk.get((Object)((Object)sFPaperdollConstants$LayerTypes))).orl.length; ++i) {
            cep cep2 = (cep)this.opk.get((Object)sFPaperdollConstants$LayerTypes);
            ceq ceq2 = cep2.bct(i);
            if (ceq2 == null) {
                return false;
            }
            if (ceq2.orn == null || this.aaa(ceq2.orn, true, false)) continue;
            return false;
        }
        return true;
    }

    private ceq aai(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (sFPaperdollConstants$LayerTypes != null);
        cep cep2 = (cep)this.opk.get((Object)sFPaperdollConstants$LayerTypes);
        if (cep2 == null) {
            return null;
        }
        ceq ceq2 = cep2.fsr();
        if (ceq2 != null) {
            return ceq2;
        }
        return null;
    }

    private ceq aaa(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n) {
        assert (sFPaperdollConstants$LayerTypes != null);
        assert (n >= 0);
        cep cep2 = (cep)this.opk.get((Object)sFPaperdollConstants$LayerTypes);
        if (cep2 == null) {
            return null;
        }
        ceq ceq2 = cep2.bct(n);
        if (ceq2 == null) {
            return null;
        }
        return ceq2;
    }

    public final cdi aaj(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        ceq ceq2;
        assert (this.Initialized);
        assert (sFPaperdollConstants$LayerTypes != null);
        cep cep2 = (cep)this.opk.get((Object)sFPaperdollConstants$LayerTypes);
        if (cep2 == null) {
            nhv.aav(5, "SFInventoryPlayerServer", "getInventoryItemInLayer() Layer '" + String.valueOf((Object)sFPaperdollConstants$LayerTypes) + "' was not found.");
            return null;
        }
        int n = 0;
        if (cep2.orl.length > 1) {
            n = (int)(niu.six().siy() * (float)cep2.orl.length);
        }
        if ((ceq2 = cep2.bct(n)) == null) {
            nhv.aav(5, "SFInventoryPlayerServer", "getInventoryItemInLayer() LayerSlot " + n + " was not found in layer '" + String.valueOf((Object)sFPaperdollConstants$LayerTypes) + "'");
            return null;
        }
        return ceq2.orn;
    }

    public final void fpv() {
        cdi cdi2 = this.aaj(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if (cdi2 == null) {
            return;
        }
        if (cdi2.foa()) {
            this.aaa(cdi2, true, false, false);
        }
    }

    public final void fpw() {
        cdi cdi2 = this.fpf();
        if (cdi2 == null) {
            return;
        }
        if (cdi2.cbl()) {
            this.aad(cdi2, true);
        }
    }

    private void aaa(fxe fxe2) {
        assert (this.Initialized);
        boolean bl = true;
        cdi cdi2 = this.aaj(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if (cdi2 == null) {
            bl = false;
        } else if (this.oig.asq(cdi2.getGUID())) {
            bl = false;
        } else if (cdi2.cbl()) {
            bl = false;
        } else if (cdi2.fnn() != SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            bl = false;
        }
        if (!bl) {
            this.aaa(fxe2.aej(), 5, false, fxe2.hqo());
            return;
        }
        boolean bl2 = this.aaa(cdi2, true, false, false);
        this.aaa(fxe2.aej(), 5, bl2, fxe2.hqo());
    }

    private void aaa(fxq fxq2) {
        assert (this.Initialized);
        cdi cdi2 = this.aaj(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if (!this.acx(cdi2)) {
            this.aaa(fxq2.aej(), 6, false, fxq2.hqo());
            return;
        }
        boolean bl = this.aad(cdi2, true);
        this.aaa(fxq2.aej(), 6, bl, fxq2.hqo());
    }

    public final boolean wvy() {
        cdi cdi2 = this.aaj(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
        if (!this.acx(cdi2)) {
            return false;
        }
        return this.aad(cdi2, true);
    }

    private boolean acx(cdi cdi2) {
        if (cdi2 == null) {
            return false;
        }
        if (this.oig.asq(cdi2.getGUID())) {
            return false;
        }
        if (cdi2.foa()) {
            return false;
        }
        return cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON;
    }

    private boolean aaa(cdi cdi2, boolean bl, boolean bl2, boolean bl3) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (this.arx(cdi2.getGUID()));
        assert (cdi2.dpb());
        if (bl) assert (cdi2.foa());
        djf djf2 = ((css)this.oid).hbg();
        if (djf2 == null) {
            return false;
        }
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(cdi2.getResourceType());
        if (sFInventoryConstants$WeaponTypes == null) {
            return false;
        }
        if (!bl3 && !djf2.itd()) {
            return false;
        }
        cdi2.afc(true);
        this.aab(cdi2, bl, !bl2);
        if (SFInventoryConstants.bbw(this.fmf())) {
            hdz hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
            hdz2.goz = 258;
            hdz2.ili = cdi2.getGUID();
            hdz2.gph = cdi2.cbl();
            this.MessageDelegator.abc(hdz2);
        }
        return true;
    }

    private boolean aad(cdi cdi2, boolean bl) {
        int n;
        int n2;
        Object object;
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (this.arx(cdi2.getGUID()));
        assert (cdi2.dpb());
        if (bl) assert (cdi2.cbl());
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.ugy) && !((css)(object = (css)this.oid)).bir(n2 = dho.aaa(n = dho.bza(cdi2.getResourceType()), SFSkillConstants$RelationTypes.DEFAULT_WEAPON_SKILL))) {
            String string = SFSkillConstants.bwo(n2);
            nhv.aav(5, "SFInventoryPlayerServer", "unsheatheInventoryItem() InventoryOwner doesn't have skill '" + string + "'");
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MISSING_WEAPON_SKILL, new nly(string));
            return false;
        }
        if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON) {
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(cdi2.getResourceType());
            if (sFInventoryConstants$WeaponTypes == null) {
                nhv.aav(5, "SFInventoryPlayerServer", "unsheatheInventoryItem() WeaponType of item " + String.valueOf(cdi2.getGUID()) + "' is null.");
                return false;
            }
            if (((css)this.oid).hah().goy().goe() && !SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes)) {
                nhv.aav(5, "SFInventoryPlayerServer", "unsheatheInventoryItem() Only some single handed weapons can be unsheathed while mounted.");
                return false;
            }
            if (sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.BOW) {
                ceq ceq2 = this.aaa(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION, 0);
                if (ceq2 == null) {
                    nhv.aav(5, "SFInventoryPlayerServer", "unsheatheInventoryItem() Could not find the layerslotnode for layer '" + String.valueOf((Object)SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) + "'");
                    return false;
                }
                if (ceq2.orn == null) {
                    object = ((css)this.oid).hag().fgb().fmk().bci(SFResourceConstants.ujr);
                    if (object == null && (object = ((css)this.oid).hag().fgb().fmk().bci(SFResourceConstants.ujq)) == null) {
                        return false;
                    }
                    boolean bl2 = this.aaa((cdi)object, ((cdi)object).cbj(), true, false);
                    if (!bl2) {
                        return false;
                    }
                }
            }
        }
        cdi2.afc(false);
        this.abd(cdi2);
        if (SFInventoryConstants.bbw(this.fmf())) {
            hdz hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
            hdz2.goz = 514;
            hdz2.ili = cdi2.getGUID();
            hdz2.gph = cdi2.cbl();
            this.MessageDelegator.abc(hdz2);
        }
        return true;
    }

    private boolean abc(cdi cdi2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (this.arx(cdi2.getGUID()));
        assert (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON || cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_SHIELD);
        djf djf2 = ((css)this.oid).hbg();
        if (djf2 == null) {
            return false;
        }
        ceq ceq2 = this.aaa(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0);
        if (ceq2 == null) {
            return false;
        }
        if (ceq2.orn == null) {
            return true;
        }
        if (ceq2.orn.cbl()) {
            return true;
        }
        return djf2.itd();
    }

    private void aab(cdi cdi2, boolean bl, boolean bl2) {
        css css2 = (css)this.oid;
        int n = cdi2.getResourceType();
        if (ResourceTree.adz(n, SFResourceConstants.ugx)) {
            if (!bl) {
                return;
            }
            css2.acf(cdi2);
            if (SFPaperdollConstants.aam(cdi2.getResourceType(), false)) {
                this.opn.aby(cdi2);
            }
            if (SFResourceConstants.brh(cdi2.getResourceType())) {
                this.opm.aai(cdi2);
            }
        } else if (ResourceTree.adz(n, SFResourceConstants.urk)) {
            if (!bl) {
                return;
            }
            css2.acd(cdi2);
            if (SFPaperdollConstants.aam(cdi2.getResourceType(), false)) {
                this.opn.aby(cdi2);
            }
        }
    }

    private void abd(cdi cdi2) {
        css css2 = (css)this.oid;
        int n = cdi2.getResourceType();
        if (ResourceTree.adz(n, SFResourceConstants.ugx)) {
            css2.acg(cdi2);
            if (css2 instanceof cux && ((cux)css2).bes() != null) {
                ((cux)css2).bes().aml(css2.getResourceType(), n);
            }
            if (SFPaperdollConstants.aam(cdi2.getResourceType(), false)) {
                this.opn.abz(cdi2);
            }
            if (SFResourceConstants.brh(cdi2.getResourceType())) {
                this.opm.aaj(cdi2);
            }
        } else if (ResourceTree.adz(n, SFResourceConstants.urk)) {
            css2.ace(cdi2);
            if (SFPaperdollConstants.aam(cdi2.getResourceType(), false)) {
                this.opn.abz(cdi2);
            }
        }
    }

    @Override
    public final ccw aac(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return null;
        }
        ccw ccw2 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (ccw2 == null) {
            return null;
        }
        return ccw2;
    }

    @Override
    protected final boolean aab(cdi cdi2, int n, boolean bl, boolean bl2) {
        boolean bl3;
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (this.arx(cdi2.getGUID()));
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n);
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return false;
        }
        ccw ccw2 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (ccw2 == null) {
            return false;
        }
        if (ccw2.ohr != null && !(bl3 = this.aac(ccw2.ohr, true, bl2))) {
            return false;
        }
        ccw2.ohr = cdi2;
        cdi2.amk(ccw2.ohp.hha.ordinal());
        if (bl) {
            this.aab(cdi2, this.oie.frc().fqo());
        }
        if (SFInventoryConstants.bbw(this.fmf())) {
            hdz hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
            hdz2.goz = 1026;
            hdz2.ili = cdi2.getGUID();
            hdz2.gpg = cdi2.cbk();
            this.MessageDelegator.abc(hdz2);
        }
        return true;
    }

    @Override
    protected final boolean aac(cdi cdi2, boolean bl, boolean bl2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (this.arx(cdi2.getGUID()));
        assert (cdi2.fny()) : cdi2;
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(cdi2.cbk());
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return false;
        }
        ccw ccw2 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (ccw2 == null) {
            return false;
        }
        if (ccw2.ohr == null) {
            return false;
        }
        if (!ccw2.ohr.getGUID().equals(cdi2.getGUID())) {
            return false;
        }
        if (!bl2 && ((css)this.oid).hbg().bzl(SFSkillConstants.wdp)) {
            return false;
        }
        ccw2.ohr = null;
        cdi2.fob();
        if (bl) {
            this.abk(cdi2);
        }
        if (SFInventoryConstants.bbw(this.fmf())) {
            hdz hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
            hdz2.goz = 2050;
            hdz2.ili = cdi2.getGUID();
            this.MessageDelegator.abc(hdz2);
        }
        if (sFEnchantmentConstants$EnchantmentSlotTypes == SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) {
            this.fqk();
        }
        return true;
    }

    private boolean aag(cdi cdi2, int n) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (this.arx(cdi2.getGUID()));
        assert (cdi2.dpb() || cdi2.fny());
        if (cdi2.dpb()) {
            hdz hdz2;
            if (cdi2.fnn() != SFPaperdollConstants$LayerTypes.LAYER_RINGS && cdi2.fnn() != SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK) {
                return false;
            }
            if (this.aam(cdi2, n)) {
                return false;
            }
            ceq ceq2 = this.aaa(cdi2.fnn(), cdi2.cbj());
            if (ceq2 == null) {
                return false;
            }
            ceq ceq3 = this.aaa(cdi2.fnn(), n);
            if (ceq3 == null) {
                return false;
            }
            cdi cdi3 = null;
            if (ceq3.orn != null) {
                if (this.oig.asq(ceq3.orn.getGUID())) {
                    nhv.aav(5, "SFInventoryPlayerServer", "changeSlotForItem() Item to be replaced is locked.");
                    nhv.aav(5, "SFInventoryPlayerServer", "changeSlotForItem() " + String.valueOf(ceq3.orn));
                    return false;
                }
                cdi3 = ceq3.orn;
                if (this.aam(cdi3, ceq2.gpe)) {
                    return false;
                }
            }
            ceq2.orn = null;
            ceq3.orn = cdi2;
            cdi2.amj(ceq3.gpe);
            if (SFInventoryConstants.bbw(this.fmf())) {
                hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
                hdz2.goz = 4098;
                hdz2.ili = cdi2.getGUID();
                hdz2.gpe = cdi2.cbj();
                this.MessageDelegator.abc(hdz2);
            }
            if (cdi3 != null) {
                ceq2.orn = cdi3;
                cdi3.amj(ceq2.gpe);
                if (SFInventoryConstants.bbw(this.fmf())) {
                    hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
                    hdz2.goz = 4098;
                    hdz2.ili = cdi3.getGUID();
                    hdz2.gpe = cdi3.cbj();
                    this.MessageDelegator.abc(hdz2);
                }
            }
        } else {
            hdz hdz3;
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n);
            if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
                return false;
            }
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes2 = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(cdi2.cbk());
            ccw ccw2 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes2);
            if (ccw2 == null) {
                return false;
            }
            ccw ccw3 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
            if (ccw3 == null) {
                return false;
            }
            cdi cdi4 = null;
            if (ccw3.ohr != null) {
                if (this.oig.asq(ccw3.ohr.getGUID())) {
                    nhv.aav(5, "SFInventoryPlayerServer", "changeSlotForItem() Item to be replaced is locked.");
                    nhv.aav(5, "SFInventoryPlayerServer", "changeSlotForItem() " + String.valueOf(ccw3.ohr));
                    return false;
                }
                cdi4 = ccw3.ohr;
            }
            ccw2.ohr = null;
            ccw3.ohr = cdi2;
            cdi2.amk(ccw3.ohp.hha.ordinal());
            if (SFInventoryConstants.bbw(this.fmf())) {
                hdz3 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
                hdz3.goz = 4098;
                hdz3.ili = cdi2.getGUID();
                hdz3.gpg = cdi2.cbk();
                this.MessageDelegator.abc(hdz3);
            }
            if (cdi4 != null) {
                ccw2.ohr = cdi4;
                cdi4.amk(ccw2.ohp.hha.ordinal());
                if (SFInventoryConstants.bbw(this.fmf())) {
                    hdz3 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
                    hdz3.goz = 4098;
                    hdz3.ili = cdi4.getGUID();
                    hdz3.gpg = cdi4.cbk();
                    this.MessageDelegator.abc(hdz3);
                }
            }
        }
        return true;
    }

    private void aaa(fva fva2) {
        assert (this.Initialized);
        if (fva2.ili == null) {
            return;
        }
        if (fva2.ord == null) {
            nhv.aav(5, "SFInventoryPlayerServer", "handleChangeSlotMessage() ItemLockID is null.");
            return;
        }
        if (fva2.ork < 0) {
            return;
        }
        boolean bl = true;
        cdi cdi2 = this.ase(fva2.ili);
        if (cdi2 == null) {
            bl = false;
        } else if (!cdi2.dpb() && !cdi2.fny()) {
            bl = false;
        } else if (!this.oig.aab(cdi2.getGUID(), fva2.ord)) {
            nhv.aav(5, "SFInventoryPlayerServer", "handleChangeSlotMessage() ItemLock " + String.valueOf(fva2.ord) + " is invalid for item " + String.valueOf(cdi2.getGUID()));
            bl = false;
        }
        if (!bl) {
            this.aaa(fva2.aej(), 13, false, fva2.hqo());
            return;
        }
        boolean bl2 = this.aag(cdi2, fva2.ork);
        this.aaa(fva2.aej(), 13, bl2, fva2.hqo());
    }

    private void aaa(fvd fvd2) {
        assert (this.Initialized);
        switch (fvd2.rjq) {
            case 1: {
                if (fvd2.qnr == null) {
                    return;
                }
                boolean bl = this.opn.aac(fvd2.qnr);
                this.aaa(fvd2.aej(), 14, bl, fvd2.hqo());
                break;
            }
            case 2: {
                if (fvd2.qnr == null) {
                    return;
                }
                boolean bl = this.opn.aad(fvd2.qnr);
                this.aaa(fvd2.aej(), 14, bl, fvd2.hqo());
                break;
            }
            case 3: {
                if (fvd2.Color == null) {
                    return;
                }
                this.opn.aai(fvd2.Color);
                this.aaa(fvd2.aej(), 14, true, fvd2.hqo());
                break;
            }
            case 4: {
                if (fvd2.Color == null) {
                    return;
                }
                this.opn.aaj(fvd2.Color);
                this.aaa(fvd2.aej(), 14, true, fvd2.hqo());
                break;
            }
            default: {
                return;
            }
        }
    }

    public final void asy(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.oie.atl(sFGUID)) {
            return;
        }
        cct cct2 = new cct();
        cct2.ath(sFGUID);
        cem cem2 = new cem();
        cem2.aab(cct2);
        cct2.aab(cem2);
        this.oie.aab(cem2, this.oie.fri());
        if (SFInventoryConstants.bbw(this.fmf())) {
            hdr hdr2 = (hdr)this.MessageDelegator.aap(12037, this.GUID, net.boyy);
            hdr2.goz = 1;
            hdr2.ili = sFGUID;
            this.MessageDelegator.abc(hdr2);
        }
    }

    public final void asz(SFGUID sFGUID) {
        Object object;
        assert (sFGUID != null);
        cem cem2 = this.oie.atn(sFGUID);
        if (cem2 == null) {
            return;
        }
        if (cem2.frx()) {
            object = cem2.fry();
            int n = object.size();
            for (int i = 0; i < n; ++i) {
                cem cem3;
                cem cem4 = (cem)object.get(i);
                cdi cdi2 = (cdi)cem4.frw();
                SFGUID sFGUID2 = this.ate(cdi2.getGUID());
                if (sFGUID2 == null) {
                    sFGUID2 = this.oie.fri().frw().getGUID();
                }
                if ((cem3 = this.oie.atn(sFGUID2)) == null) {
                    this.aab(cdi2, this.oie.fri());
                    continue;
                }
                if (cem3.frw() instanceof cco) {
                    this.abk(cdi2);
                    continue;
                }
                this.aab(cdi2, cem3);
            }
        }
        this.oie.aac(cem2, cem2.fru());
        if (SFInventoryConstants.bbw(this.fmf())) {
            object = (hdr)this.MessageDelegator.aap(12037, this.GUID, net.boyy);
            ((hdr)object).goz = 2;
            ((hdr)object).ili = sFGUID;
            this.MessageDelegator.abc((SFMessageBase)object);
        }
    }

    public final void ahk(float f) {
        Object object;
        assert (f < 0.0f);
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.chooseRandomArmorLayer(this.opk);
        if (sFPaperdollConstants$LayerTypes != null) {
            object = this.aaj(sFPaperdollConstants$LayerTypes);
            if (object == null) {
                return;
            }
            float f2 = -f / 77.0f + 0.05f;
            f2 = nhd.aax(f2, 0.025f, 0.5f);
            this.aaa((cdi)object, f2, null);
        }
        if ((object = SFPaperdollConstants$LayerTypes.chooseRandomNonArmorLayer(this.opk)) != null) {
            cdi cdi2 = this.aaj((SFPaperdollConstants$LayerTypes)((Object)object));
            if (cdi2 == null) {
                return;
            }
            float f3 = -f / 55.0f + 0.05f;
            f3 = nhd.aax(f3, 0.025f, 0.5f);
            this.aaa(cdi2, f3, null);
        }
    }

    public final boolean aaa(SFGUID sFGUID, djq djq2) {
        assert (sFGUID != null);
        assert (djq2 != null);
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryPlayerServer", "consumeItemDurability() Could not find item " + String.valueOf(sFGUID));
            return false;
        }
        if (SFResourceConstants.bup(cdi2.getResourceType()) || SFResourceConstants.bug(cdi2.getResourceType())) {
            return false;
        }
        float f = niu.six().siy() * 0.1f + 0.05f;
        f = nhd.aax(f, 0.025f, 0.5f);
        return this.aaa(cdi2, f, djq2);
    }

    @Override
    public final cdi fpf() {
        return this.aaj(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
    }

    @Override
    public cdi fpg() {
        return this.aaj(SFPaperdollConstants$LayerTypes.LAYER_FIGURINE);
    }

    @Override
    public cdi fph() {
        cep cep2 = (cep)this.opk.get((Object)SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK);
        if (cep2 == null) {
            return null;
        }
        for (int i = 0; i < cep2.orl.length; ++i) {
            cdi cdi2;
            ceq ceq2 = cep2.bct(i);
            cdi cdi3 = cdi2 = ceq2 == null ? null : ceq2.orn;
            if (cdi2 == null || !SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.urt)) continue;
            return cdi2;
        }
        return null;
    }

    private int wvz() {
        try {
            aiq aiq2;
            if (this.fmd() instanceof cux && (aiq2 = ((cux)this.fmd()).bes()) != null && aiq2.uvx() != null) {
                return aiq2.uvx().xhn();
            }
        }
        catch (Exception exception) {
            nhv.aav(5, "SFInventoryPlayerServer", "openTalismanSlots() " + String.valueOf(exception));
        }
        return 1;
    }

    private boolean aal(cdi cdi2, int n) {
        if (cdi2 == null || cdi2.fnn() != SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK) {
            return true;
        }
        return rnv.aab(n, rnv.fes(cdi2.getResourceType()), this.wvz());
    }

    private boolean aam(cdi cdi2, int n) {
        if (this.aal(cdi2, n)) {
            return false;
        }
        boolean bl = rnv.fes(cdi2.getResourceType());
        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(bl ? "That talisman slot is locked. Slayer Master Aero sells it." : "Only a talisman fits in that slot."));
        return true;
    }

    private ceq acy(cdi cdi2) {
        cep cep2 = (cep)this.opk.get((Object)SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK);
        if (cep2 == null) {
            return null;
        }
        for (int i = 0; i < cep2.orl.length; ++i) {
            ceq ceq2 = cep2.bct(i);
            if (ceq2 == null || ceq2.orn != null || !this.aal(cdi2, i)) continue;
            return ceq2;
        }
        return null;
    }

    public boolean adh(SFVector3 sFVector3) {
        cdi cdi2 = this.fph();
        if (cdi2 == null) {
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Must have Rune Book equipped to add this location."));
            return false;
        }
        if (sFVector3 == null || sFVector3.equals(SFVector3.ZERO)) {
            return false;
        }
        SFRuneBookPositions sFRuneBookPositions = (SFRuneBookPositions)cdi2.acx(1472);
        if (sFRuneBookPositions == null) {
            return false;
        }
        String string = SFDarkfallConfig.ajk(sFVector3);
        Object object = "";
        SFRuneBookPositions$RuneBookMessage sFRuneBookPositions$RuneBookMessage = sFRuneBookPositions.aaa(sFVector3, string);
        switch (sFRuneBookPositions$RuneBookMessage) {
            case locationAlreadyMarked: {
                object = "Chaos stone in " + string + " is already marked in this Rune Book!";
                break;
            }
            case bookIsFull: {
                object = "This Rune Book is currently full";
                break;
            }
            case outOfIndex: {
                object = "Invalid rune book slot.";
                break;
            }
            case success: {
                object = "New entry for " + string + " added to your runebook";
                eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, cdi2.GUID);
                eof2.gqd = sFRuneBookPositions;
                this.MessageDelegator.abd(eof2);
            }
        }
        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ON_SCREEN_LARGE, new nly((String)object));
        return sFRuneBookPositions$RuneBookMessage.equals((Object)SFRuneBookPositions$RuneBookMessage.success);
    }

    public final void fpx() {
        assert (this.Initialized);
        this.opn.gtv();
    }

    public final void alj(boolean bl) {
        assert (this.Initialized);
        if (bl) {
            this.fpz();
        }
    }

    public final void fpy() {
        assert (this.Initialized);
        cdi cdi2 = this.aaj(SFPaperdollConstants$LayerTypes.LAYER_HELMET);
        if (cdi2 != null) {
            this.aaa(cdi2, true, false);
        }
        this.opn.gtx();
    }

    public final void aao(int n, float f) {
        assert (n > 0);
        assert (f > 0.0f);
        for (cem cem2 : this.oie.fqr().values()) {
            cdi cdi2 = (cdi)cem2.frw();
            if (!ResourceTree.adz(cdi2.getResourceType(), n)) continue;
            float f2 = cdi2.adf(1232);
            eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, cdi2.getGUID());
            eoc2.afrw = 2;
            eoc2.AttributeType = 1232;
            eoc2.afrx = f;
            this.MessageDelegator.abd(eoc2);
        }
    }

    @Override
    protected final void aaa(cdi cdi2, SFGUID sFGUID, int n, aft aft2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (aft2 != null);
        super.aaa(cdi2, sFGUID, n, aft2);
        aft2 = (aft)cdi2.acx(aft2.getType());
        assert (aft2 != null);
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.ugx)) {
            if (cdi2.foa()) {
                this.opm.aaa(cdi2, aft2);
            }
        } else if (cdi2.dpb()) {
            this.opm.aaa(cdi2, aft2);
        }
    }

    private float wwa() {
        aiq aiq2 = ((cux)this.oid).bes();
        int n = aiq2 == null ? 0 : aiq2.erb(7);
        return qbx.fhu(n);
    }

    private boolean aaa(cdi cdi2, float f, djq djq2) {
        Object object;
        assert (cdi2 != null);
        assert (f <= 0.5f);
        assert (f >= 0.025f);
        if (!SFResourceConstants.brj(cdi2.getResourceType())) {
            nhv.aav(5, "SFInventoryPlayerServer", "consumeDurabilityFromItem() Item doesn't contain durability.");
            nhv.aav(5, "SFInventoryPlayerServer", "consumeDurabilityFromItem() " + String.valueOf(cdi2));
            nhv.aav(5, "SFInventoryPlayerServer", "consumeDurabilityFromItem() " + String.valueOf(djq2));
            return false;
        }
        float f2 = cdi2.adf(1232);
        if (this.oid instanceof cux) {
            f *= 0.9f;
            f *= this.wwa();
            object = (ccs)this.opl.get(cdi2.getGUID());
            if (object == null) {
                object = new ccs(cdi2.getGUID());
                this.opl.put(((ccs)object).ohk, object);
            }
            if (Math.abs(((ccs)object).ohl - f2) >= 1.0f) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_DURABILITY_CONSUMED, new nly(cdi2.getDisplayName()));
                ((ccs)object).ohl = f2;
            }
        }
        if (f2 - f <= 0.0f) {
            if (this.oid instanceof cux) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_BROKEN_ITEM_REMOVED, new nly(cdi2.getDisplayName()));
            }
            if (djq2 != null) {
                djq2.inc();
            }
            this.abh(cdi2);
            return true;
        }
        object = (eoc)this.MessageDelegator.aap(10755, this.GUID, cdi2.getGUID());
        ((eoc)object).afrw = 1;
        ((eoc)object).AttributeType = 1232;
        ((eoc)object).afrx = -f;
        this.MessageDelegator.abd((SFMessageBase)object);
        return false;
    }

    private void fpz() {
        aiq aiq2 = null;
        Object var2_2 = null;
        Boolean bl = null;
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = null;
        if (this.oid instanceof cux) {
            cux cux2 = (cux)this.oid;
            sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.valueByOrdinal(cux2.gvx().adj(9843));
            aiq2 = cux2.bes();
            bl = adh.aab(aiq2.ayv(), aiq2.aqf(), SFDarkfallConstants$PvpFlag.getFlag(aiq2.ayu()), sFGamelogicInfo$TileRating);
        }
        for (cem cem2 : this.oie.fqr().values()) {
            if (!(cem2.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem2.frw();
            SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
            String string = cdi2.adm(4100);
            if (string != null) {
                sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(string.toUpperCase());
            }
            boolean bl2 = true;
            boolean bl3 = false;
            if (sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.NO_DROP_ON_EQUIP)) {
                bl2 = false;
            } else if (aiq2 != null) {
                if (!cdi2.dpb() || !bl.booleanValue() && !sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.ALWAYS_DROP_IGNORING_RULES)) {
                    bl2 = false;
                }
                if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_LOOT_BAG || cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_FOOD) {
                    bl2 = adh.aac(aiq2.ayv(), aiq2.aqf(), SFDarkfallConstants$PvpFlag.getFlag(aiq2.ayu()), sFGamelogicInfo$TileRating);
                }
                if (sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.ALWAYS_DROP_IGNORING_RULES)) {
                    if (cem2.fru() != null && !cem2.fru().equals(this.oie.fri())) {
                        bl3 = true;
                    }
                    if (cdi2.dpb()) {
                        bl2 = true;
                    }
                }
            }
            if (!this.oig.aaw(cdi2.getGUID(), false)) {
                if (cdi2.dpb() && bl2) {
                    this.aaa(cdi2, true, false);
                } else if (cdi2.fny()) {
                    this.aac(cdi2, true, false);
                }
            }
            if (!bl3) continue;
            this.abl(cdi2);
        }
    }

    private void aaa(fxc fxc2) {
        Object object;
        Object object2;
        assert (this.Initialized);
        boolean bl = true;
        float f = fxc2.aikz;
        cej[] cejArray = fxc2.oba;
        cdi[] cdiArray = new cdi[cejArray.length];
        if (f <= 0.0f) {
            bl = false;
        } else if (cejArray == null || cejArray.length == 0) {
            bl = false;
        } else {
            int n = cejArray.length;
            for (int i = 0; i < n; ++i) {
                cdi cdi2 = this.ase(cejArray[i].GUID);
                if (cdi2 == null) {
                    bl = false;
                    continue;
                }
                if (cdi2.byd() < cejArray[i].gjm) {
                    bl = false;
                    continue;
                }
                if (!this.oig.aso(cdi2.getGUID())) {
                    bl = false;
                    continue;
                }
                cdiArray[i] = cdi2;
            }
        }
        if (!bl) {
            this.aaa(fxc2, false, 0.0f);
            return;
        }
        BigDecimal bigDecimal = new BigDecimal("0");
        StringBuilder stringBuilder = new StringBuilder();
        int n = cejArray.length;
        for (int i = 0; i < n; ++i) {
            object2 = cdiArray[i];
            object = this.oie.aaa((cdi)object2, cejArray[i].gjm, f, true);
            if (((BigDecimal)object).compareTo(new BigDecimal("0")) < 0) continue;
            bigDecimal = bigDecimal.add((BigDecimal)object);
            this.aaa(stringBuilder, (cdi)object2, cejArray[i].gjm);
            if (cejArray[i].gjm == ((cdi)object2).byd()) {
                this.aae((cdi)object2, true);
                continue;
            }
            this.aai((cdi)object2, cejArray[i].gjm);
        }
        if (bigDecimal.compareTo(new BigDecimal("0")) < 0) {
            bigDecimal = new BigDecimal(Integer.MAX_VALUE);
        }
        cux cux2 = (cux)this.fmd();
        cux2.bes().azy().aar(bigDecimal);
        this.aaa(fxc2, true, bigDecimal.floatValue());
        SFVector3 sFVector3 = cux2.gdz().gaw();
        object2 = SFGamelogicInfo.ajt(sFVector3);
        object = "INSERT INTO vendor_sell_log (`GameID`,`WorldID`,`CharacterID`,`Position`,`TileID`,`Items`,`ItemsPrice`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + cux2.getGUID().getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj(sFVector3.toString()) + "," + SFStatsDatabaseObject.aoj(((nkl)object2).skg()) + "," + SFStatsDatabaseObject.aoj(stringBuilder.toString()) + "," + bigDecimal.floatValue() + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh((String)object);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(StringBuilder stringBuilder, cdi cdi2, int n) {
        if (stringBuilder.length() > 0) {
            stringBuilder.append(",");
        }
        stringBuilder.append(cdi2.getResourceType()).append(":").append(n);
        if (cdi2.fnx() && cdi2.fqo().frx()) {
            for (cem cem2 : cdi2.fqo().frv()) {
                cdi cdi3;
                if (!(cem2.frw() instanceof cdi) || (cdi3 = (cdi)cem2.frw()).abj(false, false)) continue;
                this.aaa(stringBuilder, cdi3, cdi3.byd());
            }
        }
    }

    private void aaa(fxl fxl2) {
        Object object;
        aiq aiq2;
        boolean bl = true;
        boolean bl2 = false;
        SFGUID sFGUID = this.fmd().getGUID();
        SFObject sFObject = this.MessageDelegator.kbw().aad(sFGUID);
        if (sFObject == null || !(sFObject instanceof cux) || (aiq2 = ((cux)(object = (cux)sFObject)).bes()) == null || aiq2.bas()) {
            // empty if block
        }
        if (bl) {
            switch (fxl2.ailq) {
                case 1: {
                    if (!SFResourceConstants.buf(fxl2.yzx)) {
                        bl = false;
                        break;
                    }
                    if (this.opo >= 4) {
                        bl = false;
                        break;
                    }
                    if (this.oih.bci(fxl2.yzx) == null) break;
                    bl = false;
                    break;
                }
                default: {
                    bl = false;
                }
            }
        }
        object = (fxm)this.MessageDelegator.aap(7998, this.GUID, fxl2.aej());
        ((fxm)object).ailr = bl;
        ((fxm)object).ails = bl2;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aab(fvx fvx2) {
        if (fvx2.aigw) {
            this.fpw();
        }
    }

    private void aaa(fxn fxn2) {
        if (fxn2.ork < 0) {
            return;
        }
        if (fxn2.ailx == null) {
            return;
        }
        cdi cdi2 = fxn2.ailx;
        if (this.oie.atl(cdi2.getGUID())) {
            return;
        }
        if (cdi2.fnn() == null) {
            njb njb2 = (njb)ResourceTree.dxj(cdi2.getResourceType());
            cdi2.aac(njb2.fnn());
        }
        switch (fxn2.afnn) {
            case 1: {
                boolean bl = this.abg(cdi2);
                if (bl) {
                    ++this.opo;
                }
                this.aaa(fxn2.aej(), 16, bl, fxn2.hqo());
                break;
            }
            case 2: {
                boolean bl = true;
                cdi cdi3 = null;
                if (fxn2.ailv == null) {
                    bl = false;
                } else if (fxn2.ailw == null) {
                    bl = false;
                } else {
                    cdi3 = this.ase(fxn2.ailv);
                    if (cdi3 == null) {
                        bl = false;
                    } else if (!this.oig.aab(cdi3.getGUID(), fxn2.ailw)) {
                        bl = false;
                    }
                }
                if (!bl) {
                    this.aaa(fxn2.aej(), 17, false, fxn2.hqo());
                    return;
                }
                boolean bl2 = this.aad(cdi3, true, true);
                if (!bl2) {
                    this.aaa(fxn2.aej(), 17, false, fxn2.hqo());
                    return;
                }
                boolean bl3 = this.abg(cdi2);
                this.aaa(fxn2.aej(), 17, bl3, fxn2.hqo());
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFChatConstants$ChatNotificationType != null);
        assert (nlgArray != null);
        if (this.oid == null) {
            return;
        }
        if (!(this.oid instanceof cux)) {
            return;
        }
        if (((cux)this.oid).bes() == null) {
            return;
        }
        SFGUID sFGUID = net.acu(net.bpdb, ((cux)this.oid).bes().asi().getNodeID());
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(ddr[] ddrArray) {
        assert (this.Initialized);
        assert (ddrArray != null);
        assert (ddrArray.length > 0);
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.TargetObjectGUID = fnr2.SourceObjectGUID = this.oid.getGUID();
        fnr2.nra = ddrArray;
        fnr2.agxe = false;
        this.MessageDelegator.abd(fnr2);
    }

    private void aaa(fxc fxc2, boolean bl, float f) {
        assert (fxc2 != null);
        fxd fxd2 = (fxd)this.MessageDelegator.aap(7980, this.GUID, fxc2.aej());
        this.MessageDelegator.aab(fxc2, fxd2);
        fxd2.aila = bl;
        if (fxd2.aila) {
            fxd2.ailb = f;
        }
        this.MessageDelegator.abd(fxd2);
    }

    public void fqa() {
        if (this.oie.frh() == null) {
            return;
        }
        List list = this.oie.frh().frv();
        if (list == null) {
            return;
        }
        for (cem cem2 : list) {
            cdi cdi2;
            if (cem2 == null || !(cem2.frw() instanceof cdi) || (cdi2 = (cdi)cem2.frw()).fnn() == SFPaperdollConstants$LayerTypes.LAYER_WEAPON && cdi2.cbl() || !SFResourceConstants.brh(cdi2.getResourceType())) continue;
            aft aft2 = (aft)cdi2.acx(1440);
            if (aft2 != null) {
                css css2 = (css)this.fmd();
                if (css2 != null) {
                    css2.aad(aft2);
                }
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1456)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1568)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1467)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1450)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1451)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1468)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1482)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1483)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1584)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            if ((aft2 = (aft)cdi2.acx(1600)) != null) {
                this.MessageDelegator.bel(aft2.aoi());
                aft2.abj(null);
            }
            this.opm.aag(cdi2);
        }
    }

    public void aab(SFVector3 sFVector3, boolean bl, boolean bl2) {
        cdi cdi2;
        if (!this.adj(sFVector3)) {
            return;
        }
        ccr ccr2 = SFGamelogicInfo.sey();
        if (bl2 && ccr2.wvs()) {
            nhv.acx("SFInventoryPlayerServer", "Dura loss on gank rules: killed by allies only, gear spared.");
            this.ops.clear();
            return;
        }
        boolean bl3 = ccr2.vuf() && ccr2.vug() > 0.0f && (bl || !ccr2.wvr());
        nhv.acx("SFInventoryPlayerServer", "Dura loss on gank rules: " + (bl ? "PvP" : "PvE") + " death, destroy roll " + (bl3 ? "on" : "off") + ".");
        int n = ccr2.vuh();
        int n2 = 0;
        ArrayList arrayList = ner.rzj();
        Collection collection = this.oie.fqr().values();
        float f = (float)this.MessageDelegator.fcs().TotalTime;
        for (cem cem2 : collection) {
            if (!(cem2.frw() instanceof cdi)) continue;
            cdi2 = (cdi)cem2.frw();
            float f2 = cdi2.adf(1232);
            float f3 = cdi2.adf(1234);
            if (f2 == 0.0f || f3 == 0.0f || !this.aab(cdi2, f)) continue;
            if (bl3 && (n < 0 || n2 < n) && niu.six().siy() < ccr2.vug()) {
                arrayList.add(cdi2);
                ++n2;
                continue;
            }
            float f4 = this.aaa(cdi2.getResourceType(), f2, f3);
            if (f4 == f2) continue;
            nhv.acx("SFInventoryPlayerServer", String.format("Dura loss on gank rules: %s:: Initial durability: %f. Target durability after gank: %f", cdi2.getDisplayName(), Float.valueOf(f2), Float.valueOf(f4)));
            this.aaf(cdi2.getGUID(), f4);
            this.aag(cdi2.getGUID(), f);
        }
        int n3 = arrayList.size();
        for (int i = 0; i < n3; ++i) {
            cdi2 = (cdi)arrayList.get(i);
            String string = cdi2.getDisplayName();
            nhv.acx("SFInventoryPlayerServer", "Dura loss on gank rules: destroying '" + string + "' (" + String.valueOf(cdi2.getGUID()) + ") on death.");
            if (!this.abh(cdi2)) {
                nhv.acx("SFInventoryPlayerServer", "Dura loss on gank rules: removal of '" + string + "' failed, item survives this death.");
                continue;
            }
            if (!(this.oid instanceof cux)) continue;
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_DESTROYED_ON_DEATH, new nly(string));
        }
        this.ops.clear();
    }

    private boolean adj(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            sFVector3 = SFVector3.ZERO;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(sFVector3);
        ccr ccr2 = SFGamelogicInfo.sey();
        if (sFGamelogicInfo$TileRating.isBlueZone()) {
            return ccr2.flw() || this.aaa(sFVector3, ccr2);
        }
        if (sFGamelogicInfo$TileRating.isYellowZone()) {
            return ccr2.flu();
        }
        if (sFGamelogicInfo$TileRating.isRedZone()) {
            return ccr2.flv();
        }
        nhv.acz("SFInventoryPlayerServer", "isDurabilityLossOnGankEnabledForPosition() We should never reach this code, did tile color rules change?");
        return false;
    }

    private boolean aaa(SFVector3 sFVector3, ccr ccr2) {
        if (!ccr2.wvq()) {
            return false;
        }
        if (!(this.oid instanceof cux)) {
            return false;
        }
        aiq aiq2 = ((cux)this.oid).bes();
        if (aiq2 == null) {
            return false;
        }
        String string = SFDarkfallConfig.aag(SFDarkfallConfig.ajg(sFVector3));
        SFRaceAlliance sFRaceAlliance = SFGamelogicInfo.sev().getCapitalAreaAlliance(string);
        return qko.aac(sFRaceAlliance, aiq2.bbc(), aiq2.isLawful(), aiq2.ayv());
    }

    private boolean aab(cdi cdi2, float f) {
        int n = cdi2.getResourceType();
        if (cdi2.fnu()) {
            return false;
        }
        if (SFResourceConstants.buf(n)) {
            return false;
        }
        if (cdi2.ahj(f)) {
            return false;
        }
        if (cdi2.dpb()) {
            return true;
        }
        return this.abe(cdi2);
    }

    private boolean abe(cdi cdi2) {
        Double d = (Double)this.ops.get(cdi2.getGUID());
        if (d == null) {
            nhv.acx("SFInventoryPlayerServer", String.format("Dura loss on gank rules: %s:: Item hasn't been attached recently", cdi2.getDisplayName()));
            return false;
        }
        double d2 = this.MessageDelegator.fcs().TotalTime - d;
        nhv.acx("SFInventoryPlayerServer", String.format("Dura loss on gank rules: %s:: Time elapsed since attachment: %f", cdi2.getDisplayName(), d2));
        return d2 <= SFGamelogicInfo.sey().flp();
    }

    private float aaa(int n, float f, float f2) {
        float f3 = this.bcf(n);
        nhv.acx("SFInventoryPlayerServer", String.format("Dura loss on gank rules: %s:: Minimum durability to leave after gank: %f", SFGamelogicInfo.sby().dww(n), Float.valueOf(f3)));
        if (f < f3) {
            return f;
        }
        float f4 = SFGamelogicInfo.sey().flr();
        float f5 = SFGamelogicInfo.sey().flx() ? f * (1.0f - f4) : f - f4 * f2;
        if (f5 < f3) {
            f5 = f3;
        }
        return f5;
    }

    private float bcf(int n) {
        List list = SFGamelogicInfo.sey().flt();
        for (nhz nhz2 : list) {
            if (!SFGamelogicInfo.sby().adz(n, (Integer)nhz2.bszv)) continue;
            return ((Float)nhz2.bszw).floatValue();
        }
        return SFGamelogicInfo.sey().fls();
    }

    private void aaf(SFGUID sFGUID, float f) {
        eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 2;
        eoc2.AttributeType = 1232;
        eoc2.afrx = f;
        this.MessageDelegator.abd(eoc2);
    }

    private void acg(SFGUID sFGUID, boolean bl) {
        if (bl) {
            eny eny2 = (eny)this.MessageDelegator.aap(10753, this.GUID, sFGUID);
            eny2.AttributeType = 12704;
            eny2.AttributeValue = 1.0f;
            this.MessageDelegator.abd(eny2);
            return;
        }
        eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 1;
        eoc2.AttributeType = 12704;
        eoc2.afrx = 1.0f;
        this.MessageDelegator.abd(eoc2);
    }

    private void aar(SFGUID sFGUID, float f) {
        eny eny2 = (eny)this.MessageDelegator.aap(10753, this.GUID, sFGUID);
        eny2.AttributeType = 12672;
        eny2.AttributeValue = f;
        this.MessageDelegator.abd(eny2);
    }

    private void aas(SFGUID sFGUID, float f) {
        eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 1;
        eoc2.AttributeType = 1234;
        eoc2.afrx = -f;
        this.MessageDelegator.abd(eoc2);
    }

    public void aaa(qwy qwy2) {
        float f;
        Object object;
        SFGUID sFGUID;
        if (qwy2 == null) {
            return;
        }
        SFGUID sFGUID2 = sFGUID = qwy2.cjru != null ? qwy2.cjru : qwy2.aej();
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryPlayerServer", "handleRepairItemsExecute() No vendorlogic to answer to.");
            return;
        }
        SFGUID[] sFGUIDArray = this.abh(qwy2.aihv);
        int n = sFGUIDArray.length;
        SFGUID[] sFGUIDArray2 = new SFGUID[n];
        int[] nArray = new int[n];
        float[] fArray = new float[n];
        cdi[] cdiArray = new cdi[n];
        int[] nArray2 = new int[n];
        int n2 = 0;
        float f2 = 0.0f;
        for (int i = 0; i < n; ++i) {
            sFGUIDArray2[i] = sFGUIDArray[i];
            fArray[i] = 0.0f;
            object = this.bsa(sFGUIDArray[i]);
            if (object == null) {
                nArray[i] = 1;
                continue;
            }
            int n3 = ((cdi)object).getResourceType();
            if (!(SFResourceConstants.brj(n3) && ((cdi)object).acw(1232) && ((cdi)object).acw(1234))) {
                nArray[i] = 4;
                continue;
            }
            if (((cdi)object).acx(12592) == null && ((cdi)object).acx(1616) == null) {
                nArray[i] = 4;
                continue;
            }
            float f3 = ((cdi)object).adf(1232);
            f = ((cdi)object).adf(1234);
            if (f <= 0.0f || f == 999.0f) {
                nArray[i] = 4;
                continue;
            }
            if (f3 >= f) {
                nArray[i] = 2;
                continue;
            }
            if (qwx.abr(n3, f)) {
                nArray[i] = 3;
                continue;
            }
            nArray[i] = 5;
            cdiArray[n2] = object;
            nArray2[n2] = i;
            ++n2;
            f2 += qwx.aaa(n3, f3, f, ((cdi)object).adi(12656), ((cdi)object).adi(12624), ((cdi)object).adi(12640), cdx.ada((cdi)object), cdx.acz((cdi)object));
        }
        if (n2 <= 0) {
            this.aaa(qwy2, sFGUID, false, false, 0.0f, sFGUIDArray2, nArray, fArray, 4);
            return;
        }
        cff cff2 = null;
        if (this.oid instanceof cux && ((cux)this.oid).bes() != null) {
            cff2 = ((cux)this.oid).bes().azy();
        }
        if (cff2 == null) {
            nhv.aav(5, "SFInventoryPlayerServer", "handleRepairItemsExecute() No walletmanager for the inventoryowner.");
            this.aaa(qwy2, sFGUID, false, false, f2, sFGUIDArray2, nArray, fArray, 0);
            return;
        }
        object = String.valueOf(f2);
        if (!cff2.ckr((String)object)) {
            nhv.acx("SFInventoryPlayerServer", "Repair: player cannot afford " + (String)object + " gold for " + n2 + " item(s).");
            this.aaa(qwy2, sFGUID, false, true, f2, sFGUIDArray2, nArray, fArray, 0);
            return;
        }
        qwv qwv2 = SFGamelogicInfo.vva();
        boolean bl = qwv2.vum();
        f = qwv2.vup();
        for (int i = 0; i < n2; ++i) {
            cdi cdi2 = cdiArray[i];
            int n4 = nArray2[i];
            float f4 = cdi2.adf(1232);
            float f5 = cdi2.adf(1234);
            float f6 = f5 - f4;
            if (f6 < 0.0f) {
                f6 = 0.0f;
            }
            float f7 = 0.0f;
            if (bl && f > 0.0f) {
                f7 = f * f6;
            }
            if (f7 > f5) {
                f7 = f5;
            }
            float f8 = f5 - f7;
            if (cdx.acz(cdi2) == null) {
                this.aar(cdi2.getGUID(), f5);
            }
            this.acg(cdi2.getGUID(), cdi2.acx(12704) == null);
            if (f7 > 0.0f) {
                this.aas(cdi2.getGUID(), f7);
            }
            this.aaf(cdi2.getGUID(), f8);
            nArray[n4] = 0;
            fArray[n4] = f8 - f4;
            nhv.acx("SFInventoryPlayerServer", String.format("Repair: %s:: durability %f -> %f, max %f -> %f", cdi2.getDisplayName(), Float.valueOf(f4), Float.valueOf(f8), Float.valueOf(f5), Float.valueOf(f8)));
        }
        this.aaa(qwy2, sFGUID, true, false, f2, sFGUIDArray2, nArray, fArray, 0);
    }

    private SFGUID[] abh(SFGUID[] sFGUIDArray) {
        Set set2 = ner.rzn();
        if (sFGUIDArray != null) {
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                if (sFGUIDArray[i] == null) continue;
                set2.add(sFGUIDArray[i]);
            }
        }
        return set2.toArray(new SFGUID[set2.size()]);
    }

    private static afu acz(cdi cdi2) {
        afm afm2 = cdi2.acx(12672);
        return afm2 instanceof afu ? (afu)afm2 : null;
    }

    private static aft[] ada(cdi cdi2) {
        int[] nArray = new int[]{1600, 1584};
        aft[] aftArray = new aft[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            afm afm2 = cdi2.acx(nArray[i]);
            if (!(afm2 instanceof aft)) continue;
            aftArray[i] = (aft)afm2;
        }
        return aftArray;
    }

    private cdi bsa(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        cem cem2 = this.oie.atn(sFGUID);
        if (cem2 == null) {
            return null;
        }
        if (!(cem2.frw() instanceof cdi)) {
            return null;
        }
        return (cdi)cem2.frw();
    }

    private void aaa(qwy qwy2, SFGUID sFGUID, boolean bl, boolean bl2, float f, SFGUID[] sFGUIDArray, int[] nArray, float[] fArray, int n) {
        qxa qxa2 = (qxa)this.MessageDelegator.aap(11806, this.GUID, sFGUID);
        qxa2.nhn = qwy2.nhn;
        qxa2.dqd = qwy2.dqd;
        qxa2.aigr = bl;
        qxa2.cjsg = bl2;
        qxa2.cjsh = f;
        qxa2.aihv = sFGUIDArray;
        qxa2.cjsi = nArray;
        qxa2.cjsj = fArray;
        qxa2.agmi = n;
        this.MessageDelegator.abd(qxa2);
    }

    private void aag(SFGUID sFGUID, float f) {
        afu afu2 = new afu();
        afu2.setType(12688);
        afu2.aak(f);
        eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, sFGUID);
        eof2.gqd = afu2;
        this.MessageDelegator.abd(eof2);
    }
}

