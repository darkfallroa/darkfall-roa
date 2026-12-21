// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler;
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler$Area;
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler$LocationTransition;

public class agl {
    public SFAlignmentHandler$Area dbi = SFAlignmentHandler$Area.Capital;
    public boolean dbj = false;
    public boolean dbk = false;

    public agl(SFAlignmentHandler sFAlignmentHandler) {
    }

    public void aaa(agl agl2) {
        this.dbi = agl2.dbi;
        this.dbj = false;
        agl2.dbj = false;
        this.dbk = false;
        agl2.dbk = false;
    }

    public boolean equals(Object object) {
        if (object instanceof agl) {
            agl agl2 = (agl)object;
            if (this.dbi != agl2.dbi) {
                return false;
            }
            return !this.dbj && !this.dbk;
        }
        return false;
    }

    public SFAlignmentHandler$LocationTransition aab(agl agl2) {
        if (agl2 == null) {
            return null;
        }
        switch (this.dbi.ordinal()) {
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                switch (agl2.dbi.ordinal()) {
                    case 6: 
                    case 7: 
                    case 8: 
                    case 9: {
                        return SFAlignmentHandler$LocationTransition.FromLawlessAreaToLawlessArea;
                    }
                    case 0: {
                        return SFAlignmentHandler$LocationTransition.FromLawlessAreaToCapitalArea;
                    }
                }
                return SFAlignmentHandler$LocationTransition.FromLawlessAreaToLawfulArea;
            }
            case 0: {
                switch (agl2.dbi.ordinal()) {
                    case 1: 
                    case 2: 
                    case 3: 
                    case 5: {
                        return SFAlignmentHandler$LocationTransition.FromCapitalAreaToLawfulArea;
                    }
                    case 6: 
                    case 7: 
                    case 8: 
                    case 9: {
                        return SFAlignmentHandler$LocationTransition.FromCapitalAreaToLawlessArea;
                    }
                }
            }
        }
        switch (agl2.dbi.ordinal()) {
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                return SFAlignmentHandler$LocationTransition.FromLawfulAreaToLawlessArea;
            }
            case 0: {
                return SFAlignmentHandler$LocationTransition.FromLawfulAreaToCapitalArea;
            }
        }
        return SFAlignmentHandler$LocationTransition.FromLawfulAreaToLawfulArea;
    }
}

