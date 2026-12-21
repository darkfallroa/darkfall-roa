// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.movement.SFMovementDurationSkill;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class lzf {
    private lrs bhqy = new lrs();
    private lxr bhso = new lxr();
    private lzb bita = null;
    private lxt bitb = null;
    private lxy bitc = null;
    private String efx = null;
    private SFListItemTree caw = SFGamelogicInfo.sbv();
    private SFListItemTree nht = SFGamelogicInfo.sbw();
    private SFListItemTree kps = SFGamelogicInfo.sbz();

    public lzf(lxy lxy2) {
        this.bitc = lxy2;
        this.bita = new lzb(this);
        this.bitb = new lxt(this);
    }

    public void aaa(dhf dhf2, String string, String string2) {
        this.efx = string;
        String string3 = string + string2;
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "SFSkill", new nmk(0, 2, 0));
        document.appendChild(element);
        String string4 = dhf2.iou();
        if (string4 == null) {
            assert (false);
            return;
        }
        element.appendChild(this.bhqy.aaa(document, string4, "SFSkillClassName"));
        if (string4.equals("SFContainerSkill")) {
            this.aaa(document, (djy)dhf2, element);
        } else if (string4.equals("SFContainerMeleeSkill")) {
            this.aaa(document, (djv)dhf2, element);
        } else if (string4.equals("SFContainerMissileSkill")) {
            this.aaa(document, (djw)dhf2, element);
        } else if (string4.equals("SFContainerSpell")) {
            this.aaa(document, (djz)dhf2, element);
        } else if (string4.equals("SFContainerMissileSpell")) {
            this.aaa(document, (djx)dhf2, element);
        } else if (string4.equals("SFJumpSkill")) {
            this.aaa(document, (dlm)dhf2, element);
        } else if (string4.equals("SFModificationSkill")) {
            this.aaa(document, (dle)dhf2, element);
        } else if (string4.equals("SFMovementDurationSkill")) {
            this.aaa(document, (SFMovementDurationSkill)dhf2, element);
        } else if (string4.equals("SFPassiveSkill")) {
            this.aaa(document, (dhe)dhf2, element);
        } else if (string4.equals("SFPerformFunctionSkill")) {
            this.aaa(document, (SFActiveSkill)dhf2, element);
        } else assert (false);
        lrr.aaa(document, new lqo(string3));
    }

    private void aaa(Document document, dhf dhf2, Element element) {
        element.appendChild(this.bhqy.aac(document, dhf2.getGUID()));
        element.appendChild(this.aaf(document, dhf2.aod()));
        element.appendChild(this.bhqy.aaa(document, dhf2.getAdvancementRate(), "SFAdvancementRate"));
        element.appendChild(this.bhqy.aaa(document, dhf2.ftn(), "SFImportance"));
        element.appendChild(this.bhqy.aaa(document, dhf2.cce(), "SFSkillLevel"));
        dol[] dolArray = dhf2.iom();
        if (dolArray != null) {
            for (int i = 0; i < dolArray.length; ++i) {
                element.appendChild(this.aaa(document, dolArray[i]));
            }
        }
    }

    private void aaa(Document document, SFActiveSkill sFActiveSkill, Element element) {
        dnp[] dnpArray;
        SFSkillTimer[] sFSkillTimerArray;
        dmd[] dmdArray;
        this.aaa(document, (dhf)sFActiveSkill, element);
        element.appendChild(this.aai(document, sFActiveSkill.ilv()));
        axn[] axnArray = sFActiveSkill.ilz();
        if (axnArray != null) {
            for (int i = 0; i < axnArray.length; ++i) {
                element.appendChild(this.bita.aaa(document, axnArray[i]));
            }
        }
        if ((dmdArray = sFActiveSkill.ilx()) != null) {
            for (int i = 0; i < dmdArray.length; ++i) {
                element.appendChild(this.aaa(document, dmdArray[i]));
            }
        }
        if ((sFSkillTimerArray = sFActiveSkill.imb()) != null) {
            for (int i = 0; i < sFSkillTimerArray.length; ++i) {
                element.appendChild(this.aaa(document, sFSkillTimerArray[i]));
            }
        }
        if ((dnpArray = sFActiveSkill.imc()) != null) {
            for (int i = 0; i < dnpArray.length; ++i) {
                element.appendChild(this.aaa(document, dnpArray[i]));
            }
        }
    }

    private void aaa(Document document, dhe dhe2, Element element) {
        this.aaa(document, (dhf)dhe2, element);
    }

    private void aaa(Document document, djq djq2, Element element) {
        this.aaa(document, (SFActiveSkill)djq2, element);
    }

    private void aaa(Document document, SFMovementDurationSkill sFMovementDurationSkill, Element element) {
        this.aaa(document, (SFDurationSkillServer)sFMovementDurationSkill, element);
        SFVector3[] sFVector3Array = sFMovementDurationSkill.irv();
        if (sFVector3Array != null) {
            for (int i = 0; i < sFVector3Array.length; ++i) {
                if (sFVector3Array[i] == null) continue;
                element.appendChild(this.aaa(document, i, sFVector3Array[i]));
            }
        }
        element.appendChild(this.bhqy.aaa(document, sFMovementDurationSkill.irw(), "SFEnableBoost"));
        element.appendChild(this.bhqy.aaa(document, this.kps.dww(sFMovementDurationSkill.irx()), "SFBoostSkillName"));
        element.appendChild(this.bhqy.aaa(document, sFMovementDurationSkill.iry(), "SFMinimumStaminaValue"));
        element.appendChild(this.bhqy.aaa(document, sFMovementDurationSkill.irz(), "SFRechargingStaminaValue"));
    }

    private void aaa(Document document, dlm dlm2, Element element) {
        this.aaa(document, (SFActiveSkill)dlm2, element);
        element.appendChild(this.bhqy.aaa(document, dlm2.isf(), "SFDirectionVector"));
    }

    private void aaa(Document document, SFDurationSkillServer sFDurationSkillServer, Element element) {
        this.aaa(document, (SFActiveSkill)sFDurationSkillServer, element);
    }

    private void aaa(Document document, dle dle2, Element element) {
        this.aaa(document, (djq)dle2, element);
        element.appendChild(this.aaj(document, dle2.cff()));
        element.appendChild(this.bitb.aad(document, dle2.cin()));
        element.appendChild(this.bitb.aac(document, dle2.ixm()));
    }

    private void aaa(Document document, djy djy2, Element element) {
        assert (this.efx != null) : "DirectoryName is null!";
        this.aaa(document, (SFDurationSkillServer)djy2, element);
        if (djy2.ivk() != null) {
            element.appendChild(this.aaa(document, djy2.ivk()));
        }
        djq[] djqArray = djy2.ivj();
        String string = null;
        for (int i = 0; i < djqArray.length; ++i) {
            string = this.kps.dww(djqArray[i].aod());
            element.appendChild(this.bhqy.aaa(document, string, "SFSubSkillName"));
        }
    }

    private void aaa(Document document, djv djv2, Element element) {
        this.aaa(document, (djy)djv2, element);
        element.appendChild(this.aab(document, djv2.iux(), "SFBaseAttributeName"));
        element.appendChild(this.bhqy.aaa(document, djv2.iuy(), "SFCriticalModifier"));
        element.appendChild(this.bhqy.aaa(document, djv2.iva(), "SFMagnitudeModifier"));
        element.appendChild(this.bhqy.aaa(document, djv2.ivb(), "SFMagnitudeMultiplier"));
        element.appendChild(this.bhqy.aaa(document, djv2.ivc(), "SFMagnitudeSkillModifier"));
        element.appendChild(this.bhqy.aaa(document, djv2.irt(), "SFSkillCheckBase"));
        element.appendChild(this.bhqy.aaa(document, djv2.irf(), "SFStaminaMultiplier"));
        element.appendChild(this.bhqy.aaa(document, djv2.ivd(), "SFThreatModifier"));
    }

    private void aaa(Document document, djw djw2, Element element) {
        this.aaa(document, (djv)djw2, element);
    }

    private void aaa(Document document, djz djz2, Element element) {
        this.aaa(document, (djy)djz2, element);
        element.appendChild(this.bhqy.aaa(document, djz2.irc(), "SFBlockingTimerBase"));
        element.appendChild(this.bhqy.aaa(document, djz2.irg(), "SFDelayTimerBase"));
        element.appendChild(this.bhqy.aaa(document, djz2.ivt(), "SFDurationBase"));
        element.appendChild(this.bhqy.aaa(document, djz2.irq(), "SFDurationSkillModifier"));
        element.appendChild(this.bhqy.aaa(document, djz2.ivu(), "SFFailureModifier"));
        element.appendChild(this.bhqy.aaa(document, djz2.ivv(), "SFMagnitudeBase"));
        element.appendChild(this.bhqy.aaa(document, djz2.iva(), "SFMagnitudeModifier"));
        element.appendChild(this.bhqy.aaa(document, djz2.ird(), "SFManaCostMultiplier"));
        element.appendChild(this.bhqy.aaa(document, djz2.ivw(), "SFProficiencyBase"));
    }

    private void aaa(Document document, djx djx2, Element element) {
        this.aaa(document, (djz)djx2, element);
    }

    public Element aaf(Document document, int n) {
        return this.bhqy.aaa(document, this.kps.dww(n), "SFSkillName");
    }

    public Element aad(Document document, int n, String string) {
        return this.bhqy.aaa(document, this.kps.dww(n), string);
    }

    private Element aai(Document document, int n) {
        return this.bhqy.aaa(document, this.nht.dww(n), "SFFunctionName");
    }

    private Element aab(Document document, int n) {
        return this.bhqy.aaa(document, SFAttributeTypes.adx(n), "SFAttributeName");
    }

    private Element aab(Document document, int n, String string) {
        if (n > 0) {
            return this.bhqy.aaa(document, SFAttributeTypes.adx(n), string);
        }
        return this.bhqy.aaa(document, "NULL", string);
    }

    private Element aaa(Document document, int n, float f) {
        Element element = document.createElement("SFSkillLevel");
        element.setAttribute("Name", dnj.xrt[n]);
        element.setAttribute("Value", new Float(f).toString());
        return element;
    }

    private Element aaa(Document document, SFSkillTimer sFSkillTimer) {
        Element element = document.createElement("SFSkillTimer");
        element.appendChild(this.bhqy.aaa(document, sFSkillTimer.iyq().name(), "SFSkillPartName"));
        element.appendChild(this.aae(document, sFSkillTimer.jaf(), "SFTimerName"));
        element.appendChild(this.bhqy.aaa(document, SFSkillFunctionConstants.anp(sFSkillTimer.jag()), "SFTimerLengthSkillFunctionName"));
        return element;
    }

    private Element aaa(Document document, dol dol2) {
        Element element = document.createElement("SFXPHeir");
        if (dol2 instanceof dom) {
            dom dom2 = (dom)dol2;
            element.appendChild(this.bhqy.aaa(document, "XPHeirAttribute", "SFXPHeirName"));
            element.appendChild(this.bhqy.aaa(document, dom2.jcc(), "SFInheritancePortion"));
            element.appendChild(this.aab(document, dom2.cdo(), "SFAttributeName"));
            element.appendChild(this.aab(document, dom2.jce(), "SFAdvancementRateAttributeName"));
        } else if (dol2 instanceof don) {
            don don2 = (don)dol2;
            element.appendChild(this.bhqy.aaa(document, "XPHeirSkill", "SFXPHeirName"));
            element.appendChild(this.bhqy.aaa(document, don2.jcc(), "SFInheritancePortion"));
            element.appendChild(this.aaf(document, don2.aod()));
        } else assert (false);
        return element;
    }

    private Element aae(Document document, int n, String string) {
        if (n > 0) {
            return this.bhqy.aaa(document, eax.chg(n), string);
        }
        return this.bhqy.aaa(document, "", string);
    }

    private Element aaa(Document document, int n, SFVector3 sFVector3) {
        String string = SFSkillConstants.bfo(n);
        Element element = document.createElement("SFMovementDirection");
        element.appendChild(this.bhqy.aaa(document, string, "SFDirectionName"));
        element.appendChild(this.bhqy.aaa(document, sFVector3, "SFDirectionVector"));
        return element;
    }

    private Element aaa(Document document, dnx dnx2) {
        Element element = document.createElement("SFTargetInfo");
        element.appendChild(this.bhqy.aaa(document, dnx2.xto.name(), "SFTargetInfoName"));
        switch (dnx2.xto) {
            case TARGETINFO_DISC: {
                dny dny2 = (dny)dnx2;
                element.appendChild(this.bhqy.aaa(document, dny2.xll, "SFRadius"));
                break;
            }
            case TARGETINFO_LINE: {
                doa doa2 = (doa)dnx2;
                element.appendChild(this.bhqy.aaa(document, doa2.xts, "SFFindMultipleTargets"));
                element.appendChild(this.bhqy.aaa(document, doa2.Length, "SFLength"));
                break;
            }
            case TARGETINFO_MISSILE: {
                dob dob2 = (dob)dnx2;
                element.appendChild(this.bhqy.aaa(document, dob2.StartDirection, "SFStartDirection"));
                break;
            }
            case TARGETINFO_SPHERE: {
                dod dod2 = (dod)dnx2;
                element.appendChild(this.bhqy.aaa(document, dod2.Radius, "SFRadius"));
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        return element;
    }

    private Element aaj(Document document, int n) {
        return this.bhqy.aaa(document, this.caw.dww(n), "SFEffectName");
    }

    private Element aaa(Document document, dmd dmd2) {
        Element element = document.createElement("SFAnimationInfo");
        element.appendChild(this.bhqy.aaa(document, dmd2.iyv(), "SFSkillPartName"));
        element.appendChild(this.bhqy.aaa(document, dmd2.iyw(), "SFTargetObjectName"));
        element.appendChild(this.bhqy.aaa(document, nnk.dzk(dmd2.gmb()), "SFAnimationStateName"));
        return element;
    }

    private Element aaa(Document document, dnp dnp2) {
        Element element = document.createElement("SFSpecialEffectInfo");
        element.appendChild(this.bhqy.aaa(document, dnp2.iyv(), "SFSkillPartName"));
        element.appendChild(this.bhqy.aaa(document, dnp2.iyw(), "SFTargetObjectName"));
        element.appendChild(this.bhqy.aaa(document, dnp2.cja(), "SFEffectName"));
        element.appendChild(this.bhqy.aaa(document, dnp2.jar(), "SFRelativeStartTime"));
        element.appendChild(this.bhqy.aaa(document, dnp2.jat().name(), "SFVisibilityName"));
        element.appendChild(this.bhqy.aaa(document, dnp2.jau(), "SFProvideSourceObjectGUID"));
        element.appendChild(this.bhqy.aaa(document, dnp2.jav(), "SFProvideSourcePosition"));
        element.appendChild(this.bhqy.aaa(document, dnp2.jaw(), "SFProvideSourceRotation"));
        element.appendChild(this.bhqy.aaa(document, dnp2.jax(), "SFProvideDuration"));
        element.appendChild(this.bhqy.aaa(document, dnp2.jay(), "SFProvidePower"));
        return element;
    }
}

