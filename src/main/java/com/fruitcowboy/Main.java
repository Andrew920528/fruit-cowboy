package com.fruitcowboy;

import processing.core.PApplet;

import java.util.ArrayList;

import com.fruitcowboy.fruits.Bomb;
import com.fruitcowboy.fruits.NormalFruit;

public class Main extends PApplet {

    private GameManager gameManager;
    private float x, y, vx, vy, initvy;
    ArrayList<NormalFruit> fruits;
    private Bomb bomb;
    private Bomb da_SECOND_bomb;

    @Override
    public void settings() {
        size(1400, 800);
    }

    @Override
    public void setup() {
        Util.init(this);
        // gameManager = new GameManager();
        // gameManager.setup(this);
        background(100);
        noStroke();
        fill(255, 0, 0);
        x = 40;
        y = 500;
        vx = 2;
        vy = 18;
        initvy = 18;
        fruits = new ArrayList<NormalFruit>();
        fruits.add(new NormalFruit(200, 400, 5, 18, 0.4f, 90, "data/fruits/fruit1.png"));
        fruits.add(new NormalFruit(700, 400, 7, 21, 0.41f, 110, "data/fruits/fruit2.jpg"));
        fruits.add(new NormalFruit(600, 401, 2, 16, 0.397f, 75, "data/fruits/fruit3.png"));
        fruits.add(new NormalFruit(800, 401, 2, 19, 0.429f, 102, "data/fruits/fruit4.jpg"));
        bomb = new Bomb(350, 401, 4, 20, 0.393f, 82);
        da_SECOND_bomb = new Bomb(150, 401, 6, 17, 0.403f, 152);
    }

    @Override
    public void draw() {
        background(30);
        // gameManager.update();
        // gameManager.draw(this);
        imageMode(CENTER);
        rect(x, y, 25, 25);
        x += vx;
        y -= vy;
        vy -= 0.5;
        if (y > 500) {
            initvy -= 1;
            vy = initvy;
        }
        for (int i = 0; i < fruits.size(); i++) {
            if (fruits.get(i).isdead() == false) {
                fruits.get(i).move(this);
            }
        }
        bomb.move(this);
        da_SECOND_bomb.move(this);
    }

    @Override
    public void mousePressed() {
        // gameManager.handleClick(mouseX, mouseY);
        for (int i = 0; i < fruits.size(); i++) {
            double one = Math.pow(fruits.get(i).getX() - mouseX, 2);
            double two = Math.pow(fruits.get(i).getY() - mouseY, 2);
            double d = Math.sqrt(one + two);
            if (d <= fruits.get(i).getHitbox()) {
                circle(fruits.get(i).getX(), fruits.get(i).getY(), 3.5f * fruits.get(i).getHitbox());
                fruits.get(i).setIsdead(true);
            }
        }
    }

    public static void main(String[] args) {
        PApplet.main(Main.class);
    }
}
