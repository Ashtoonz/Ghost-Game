package main;

import entity.CollisionChecker;
import entity.Entity;
import entity.EntityManager;
import entity.Player;
import entity.enemy.Bat;
import entity.enemy.Slug;
import particle.Particle;
import tile.TileManager;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{
    public int tileSize = 100;

    public TileManager tileM = new TileManager(this);
    public Entity[] enemies = new Entity[0];
    public Particle[] particles = new Particle[0];

    public float FPS = 60;

    public JFrame window;
    KeyHandler keyH = new KeyHandler();
    MouseHandler mouseH = new MouseHandler();
    Thread gameThread;
    public Player player = new Player(this,keyH,mouseH);
    public CollisionChecker collisionChecker = new CollisionChecker(this);
    public EntityManager entityManager = new EntityManager(this);

    public GamePanel(JFrame window) {
        this.window = window;
        this.setPreferredSize(new Dimension(533, 300));
        this.setBackground(Color.gray);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.addMouseListener(mouseH);
        this.setFocusable(true);
    }

    public void setupGame() {
        entityManager.spawnEnemies();
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while(gameThread != null) {
            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;

            lastTime = currentTime;

            if(delta >= 1) {
                update();
                repaint();
                delta --;
            }
        }
    }

    public void update() {
        for (Entity enemy : enemies) {
            if (enemy != null) {
                enemy.update();
            }
        }
        for (Particle particle : particles) {
            if (particle != null) {
                particle.update();
            }
        }

        if(keyH.ePressed) {
            entityManager.summonEnemy(new Bat(this), 1000 + (int) Math.round(Math.random() * 800), 200);
            entityManager.summonEnemy(new Slug(this), 1000 + (int) Math.round(Math.random() * 800), 400);
        }

        player.update();
    }

    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        tileM.draw(g2);
        for (Entity enemy : enemies) {
            if (enemy != null) {
                enemy.draw(g2);
            }
        }
        for (Particle particle : particles) {
            if (particle != null) {
                particle.draw(g2);
            }
        }

        player.draw(g2);

        g2.dispose();
    }
}