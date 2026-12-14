package com.fruitcowboy.fruits;

import com.fruitcowboy.Util;

import processing.core.PApplet;
import processing.core.PImage;

public abstract class Fruit {
   private float x, y, vx, vy, gravity;

   private boolean isDead;
   private int radius;
   private PImage img;

   public void setIsDead(boolean isdead){
      this.isDead = isdead;
   }

   public boolean getIsDead(){
      return this.isDead;
   }
   
   public float getX(){
      return this.x;
   }
   
   public float getY() {
      return y;
   }

   public float getRadius(){
      return radius;
   }

   public Fruit(float x, float y, float vx, float vy, float gravity, String image_path, int radius){
      this.x = x;
      this.y = y;
      this.vx = vx;
      this.vy = vy;
      this.gravity = gravity;
      this.img = Util.circleCrop(image_path, radius);
      this.radius = radius;
      this.isDead = false;
   }
   
   // P = Processing
   public void move(PApplet p){
        this.x += this.vx;
        this.y -= this.vy;
        this.vy = this.vy - this.gravity;
        p.image(this.img, this.x, this.y);
   }
   void destroy(){

   }
    
}
