// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFVector3;

public class lkf {
    private cuj bB = new cuj();
    private aex cKx = new aex();
    private lgy lmy = null;
    private inr lmz = null;
    private bpk hKy = null;
    private String aJG = null;
    private dux si = hsj.bvG();
    private dux Oz = hsj.bvH();
    private dux Xl = hsj.bvK();

    public lkf(bpk bpk2) {
        this.hKy = bpk2;
        this.lmy = new lgy(this);
        this.lmz = new inr(this);
    }

    public void a(kor kor2, String string, String string2) {
        this.aJG = string;
        String string3 = string + string2;
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFSkill", new hhc(0, 2, 0));
        document.appendChild(element);
        String string4 = kor2.aYo();
        if (string4 == null) {
            assert (false);
            return;
        }
        element.appendChild(this.bB.a(document, string4, "SFSkillClassName"));
        if (string4.equals("SFContainerSkill")) {
            this.a(document, (bib)kor2, element);
        } else if (string4.equals("SFContainerMeleeSkill")) {
            this.a(document, (dcm)kor2, element);
        } else if (string4.equals("SFContainerMissileSkill")) {
            this.a(document, (hrd)kor2, element);
        } else if (string4.equals("SFContainerSpell")) {
            this.a(document, (drk)kor2, element);
        } else if (string4.equals("SFContainerMissileSpell")) {
            this.a(document, (bhl)kor2, element);
        } else if (string4.equals("SFJumpSkill")) {
            this.a(document, (fxp)kor2, element);
        } else if (string4.equals("SFModificationSkill")) {
            this.a(document, (caj)kor2, element);
        } else if (string4.equals("SFMovementDurationSkill")) {
            this.a(document, (guc)kor2, element);
        } else if (string4.equals("SFPassiveSkill")) {
            this.a(document, (aml)kor2, element);
        } else if (string4.equals("SFPerformFunctionSkill")) {
            this.a(document, (loa)kor2, element);
        } else assert (false);
        gbw.b(document, new jtz(string3));
    }

    private void a(Document document, kor kor2, Element element) {
        element.appendChild(this.bB.c(document, kor2.getGUID()));
        element.appendChild(this.c(document, kor2.gQ()));
        element.appendChild(this.bB.a(document, kor2.getAdvancementRate(), "SFAdvancementRate"));
        element.appendChild(this.bB.a(document, kor2.bpO(), "SFImportance"));
        element.appendChild(this.bB.a(document, kor2.NM(), "SFSkillLevel"));
        ild[] ildArray = kor2.cdu();
        if (ildArray != null) {
            for (int i2 = 0; i2 < ildArray.length; ++i2) {
                element.appendChild(this.a(document, ildArray[i2]));
            }
        }
    }

    private void a(Document document, loa loa2, Element element) {
        epi[] epiArray;
        hda[] hdaArray;
        cyu[] cyuArray;
        this.a(document, (kor)loa2, element);
        element.appendChild(this.i(document, loa2.getFunctionType()));
        lfn[] lfnArray = loa2.cnT();
        if (lfnArray != null) {
            for (int i2 = 0; i2 < lfnArray.length; ++i2) {
                element.appendChild(this.lmy.a(document, lfnArray[i2]));
            }
        }
        if ((cyuArray = loa2.asL()) != null) {
            for (int i3 = 0; i3 < cyuArray.length; ++i3) {
                element.appendChild(this.a(document, cyuArray[i3]));
            }
        }
        if ((hdaArray = loa2.cnV()) != null) {
            for (int i4 = 0; i4 < hdaArray.length; ++i4) {
                element.appendChild(this.a(document, hdaArray[i4]));
            }
        }
        if ((epiArray = loa2.asM()) != null) {
            for (int i5 = 0; i5 < epiArray.length; ++i5) {
                element.appendChild(this.a(document, epiArray[i5]));
            }
        }
    }

    private void a(Document document, aml aml2, Element element) {
        this.a(document, (kor)aml2, element);
    }

    private void a(Document document, fgx fgx2, Element element) {
        this.a(document, (loa)fgx2, element);
    }

    private void a(Document document, guc guc2, Element element) {
        this.a(document, (gyl)guc2, element);
        SFVector3[] sFVector3Array = guc2.Fk();
        if (sFVector3Array != null) {
            for (int i2 = 0; i2 < sFVector3Array.length; ++i2) {
                if (sFVector3Array[i2] == null) continue;
                element.appendChild(this.a(document, i2, sFVector3Array[i2]));
            }
        }
        element.appendChild(this.bB.a(document, guc2.Fl(), "SFEnableBoost"));
        element.appendChild(this.bB.a(document, this.Xl.getName(guc2.Fm()), "SFBoostSkillName"));
        element.appendChild(this.bB.a(document, guc2.Fn(), "SFMinimumStaminaValue"));
        element.appendChild(this.bB.a(document, guc2.Fo(), "SFRechargingStaminaValue"));
    }

    private void a(Document document, fxp fxp2, Element element) {
        this.a(document, (loa)fxp2, element);
        element.appendChild(this.bB.a(document, fxp2.aql(), "SFDirectionVector"));
    }

    private void a(Document document, gyl gyl2, Element element) {
        this.a(document, (loa)gyl2, element);
    }

    private void a(Document document, caj caj2, Element element) {
        this.a(document, (fgx)caj2, element);
        element.appendChild(this.j(document, caj2.es()));
        element.appendChild(this.lmz.f(document, caj2.aaB()));
        element.appendChild(this.lmz.e(document, caj2.aaC()));
    }

    private void a(Document document, bib bib2, Element element) {
        assert (this.aJG != null) : "DirectoryName is null!";
        this.a(document, (gyl)bib2, element);
        if (bib2.Nc() != null) {
            element.appendChild(this.a(document, bib2.Nc()));
        }
        fgx[] fgxArray = bib2.Nb();
        String string = null;
        for (int i2 = 0; i2 < fgxArray.length; ++i2) {
            string = this.Xl.getName(fgxArray[i2].gQ());
            element.appendChild(this.bB.a(document, string, "SFSubSkillName"));
        }
    }

    private void a(Document document, dcm dcm2, Element element) {
        this.a(document, (bib)dcm2, element);
        element.appendChild(this.a(document, dcm2.aoz(), "SFBaseAttributeName"));
        element.appendChild(this.bB.a(document, dcm2.aoA(), "SFCriticalModifier"));
        element.appendChild(this.bB.a(document, dcm2.aoC(), "SFMagnitudeModifier"));
        element.appendChild(this.bB.a(document, dcm2.aoD(), "SFMagnitudeMultiplier"));
        element.appendChild(this.bB.a(document, dcm2.aoE(), "SFMagnitudeSkillModifier"));
        element.appendChild(this.bB.a(document, dcm2.cc(), "SFSkillCheckBase"));
        element.appendChild(this.bB.a(document, dcm2.ajP(), "SFStaminaMultiplier"));
        element.appendChild(this.bB.a(document, dcm2.aoF(), "SFThreatModifier"));
    }

    private void a(Document document, hrd hrd2, Element element) {
        this.a(document, (dcm)hrd2, element);
    }

    private void a(Document document, drk drk2, Element element) {
        this.a(document, (bib)drk2, element);
        element.appendChild(this.bB.a(document, drk2.Zs(), "SFBlockingTimerBase"));
        element.appendChild(this.bB.a(document, drk2.abf(), "SFDelayTimerBase"));
        element.appendChild(this.bB.a(document, drk2.atq(), "SFDurationBase"));
        element.appendChild(this.bB.a(document, drk2.atr(), "SFDurationSkillModifier"));
        element.appendChild(this.bB.a(document, drk2.ats(), "SFFailureModifier"));
        element.appendChild(this.bB.a(document, drk2.att(), "SFMagnitudeBase"));
        element.appendChild(this.bB.a(document, drk2.aoC(), "SFMagnitudeModifier"));
        element.appendChild(this.bB.a(document, drk2.Zt(), "SFManaCostMultiplier"));
        element.appendChild(this.bB.a(document, drk2.atu(), "SFProficiencyBase"));
    }

    private void a(Document document, bhl bhl2, Element element) {
        this.a(document, (drk)bhl2, element);
    }

    public Element c(Document document, int n2) {
        return this.bB.a(document, this.Xl.getName(n2), "SFSkillName");
    }

    public Element d(Document document, int n2, String string) {
        return this.bB.a(document, this.Xl.getName(n2), string);
    }

    private Element i(Document document, int n2) {
        return this.bB.a(document, this.Oz.getName(n2), "SFFunctionName");
    }

    private Element a(Document document, int n2) {
        return this.bB.a(document, nc.bg(n2), "SFAttributeName");
    }

    private Element a(Document document, int n2, String string) {
        if (n2 > 0) {
            return this.bB.a(document, nc.bg(n2), string);
        }
        return this.bB.a(document, "NULL", string);
    }

    private Element a(Document document, int n2, float f2) {
        Element element = document.createElement("SFSkillLevel");
        element.setAttribute("Name", bta.cPn[n2]);
        element.setAttribute("Value", new Float(f2).toString());
        return element;
    }

    private Element a(Document document, hda hda2) {
        Element element = document.createElement("SFSkillTimer");
        element.appendChild(this.bB.a(document, hda2.alW().name(), "SFSkillPartName"));
        element.appendChild(this.e(document, hda2.bos(), "SFTimerName"));
        element.appendChild(this.bB.a(document, dzg.nv(hda2.bot()), "SFTimerLengthSkillFunctionName"));
        return element;
    }

    private Element a(Document document, ild ild2) {
        Element element = document.createElement("SFXPHeir");
        if (ild2 instanceof hxf) {
            hxf hxf2 = (hxf)ild2;
            element.appendChild(this.bB.a(document, "XPHeirAttribute", "SFXPHeirName"));
            element.appendChild(this.bB.a(document, hxf2.bFS(), "SFInheritancePortion"));
            element.appendChild(this.a(document, hxf2.DY(), "SFAttributeName"));
            element.appendChild(this.a(document, hxf2.byT(), "SFAdvancementRateAttributeName"));
        } else if (ild2 instanceof cvz) {
            cvz cvz2 = (cvz)ild2;
            element.appendChild(this.bB.a(document, "XPHeirSkill", "SFXPHeirName"));
            element.appendChild(this.bB.a(document, cvz2.bFS(), "SFInheritancePortion"));
            element.appendChild(this.c(document, cvz2.gQ()));
        } else assert (false);
        return element;
    }

    private Element e(Document document, int n2, String string) {
        if (n2 > 0) {
            return this.bB.a(document, lyu.Md(n2), string);
        }
        return this.bB.a(document, "", string);
    }

    private Element a(Document document, int n2, SFVector3 sFVector3) {
        String string = arc.cM(n2);
        Element element = document.createElement("SFMovementDirection");
        element.appendChild(this.bB.a(document, string, "SFDirectionName"));
        element.appendChild(this.bB.a(document, sFVector3, "SFDirectionVector"));
        return element;
    }

    private Element a(Document document, htj htj2) {
        Element element = document.createElement("SFTargetInfo");
        element.appendChild(this.bB.a(document, htj2.izf.name(), "SFTargetInfoName"));
        switch (htj2.izf) {
            case TARGETINFO_DISC: {
                byi byi2 = (byi)htj2;
                element.appendChild(this.bB.a(document, byi2.dpc, "SFRadius"));
                break;
            }
            case TARGETINFO_LINE: {
                idw idw2 = (idw)htj2;
                element.appendChild(this.bB.a(document, idw2.iMb, "SFFindMultipleTargets"));
                element.appendChild(this.bB.a(document, idw2.Length, "SFLength"));
                break;
            }
            case TARGETINFO_MISSILE: {
                akz akz2 = (akz)htj2;
                element.appendChild(this.bB.a(document, akz2.StartDirection, "SFStartDirection"));
                break;
            }
            case TARGETINFO_SPHERE: {
                fjj fjj2 = (fjj)htj2;
                element.appendChild(this.bB.a(document, fjj2.Radius, "SFRadius"));
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        return element;
    }

    private Element j(Document document, int n2) {
        return this.bB.a(document, this.si.getName(n2), "SFEffectName");
    }

    private Element a(Document document, cyu cyu2) {
        Element element = document.createElement("SFAnimationInfo");
        element.appendChild(this.bB.a(document, cyu2.amb(), "SFSkillPartName"));
        element.appendChild(this.bB.a(document, cyu2.amc(), "SFTargetObjectName"));
        element.appendChild(this.bB.a(document, byg.ku(cyu2.oG()), "SFAnimationStateName"));
        return element;
    }

    private Element a(Document document, epi epi2) {
        Element element = document.createElement("SFSpecialEffectInfo");
        element.appendChild(this.bB.a(document, epi2.amb(), "SFSkillPartName"));
        element.appendChild(this.bB.a(document, epi2.amc(), "SFTargetObjectName"));
        element.appendChild(this.bB.a(document, epi2.getSpecialEffectName(), "SFEffectName"));
        element.appendChild(this.bB.a(document, epi2.aFw(), "SFRelativeStartTime"));
        element.appendChild(this.bB.a(document, epi2.aFy().name(), "SFVisibilityName"));
        element.appendChild(this.bB.a(document, epi2.aFz(), "SFProvideSourceObjectGUID"));
        element.appendChild(this.bB.a(document, epi2.aFA(), "SFProvideSourcePosition"));
        element.appendChild(this.bB.a(document, epi2.aFB(), "SFProvideSourceRotation"));
        element.appendChild(this.bB.a(document, epi2.aFC(), "SFProvideDuration"));
        element.appendChild(this.bB.a(document, epi2.aFD(), "SFProvidePower"));
        return element;
    }
}

