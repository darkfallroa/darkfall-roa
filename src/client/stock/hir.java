// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.util.SFDarkfallConfig;

class hir
implements ndk {
    static final /* synthetic */ boolean alfu;
    final /* synthetic */ hiq alfv;

    hir(hiq hiq2) {
        this.alfv = hiq2;
    }

    @Override
    public final void observeEvent() {
        if (!alfu && !this.alfv.Initialized) {
            throw new AssertionError();
        }
        String string = "";
        switch (SFCharacterCreatorUtility.aaa(this.alfv.lxr(), this.alfv.lxs(), SFDarkfallConfig.dep, null)) {
            case AlreadyInUse: {
                string = nfa.bqco.fjh();
                break;
            }
            case ContainsReservedWord: {
                string = nfa.bqcn.fjh();
                break;
            }
            case InvalidCharacters: {
                string = nfa.bqck.fjh();
                break;
            }
            case NotLongEnough: {
                string = nfa.bqcl.fjh();
                break;
            }
            case ServerError: {
                string = nfa.bqcq.fjh();
                break;
            }
            case TooLong: {
                string = nfa.bqcm.fjh();
                break;
            }
            case TooManyDigits: {
                string = nfa.bqcp.fjh();
                break;
            }
            case NameOK: {
                this.alfv.vij();
                return;
            }
        }
        this.alfv.lwp().ayh(string);
    }

    static {
        alfu = !hiq.class.desiredAssertionStatus();
    }
}

