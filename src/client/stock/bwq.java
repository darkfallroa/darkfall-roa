// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bwq
extends bvy
implements cgj {
    private fnz nlp = null;
    private cux dwz = null;

    public bwq() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.MUG_CREATURE;
    }

    @Override
    public void aaa(int n, foo foo2) {
        assert (foo2 != null);
        this.nlp = (fnz)foo2;
        if (this.nlp.SkillLevel <= 0.0f) {
            nhv.aav(5, "SFMugCreatureFO", "doFunction() SkillLevel is invalid.");
            if (this.nlp.lbw()) {
                this.aaa(this.nlp, false);
            }
            this.fdb();
            return;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.nlp.TargetObjectGUID);
        if (sFObject == null) {
            nhv.acv("SFMugCreatureFO", "doFunction() could not find object " + String.valueOf(this.nlp.TargetObjectGUID));
            return;
        }
        if (!(sFObject instanceof css)) {
            nhv.acz("SFMugCreatureFO", "doFunction() wrong object type");
            return;
        }
        int n2 = ((css)sFObject).gvx().adj(11104);
        SFVector3 sFVector3 = ((css)sFObject).gdz().gaw();
        String string = SFDarkfallConfig.ajj(sFVector3);
        erx erx2 = (erx)this.MessageDelegator.aap(12845, this.GUID, this.nlp.TargetObjectGUID);
        erx2.wxn = this.nlp.SkillLevel;
        this.MessageDelegator.abf(erx2);
        String string2 = "INSERT INTO player_mugging (`GameID`,`WorldID`,`CauseCharacterID`,`CausePvpFlag`,`TargetCharacterID`,`TargetPvpFlag`,`TileRating`, `TileID`, `Position`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.nlp.SourceObjectGUID.getObjectSpaceGUID() + "," + this.nlp.lgd + "," + this.nlp.TargetObjectGUID.getObjectSpaceGUID() + "," + n2 + "," + this.nlp.afnz + "," + SFStatsDatabaseObject.aoj(string) + "," + SFStatsDatabaseObject.aoj(sFVector3.toString()) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dwz == null) {
            return;
        }
        if (this.fdp()) {
            return;
        }
        if (this.nlp.lbw()) {
            this.aaa(this.nlp, false);
        }
        this.dwz = null;
        this.fdb();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            default: 
        }
        super.receiveMessage(sFMessageBase);
    }

    private boolean fdp() {
        Object object;
        assert (this.nlp != null);
        if (this.dwz == null) {
            object = this.MessageDelegator.aad(this.nlp.TargetObjectGUID);
            if (object == null) {
                nhv.aav(5, "SFMugCreatureFO", "canMugObject() Could not find object " + String.valueOf(this.nlp.TargetObjectGUID));
                return false;
            }
            if (!(object instanceof cux)) {
                nhv.aav(5, "SFMugCreatureFO", "canMugObject() Object " + String.valueOf(this.nlp.TargetObjectGUID) + " is not a playerobjectserver but: " + object.getClass().getName());
                return false;
            }
            this.dwz = (cux)object;
        }
        return ((cnw)(object = this.dwz.hfk().goy())).gnk() == 2;
    }
}

