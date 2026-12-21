// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFVector3;

public final class bcm {
    public static bci aaa(SFVector3 sFVector3, SFAIGuardTowerInfo sFAIGuardTowerInfo, ekm ekm2, SFPhysicalObject sFPhysicalObject) {
        bcf bcf2 = null;
        switch (sFAIGuardTowerInfo.dlu()) {
            case CLAN: {
                bcf2 = new bcj(sFVector3, sFAIGuardTowerInfo, sFPhysicalObject);
                break;
            }
            case NPCCITY: {
                bcf2 = new bco(sFVector3, sFAIGuardTowerInfo, sFPhysicalObject);
                break;
            }
            case FACTION: {
                bcf2 = new bcl(sFVector3, sFAIGuardTowerInfo, sFPhysicalObject);
                break;
            }
            case TUTORIAL: {
                bcf2 = new rfa(sFVector3, sFAIGuardTowerInfo, sFPhysicalObject);
                break;
            }
            default: {
                assert (false);
                return null;
            }
        }
        bcf2.setMessageDelegator(ekm2);
        bcf2.setGUID(ekm2.kbu());
        ekm2.aaa(bcf2);
        return bcf2;
    }

    private bcm() {
    }
}

