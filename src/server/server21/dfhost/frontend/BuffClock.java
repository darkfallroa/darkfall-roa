package dfhost.frontend;


final class BuffClock {
    private double offset=Double.NaN;
    double[] map(double start,double duration,double clientNow,double serverNow){
        if(!Double.isFinite(start)||!Double.isFinite(duration)||!Double.isFinite(clientNow)
                ||start<0||clientNow<0||duration<0&&duration!=-1&&duration!=-2)
            throw new IllegalArgumentException("Invalid buff timing");
        if(Double.isNaN(offset))offset=(Double.isFinite(serverNow)?serverNow:start)-clientNow;
        double original=start-offset,begin=Math.max(.001,original);


        double shown=duration<0?duration:Math.max(0,original+duration-begin);
        return new double[]{begin,shown};
    }
}
