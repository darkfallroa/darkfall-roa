/** Close only after an observed window exit; never time out an opening handshake. */
public final class LocalCraftingExitState {
    private boolean seenWindow,seenMenuMode,closing;
    void reset(){seenWindow=false;seenMenuMode=false;closing=false;}
    boolean update(long now,boolean session,boolean window,boolean menuMode){
        if(!session){reset();return false;}
        if(window)seenWindow=true;
        if(window&&menuMode)seenMenuMode=true;
        boolean left=seenWindow&&!window||seenMenuMode&&!menuMode;
        if(closing||!left)return false;
        closing=true;return true;
    }
}
