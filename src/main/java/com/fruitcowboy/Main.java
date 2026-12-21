package com.fruitcowboy;

import java.util.ArrayList;

import com.fruitcowboy.fruits.NormalFruit;

import processing.core.PApplet;

public class Main extends PApplet {

    private GameManager gameManager;
    float x;
    float y;
    float vy;
    private NormalFruit f1, f2, f3, f4;

    ArrayList<NormalFruit> fruits;

    @Override
    public void settings() {
        size(800, 600);
    }

    @Override
    public void setup() {
        Util.init(this);
        x = 200;
        y = 300;
        vy = 15;
        // gameManager = new GameManager();
        // gameManager.setup(this);
        
        fruits = new ArrayList<>();
        f1 = new NormalFruit(200, 300, 0, 0, 0f, "data/fruits/kiwi.png", 45);
        f2 = new NormalFruit(600, 400, -2, 8, 0.4f, "data/fruits/coconut.png", 51);
        f3 = new NormalFruit(100, 200, 2, 5, 0.3f, "data/fruits/GreenApple.png", 45);
        f4 = new NormalFruit(300, 200, -2, 6, 0.4f, "data/fruits/Orange.png", 51);

        fruits.add(f1);
        fruits.add(f2);
        fruits.add(f3);
        fruits.add(f4);
    }

    @Override
    public void draw() {
        imageMode(CENTER);
        background(100, 0, 0);
        // background(30);
        // gameManager.update();
        // gameManager.draw(this);

        // as long as i don't click inside f1 should be drawn
        // If you do click inside it should disappear
        // create a variable to do so

        for (int i = 0; i < fruits.size(); i++) {

            if (fruits.get(i).getIsDead() == false) {
                fruits.get(i).move(this);
            }

        }
    }

    @Override
    public void mousePressed() {
        // gameManager.handleClick(mouseX, mouseY);
        System.out.printf("(%d,%d)\n", mouseX, mouseY);

        for (int i = 0; i < fruits.size(); i++) {

            double first = Math.pow(fruits.get(i).getX() - mouseX, 2);
            double second = Math.pow(fruits.get(i).getY() - mouseY, 2);
            double added = first + second;
            double d = Math.sqrt(added);

            if (fruits.get(i).getRadius() >= d) {
                fruits.get(i).setIsDead(true);

            } 

        }

    }

    public static void main(String[] args) {
        PApplet.main(Main.class);
    }
}
