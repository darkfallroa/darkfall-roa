// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ksq
extends esw {
    private final kjr bhJ;
    private Map kJB = kvs.cgz();
    private int kJC = 0;
    private Map kJD = kvs.cgz();
    private int kJE = 0;

    public ksq(kjr kjr2) {
        this.bhJ = kjr2;
    }

    public void b(fkx fkx2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        assert (fkx2 != null);
        assert (sFComplexQuestDefinitionNew != null);
        kss kss2 = fkx2.tG(fkx2.aQC());
        assert (kss2 instanceof jlw);
        jlw jlw2 = (jlw)kss2;
        int[] nArray = jlw2.bSo();
        if (nArray == null) {
            // empty if block
        }
        assert (nArray != null);
        int[] nArray2 = new int[nArray.length];
        for (int i2 = 0; i2 < nArray2.length; ++i2) {
            nArray2[i2] = 1;
        }
        ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), fkx2.aQD());
        ceu2.ResourceTypes = nArray;
        ceu2.aMt = nArray2;
        ceu2.bu = this.kJC;
        ceu2.jse = true;
        this.MessageDelegator.w(ceu2);
        this.kJB.put(this.kJC, fkx2);
        ++this.kJC;
    }

    private void a(lmd lmd2) {
        int n2 = lmd2.bu;
        if (!this.kJB.containsKey(n2)) {
            return;
        }
        fkx fkx2 = (fkx)this.kJB.get(lmd2.bu);
        if (!lmd2.lny) {
            this.bhJ.U(fkx2.aQA(), fkx2.aQD());
            this.bhJ.c(fkx2, fkx2.aQE());
            this.bhJ.lO(fkx2.aQA());
            return;
        }
        this.kJB.remove(n2);
    }

    public void e(fkx fkx2, SFGUID sFGUID) {
        assert (fkx2 != null);
        int n2 = fkx2.aQC();
        kss kss2 = fkx2.tG(n2);
        assert (kss2 != null);
        assert (kss2.IF() == SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal());
        jlw jlw2 = (jlw)kss2;
        List list = jlw2.bSn();
        if (list == null || list.isEmpty()) {
            assert (false);
            return;
        }
        int[] nArray = new int[list.size()];
        int[] nArray2 = new int[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            int n3 = hsj.bvJ().getType((String)list.get(i2));
            if (n3 == -1) {
                assert (false);
                return;
            }
            nArray[i2] = n3;
            nArray2[i2] = 1;
        }
        fuk fuk2 = (fuk)this.MessageDelegator.a(7964, this.getGUID(), fkx2.aQD());
        fuk2.ResourceTypes = nArray;
        fuk2.aMt = nArray2;
        fuk2.gUu = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        fuk2.gUv = true;
        fuk2.j(this.kJE);
        this.MessageDelegator.w(fuk2);
        this.kJD.put(this.kJE, fkx2);
        ++this.kJE;
    }

    private void b(csc csc2) {
        fkx fkx2 = (fkx)this.kJD.get(csc2.ac());
        if (fkx2 == null) {
            assert (false);
            return;
        }
        if (csc2.dYw) {
            assert (false);
            return;
        }
        kss kss2 = fkx2.tG(fkx2.aQC());
        assert (kss2.IF() == SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal());
        iup[] iupArray = csc2.dYx;
        assert (iupArray != null && iupArray.length > 0);
        for (int i2 = 0; i2 < iupArray.length; ++i2) {
            iup iup2 = iupArray[i2];
            gkw[] gkwArray = iup2.apb();
            assert (gkwArray != null && gkwArray.length > 0);
            gkw gkw2 = gkwArray[0];
            assert (gkw2 != null);
            acy acy2 = (acy)this.MessageDelegator.a(7940, this.getGUID(), fkx2.aQD());
            acy2.Mb = gkw2.GUID;
            acy2.ahZ = iup2.bKv()[0];
            acy2.aia = true;
            acy2.aic = true;
            this.MessageDelegator.w(acy2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block10: {
            switch (sFMessageBase.caC()) {
                case 7956: {
                    this.a((lmd)sFMessageBase);
                    break;
                }
                case 7965: {
                    this.b((csc)sFMessageBase);
                    break;
                }
                case 11034: {
                    lpv lpv2 = (lpv)sFMessageBase;
                    int n2 = lpv2.cpb();
                    int n3 = lpv2.cpa();
                    int n4 = lpv2.bkN();
                    switch (n3) {
                        case 7955: {
                            fkx fkx2 = (fkx)this.kJB.remove(n2);
                            if (fkx2 != null) {
                                this.bhJ.U(fkx2.aQA(), fkx2.aQD());
                                this.bhJ.c(fkx2, fkx2.aQE());
                                this.bhJ.lO(fkx2.aQA());
                                break;
                            }
                            break block10;
                        }
                        case 7964: {
                            fkx fkx3 = (fkx)this.kJD.remove(n2);
                            if (fkx3 != null) break;
                        }
                    }
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }
}

