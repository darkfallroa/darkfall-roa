// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.worldbuilder.SFObjectConvertType;

class nvv
extends nvb {
    final /* synthetic */ boolean bwav;
    final /* synthetic */ boolean bwaw;
    final /* synthetic */ float bwax;
    final /* synthetic */ SFObjectConvertType bway;
    final /* synthetic */ boolean bwaz;
    final /* synthetic */ boolean bwba;
    final /* synthetic */ boolean bwbb;
    final /* synthetic */ List bwbc;
    final /* synthetic */ nvt bwbd;

    nvv(nvt nvt2, boolean bl, boolean bl2, float f, SFObjectConvertType sFObjectConvertType, boolean bl3, boolean bl4, boolean bl5, List list) {
        this.bwbd = nvt2;
        this.bwav = bl;
        this.bwaw = bl2;
        this.bwax = f;
        this.bway = sFObjectConvertType;
        this.bwaz = bl3;
        this.bwba = bl4;
        this.bwbb = bl5;
        this.bwbc = list;
    }

    @Override
    public Object cqc() {
        this.bwbd.aaa(this.bwav, this.bwaw, this.bwax, this.bway, this.bwaz, this.bwba, this.bwbb, this.bwbc);
        return "done";
    }

    @Override
    public void cqd() {
        String string = "[" + this.bwbc.size() + "] File(s) Processed.";
        this.bwbd.buv(string);
    }
}

