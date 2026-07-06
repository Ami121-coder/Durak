package com.badlogic.gdx;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.SnapshotArray;

/* loaded from: classes.dex */
public class InputMultiplexer implements InputProcessor {
    private SnapshotArray<InputProcessor> processors;

    public InputMultiplexer() {
        this.processors = new SnapshotArray<>(4);
    }

    public InputMultiplexer(InputProcessor... inputProcessorArr) {
        SnapshotArray<InputProcessor> snapshotArray = new SnapshotArray<>(4);
        this.processors = snapshotArray;
        snapshotArray.addAll(inputProcessorArr);
    }

    public void addProcessor(int i4, InputProcessor inputProcessor) {
        if (inputProcessor == null) {
            throw new NullPointerException(com.google.android.play.core.common.Application.s("Ѝ"));
        }
        this.processors.insert(i4, inputProcessor);
    }

    public void addProcessor(InputProcessor inputProcessor) {
        if (inputProcessor == null) {
            throw new NullPointerException(com.google.android.play.core.common.Application.s("Ѝ"));
        }
        this.processors.add(inputProcessor);
    }

    public void clear() {
        this.processors.clear();
    }

    public SnapshotArray<InputProcessor> getProcessors() {
        return this.processors;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean keyDown(int i4) {
        InputProcessor[] begin = this.processors.begin();
        try {
            int i5 = this.processors.size;
            for (int i6 = 0; i6 < i5; i6++) {
                if (begin[i6].keyDown(i4)) {
                    this.processors.end();
                    return true;
                }
            }
            return false;
        } finally {
            this.processors.end();
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean keyTyped(char c2) {
        InputProcessor[] begin = this.processors.begin();
        try {
            int i4 = this.processors.size;
            for (int i5 = 0; i5 < i4; i5++) {
                if (begin[i5].keyTyped(c2)) {
                    this.processors.end();
                    return true;
                }
            }
            return false;
        } finally {
            this.processors.end();
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean keyUp(int i4) {
        InputProcessor[] begin = this.processors.begin();
        try {
            int i5 = this.processors.size;
            for (int i6 = 0; i6 < i5; i6++) {
                if (begin[i6].keyUp(i4)) {
                    this.processors.end();
                    return true;
                }
            }
            return false;
        } finally {
            this.processors.end();
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean mouseMoved(int i4, int i5) {
        InputProcessor[] begin = this.processors.begin();
        try {
            int i6 = this.processors.size;
            for (int i7 = 0; i7 < i6; i7++) {
                if (begin[i7].mouseMoved(i4, i5)) {
                    this.processors.end();
                    return true;
                }
            }
            return false;
        } finally {
            this.processors.end();
        }
    }

    public void removeProcessor(int i4) {
        this.processors.removeIndex(i4);
    }

    public void removeProcessor(InputProcessor inputProcessor) {
        this.processors.removeValue(inputProcessor, true);
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean scrolled(float f4, float f5) {
        InputProcessor[] begin = this.processors.begin();
        try {
            int i4 = this.processors.size;
            for (int i5 = 0; i5 < i4; i5++) {
                if (begin[i5].scrolled(f4, f5)) {
                    this.processors.end();
                    return true;
                }
            }
            return false;
        } finally {
            this.processors.end();
        }
    }

    public void setProcessors(Array<InputProcessor> array) {
        this.processors.clear();
        this.processors.addAll(array);
    }

    public void setProcessors(InputProcessor... inputProcessorArr) {
        this.processors.clear();
        this.processors.addAll(inputProcessorArr);
    }

    public int size() {
        return this.processors.size;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchCancelled(int i4, int i5, int i6, int i7) {
        InputProcessor[] begin = this.processors.begin();
        try {
            int i8 = this.processors.size;
            for (int i9 = 0; i9 < i8; i9++) {
                if (begin[i9].touchCancelled(i4, i5, i6, i7)) {
                    this.processors.end();
                    return true;
                }
            }
            return false;
        } finally {
            this.processors.end();
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchDown(int i4, int i5, int i6, int i7) {
        InputProcessor[] begin = this.processors.begin();
        try {
            int i8 = this.processors.size;
            for (int i9 = 0; i9 < i8; i9++) {
                if (begin[i9].touchDown(i4, i5, i6, i7)) {
                    this.processors.end();
                    return true;
                }
            }
            return false;
        } finally {
            this.processors.end();
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchDragged(int i4, int i5, int i6) {
        InputProcessor[] begin = this.processors.begin();
        try {
            int i7 = this.processors.size;
            for (int i8 = 0; i8 < i7; i8++) {
                if (begin[i8].touchDragged(i4, i5, i6)) {
                    this.processors.end();
                    return true;
                }
            }
            return false;
        } finally {
            this.processors.end();
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchUp(int i4, int i5, int i6, int i7) {
        InputProcessor[] begin = this.processors.begin();
        try {
            int i8 = this.processors.size;
            for (int i9 = 0; i9 < i8; i9++) {
                if (begin[i9].touchUp(i4, i5, i6, i7)) {
                    this.processors.end();
                    return true;
                }
            }
            return false;
        } finally {
            this.processors.end();
        }
    }
}
