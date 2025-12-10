package animation;

public class AnimationLib {
    //Player
    public static Animation playerWalkRight = new Animation("animations/player/walk/playerWalkRight.txt", true, 5, "walkRight");
    public static Animation playerWalkLeft = new Animation("animations/player/walk/playerWalkLeft.txt", true, 5, "walkLeft");

    public static Animation playerIdleRight = new Animation("animations/player/idle/playerIdleRight.txt", true, 5, "idleRight");
    public static Animation playerIdleLeft = new Animation("animations/player/idle/playerIdleLeft.txt", true, 5, "idleLeft");

    public static Animation playerStunRight = new Animation("animations/player/stun/playerStunRight.txt", true, 8, "stunRight");
    public static Animation playerStunLeft = new Animation("animations/player/stun/playerStunLeft.txt", true, 8, "stunLeft");

    public static Animation playerDashRight = new Animation("animations/player/dash/playerDashRight.txt", true, 10, "dashRight");
    public static Animation playerDashLeft = new Animation("animations/player/dash/playerDashLeft.txt", true, 10, "dashLeft");

    public static Animation playerHorizontalAttackRight = new Animation("animations/player/attack/playerAttackHorizontalRight.txt", false, 25, "horizontalAttackRight");
    public static Animation playerHorizontalAttackLeft = new Animation("animations/player/attack/playerAttackHorizontalLeft.txt", false, 25, "horizontalAttackLeft");

    public static Animation playerVerticalAttackRight = new Animation("animations/player/attack/playerAttackVerticalLeft.txt", false, 25, "verticalAttackLeft");
    public static Animation playerVerticalAttackLeft = new Animation("animations/player/attack/playerAttackVerticalRight.txt", false, 25, "verticalAttackRight");

    public static Animation playerStabAttackRight  = new Animation("animations/player/attack/playerAttackStabRight.txt", false, 25, "stabAttackRight");
    public static Animation playerStabAttackLeft = new Animation("animations/player/attack/playerAttackStabLeft.txt", false, 25, "stabAttackLeft");

    public static Animation playerDeathRight = new Animation("animations/player/death/playerDeathRight.txt", false, 10, "deathRight");
    public static Animation playerDeathLeft = new Animation("animations/player/death/playerDeathLeft.txt", false, 10, "deathLeft");

    public static Animation playerDeathParticle = new Animation("animations/particle/playerDeathParticle.txt", false, 10, "playerDeathParticle");

    //Slug
    public static Animation slugIdleRight = new Animation("animations/slug/idle/slugIdleRight.txt", true, 25, "idleRight");
    public static Animation slugIdleLeft = new Animation("animations/slug/idle/slugIdleLeft.txt", true, 25, "idleLeft");

    public static Animation slugWalkRight = new Animation("animations/slug/walk/slugWalkRight.txt", true, 10, "walkRight");
    public static Animation slugWalkLeft = new Animation("animations/slug/walk/slugWalkLeft.txt", true, 10, "walkLeft");

    public static Animation slugAirRight = new Animation("animations/slug/idle/slugAirRight.txt", true, 10, "airRight");
    public static Animation slugAirLeft = new Animation("animations/slug/idle/slugAirLeft.txt", true, 10, "airLeft");

    public static Animation slugAttackRight = new Animation("animations/slug/attack/slugAttackRight.txt", true, 16,  "attackRight");
    public static Animation slugAttackLeft = new Animation("animations/slug/attack/slugAttackLeft.txt", true, 16,  "attackLeft");

    public static Animation slugParticle = new Animation("animations/particle/slugDeathParticle.txt", false, 32, "slugDeathParticle");
    public static Animation slugEye = new Animation("animations/particle/slugDeathParticleEye.txt", false, 32, "slugDeathParticleEye");

    //Bat
    public static Animation batIdleRight = new Animation("animations/bat/idle/batIdleRight.txt", true, 8, "idleRight");
    public static Animation batIdleLeft = new Animation("animations/bat/idle/batIdleLeft.txt", true, 8, "idleLeft");

    public static Animation batAttackRight = new Animation("animations/bat/attack/batAttackRight.txt", false, 12, "attackRight");
    public static Animation batAttackLeft = new Animation("animations/bat/attack/batAttackLeft.txt", false, 12, "attackLeft");

    public static Animation batProjectile = new Animation("animations/bat/projectile/projectile.txt", true, 12, "idle");
}
