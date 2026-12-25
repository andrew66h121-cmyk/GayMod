package com.gaymod.body;

/**
 * Man Scale: qué tan mamado y pitudo está el jugador o un mob.
 * 0-30 normal, 31-60 fit, 61-80 muscular, 81-100 beast.
 * Si tu scale es mayor que el del objetivo, puedes interactuar sexualmente con él.
 */
public class ManScale {
    private int value = 30;

    public ManScale() {}

    public ManScale(int value) {
        this.value = Math.max(0, Math.min(100, value));
    }

    public int getValue() { return value; }

    public void setValue(int value) {
        this.value = Math.max(0, Math.min(100, value));
    }

    public void add(int amount) {
        setValue(this.value + amount);
    }

    public String getRank() {
        if (value <= 30) return "Normal";
        if (value <= 60) return "Fit";
        if (value <= 80) return "Musculoso";
        return "Beast";
    }

    public boolean canDominate(ManScale other) {
        return this.value > other.value;
    }

    public float getBodyScale() {
        return 0.9f + (value / 100f) * 0.4f;
    }

    public float getCockScale() {
        return 0.7f + (value / 100f) * 1.5f;
    }
}
