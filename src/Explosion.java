import processing.core.PImage;

import java.util.List;

public class Explosion extends ActiveAnimatedEntity{

    public static final String VOLCANO_KEY = "house";
    public static final double ANIMATION_PERIOD = 2.0;
    public static final double ACTION_PERIOD = 0.0;
    public static final int VOLCANO_NUM_PROPERTIES = 1;

    public Explosion(String id, Point position, List<PImage> images, double actionPeriod, double animationPeriod) {
        super(id, position, images, ACTION_PERIOD, ANIMATION_PERIOD);

    }

    @Override
    public double getAnimationPeriod() {
        return ANIMATION_PERIOD;
    }

    @Override
    public void executeActivity(WorldModel world, ImageStore imageStore, EventScheduler scheduler) {

    }
}
