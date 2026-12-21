// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Collection;
import java.util.Locale;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.clientcontrol.SFSkillMeditationInfo;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;

public class izb
extends afz {
    private static final String jpv = "You can buy more meditation points only if you login in game.";
    private static final String jpw = "Bank access only in game";
    private static final String jpx = "Trial accounts can not ise this feature";
    private final String fJa = "#0.00";
    private final DecimalFormat fJb = new DecimalFormat("#0.00", new DecimalFormatSymbols(Locale.US));
    private int[] aPJ = null;
    private float[] aPK = null;
    private boolean[] aPL = null;
    private long[] aPN = null;
    private long aPO = -1L;
    private long aPP = -1L;
    private boolean aPQ = false;
    private boolean aPR = false;
    private boolean aPS = false;
    private long[] jBL = null;
    private boolean Enabled = false;

    public izb(iwb iwb2) {
        super(iwb2);
        this.fJb.setRoundingMode(RoundingMode.DOWN);
        this.fJb.setMaximumFractionDigits(2);
    }

    @Override
    public void b() {
        gqm gqm2 = (gqm)this.MessageDelegator.a(27393, this.getGUID(), this.bId().eNN.EC());
        this.MessageDelegator.w(gqm2);
    }

    private void a(aqt aqt2) {
        this.aPJ = aqt2.aPJ;
        this.aPK = aqt2.aPK;
        this.aPL = aqt2.aPL;
        this.aPO = aqt2.aPO;
        this.aPP = aqt2.aPP;
        this.aPQ = aqt2.aPQ;
        this.aPR = aqt2.aPR;
        this.aPS = aqt2.aPS;
        this.jBL = aqt2.jBL;
        this.Enabled = aqt2.Enabled;
        this.aPN = aqt2.aPN;
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Element element;
        Element element2;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.MeditationHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.MeditationHarvester.getName();
            return;
        }
        String string = this.bId().eNN.bpi().kw(this.bId().eNN.EC());
        Collection collection = this.bId().eNN.bpi().kz(this.bId().eNN.EC());
        hee hee2 = this.bId().eNN.bpi().ph(string);
        boolean bl2 = this.bId().eNN.bpg();
        boolean bl3 = collection != null && !collection.isEmpty();
        boolean bl4 = true;
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element3 = this.Dv().b(String.valueOf(this.aPO), "MeditationPoints", false);
        node.appendChild(element3);
        String string2 = !bl4 ? jpx : (bl2 ? "" : jpv);
        Element element4 = this.Dv().b(string2, "MeditationPointStatus", false);
        node.appendChild(element4);
        if (this.aPR) {
            element2 = this.Dv().b("CurrentAutoMeditation", false);
            element2.appendChild(this.Dv().b(this.aPR ? String.valueOf(1) : String.valueOf(0), "CurrentAutoMeditationIndex", false));
            node.appendChild(element2);
        }
        element2 = this.Dv().b("AutoMeditation", false);
        element2.appendChild(this.Dv().b(String.valueOf(1), "Index", false));
        element2.appendChild(this.Dv().b(String.valueOf(1), "Check", false));
        node.appendChild(element2);
        if (this.aPQ) {
            element = this.Dv().b("CurrentEnableMeditation", false);
            element.appendChild(this.Dv().b(this.aPQ ? String.valueOf(1) : String.valueOf(0), "CurrentEnableMeditationIndex", false));
            node.appendChild(element);
        }
        element = this.Dv().b("EnableMeditation", false);
        element.appendChild(this.Dv().b(String.valueOf(1), "Index", false));
        element.appendChild(this.Dv().b(String.valueOf(1), "Check", false));
        node.appendChild(element);
        String string3 = bl2 ? String.valueOf(this.aPP) : jpw;
        Element element5 = this.Dv().b(string3, "BankGold", false);
        node.appendChild(element5);
        Element element6 = this.Dv().b(String.valueOf(1), "MeditationCurrency", false);
        node.appendChild(element6);
        Element element7 = this.Dv().b(String.valueOf(100000), "MaxMeditationPoints", false);
        node.appendChild(element7);
        Element element8 = this.Dv().b("PostData", false);
        element8.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.MeditationActionHandler.ordinal()), "PostSave", false));
        element8.appendChild(this.Dv().b(String.valueOf(3), "PostBuy", false));
        element8.appendChild(this.Dv().b(String.valueOf(1), "PostRemove", false));
        element8.appendChild(this.Dv().b(String.valueOf(2), "PostAdd", false));
        node.appendChild(element8);
        boolean bl5 = false;
        if (this.aPJ != null && this.aPJ.length > 0 && this.aPK != null && this.aPL != null && this.aPK.length == this.aPJ.length && this.aPL.length == this.aPJ.length) {
            Element element9 = this.Dv().b("MeditationSkills", false);
            node.appendChild(element9);
            for (int i2 = 0; i2 < this.aPJ.length; ++i2) {
                Element element10;
                String string4;
                int n2 = this.aPJ[i2];
                float f2 = this.aPK[i2];
                boolean bl6 = this.aPL[i2];
                long l2 = this.aPN[i2];
                String string5 = hsj.bvK().getName(n2);
                if (string5 == null) {
                    assert (false) : "SkillName :" + string5;
                    continue;
                }
                object = (big)hsj.bvK().hv(string5);
                SFSkillMeditationInfo sFSkillMeditationInfo = (SFSkillMeditationInfo)hsj.bwM().get(string5);
                if (sFSkillMeditationInfo == null) {
                    assert (false) : " SkillName :" + string5;
                    continue;
                }
                String string6 = string4 = ((big)object).kS() != null && ((big)object).kS().Name != null ? ((big)object).kS().Name : "ErrorIcon";
                if (string4 != null && string4.length() > 0) {
                    int n3 = ((big)object).kS().Name.lastIndexOf("/");
                    if (n3 != -1 && n3 + 1 < string4.length()) {
                        string4 = string4.substring(n3 + 1);
                    }
                    string4 = string4.replace(".dds", "");
                }
                String string7 = arc.eY(n2);
                if (bl6) {
                    element10 = this.Dv().b("Meditation", false);
                    element10.appendChild(this.Dv().b(string7, "Name", false));
                    element10.appendChild(this.Dv().b(this.fJb.format(f2), "ProgressBar", false));
                    element10.appendChild(this.Dv().b(this.fJb.format(f2) + "/100", "ProgressStatus", false));
                    element10.appendChild(this.Dv().b(String.valueOf(n2), "Index", false));
                    element10.appendChild(this.Dv().b("Default", "Label", false));
                    element10.appendChild(this.Dv().b(string4, "IconFileName", false));
                    element10.appendChild(this.Dv().b(String.valueOf(l2), "MaxPoints", false));
                    node.appendChild(element10);
                    bl5 = true;
                    continue;
                }
                element10 = this.Dv().b("MeditationSkill", false);
                element10.appendChild(this.Dv().b(string7, "Name", false));
                element10.appendChild(this.Dv().b("New", "Label", false));
                element10.appendChild(this.Dv().b(this.fJb.format(f2), "Level", false));
                element10.appendChild(this.Dv().b(String.valueOf(n2), "Index", false));
                element10.appendChild(this.Dv().b(string4, "IconFileName", false));
                element10.appendChild(this.Dv().b(String.valueOf(l2), "MaxPoints", false));
                element9.appendChild(element10);
            }
        }
        if (bl5 && bl4) {
            if (bl2 || hee2 != null || !this.aPQ || !this.Enabled) {
                node.appendChild(this.Dv().b(Boolean.TRUE.toString(), "TimeFreeze", true));
            }
            if (this.jBL != null && this.jBL.length == 4) {
                long l3 = this.jBL[0];
                long l4 = this.jBL[1];
                long l5 = this.jBL[2];
                long l6 = this.jBL[3];
                if (l3 > 0L) {
                    object = this.Dv().b(String.valueOf(l3), "TimeData25", false);
                    node.appendChild((Node)object);
                }
                if (l4 > 0L) {
                    object = this.Dv().b(String.valueOf(l4), "TimeData50", false);
                    node.appendChild((Node)object);
                }
                if (l5 > 0L) {
                    object = this.Dv().b(String.valueOf(l5), "TimeData75", false);
                    node.appendChild((Node)object);
                }
                if (l6 > 0L) {
                    object = this.Dv().b(String.valueOf(l6), "TimeData100", false);
                    node.appendChild((Node)object);
                }
            }
        }
        if (bl2 && bl4) {
            node.appendChild(this.Dv().b("TriggerBuy", "PluginCase", false));
        }
        if (bl5 && bl4) {
            node.appendChild(this.Dv().b("RemoveMeditation", "TriggerRemove", false));
        }
        node.appendChild(this.Dv().b("TriggerAdd", "PluginCase", false));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 27394: {
                this.a((aqt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.aPJ = null;
        this.aPK = null;
        this.aPL = null;
        this.jBL = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

