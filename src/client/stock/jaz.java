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

public class jaz
extends SFComponentVitalstats {
    public jaz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
    }

    @Override
    public void nrt() {
        hop hop2 = this.nrz();
        this.atce.bew(!hop2.mel().sse());
        this.atcf.bew(hop2.meq().sss() == SFComponentVitalstats$TextType.Blank || !hop2.mem().sse());
        this.atcg.bew(hop2.mer().sss() == SFComponentVitalstats$TextType.Blank || !hop2.men().sse());
        this.atcj.bew(!hop2.mem().sse());
        this.atck.bew(true);
        this.atcl.bew(true);
        this.atcm.bew(true);
        this.nrs();
        this.nrr();
    }

    @Override
    public void aab(SFManagerForCharacter sFManagerForCharacter) {
        this.atcj.abh(0.0f, sFManagerForCharacter.obs());
        this.atcj.ahn(sFManagerForCharacter.obr());
    }

    @Override
    public void aaa(SFManagerForCharacter sFManagerForCharacter) {
        this.atce.bdx(this.aaa(SFComponentVitalstats$OptionType.MOUNT_NAME, SFComponentVitalstats$TextType.ValueOnly, sFManagerForCharacter));
        if (this.atce.pqo().equals("") || this.atce.pqo() == null) {
            this.ovj().bew(true);
        } else {
            this.ovj().bew(false);
        }
        hop hop2 = this.nrz();
        this.atcf.bdx(this.aaa(SFComponentVitalstats$OptionType.MOUNT_HEALTH, (SFComponentVitalstats$TextType)hop2.meq().sss(), sFManagerForCharacter));
    }
}

