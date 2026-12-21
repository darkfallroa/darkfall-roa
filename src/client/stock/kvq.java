// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kvq
extends kay {
    private static SFGuiDarkfall anzq;
    private static List bakm;
    static SFComponentText bakn;
    private static SFComponentText bako;
    private static SFComponentText bakp;
    private static SFComponentText bakq;
    private ndk bakr = new kvr(this);

    public static List ppp() {
        LinkedList linkedList = new LinkedList();
        kvq.aaa(linkedList, kvq.aaa(54, SFManagerForCharacter.aulg), kvq.aaa(68, SFManagerForCharacter.aulh), kvq.aaa(82, SFManagerForCharacter.auli), kvq.aaa(96, SFManagerForCharacter.aulj), kvq.aaa(110, SFManagerForCharacter.aulk), kvq.aaa(124, SFManagerForCharacter.aull), kvq.aaa(179, SFManagerForCharacter.aulm), kvq.aaa(199, SFManagerForCharacter.aume), kvq.aaa(213, SFManagerForCharacter.aumd), kvq.aaa(227, SFManagerForCharacter.aumc), kvq.aaa(279, SFManagerForCharacter.auln), kvq.aaa(293, SFManagerForCharacter.aulo), kvq.aaa(307, SFManagerForCharacter.aulp), kvq.aaa(321, SFManagerForCharacter.aulq), kvq.aaa(345, SFManagerForCharacter.aulr), kvq.aaa(359, SFManagerForCharacter.auls), kvq.aaa(373, SFManagerForCharacter.ault), kvq.aaa(387, SFManagerForCharacter.aulu), kvq.aaa(401, SFManagerForCharacter.aulv), kvq.aaa(415, SFManagerForCharacter.aulw), kvq.aaa(429, SFManagerForCharacter.aulx), kvq.aaa(443, SFManagerForCharacter.auly), kvq.aaa(467, SFManagerForCharacter.aulz), kvq.aaa(481, SFManagerForCharacter.auma), kvq.aaa(495, SFManagerForCharacter.aumb));
        return linkedList;
    }

    private static SFPoint dhl(int n) {
        return new SFPoint(11, n);
    }

    public static void aaa(List list, iva ... ivaArray) {
        Collections.addAll(list, ivaArray);
    }

    private static iva aaa(int n, jlv jlv2) {
        return new iva(kvq.dhl(n), jlv2);
    }

    public kvq(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        anzq = sFGuiDarkfall;
        this.cpz();
        this.ora();
        this.bal(true);
    }

    private void cpz() {
        bakn = this.ain(-20, 0);
        bako = this.aab(32, 28, nfb.bret);
        bakp = this.aab(31, 153, nfb.breu);
        bakq = this.aab(31, 253, nfb.brev);
    }

    private void ora() {
        this.aal(this.aaa(21, 26, 156, 120, this.aaf(156, 120, "gui/paperdoll/base_attributes_background.dds"), "BaseAttributeSprite"));
        this.aal(this.aaa(21, 151, 156, 92, this.aaf(156, 92, "gui/paperdoll/armor_penalty_background.dds"), "ArmorPenaltySprite"));
        this.aal(this.aaa(21, 248, 156, 264, this.aaf(156, 264, "gui/paperdoll/protections_background.dds"), "ProtectionsSprite"));
        for (int n : new int[]{38, 162, 262}) {
            this.aal(new slr(anzq, null, new SFPoint(24, n), 150, false));
        }
        for (int n : new int[]{188, 332, 454}) {
            this.aal(new slr((kbr)anzq, null, new SFPoint(31, n), 142));
        }
        this.aal(bakn);
        this.aal(bako);
        this.aal(bakp);
        this.aal(bakq);
        Object object = bakm.iterator();
        while (object.hasNext()) {
            iva iva2 = (iva)object.next();
            String string = "Entry for " + iva2.asfm.auuh;
            SFPoint sFPoint = new SFPoint(iva2.asfl.X + 20, iva2.asfl.Y - 4);
            SFSize sFSize = kvq.anzq.annr.amzj;
            int n = kvq.anzq.annr.amzk;
            Objects.requireNonNull(kvq.anzq.annr);
            this.aal(new ivb(anzq, string, sFPoint, sFSize, n, 2, iva2));
        }
    }

    private void bal(boolean bl) {
        this.pln().auoo.btz(SFManagerForCharacter.aukk.auuh).sqw().aaa(bl, this.bakr);
    }

    private SFManagerForCharacter pln() {
        return kvq.anzq.mfz().aofz;
    }

    String asj() {
        return this.pln().obq();
    }

    private nkh aaf(int n, int n2, String string) {
        return new nkh(n, n2, string);
    }

    private kvo aaa(int n, int n2, int n3, int n4, nkh nkh2, String string) {
        return this.aaa(new SFPoint(n, n2), new SFSize(n3, n4), nkh2, string);
    }

    private kvo aaa(SFPoint sFPoint, SFSize sFSize, nkh nkh2, String string) {
        return new kvo((kbr)anzq, string, sFPoint, sFSize, nkh2);
    }

    private SFComponentText ain(int n, int n2) {
        return new SFComponentText(anzq, "Character Name Label", new SFPoint(n, n2), kvq.anzq.annr.amzi, kvq.anzq.awvr, this.asj());
    }

    private SFComponentText aab(int n, int n2, nlg nlg2) {
        return new SFComponentText(anzq, nlg2.fjh() + " Label", new SFPoint(n, n2), kvq.anzq.annr.amzj, kvq.anzq.awvr, nlg2.fjh());
    }

    @Override
    public void lzj() {
        for (SFComponent sFComponent : this.oxp()) {
            if (!sFComponent.ovz() || !(sFComponent instanceof ivb)) continue;
            ivb ivb2 = (ivb)sFComponent;
            if (!SFAttributeTypes.aee(ivb2.asft)) continue;
            this.bds(ivb2.nnh());
        }
    }

    private void bds(String string) {
        int[] nArray = new int[]{120, 110, 100, 50, 1};
        if (SFDarkfallConfig.dep.ordinal() > SFPlayerAccessLevelType.PLAYER.ordinal()) {
            ljb ljb2 = new ljb(this.axfv);
            for (int n : nArray) {
                ljb2.aaa(String.valueOf(n), new kvs(this, string, n));
            }
            ljb2.pzv();
        }
    }

    void aay(String string, int n) {
        anzq.mfz().aad("attribute_set " + string.toLowerCase() + " " + n, null, "");
    }

    static {
        bakm = kvq.ppp();
    }
}

