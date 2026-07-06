package com.badlogic.gdx.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

/* loaded from: classes.dex */
public class RemoteInput implements Runnable, Input {
    public static int DEFAULT_PORT = 8190;
    private static final int MAX_TOUCHES = 20;
    private float[] accel;
    private float[] compass;
    private boolean connected;
    int[] deltaX;
    int[] deltaY;
    private float[] gyrate;
    public final String[] ips;
    boolean[] isTouched;
    boolean[] justPressedKeys;
    boolean justTouched;
    int keyCount;
    boolean keyJustPressed;
    boolean[] keys;
    private RemoteInputListener listener;
    private boolean multiTouch;
    private final int port;
    InputProcessor processor;
    private float remoteHeight;
    private float remoteWidth;
    private ServerSocket serverSocket;
    int[] touchX;
    int[] touchY;

    /* loaded from: classes.dex */
    class EventTrigger implements Runnable {
        KeyEvent keyEvent;
        TouchEvent touchEvent;

        public EventTrigger(TouchEvent touchEvent, KeyEvent keyEvent) {
            this.touchEvent = touchEvent;
            this.keyEvent = keyEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            RemoteInput remoteInput = RemoteInput.this;
            remoteInput.justTouched = false;
            if (remoteInput.keyJustPressed) {
                remoteInput.keyJustPressed = false;
                int i4 = 0;
                while (true) {
                    boolean[] zArr = RemoteInput.this.justPressedKeys;
                    if (i4 >= zArr.length) {
                        break;
                    }
                    zArr[i4] = false;
                    i4++;
                }
            }
            RemoteInput remoteInput2 = RemoteInput.this;
            InputProcessor inputProcessor = remoteInput2.processor;
            if (inputProcessor == null) {
                TouchEvent touchEvent = this.touchEvent;
                if (touchEvent != null) {
                    int i5 = touchEvent.type;
                    if (i5 == 0) {
                        int[] iArr = remoteInput2.deltaX;
                        int i6 = touchEvent.pointer;
                        iArr[i6] = 0;
                        remoteInput2.deltaY[i6] = 0;
                        remoteInput2.isTouched[i6] = true;
                        remoteInput2.justTouched = true;
                    } else if (i5 == 1) {
                        int[] iArr2 = remoteInput2.deltaX;
                        int i7 = touchEvent.pointer;
                        iArr2[i7] = 0;
                        remoteInput2.deltaY[i7] = 0;
                        remoteInput2.isTouched[i7] = false;
                    } else if (i5 == 2) {
                        int[] iArr3 = remoteInput2.deltaX;
                        int i8 = touchEvent.pointer;
                        iArr3[i8] = touchEvent.f8805x - remoteInput2.touchX[i8];
                        remoteInput2.deltaY[i8] = touchEvent.f8806y - remoteInput2.touchY[i8];
                    }
                    int[] iArr4 = remoteInput2.touchX;
                    int i9 = touchEvent.pointer;
                    iArr4[i9] = touchEvent.f8805x;
                    remoteInput2.touchY[i9] = touchEvent.f8806y;
                }
                KeyEvent keyEvent = this.keyEvent;
                if (keyEvent != null) {
                    int i10 = keyEvent.type;
                    if (i10 == 0) {
                        boolean[] zArr2 = remoteInput2.keys;
                        int i11 = keyEvent.keyCode;
                        if (!zArr2[i11]) {
                            remoteInput2.keyCount++;
                            zArr2[i11] = true;
                        }
                        remoteInput2.keyJustPressed = true;
                        remoteInput2.justPressedKeys[i11] = true;
                    }
                    if (i10 == 1) {
                        boolean[] zArr3 = remoteInput2.keys;
                        int i12 = keyEvent.keyCode;
                        if (zArr3[i12]) {
                            remoteInput2.keyCount--;
                            zArr3[i12] = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            TouchEvent touchEvent2 = this.touchEvent;
            if (touchEvent2 != null) {
                int i13 = touchEvent2.type;
                if (i13 == 0) {
                    int[] iArr5 = remoteInput2.deltaX;
                    int i14 = touchEvent2.pointer;
                    iArr5[i14] = 0;
                    remoteInput2.deltaY[i14] = 0;
                    inputProcessor.touchDown(touchEvent2.f8805x, touchEvent2.f8806y, i14, 0);
                    RemoteInput remoteInput3 = RemoteInput.this;
                    remoteInput3.isTouched[this.touchEvent.pointer] = true;
                    remoteInput3.justTouched = true;
                } else if (i13 == 1) {
                    int[] iArr6 = remoteInput2.deltaX;
                    int i15 = touchEvent2.pointer;
                    iArr6[i15] = 0;
                    remoteInput2.deltaY[i15] = 0;
                    inputProcessor.touchUp(touchEvent2.f8805x, touchEvent2.f8806y, i15, 0);
                    RemoteInput.this.isTouched[this.touchEvent.pointer] = false;
                } else if (i13 == 2) {
                    int[] iArr7 = remoteInput2.deltaX;
                    int i16 = touchEvent2.pointer;
                    int i17 = touchEvent2.f8805x;
                    iArr7[i16] = i17 - remoteInput2.touchX[i16];
                    int[] iArr8 = remoteInput2.deltaY;
                    int i18 = touchEvent2.f8806y;
                    iArr8[i16] = i18 - remoteInput2.touchY[i16];
                    inputProcessor.touchDragged(i17, i18, i16);
                }
                RemoteInput remoteInput4 = RemoteInput.this;
                int[] iArr9 = remoteInput4.touchX;
                TouchEvent touchEvent3 = this.touchEvent;
                int i19 = touchEvent3.pointer;
                iArr9[i19] = touchEvent3.f8805x;
                remoteInput4.touchY[i19] = touchEvent3.f8806y;
            }
            KeyEvent keyEvent2 = this.keyEvent;
            if (keyEvent2 != null) {
                int i20 = keyEvent2.type;
                if (i20 == 0) {
                    RemoteInput.this.processor.keyDown(keyEvent2.keyCode);
                    RemoteInput remoteInput5 = RemoteInput.this;
                    boolean[] zArr4 = remoteInput5.keys;
                    int i21 = this.keyEvent.keyCode;
                    if (!zArr4[i21]) {
                        remoteInput5.keyCount++;
                        zArr4[i21] = true;
                    }
                    remoteInput5.keyJustPressed = true;
                    remoteInput5.justPressedKeys[i21] = true;
                    return;
                }
                if (i20 != 1) {
                    if (i20 != 2) {
                        return;
                    }
                    RemoteInput.this.processor.keyTyped(keyEvent2.keyChar);
                    return;
                }
                RemoteInput.this.processor.keyUp(keyEvent2.keyCode);
                RemoteInput remoteInput6 = RemoteInput.this;
                boolean[] zArr5 = remoteInput6.keys;
                int i22 = this.keyEvent.keyCode;
                if (zArr5[i22]) {
                    remoteInput6.keyCount--;
                    zArr5[i22] = false;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class KeyEvent {
        static final int KEY_DOWN = 0;
        static final int KEY_TYPED = 2;
        static final int KEY_UP = 1;
        char keyChar;
        int keyCode;
        long timeStamp;
        int type;

        KeyEvent() {
        }
    }

    /* loaded from: classes.dex */
    public interface RemoteInputListener {
        void onConnected();

        void onDisconnected();
    }

    /* loaded from: classes.dex */
    class TouchEvent {
        static final int TOUCH_DOWN = 0;
        static final int TOUCH_DRAGGED = 2;
        static final int TOUCH_UP = 1;
        int pointer;
        long timeStamp;
        int type;

        /* renamed from: x, reason: collision with root package name */
        int f8805x;

        /* renamed from: y, reason: collision with root package name */
        int f8806y;

        TouchEvent() {
        }
    }

    public RemoteInput() {
        this(DEFAULT_PORT);
    }

    public RemoteInput(int i4) {
        this(i4, null);
    }

    public RemoteInput(int i4, RemoteInputListener remoteInputListener) {
        this.accel = new float[3];
        this.gyrate = new float[3];
        this.compass = new float[3];
        this.multiTouch = false;
        this.remoteWidth = 0.0f;
        this.remoteHeight = 0.0f;
        this.connected = false;
        this.keyCount = 0;
        this.keys = new boolean[256];
        this.keyJustPressed = false;
        this.justPressedKeys = new boolean[256];
        this.deltaX = new int[20];
        this.deltaY = new int[20];
        this.touchX = new int[20];
        this.touchY = new int[20];
        this.isTouched = new boolean[20];
        this.justTouched = false;
        this.processor = null;
        this.listener = remoteInputListener;
        try {
            this.port = i4;
            this.serverSocket = new ServerSocket(i4);
            Thread thread = new Thread(this);
            thread.setDaemon(true);
            thread.start();
            InetAddress[] allByName = InetAddress.getAllByName(InetAddress.getLocalHost().getHostName());
            this.ips = new String[allByName.length];
            for (int i5 = 0; i5 < allByName.length; i5++) {
                this.ips[i5] = allByName[i5].getHostAddress();
            }
        } catch (Exception e4) {
            throw new GdxRuntimeException(Application.s("্") + i4 + Application.s("ৎ"), e4);
        }
    }

    public RemoteInput(RemoteInputListener remoteInputListener) {
        this(DEFAULT_PORT, remoteInputListener);
    }

    @Override // com.badlogic.gdx.Input
    public void closeTextInputField(boolean z4) {
    }

    @Override // com.badlogic.gdx.Input
    public float getAccelerometerX() {
        return this.accel[0];
    }

    @Override // com.badlogic.gdx.Input
    public float getAccelerometerY() {
        return this.accel[1];
    }

    @Override // com.badlogic.gdx.Input
    public float getAccelerometerZ() {
        return this.accel[2];
    }

    @Override // com.badlogic.gdx.Input
    public float getAzimuth() {
        return this.compass[0];
    }

    @Override // com.badlogic.gdx.Input
    public long getCurrentEventTime() {
        return 0L;
    }

    @Override // com.badlogic.gdx.Input
    public int getDeltaX() {
        return this.deltaX[0];
    }

    @Override // com.badlogic.gdx.Input
    public int getDeltaX(int i4) {
        return this.deltaX[i4];
    }

    @Override // com.badlogic.gdx.Input
    public int getDeltaY() {
        return this.deltaY[0];
    }

    @Override // com.badlogic.gdx.Input
    public int getDeltaY(int i4) {
        return this.deltaY[i4];
    }

    @Override // com.badlogic.gdx.Input
    public float getGyroscopeX() {
        return this.gyrate[0];
    }

    @Override // com.badlogic.gdx.Input
    public float getGyroscopeY() {
        return this.gyrate[1];
    }

    @Override // com.badlogic.gdx.Input
    public float getGyroscopeZ() {
        return this.gyrate[2];
    }

    public String[] getIPs() {
        return this.ips;
    }

    @Override // com.badlogic.gdx.Input
    public InputProcessor getInputProcessor() {
        return this.processor;
    }

    @Override // com.badlogic.gdx.Input
    public int getMaxPointers() {
        return 20;
    }

    @Override // com.badlogic.gdx.Input
    public Input.Orientation getNativeOrientation() {
        return Input.Orientation.Landscape;
    }

    @Override // com.badlogic.gdx.Input
    public float getPitch() {
        return this.compass[1];
    }

    @Override // com.badlogic.gdx.Input
    public float getPressure() {
        return getPressure(0);
    }

    @Override // com.badlogic.gdx.Input
    public float getPressure(int i4) {
        return isTouched(i4) ? 1.0f : 0.0f;
    }

    @Override // com.badlogic.gdx.Input
    public float getRoll() {
        return this.compass[2];
    }

    @Override // com.badlogic.gdx.Input
    public int getRotation() {
        return 0;
    }

    @Override // com.badlogic.gdx.Input
    public void getRotationMatrix(float[] fArr) {
    }

    @Override // com.badlogic.gdx.Input
    public void getTextInput(Input.TextInputListener textInputListener, String str, String str2, String str3) {
        Gdx.app.getInput().getTextInput(textInputListener, str, str2, str3);
    }

    @Override // com.badlogic.gdx.Input
    public void getTextInput(Input.TextInputListener textInputListener, String str, String str2, String str3, Input.OnscreenKeyboardType onscreenKeyboardType) {
        Gdx.app.getInput().getTextInput(textInputListener, str, str2, str3, onscreenKeyboardType);
    }

    @Override // com.badlogic.gdx.Input
    public int getX() {
        return this.touchX[0];
    }

    @Override // com.badlogic.gdx.Input
    public int getX(int i4) {
        return this.touchX[i4];
    }

    @Override // com.badlogic.gdx.Input
    public int getY() {
        return this.touchY[0];
    }

    @Override // com.badlogic.gdx.Input
    public int getY(int i4) {
        return this.touchY[i4];
    }

    @Override // com.badlogic.gdx.Input
    public boolean isButtonJustPressed(int i4) {
        return i4 == 0 && this.justTouched;
    }

    @Override // com.badlogic.gdx.Input
    public boolean isButtonPressed(int i4) {
        if (i4 != 0) {
            return false;
        }
        int i5 = 0;
        while (true) {
            boolean[] zArr = this.isTouched;
            if (i5 >= zArr.length) {
                return false;
            }
            if (zArr[i5]) {
                return true;
            }
            i5++;
        }
    }

    @Override // com.badlogic.gdx.Input
    public boolean isCatchKey(int i4) {
        return false;
    }

    public boolean isConnected() {
        return this.connected;
    }

    @Override // com.badlogic.gdx.Input
    public boolean isCursorCatched() {
        return false;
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
            return this.keyCount > 0;
        }
        if (i4 < 0 || i4 > 255) {
            return false;
        }
        return this.keys[i4];
    }

    @Override // com.badlogic.gdx.Input
    public boolean isPeripheralAvailable(Input.Peripheral peripheral) {
        if (peripheral == Input.Peripheral.Accelerometer || peripheral == Input.Peripheral.Compass) {
            return true;
        }
        if (peripheral == Input.Peripheral.MultitouchScreen) {
            return this.multiTouch;
        }
        return false;
    }

    @Override // com.badlogic.gdx.Input
    public boolean isTouched() {
        return this.isTouched[0];
    }

    @Override // com.badlogic.gdx.Input
    public boolean isTouched(int i4) {
        return this.isTouched[i4];
    }

    @Override // com.badlogic.gdx.Input
    public boolean justTouched() {
        return this.justTouched;
    }

    @Override // com.badlogic.gdx.Input
    public void openTextInputField(NativeInputConfiguration nativeInputConfiguration) {
    }

    /* JADX INFO: Infinite loop detected, blocks: 35, insns: 0 */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0057. Please report as an issue. */
    @Override // java.lang.Runnable
    public void run() {
        KeyEvent keyEvent;
        TouchEvent touchEvent;
        while (true) {
            try {
                this.connected = false;
                RemoteInputListener remoteInputListener = this.listener;
                if (remoteInputListener != null) {
                    remoteInputListener.onDisconnected();
                }
                System.out.println(Application.s("\u09cf") + this.port);
                Socket accept = this.serverSocket.accept();
                accept.setTcpNoDelay(true);
                accept.setSoTimeout(3000);
                this.connected = true;
                RemoteInputListener remoteInputListener2 = this.listener;
                if (remoteInputListener2 != null) {
                    remoteInputListener2.onConnected();
                }
                DataInputStream dataInputStream = new DataInputStream(accept.getInputStream());
                this.multiTouch = dataInputStream.readBoolean();
                while (true) {
                    TouchEvent touchEvent2 = null;
                    switch (dataInputStream.readInt()) {
                        case 0:
                            keyEvent = new KeyEvent();
                            keyEvent.keyCode = dataInputStream.readInt();
                            keyEvent.type = 0;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        case 1:
                            keyEvent = new KeyEvent();
                            keyEvent.keyCode = dataInputStream.readInt();
                            keyEvent.type = 1;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        case 2:
                            keyEvent = new KeyEvent();
                            keyEvent.keyChar = dataInputStream.readChar();
                            keyEvent.type = 2;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        case 3:
                            touchEvent = new TouchEvent();
                            touchEvent.f8805x = (int) ((dataInputStream.readInt() / this.remoteWidth) * Gdx.graphics.getWidth());
                            touchEvent.f8806y = (int) ((dataInputStream.readInt() / this.remoteHeight) * Gdx.graphics.getHeight());
                            touchEvent.pointer = dataInputStream.readInt();
                            touchEvent.type = 0;
                            touchEvent2 = touchEvent;
                            keyEvent = null;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        case 4:
                            touchEvent = new TouchEvent();
                            touchEvent.f8805x = (int) ((dataInputStream.readInt() / this.remoteWidth) * Gdx.graphics.getWidth());
                            touchEvent.f8806y = (int) ((dataInputStream.readInt() / this.remoteHeight) * Gdx.graphics.getHeight());
                            touchEvent.pointer = dataInputStream.readInt();
                            touchEvent.type = 1;
                            touchEvent2 = touchEvent;
                            keyEvent = null;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        case 5:
                            touchEvent = new TouchEvent();
                            touchEvent.f8805x = (int) ((dataInputStream.readInt() / this.remoteWidth) * Gdx.graphics.getWidth());
                            touchEvent.f8806y = (int) ((dataInputStream.readInt() / this.remoteHeight) * Gdx.graphics.getHeight());
                            touchEvent.pointer = dataInputStream.readInt();
                            touchEvent.type = 2;
                            touchEvent2 = touchEvent;
                            keyEvent = null;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        case 6:
                            this.accel[0] = dataInputStream.readFloat();
                            this.accel[1] = dataInputStream.readFloat();
                            this.accel[2] = dataInputStream.readFloat();
                            keyEvent = null;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        case 7:
                            this.compass[0] = dataInputStream.readFloat();
                            this.compass[1] = dataInputStream.readFloat();
                            this.compass[2] = dataInputStream.readFloat();
                            keyEvent = null;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        case 8:
                            this.remoteWidth = dataInputStream.readFloat();
                            this.remoteHeight = dataInputStream.readFloat();
                            keyEvent = null;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        case 9:
                            this.gyrate[0] = dataInputStream.readFloat();
                            this.gyrate[1] = dataInputStream.readFloat();
                            this.gyrate[2] = dataInputStream.readFloat();
                            keyEvent = null;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                        default:
                            keyEvent = null;
                            Gdx.app.postRunnable(new EventTrigger(touchEvent2, keyEvent));
                    }
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
    }

    @Override // com.badlogic.gdx.Input
    public void setCatchKey(int i4, boolean z4) {
    }

    @Override // com.badlogic.gdx.Input
    public void setCursorCatched(boolean z4) {
    }

    @Override // com.badlogic.gdx.Input
    public void setCursorPosition(int i4, int i5) {
    }

    @Override // com.badlogic.gdx.Input
    public void setInputProcessor(InputProcessor inputProcessor) {
        this.processor = inputProcessor;
    }

    @Override // com.badlogic.gdx.Input
    public void setKeyboardHeightObserver(Input.KeyboardHeightObserver keyboardHeightObserver) {
    }

    @Override // com.badlogic.gdx.Input
    public void setOnscreenKeyboardVisible(boolean z4) {
    }

    @Override // com.badlogic.gdx.Input
    public void setOnscreenKeyboardVisible(boolean z4, Input.OnscreenKeyboardType onscreenKeyboardType) {
    }

    @Override // com.badlogic.gdx.Input
    public void vibrate(int i4) {
    }

    @Override // com.badlogic.gdx.Input
    public void vibrate(int i4, int i5, boolean z4) {
    }

    @Override // com.badlogic.gdx.Input
    public void vibrate(int i4, boolean z4) {
    }

    @Override // com.badlogic.gdx.Input
    public void vibrate(Input.VibrationType vibrationType) {
    }
}
