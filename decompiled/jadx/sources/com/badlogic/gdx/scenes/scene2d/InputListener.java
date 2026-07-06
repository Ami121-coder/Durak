package com.badlogic.gdx.scenes.scene2d;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.utils.Null;

/* loaded from: classes.dex */
public class InputListener implements EventListener {
    private static final Vector2 tmpCoords = new Vector2();

    /* renamed from: com.badlogic.gdx.scenes.scene2d.InputListener$1, reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type;

        static {
            int[] iArr = new int[InputEvent.Type.values().length];
            $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type = iArr;
            try {
                iArr[InputEvent.Type.keyDown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.keyUp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.keyTyped.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.touchDown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.touchUp.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.touchDragged.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.mouseMoved.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.scrolled.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.enter.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.exit.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public void enter(InputEvent inputEvent, float f4, float f5, int i4, @Null Actor actor) {
    }

    public void exit(InputEvent inputEvent, float f4, float f5, int i4, @Null Actor actor) {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.EventListener
    public boolean handle(Event event) {
        if (!(event instanceof InputEvent)) {
            return false;
        }
        InputEvent inputEvent = (InputEvent) event;
        int[] iArr = AnonymousClass1.$SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type;
        int i4 = iArr[inputEvent.getType().ordinal()];
        if (i4 == 1) {
            return keyDown(inputEvent, inputEvent.getKeyCode());
        }
        if (i4 == 2) {
            return keyUp(inputEvent, inputEvent.getKeyCode());
        }
        if (i4 == 3) {
            return keyTyped(inputEvent, inputEvent.getCharacter());
        }
        Actor listenerActor = inputEvent.getListenerActor();
        Vector2 vector2 = tmpCoords;
        inputEvent.toCoordinates(listenerActor, vector2);
        switch (iArr[inputEvent.getType().ordinal()]) {
            case 4:
                boolean z4 = touchDown(inputEvent, vector2.f8838x, vector2.f8839y, inputEvent.getPointer(), inputEvent.getButton());
                if (z4 && inputEvent.getTouchFocus()) {
                    inputEvent.getStage().addTouchFocus(this, inputEvent.getListenerActor(), inputEvent.getTarget(), inputEvent.getPointer(), inputEvent.getButton());
                }
                return z4;
            case 5:
                touchUp(inputEvent, vector2.f8838x, vector2.f8839y, inputEvent.getPointer(), inputEvent.getButton());
                return true;
            case 6:
                touchDragged(inputEvent, vector2.f8838x, vector2.f8839y, inputEvent.getPointer());
                return true;
            case 7:
                return mouseMoved(inputEvent, vector2.f8838x, vector2.f8839y);
            case 8:
                return scrolled(inputEvent, vector2.f8838x, vector2.f8839y, inputEvent.getScrollAmountX(), inputEvent.getScrollAmountY());
            case 9:
                enter(inputEvent, vector2.f8838x, vector2.f8839y, inputEvent.getPointer(), inputEvent.getRelatedActor());
                return false;
            case 10:
                exit(inputEvent, vector2.f8838x, vector2.f8839y, inputEvent.getPointer(), inputEvent.getRelatedActor());
                return false;
            default:
                return false;
        }
    }

    public boolean keyDown(InputEvent inputEvent, int i4) {
        return false;
    }

    public boolean keyTyped(InputEvent inputEvent, char c2) {
        return false;
    }

    public boolean keyUp(InputEvent inputEvent, int i4) {
        return false;
    }

    public boolean mouseMoved(InputEvent inputEvent, float f4, float f5) {
        return false;
    }

    public boolean scrolled(InputEvent inputEvent, float f4, float f5, float f6, float f7) {
        return false;
    }

    public boolean touchDown(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
        return false;
    }

    public void touchDragged(InputEvent inputEvent, float f4, float f5, int i4) {
    }

    public void touchUp(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
    }
}
