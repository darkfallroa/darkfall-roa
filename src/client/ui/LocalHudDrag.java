import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import java.util.function.BooleanSupplier;

/** Move a HUD window in place, using the same pointer capture as native resize handles. */
public final class LocalHudDrag {
    private final SFComponent handle,target;
    private final SFGuiDarkfall gui;
    private SFPoint origin;
    private int x,y;
    private boolean active;
    private final BooleanSupplier allowed;
    LocalHudDrag(SFComponent handle,SFComponent target){this(handle,target,()->LocalActionBars.unlocked((SFGuiDarkfall)handle.axfv));}
    LocalHudDrag(SFComponent handle,SFComponent target,BooleanSupplier allowed){this.handle=handle;this.target=target;gui=(SFGuiDarkfall)handle.axfv;this.allowed=allowed;}
    boolean begin(){
        if(active){if(gui.ozq()==handle)return true;end();}
        if(!gui.mgd() || !allowed.getAsBoolean() || target.ovj()==null)return false;
        if(!gui.anuw.ots()){
            if(gui.anuw.otn()!=target)return false;
            gui.anuw.otm();
        }
        target.owt();SFPoint mouse=gui.pah();origin=new SFPoint(mouse.X,mouse.Y);x=target.ovn();y=target.ovo();active=true;gui.aau(handle);
        System.out.println("HUD drag: captured "+target.getClass().getSimpleName());return true;
    }
    void move(){
        if(!active)return;
        if(gui.ozq()!=handle || !gui.pad() || !gui.mgd() || !allowed.getAsBoolean() || !target.ouu() || target.ovj()==null){end();return;}
        SFPoint mouse=gui.pah();
        target.ahl(LocalActionBarLayout.dragCoordinate(x,mouse.X-origin.X,target.ovj().ovt(),target.ovt()),
            LocalActionBarLayout.dragCoordinate(y,mouse.Y-origin.Y,target.ovj().ovu(),target.ovu()));
    }
    void end(){
        if(!active)return;active=false;origin=null;
        if(handle.ouu() && gui.ozq()==handle)gui.aat(handle);
        if(target.ouu())System.out.println("HUD drag: released at "+target.ovn()+","+target.ovo());
    }
}
