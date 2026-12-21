import spenefett.gui.darkfall.components.SFComponentInventory;

/** Same native sort callback; replace unsupported bulk operation 32, not sort layout. */
public class qjy implements Runnable {
    final hsc[] cfkl;
    final hsc cfkm;
    public qjy(SFComponentInventory inventory,hsc[] items,hsc target){cfkl=items;cfkm=target;}
    public void run(){LocalInventoryStack.enqueue(cfkl,cfkm);}
}
