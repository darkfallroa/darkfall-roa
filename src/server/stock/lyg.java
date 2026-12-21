// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lyg
extends esw {
    private static int hYs = hip.bba;
    private static int hYt = hip.bbb;
    private final Map lBG = kvs.cgz();
    private int aIR = 0;

    public void a(df df2, SFGUID sFGUID) {
        int n2 = df2.caC();
        switch (n2) {
            case 3589: {
                this.a((bmn)df2, sFGUID);
                break;
            }
            case 3588: {
                this.a((emb)df2);
                break;
            }
            case 3590: {
                this.a((ayw)df2);
                break;
            }
            case 3592: {
                this.a((cgr)df2, sFGUID);
                break;
            }
            case 3591: {
                this.a((ioc)df2);
                break;
            }
            default: {
                assert (false) : "Unhandled Message:" + n2;
                break;
            }
        }
    }

    private void a(bmn bmn2, SFGUID sFGUID) {
        String string = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        int n2 = bmn2.cEG.getObjectSpaceGUID();
        int n3 = bmn2.brm;
        String string2 = "'" + eml.ic(hsj.bvJ().getName(n3)) + "'";
        float f2 = lft.Js(n3);
        int n4 = bmn2.bri;
        String string3 = "'" + eml.ic(hsj.bvK().getName(n4)) + "'";
        float f3 = bmn2.brn.x;
        float f4 = bmn2.brn.y;
        float f5 = bmn2.brn.z;
        String string4 = hip.ca(bmn2.brn);
        String string5 = string4 == null ? "'Invalid Position'" : "'" + string4 + "'";
        String string6 = "Call updatePlayerKilledMonsterTable(" + hYs + "," + hYt + "," + string + "," + n2 + "," + string3 + "," + string2 + "," + f3 + "," + f4 + "," + f5 + "," + string5 + "," + f2 + ")";
        this.k(string6, sFGUID);
    }

    private void a(ayw ayw2) {
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), ayw2.brk);
        gmi2.mP(true);
        gmi2.bu = this.aIR;
        this.MessageDelegator.w(gmi2);
        this.lBG.put(this.aIR, ayw2);
        ++this.aIR;
    }

    private void a(aem aem2) {
        int n2 = aem2.ac();
        df df2 = (df)this.lBG.remove(n2);
        switch (df2.caC()) {
            case 3590: {
                this.a((ayw)df2, aem2);
                break;
            }
            case 3588: {
                this.a((emb)df2, aem2);
            }
        }
    }

    private void a(ayw ayw2, aem aem2) {
        if (ayw2 != null) {
            int n2 = ayw2.brd.getObjectSpaceGUID();
            int n3 = igs.Cv(ayw2.brj);
            int n4 = igs.Cu(ayw2.brj);
            String string = ayw2.brh != null ? "'" + ayw2.brh + "'" : "''";
            int n5 = ayw2.bri;
            int n6 = ayw2.brk.getObjectSpaceGUID();
            int n7 = igs.Cv(ayw2.brm);
            int n8 = igs.Cu(ayw2.brm);
            String string2 = aem2.oP() != null ? "'" + aem2.oP() + "'" : "''";
            SFVector3 sFVector3 = ayw2.brn;
            String string3 = "'" + eml.ic(hsj.bvK().getName(n5)) + "'";
            float f2 = sFVector3.x;
            float f3 = sFVector3.y;
            float f4 = sFVector3.z;
            String string4 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
            String string5 = hip.ca(ayw2.brn);
            String string6 = string5 == null ? "'Invalid Position'" : "'" + string5 + "'";
            String string7 = n2 == n6 ? "Insert Into player_suicide_log (GameID,WorldID,CharacterID,TimeStamp,PositionX,PositionY,PositionZ,TileID) Values (" + hYs + "," + hYt + "," + n2 + "," + string4 + "," + f2 + "," + f3 + "," + f4 + "," + string6 + ")" + " On Duplicate Key Update Counter=Counter+1" : "Call updatePvPTables(" + hYs + "," + hYt + "," + string4 + "," + n2 + "," + n3 + "," + n4 + "," + string + "," + string3 + "," + n6 + "," + n7 + "," + n8 + "," + string2 + "," + f2 + "," + f3 + "," + f4 + "," + string6 + ")";
            this.k(string7, crh.dTO);
        }
    }

    private void a(emb emb2) {
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), emb2.alV);
        gmi2.mP(true);
        gmi2.bu = this.aIR;
        this.MessageDelegator.w(gmi2);
        this.lBG.put(this.aIR, emb2);
        ++this.aIR;
    }

    private void a(ioc ioc2) {
        int n2 = ioc2.brk.getObjectSpaceGUID();
        Long l2 = ioc2.brl != null ? Long.valueOf(ioc2.brl.getGUID()) : null;
        SFGUID sFGUID = ioc2.cEG;
        String string = "'" + eml.ic(hsj.bvJ().getName(ioc2.brj)) + "'";
        String string2 = "'" + eml.ic(hsj.bvK().getName(ioc2.bri)) + "'";
        String string3 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        SFVector3 sFVector3 = ioc2.jad;
        String string4 = sFVector3 == igs.iRz ? null : hip.ca(sFVector3);
        String string5 = string4 == null ? "'Invalid Position'" : "'" + string4 + "'";
        String string6 = n2 == sFGUID.getObjectSpaceGUID() ? "Insert Into player_suicide_log (GameID,WorldID,CharacterID,TimeStamp,PositionX,PositionY,PositionZ,TileID) Values (" + hYs + "," + hYt + "," + n2 + "," + string3 + "," + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z + "," + string5 + ")" + " On Duplicate Key Update Counter=Counter+1" : "Call updateMonsterKilledPlayerTable(" + hYs + "," + hYt + "," + string3 + "," + sFGUID.getGUID() + "," + string + "," + string2 + "," + n2 + "," + l2 + "," + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z + "," + string5 + ")";
        this.k(string6, crh.dTO);
    }

    private void a(emb emb2, aem aem2) {
        int n2 = emb2.frA.getObjectSpaceGUID();
        SFGUID sFGUID = emb2.frD;
        Long l2 = sFGUID != null ? Long.valueOf(sFGUID.getGUID()) : null;
        String string = emb2.frE != null ? "'" + emb2.frE + "'" : null;
        int n3 = emb2.alV.getObjectSpaceGUID();
        SFGUID sFGUID2 = emb2.abE;
        String string2 = "'" + aem2.oP() + "'";
        SFVector3 sFVector3 = emb2.TargetPosition;
        float f2 = sFVector3.x;
        float f3 = sFVector3.y;
        float f4 = sFVector3.z;
        String string3 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        SFVector3 sFVector32 = new SFVector3(f2, f3, f4);
        String string4 = hip.ca(sFVector32);
        String string5 = string4 == null ? "'Invalid Position'" : "'" + string4 + "'";
        int n4 = emb2.frz ? 1 : 0;
        String string6 = "call updatePlayerGankReviveTables(" + hYs + "," + hYt + "," + string3 + "," + n2 + "," + string + "," + n3 + "," + string2 + "," + sFVector32.x + "," + sFVector32.y + "," + sFVector32.z + "," + n4 + "," + string5 + ")";
        this.k(string6, crh.dTO);
        if (sFGUID == null || !sFGUID.equals(sFGUID2) || emb2.frz) {
            return;
        }
        string6 = "call updateClanMemberReviveTables (" + hYs + "," + hYt + "," + string3 + "," + l2 + "," + n2 + "," + n3 + ")";
        this.k(string6, crh.dTO);
    }

    private void a(cgr cgr2, SFGUID sFGUID) {
        String string = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        SFGUID sFGUID2 = cgr2.cEG;
        int n2 = sFGUID2.getObjectSpaceGUID();
        int n3 = cgr2.brm;
        String string2 = "'" + eml.ic(hsj.bvJ().getName(n3)) + "'";
        String string3 = "'" + eml.ic(lft.Jr(n3)) + "'";
        float f2 = aok.eD(n3);
        int n4 = cgr2.bri;
        String string4 = "'" + eml.ic(hsj.bvK().getName(n4)) + "'";
        boolean bl2 = hsj.bvJ().isDescendant(n3, lft.lcS);
        boolean bl3 = hsj.bvJ().isDescendant(n3, lft.leB);
        boolean bl4 = hsj.bvJ().isDescendant(n3, lft.ldi);
        boolean bl5 = hsj.bvJ().isDescendant(n3, lft.lcY);
        boolean bl6 = hsj.bvJ().isDescendant(n3, lft.lgP);
        boolean bl7 = hsj.bvJ().isDescendant(n3, lft.lgO);
        String string5 = null;
        int n5 = bl2 ? 0 : (bl3 ? 1 : (bl4 ? 2 : (bl5 ? 3 : (bl6 ? 4 : (bl7 ? 5 : -1)))));
        switch (n5) {
            case 0: {
                string5 = "'" + eml.ic(hsj.bvJ().getName(lft.lcS)) + "'";
                break;
            }
            case 1: {
                string5 = "'" + eml.ic(hsj.bvJ().getName(lft.leB)) + "'";
                break;
            }
            case 2: {
                string5 = "'" + eml.ic(hsj.bvJ().getName(lft.ldi)) + "'";
                break;
            }
            case 3: {
                string5 = "'" + eml.ic(hsj.bvJ().getName(lft.lcY)) + "'";
                break;
            }
            case 4: {
                string5 = "'" + eml.ic(hsj.bvJ().getName(lft.lgP)) + "'";
                break;
            }
            case 5: {
                string5 = "'" + eml.ic(hsj.bvJ().getName(lft.lgO)) + "'";
                break;
            }
            default: {
                string5 = "'NotInGroup'";
            }
        }
        float f3 = cgr2.brn.x;
        float f4 = cgr2.brn.y;
        float f5 = cgr2.brn.z;
        SFVector3 sFVector3 = new SFVector3(f3, f4, f5);
        String string6 = hip.ca(sFVector3);
        String string7 = string6 == null ? "'Invalid Position'" : "'" + string6 + "'";
        String string8 = "Call updateDestroyedResourcesTable(" + hYs + "," + hYt + "," + string + "," + n2 + "," + string4 + "," + string5 + "," + string2 + "," + string3 + "," + f3 + "," + f4 + "," + f5 + "," + string7 + "," + f2 + ")";
        this.k(string8, sFGUID);
    }

    private void k(String string, SFGUID sFGUID) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), sFGUID);
        bck2.dw("Darkfall");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                int n2 = lpv2.cpa();
                if (n2 != 12811) break;
                int n3 = lpv2.cpb();
                df df2 = (df)this.lBG.remove(n3);
                if (df2 instanceof emb) {
                    return;
                }
                if (!(df2 instanceof ayw)) break;
                return;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
            }
        }
    }
}

