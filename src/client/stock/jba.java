// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentVitalstats;
import spenefett.gui.darkfall.components.SFComponentVitalstats$OptionType;
import spenefett.gui.darkfall.components.SFComponentVitalstats$TextType;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jba
extends SFComponentVitalstats {
    public jba(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
    }

    @Override
    public void nrt() {
        hop hop2 = this.nry();
        this.atce.bew(!hop2.mel().sse());
        this.atcf.bew(hop2.meq().sss() == SFComponentVitalstats$TextType.Blank || !hop2.mem().sse());
        this.atcg.bew(hop2.mer().sss() == SFComponentVitalstats$TextType.Blank || !hop2.men().sse());
        this.atch.bew(hop2.mes().sss() == SFComponentVitalstats$TextType.Blank || !hop2.meo().sse());
        this.atci.bew(hop2.met().sss() == SFComponentVitalstats$TextType.Blank || !hop2.mep().sse());
        this.atcj.bew(!hop2.mem().sse());
        this.atck.bew(!hop2.men().sse());
        this.atcl.bew(!hop2.meo().sse());
        this.atcm.bew(!hop2.mep().sse());
        this.nrs();
        this.nrr();
    }

    @Override
    public void aab(SFManagerForCharacter sFManagerForCharacter) {
        this.atcj.abh(0.0f, sFManagerForCharacter.obx());
        this.atcj.ahn(sFManagerForCharacter.obw());
        this.atck.abh(0.0f, sFManagerForCharacter.oca());
        this.atck.ahn(sFManagerForCharacter.oby());
        this.atcl.abh(0.0f, sFManagerForCharacter.occ());
        this.atcl.ahn(sFManagerForCharacter.ocb());
        this.atcm.ahn(nhd.aad(sFManagerForCharacter.oce(), -1000, 1000));
        this.atcm.bcx(sFManagerForCharacter.ocg());
    }

    @Override
    public void aaa(SFManagerForCharacter sFManagerForCharacter) {
        hop hop2 = this.nry();
        this.atce.bdx(this.aaa(SFComponentVitalstats$OptionType.CHARACTER, SFComponentVitalstats$TextType.ValueOnly, sFManagerForCharacter));
        Object object = this.aaa(SFComponentVitalstats$OptionType.HEALTH, (SFComponentVitalstats$TextType)hop2.meq().sss(), sFManagerForCharacter);
        float f = sFManagerForCharacter.vlq();
        if (f > 0.0f) {
            object = (String)object + "  +" + Math.round(f);
        }
        this.atcf.bdx((String)object);
        this.atcg.bdx(this.aaa(SFComponentVitalstats$OptionType.STAMINA, (SFComponentVitalstats$TextType)hop2.mer().sss(), sFManagerForCharacter));
        this.atch.bdx(this.aaa(SFComponentVitalstats$OptionType.MANA, (SFComponentVitalstats$TextType)hop2.mes().sss(), sFManagerForCharacter));
        this.atci.bdx(this.aaa(SFComponentVitalstats$OptionType.ALIGNMENT, (SFComponentVitalstats$TextType)hop2.met().sss(), sFManagerForCharacter));
    }
}

