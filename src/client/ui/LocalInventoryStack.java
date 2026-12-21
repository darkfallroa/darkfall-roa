import spenefett.gui.darkfall.SFGuiManagerDarkfall;

/** Adapts RoA's bulk-sort action to existing validated single-stack transactions. */
public final class LocalInventoryStack implements LocalStackQueue.Backend {
    private static final LocalStackQueue queue=new LocalStackQueue();
    private static final LocalInventoryStack backend=new LocalInventoryStack();
    private static SFGuiManagerDarkfall owner;
    private static boolean dispatching;
    public static boolean deferSameBag(SFGuiManagerDarkfall manager,hsc source,hsc target) {
        if(dispatching || manager==null || !manager.pyb() || source==null || target==null)return false;
        if(owner!=manager){queue.clear();owner=manager;}
        if(!backend.compatible(source,target))return false;
        if(queue.add(source,target,backend))tick(manager);
        return true;
    }
    public static void enqueue(hsc[] items,hsc target) {
        SFGuiManagerDarkfall manager=SFGuiManagerDarkfall.aoff;
        if(manager==null || !manager.pyb() || items==null || target==null)return;
        if(owner!=manager){queue.clear();owner=manager;}
        int added=0;
        for(hsc source:items)if(queue.add(source,target,backend))added++;
        if(added>0)System.out.println("Local inventory: Auto Sort queued "+added+" ordinary stack merges");
        tick(manager);
    }
    public static void tick(SFGuiManagerDarkfall manager) {
        if(owner!=manager || manager==null || !manager.pyb()){queue.clear();owner=manager;return;}
        queue.tick(System.nanoTime()/1000000,backend);
    }
    private hsc live(Object item){return owner.aofy.avfe.bka(((hsc)item).aobr);}
    public Object key(Object item){return ((hsc)item).aobr;}
    public boolean present(Object item){hsc found=live(item);return found!=null&&found.mht();}
    public int quantity(Object item){hsc found=live(item);return found==null?0:found.mjz();}
    public boolean compatible(Object a,Object b) {
        hsc source=live(a),target=live(b);
        return source!=null && target!=null && source.aobs.Type==target.aobs.Type && source.mjw().mjc() && target.mjw().mjc()
            && source.mjy()!=null && source.mjy().equals(target.mjy())
            && source.mjx()!=null && source.mjx().equals(target.mjx());
    }
    public void merge(Object source,Object target){
        dispatching=true;
        try{owner.aac(live(source),live(target));}
        finally{dispatching=false;}
    }
    public void stopped(String reason){System.err.println("Local inventory: "+reason);}
    private LocalInventoryStack() { }
}
