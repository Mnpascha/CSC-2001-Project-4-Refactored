import processing.core.PImage;

import java.util.List;

public class Explosion extends ActiveAnimatedEntity{

    public static final String EXPLOSION_KEY = "explosion";
    public static final int ANIMATION_PERIOD = 0;
    public static final int ACTION_PERIOD = 1;
    public static final int EXPLOSION_NUM_PROPERTIES = 2;

    public Explosion(String id, Point position, List<PImage> images, double actionPeriod, double animationPeriod) {
        super(id, position, images, actionPeriod, animationPeriod);

    }

    @Override
    public void executeActivity(WorldModel world, ImageStore imageStore, EventScheduler scheduler) {
        world.removeEntity(scheduler, this);
    }
}
