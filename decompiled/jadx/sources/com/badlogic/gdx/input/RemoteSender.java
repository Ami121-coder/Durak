package com.badlogic.gdx.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.google.android.play.core.common.Application;
import java.io.DataOutputStream;
import java.net.Socket;

/* loaded from: classes.dex */
public class RemoteSender implements InputProcessor {
    public static final int ACCEL = 6;
    public static final int COMPASS = 7;
    public static final int GYRO = 9;
    public static final int KEY_DOWN = 0;
    public static final int KEY_TYPED = 2;
    public static final int KEY_UP = 1;
    public static final int SIZE = 8;
    public static final int TOUCH_DOWN = 3;
    public static final int TOUCH_DRAGGED = 5;
    public static final int TOUCH_UP = 4;
    private boolean connected;
    private DataOutputStream out;

    public RemoteSender(String str, int i4) {
        this.connected = false;
        try {
            Socket socket = new Socket(str, i4);
            socket.setTcpNoDelay(true);
            socket.setSoTimeout(3000);
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            this.out = dataOutputStream;
            dataOutputStream.writeBoolean(Gdx.input.isPeripheralAvailable(Input.Peripheral.MultitouchScreen));
            this.connected = true;
            Gdx.input.setInputProcessor(this);
        } catch (Exception unused) {
            Gdx.app.log(Application.s("\u09d2"), Application.s("\u09d0") + str + Application.s("\u09d1") + i4);
        }
    }

    public boolean isConnected() {
        boolean z4;
        synchronized (this) {
            z4 = this.connected;
        }
        return z4;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean keyDown(int i4) {
        synchronized (this) {
            try {
                if (!this.connected) {
                    return false;
                }
                try {
                    this.out.writeInt(0);
                    this.out.writeInt(i4);
                } finally {
                    synchronized (this) {
                        return false;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean keyTyped(char c2) {
        synchronized (this) {
            try {
                if (!this.connected) {
                    return false;
                }
                try {
                    this.out.writeInt(2);
                    this.out.writeChar(c2);
                } finally {
                    synchronized (this) {
                        return false;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean keyUp(int i4) {
        synchronized (this) {
            try {
                if (!this.connected) {
                    return false;
                }
                try {
                    this.out.writeInt(1);
                    this.out.writeInt(i4);
                } finally {
                    synchronized (this) {
                        return false;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean mouseMoved(int i4, int i5) {
        return false;
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean scrolled(float f4, float f5) {
        return false;
    }

    public void sendUpdate() {
        synchronized (this) {
            try {
                if (this.connected) {
                    try {
                        this.out.writeInt(6);
                        this.out.writeFloat(Gdx.input.getAccelerometerX());
                        this.out.writeFloat(Gdx.input.getAccelerometerY());
                        this.out.writeFloat(Gdx.input.getAccelerometerZ());
                        this.out.writeInt(7);
                        this.out.writeFloat(Gdx.input.getAzimuth());
                        this.out.writeFloat(Gdx.input.getPitch());
                        this.out.writeFloat(Gdx.input.getRoll());
                        this.out.writeInt(8);
                        this.out.writeFloat(Gdx.graphics.getWidth());
                        this.out.writeFloat(Gdx.graphics.getHeight());
                        this.out.writeInt(9);
                        this.out.writeFloat(Gdx.input.getGyroscopeX());
                        this.out.writeFloat(Gdx.input.getGyroscopeY());
                        this.out.writeFloat(Gdx.input.getGyroscopeZ());
                    } catch (Throwable unused) {
                        this.out = null;
                        this.connected = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchCancelled(int i4, int i5, int i6, int i7) {
        return touchUp(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchDown(int i4, int i5, int i6, int i7) {
        synchronized (this) {
            try {
                if (!this.connected) {
                    return false;
                }
                try {
                    this.out.writeInt(3);
                    this.out.writeInt(i4);
                    this.out.writeInt(i5);
                    this.out.writeInt(i6);
                } finally {
                    synchronized (this) {
                        return false;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchDragged(int i4, int i5, int i6) {
        synchronized (this) {
            try {
                if (!this.connected) {
                    return false;
                }
                try {
                    this.out.writeInt(5);
                    this.out.writeInt(i4);
                    this.out.writeInt(i5);
                    this.out.writeInt(i6);
                } finally {
                    synchronized (this) {
                        return false;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.badlogic.gdx.InputProcessor
    public boolean touchUp(int i4, int i5, int i6, int i7) {
        synchronized (this) {
            try {
                if (!this.connected) {
                    return false;
                }
                try {
                    this.out.writeInt(4);
                    this.out.writeInt(i4);
                    this.out.writeInt(i5);
                    this.out.writeInt(i6);
                } finally {
                    synchronized (this) {
                        return false;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
