package com.gaymod.body;

/**
 * Sistema de gym inspirado en LasPerrasDeAnto.
 * Sube nivel de cuerpo, tamaño de pene y fuerza según días de entrenamiento.
 */
public class GymSystem {
    private int daysTrained = 0;
    private int bodyLevel = 0;
    private float cockSizeMultiplier = 1.0f;
    private boolean shirtless = false;

    public void train() {
        daysTrained++;
        if (daysTrained % 3 == 0) {
            bodyLevel = Math.min(3, bodyLevel + 1);
            cockSizeMultiplier = Math.min(2.5f, cockSizeMultiplier + 0.15f);
        }
    }

    public int getBodyLevel() { return bodyLevel; }
    public float getCockSizeMultiplier() { return cockSizeMultiplier; }
    public boolean isShirtless() { return shirtless; }
    public void setShirtless(boolean shirtless) { this.shirtless = shirtless; }

    public String getBodyTypeName() {
        return switch (bodyLevel) {
            case 0 -> "normal";
            case 1 -> "fit";
            case 2 -> "muscular";
            case 3 -> "beast";
            default -> "normal";
        };
    }
}
