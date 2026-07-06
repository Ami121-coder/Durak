package com.badlogic.gdx;

import com.badlogic.gdx.utils.IntSet;

/* loaded from: classes.dex */
public abstract class AbstractInput implements Input {
    protected boolean keyJustPressed;
    protected int pressedKeyCount;
    private final IntSet keysToCatch = new IntSet();
    protected final boolean[] pressedKeys = new boolean[256];
    protected final boolean[] justPressedKeys = new boolean[256];

    @Override // com.badlogic.gdx.Input
    public boolean isCatchKey(int i4) {
        return this.keysToCatch.contains(i4);
    }

    @Override // com.badlogic.gdx.Input
    public boolean isKeyJustPressed(int i4) {
        if (i4 == -1) {
            return this.keyJustPressed;
        }
        if (i4 < 0 || i4 > 255) {
            return false;
        }
        return this.justPressedKeys[i4];
    }

    @Override // com.badlogic.gdx.Input
    public boolean isKeyPressed(int i4) {
        if (i4 == -1) {
            return this.pressedKeyCount > 0;
        }
        if (i4 < 0 || i4 > 255) {
            return false;
        }
        return this.pressedKeys[i4];
    }

    @Override // com.badlogic.gdx.Input
    public void setCatchKey(int i4, boolean z4) {
        if (z4) {
            this.keysToCatch.add(i4);
        } else {
            this.keysToCatch.remove(i4);
        }
    }
}
