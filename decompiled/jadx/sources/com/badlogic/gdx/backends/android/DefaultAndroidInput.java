package com.badlogic.gdx.backends.android;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.badlogic.gdx.AbstractInput;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.backends.android.keyboardheight.KeyboardHeightObserver;
import com.badlogic.gdx.backends.android.keyboardheight.KeyboardHeightProvider;
import com.badlogic.gdx.backends.android.keyboardheight.StandardKeyboardHeightProvider;
import com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20;
import com.badlogic.gdx.input.NativeInputConfiguration;
import com.badlogic.gdx.input.TextInputWrapper;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Pool;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class DefaultAndroidInput extends AbstractInput implements AndroidInput, KeyboardHeightObserver {
    public static final int NUM_TOUCHES = 20;
    final float[] R;
    public boolean accelerometerAvailable;
    private SensorEventListener accelerometerListener;
    protected final float[] accelerometerValues;
    final Application app;
    private float azimuth;
    int[] button;
    boolean closeTriggered;
    private boolean compassAvailable;
    private SensorEventListener compassListener;
    private final AndroidApplicationConfiguration config;
    final Context context;
    private long currentEventTimeStamp;
    int[] deltaX;
    int[] deltaY;
    private final ArrayList<View.OnGenericMotionListener> genericMotionListeners;
    public boolean gyroscopeAvailable;
    private SensorEventListener gyroscopeListener;
    protected final float[] gyroscopeValues;
    private Handler handle;
    protected final AndroidHaptics haptics;
    final boolean hasMultitouch;
    private boolean[] justPressedButtons;
    private boolean justTouched;
    ArrayList<KeyEvent> keyEvents;
    ArrayList<View.OnKeyListener> keyListeners;
    boolean keyboardAvailable;
    protected final float[] magneticFieldValues;
    private SensorManager manager;
    private final AndroidMouseHandler mouseHandler;
    private boolean multiline;
    protected final Input.Orientation nativeOrientation;
    private Input.KeyboardHeightObserver observer;
    private boolean onscreenVisible;
    final float[] orientation;
    private float pitch;
    private PredictiveBackHandler predictiveBackHandler;
    float[] pressure;
    private InputProcessor processor;
    int[] realId;
    private RelativeLayout relativeLayoutField;
    boolean requestFocus;
    private float roll;
    private boolean rotationVectorAvailable;
    private SensorEventListener rotationVectorListener;
    protected final float[] rotationVectorValues;
    private int sleepTime;
    private TextInputWrapper textInputWrapper;
    ArrayList<TouchEvent> touchEvents;
    protected final AndroidTouchHandler touchHandler;
    int[] touchX;
    int[] touchY;
    boolean[] touched;
    Pool<KeyEvent> usedKeyEvents;
    Pool<TouchEvent> usedTouchEvents;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.badlogic.gdx.backends.android.DefaultAndroidInput$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String val$hint;
        final /* synthetic */ Input.OnscreenKeyboardType val$keyboardType;
        final /* synthetic */ Input.TextInputListener val$listener;
        final /* synthetic */ String val$text;
        final /* synthetic */ String val$title;

        AnonymousClass3(String str, Input.OnscreenKeyboardType onscreenKeyboardType, String str2, String str3, Input.TextInputListener textInputListener) {
            this.val$title = str;
            this.val$keyboardType = onscreenKeyboardType;
            this.val$hint = str2;
            this.val$text = str3;
            this.val$listener = textInputListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder builder = new AlertDialog.Builder(DefaultAndroidInput.this.context);
            builder.setTitle(this.val$title);
            final EditText editText = new EditText(DefaultAndroidInput.this.context);
            Input.OnscreenKeyboardType onscreenKeyboardType = this.val$keyboardType;
            if (onscreenKeyboardType != Input.OnscreenKeyboardType.Default) {
                editText.setInputType(DefaultAndroidInput.getAndroidInputType(onscreenKeyboardType, false));
            }
            editText.setHint(this.val$hint);
            editText.setText(this.val$text);
            editText.setSingleLine();
            if (this.val$keyboardType == Input.OnscreenKeyboardType.Password) {
                editText.setTransformationMethod(new PasswordTransformationMethod());
            }
            builder.setView(editText);
            builder.setPositiveButton(DefaultAndroidInput.this.context.getString(android.R.string.ok), new DialogInterface.OnClickListener() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.3.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i4) {
                    Gdx.app.postRunnable(new Runnable() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.3.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            AnonymousClass3.this.val$listener.input(editText.getText().toString());
                        }
                    });
                }
            });
            builder.setNegativeButton(DefaultAndroidInput.this.context.getString(android.R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.3.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i4) {
                    Gdx.app.postRunnable(new Runnable() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.3.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass3.this.val$listener.canceled();
                        }
                    });
                }
            });
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.3.3
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    Gdx.app.postRunnable(new Runnable() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.3.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass3.this.val$listener.canceled();
                        }
                    });
                }
            });
            builder.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.badlogic.gdx.backends.android.DefaultAndroidInput$8, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass8 implements Runnable {
        final /* synthetic */ boolean val$sendReturn;

        /* renamed from: com.badlogic.gdx.backends.android.DefaultAndroidInput$8$1, reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ int val$selection;
            final /* synthetic */ String val$text;
            final /* synthetic */ View val$view;
            TextInputWrapper wrapper;

            AnonymousClass1(String str, int i4, View view) {
                this.val$text = str;
                this.val$selection = i4;
                this.val$view = view;
                this.wrapper = DefaultAndroidInput.this.textInputWrapper;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.wrapper.setText(this.val$text);
                this.wrapper.setPosition(this.val$selection);
                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                if (anonymousClass8.val$sendReturn) {
                    DefaultAndroidInput.this.getInputProcessor().keyDown(66);
                    DefaultAndroidInput.this.getInputProcessor().keyTyped('\r');
                }
                Gdx.app.postRunnable(new Runnable() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.8.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AnonymousClass1.this.wrapper.shouldClose()) {
                            DefaultAndroidInput.this.handle.post(new Runnable() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.8.1.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((InputMethodManager) DefaultAndroidInput.this.context.getSystemService(com.google.android.play.core.common.Application.s("Ԉ"))).hideSoftInputFromWindow(AnonymousClass1.this.val$view.getWindowToken(), 0);
                                }
                            });
                        }
                    }
                });
            }
        }

        AnonymousClass8(boolean z4) {
            this.val$sendReturn = z4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!DefaultAndroidInput.this.isNativeInputOpen()) {
                DefaultAndroidInput.this.closeTriggered = false;
                return;
            }
            View view = ((AndroidGraphics) DefaultAndroidInput.this.app.getGraphics()).getView();
            view.requestFocus();
            AutoCompleteTextView editTextForNativeInput = DefaultAndroidInput.this.getEditTextForNativeInput();
            Gdx.app.postRunnable(new AnonymousClass1(editTextForNativeInput.getText().toString(), editTextForNativeInput.getSelectionStart(), view));
            if (DefaultAndroidInput.this.relativeLayoutField.getChildCount() > 1) {
                DefaultAndroidInput.this.relativeLayoutField.removeViews(1, DefaultAndroidInput.this.relativeLayoutField.getChildCount() - 1);
            }
            DefaultAndroidInput.this.relativeLayoutField.setVisibility(4);
            DefaultAndroidInput.this.closeTriggered = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.badlogic.gdx.backends.android.DefaultAndroidInput$9, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$Input$OnscreenKeyboardType;

        static {
            int[] iArr = new int[Input.OnscreenKeyboardType.values().length];
            $SwitchMap$com$badlogic$gdx$Input$OnscreenKeyboardType = iArr;
            try {
                iArr[Input.OnscreenKeyboardType.NumberPad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$Input$OnscreenKeyboardType[Input.OnscreenKeyboardType.PhonePad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$Input$OnscreenKeyboardType[Input.OnscreenKeyboardType.Email.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$Input$OnscreenKeyboardType[Input.OnscreenKeyboardType.Password.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$Input$OnscreenKeyboardType[Input.OnscreenKeyboardType.URI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class KeyEvent {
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

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(33)
    /* loaded from: classes.dex */
    public class PredictiveBackHandler {
        private final OnBackInvokedCallback callback;
        private final OnBackInvokedDispatcher dispatcher;

        private PredictiveBackHandler() {
            OnBackInvokedDispatcher onBackInvokedDispatcher;
            onBackInvokedDispatcher = ((Activity) DefaultAndroidInput.this.context).getOnBackInvokedDispatcher();
            this.dispatcher = onBackInvokedDispatcher;
            this.callback = new OnBackInvokedCallback() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.PredictiveBackHandler.1
                public void onBackInvoked() {
                    if (DefaultAndroidInput.this.processor != null) {
                        DefaultAndroidInput.this.processor.keyDown(4);
                    }
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void register() {
            this.dispatcher.registerOnBackInvokedCallback(0, this.callback);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void unregister() {
            this.dispatcher.unregisterOnBackInvokedCallback(this.callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class SensorListener implements SensorEventListener {
        public SensorListener() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i4) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                DefaultAndroidInput defaultAndroidInput = DefaultAndroidInput.this;
                if (defaultAndroidInput.nativeOrientation == Input.Orientation.Portrait) {
                    float[] fArr = sensorEvent.values;
                    float[] fArr2 = defaultAndroidInput.accelerometerValues;
                    System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                } else {
                    float[] fArr3 = defaultAndroidInput.accelerometerValues;
                    float[] fArr4 = sensorEvent.values;
                    fArr3[0] = fArr4[1];
                    fArr3[1] = -fArr4[0];
                    fArr3[2] = fArr4[2];
                }
            }
            if (sensorEvent.sensor.getType() == 2) {
                float[] fArr5 = sensorEvent.values;
                float[] fArr6 = DefaultAndroidInput.this.magneticFieldValues;
                System.arraycopy(fArr5, 0, fArr6, 0, fArr6.length);
            }
            if (sensorEvent.sensor.getType() == 4) {
                DefaultAndroidInput defaultAndroidInput2 = DefaultAndroidInput.this;
                if (defaultAndroidInput2.nativeOrientation == Input.Orientation.Portrait) {
                    float[] fArr7 = sensorEvent.values;
                    float[] fArr8 = defaultAndroidInput2.gyroscopeValues;
                    System.arraycopy(fArr7, 0, fArr8, 0, fArr8.length);
                } else {
                    float[] fArr9 = defaultAndroidInput2.gyroscopeValues;
                    float[] fArr10 = sensorEvent.values;
                    fArr9[0] = fArr10[1];
                    fArr9[1] = -fArr10[0];
                    fArr9[2] = fArr10[2];
                }
            }
            if (sensorEvent.sensor.getType() == 11) {
                DefaultAndroidInput defaultAndroidInput3 = DefaultAndroidInput.this;
                if (defaultAndroidInput3.nativeOrientation == Input.Orientation.Portrait) {
                    float[] fArr11 = sensorEvent.values;
                    float[] fArr12 = defaultAndroidInput3.rotationVectorValues;
                    System.arraycopy(fArr11, 0, fArr12, 0, fArr12.length);
                } else {
                    float[] fArr13 = defaultAndroidInput3.rotationVectorValues;
                    float[] fArr14 = sensorEvent.values;
                    fArr13[0] = fArr14[1];
                    fArr13[1] = -fArr14[0];
                    fArr13[2] = fArr14[2];
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class TouchEvent {
        static final int TOUCH_CANCELLED = 5;
        static final int TOUCH_DOWN = 0;
        static final int TOUCH_DRAGGED = 2;
        static final int TOUCH_MOVED = 4;
        static final int TOUCH_SCROLLED = 3;
        static final int TOUCH_UP = 1;
        int button;
        int pointer;
        int scrollAmountX;
        int scrollAmountY;
        long timeStamp;
        int type;

        /* renamed from: x, reason: collision with root package name */
        int f8769x;

        /* renamed from: y, reason: collision with root package name */
        int f8770y;

        TouchEvent() {
        }
    }

    public DefaultAndroidInput(Application application, Context context, Object obj, AndroidApplicationConfiguration androidApplicationConfiguration) {
        int i4 = 16;
        int i5 = AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;
        this.usedKeyEvents = new Pool<KeyEvent>(i4, i5) { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.badlogic.gdx.utils.Pool
            public KeyEvent newObject() {
                return new KeyEvent();
            }
        };
        this.usedTouchEvents = new Pool<TouchEvent>(i4, i5) { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.badlogic.gdx.utils.Pool
            public TouchEvent newObject() {
                return new TouchEvent();
            }
        };
        this.keyListeners = new ArrayList<>();
        this.keyEvents = new ArrayList<>();
        this.touchEvents = new ArrayList<>();
        this.touchX = new int[20];
        this.touchY = new int[20];
        this.deltaX = new int[20];
        this.deltaY = new int[20];
        this.touched = new boolean[20];
        this.button = new int[20];
        this.realId = new int[20];
        this.pressure = new float[20];
        this.justPressedButtons = new boolean[20];
        int i6 = 0;
        this.accelerometerAvailable = false;
        this.accelerometerValues = new float[3];
        this.gyroscopeAvailable = false;
        this.gyroscopeValues = new float[3];
        this.sleepTime = 0;
        this.compassAvailable = false;
        this.rotationVectorAvailable = false;
        this.magneticFieldValues = new float[3];
        this.rotationVectorValues = new float[3];
        this.azimuth = 0.0f;
        this.pitch = 0.0f;
        this.roll = 0.0f;
        this.justTouched = false;
        this.currentEventTimeStamp = 0L;
        this.genericMotionListeners = new ArrayList<>();
        this.requestFocus = true;
        this.onscreenVisible = false;
        this.relativeLayoutField = null;
        this.closeTriggered = false;
        this.R = new float[9];
        this.orientation = new float[3];
        if (obj instanceof View) {
            View view = (View) obj;
            view.setOnKeyListener(this);
            view.setOnTouchListener(this);
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            view.setOnGenericMotionListener(this);
        }
        this.config = androidApplicationConfiguration;
        this.mouseHandler = new AndroidMouseHandler();
        while (true) {
            int[] iArr = this.realId;
            if (i6 >= iArr.length) {
                break;
            }
            iArr[i6] = -1;
            i6++;
        }
        this.handle = new Handler();
        this.app = application;
        this.context = context;
        this.sleepTime = androidApplicationConfiguration.touchSleepTime;
        AndroidTouchHandler androidTouchHandler = new AndroidTouchHandler();
        this.touchHandler = androidTouchHandler;
        this.hasMultitouch = androidTouchHandler.supportsMultitouch(context);
        this.haptics = new AndroidHaptics(context);
        if (Build.VERSION.SDK_INT >= 33 && (context instanceof Activity)) {
            this.predictiveBackHandler = new PredictiveBackHandler();
        }
        int rotation = getRotation();
        Graphics.DisplayMode displayMode = application.getGraphics().getDisplayMode();
        if (((rotation == 0 || rotation == 180) && displayMode.width >= displayMode.height) || ((rotation == 90 || rotation == 270) && displayMode.width <= displayMode.height)) {
            this.nativeOrientation = Input.Orientation.Landscape;
        } else {
            this.nativeOrientation = Input.Orientation.Portrait;
        }
        setCatchKey(255, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createDefaultEditText() {
        ViewGroup viewGroup = (ViewGroup) ((AndroidGraphics) this.app.getGraphics()).getView().getParent();
        final RelativeLayout relativeLayout = new RelativeLayout(this.context);
        relativeLayout.setGravity(80);
        relativeLayout.setBackgroundColor(0);
        AutoCompleteTextView autoCompleteTextView = new AutoCompleteTextView(this.context) { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.6
            private int count = 0;

            @Override // android.widget.TextView, android.view.View
            public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
                return new InputConnectionWrapper(super.onCreateInputConnection(editorInfo), true) { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.6.1
                    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                    public boolean sendKeyEvent(android.view.KeyEvent keyEvent) {
                        if (DefaultAndroidInput.this.multiline && keyEvent.getAction() == 0) {
                            if (keyEvent.getKeyCode() == 67) {
                                super.deleteSurroundingText(1, 0);
                                return true;
                            }
                            if (keyEvent.getKeyCode() == 66) {
                                commitText(com.google.android.play.core.common.Application.s("Ԇ"), 0);
                                return true;
                            }
                        }
                        return super.sendKeyEvent(keyEvent);
                    }
                };
            }

            @Override // android.widget.AutoCompleteTextView, android.widget.Filter.FilterListener
            public void onFilterComplete(int i4) {
                this.count = i4;
                super.onFilterComplete(i4);
            }

            @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
            public boolean onKeyPreIme(int i4, android.view.KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    Gdx.input.closeTextInputField(false);
                }
                return super.onKeyPreIme(i4, keyEvent);
            }

            @Override // android.widget.AutoCompleteTextView
            public void showDropDown() {
                int i4 = this.count * 165;
                if (i4 > (relativeLayout.getHeight() + relativeLayout.getY()) - getHeight()) {
                    i4 = (int) ((relativeLayout.getHeight() + relativeLayout.getY()) - getHeight());
                }
                if (i4 > 0) {
                    setDropDownHeight(i4);
                }
                setDropDownVerticalOffset((-getDropDownHeight()) - getHeight());
                setDropDownWidth((int) (getWidth() * relativeLayout.getScaleX()));
                super.showDropDown();
            }
        };
        autoCompleteTextView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        relativeLayout.setVisibility(4);
        relativeLayout.addView(autoCompleteTextView);
        relativeLayout.requestLayout();
        viewGroup.addView(relativeLayout);
        this.relativeLayoutField = relativeLayout;
    }

    public static int getAndroidInputType(Input.OnscreenKeyboardType onscreenKeyboardType, boolean z4) {
        int i4 = AnonymousClass9.$SwitchMap$com$badlogic$gdx$Input$OnscreenKeyboardType[onscreenKeyboardType.ordinal()];
        if (i4 == 1) {
            return 2;
        }
        if (i4 == 2) {
            return 3;
        }
        if (i4 == 3) {
            return 33;
        }
        if (i4 == 4) {
            return Input.Keys.CONTROL_LEFT;
        }
        if (i4 != 5) {
            return z4 ? 524433 : 1;
        }
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AutoCompleteTextView getEditTextForNativeInput() {
        return (AutoCompleteTextView) this.relativeLayoutField.getChildAt(0);
    }

    private int getSoftButtonsBarHeight() {
        AndroidApplication androidApplication = (AndroidApplication) Gdx.app;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        androidApplication.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i4 = displayMetrics.heightPixels;
        androidApplication.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i5 = displayMetrics.heightPixels;
        if (i5 > i4) {
            return i5 - i4;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNativeInputOpen() {
        RelativeLayout relativeLayout = this.relativeLayoutField;
        return relativeLayout != null && relativeLayout.getVisibility() == 0;
    }

    private float[] resize(float[] fArr) {
        float[] fArr2 = new float[fArr.length + 2];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        return fArr2;
    }

    private int[] resize(int[] iArr) {
        int[] iArr2 = new int[iArr.length + 2];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    private boolean[] resize(boolean[] zArr) {
        boolean[] zArr2 = new boolean[zArr.length + 2];
        System.arraycopy(zArr, 0, zArr2, 0, zArr.length);
        return zArr2;
    }

    private void updateOrientation() {
        if (this.rotationVectorAvailable) {
            SensorManager.getRotationMatrixFromVector(this.R, this.rotationVectorValues);
        } else if (!SensorManager.getRotationMatrix(this.R, null, this.accelerometerValues, this.magneticFieldValues)) {
            return;
        }
        SensorManager.getOrientation(this.R, this.orientation);
        this.azimuth = (float) Math.toDegrees(this.orientation[0]);
        this.pitch = (float) Math.toDegrees(this.orientation[1]);
        this.roll = (float) Math.toDegrees(this.orientation[2]);
    }

    @Override // com.badlogic.gdx.backends.android.AndroidInput
    public void addGenericMotionListener(View.OnGenericMotionListener onGenericMotionListener) {
        this.genericMotionListeners.add(onGenericMotionListener);
    }

    @Override // com.badlogic.gdx.backends.android.AndroidInput
    public void addKeyListener(View.OnKeyListener onKeyListener) {
        this.keyListeners.add(onKeyListener);
    }

    @Override // com.badlogic.gdx.Input
    public void closeTextInputField(boolean z4) {
        if (!this.closeTriggered && isNativeInputOpen()) {
            this.closeTriggered = true;
            this.handle.post(new AnonymousClass8(z4));
        }
    }

    @Override // com.badlogic.gdx.Input
    public float getAccelerometerX() {
        return this.accelerometerValues[0];
    }

    @Override // com.badlogic.gdx.Input
    public float getAccelerometerY() {
        return this.accelerometerValues[1];
    }

    @Override // com.badlogic.gdx.Input
    public float getAccelerometerZ() {
        return this.accelerometerValues[2];
    }

    @Override // com.badlogic.gdx.Input
    public float getAzimuth() {
        if (!this.compassAvailable && !this.rotationVectorAvailable) {
            return 0.0f;
        }
        updateOrientation();
        return this.azimuth;
    }

    @Override // com.badlogic.gdx.Input
    public long getCurrentEventTime() {
        return this.currentEventTimeStamp;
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

    public int getFreePointerIndex() {
        int length = this.realId.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (this.realId[i4] == -1) {
                return i4;
            }
        }
        this.pressure = resize(this.pressure);
        this.realId = resize(this.realId);
        this.touchX = resize(this.touchX);
        this.touchY = resize(this.touchY);
        this.deltaX = resize(this.deltaX);
        this.deltaY = resize(this.deltaY);
        this.touched = resize(this.touched);
        this.button = resize(this.button);
        return length;
    }

    @Override // com.badlogic.gdx.Input
    public float getGyroscopeX() {
        return this.gyroscopeValues[0];
    }

    @Override // com.badlogic.gdx.Input
    public float getGyroscopeY() {
        return this.gyroscopeValues[1];
    }

    @Override // com.badlogic.gdx.Input
    public float getGyroscopeZ() {
        return this.gyroscopeValues[2];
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
        return this.nativeOrientation;
    }

    @Override // com.badlogic.gdx.Input
    public float getPitch() {
        if (!this.compassAvailable && !this.rotationVectorAvailable) {
            return 0.0f;
        }
        updateOrientation();
        return this.pitch;
    }

    @Override // com.badlogic.gdx.Input
    public float getPressure() {
        return getPressure(0);
    }

    @Override // com.badlogic.gdx.Input
    public float getPressure(int i4) {
        return this.pressure[i4];
    }

    @Override // com.badlogic.gdx.Input
    public float getRoll() {
        if (!this.compassAvailable && !this.rotationVectorAvailable) {
            return 0.0f;
        }
        updateOrientation();
        return this.roll;
    }

    @Override // com.badlogic.gdx.Input
    public int getRotation() {
        Context context = this.context;
        int rotation = context instanceof Activity ? ((Activity) context).getWindowManager().getDefaultDisplay().getRotation() : ((WindowManager) context.getSystemService(com.google.android.play.core.common.Application.s("ԉ"))).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    @Override // com.badlogic.gdx.Input
    public void getRotationMatrix(float[] fArr) {
        if (this.rotationVectorAvailable) {
            SensorManager.getRotationMatrixFromVector(fArr, this.rotationVectorValues);
        } else {
            SensorManager.getRotationMatrix(fArr, null, this.accelerometerValues, this.magneticFieldValues);
        }
    }

    @Override // com.badlogic.gdx.Input
    public void getTextInput(Input.TextInputListener textInputListener, String str, String str2, String str3) {
        getTextInput(textInputListener, str, str2, str3, Input.OnscreenKeyboardType.Default);
    }

    @Override // com.badlogic.gdx.Input
    public void getTextInput(Input.TextInputListener textInputListener, String str, String str2, String str3, Input.OnscreenKeyboardType onscreenKeyboardType) {
        this.handle.post(new AnonymousClass3(str, onscreenKeyboardType, str3, str2, textInputListener));
    }

    @Override // com.badlogic.gdx.Input
    public int getX() {
        int i4;
        synchronized (this) {
            i4 = this.touchX[0];
        }
        return i4;
    }

    @Override // com.badlogic.gdx.Input
    public int getX(int i4) {
        int i5;
        synchronized (this) {
            i5 = this.touchX[i4];
        }
        return i5;
    }

    @Override // com.badlogic.gdx.Input
    public int getY() {
        int i4;
        synchronized (this) {
            i4 = this.touchY[0];
        }
        return i4;
    }

    @Override // com.badlogic.gdx.Input
    public int getY(int i4) {
        int i5;
        synchronized (this) {
            i5 = this.touchY[i4];
        }
        return i5;
    }

    @Override // com.badlogic.gdx.Input
    public boolean isButtonJustPressed(int i4) {
        if (i4 < 0 || i4 > 20) {
            return false;
        }
        return this.justPressedButtons[i4];
    }

    @Override // com.badlogic.gdx.Input
    public boolean isButtonPressed(int i4) {
        synchronized (this) {
            try {
                boolean z4 = true;
                if (this.hasMultitouch) {
                    for (int i5 = 0; i5 < 20; i5++) {
                        if (this.touched[i5] && this.button[i5] == i4) {
                            return true;
                        }
                    }
                }
                if (!this.touched[0] || this.button[0] != i4) {
                    z4 = false;
                }
                return z4;
            } finally {
            }
        }
    }

    @Override // com.badlogic.gdx.Input
    public boolean isCursorCatched() {
        return false;
    }

    @Override // com.badlogic.gdx.Input
    public boolean isPeripheralAvailable(Input.Peripheral peripheral) {
        if (peripheral == Input.Peripheral.Accelerometer) {
            return this.accelerometerAvailable;
        }
        if (peripheral == Input.Peripheral.Gyroscope) {
            return this.gyroscopeAvailable;
        }
        if (peripheral == Input.Peripheral.Compass) {
            return this.compassAvailable;
        }
        if (peripheral == Input.Peripheral.HardwareKeyboard) {
            return this.keyboardAvailable;
        }
        if (peripheral == Input.Peripheral.OnscreenKeyboard) {
            return true;
        }
        return peripheral == Input.Peripheral.Vibrator ? this.haptics.hasVibratorAvailable() : peripheral == Input.Peripheral.HapticFeedback ? this.haptics.hasHapticsSupport() : peripheral == Input.Peripheral.MultitouchScreen ? this.hasMultitouch : peripheral == Input.Peripheral.RotationVector ? this.rotationVectorAvailable : peripheral == Input.Peripheral.Pressure;
    }

    @Override // com.badlogic.gdx.Input
    public boolean isTouched() {
        synchronized (this) {
            try {
                if (this.hasMultitouch) {
                    for (int i4 = 0; i4 < 20; i4++) {
                        if (this.touched[i4]) {
                            return true;
                        }
                    }
                }
                return this.touched[0];
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.badlogic.gdx.Input
    public boolean isTouched(int i4) {
        boolean z4;
        synchronized (this) {
            z4 = this.touched[i4];
        }
        return z4;
    }

    @Override // com.badlogic.gdx.Input
    public boolean justTouched() {
        return this.justTouched;
    }

    public int lookUpPointerIndex(int i4) {
        int length = this.realId.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (this.realId[i5] == i4) {
                return i5;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < length; i6++) {
            sb.append(i6 + com.google.android.play.core.common.Application.s("Ԋ") + this.realId[i6] + com.google.android.play.core.common.Application.s("ԋ"));
        }
        Gdx.app.log(com.google.android.play.core.common.Application.s("Ԏ"), com.google.android.play.core.common.Application.s("Ԍ") + i4 + com.google.android.play.core.common.Application.s("ԍ") + sb.toString());
        return -1;
    }

    @Override // com.badlogic.gdx.backends.android.AndroidInput
    public void onDreamingStarted() {
        registerSensorListeners();
    }

    @Override // com.badlogic.gdx.backends.android.AndroidInput
    public void onDreamingStopped() {
        unregisterSensorListeners();
    }

    @Override // android.view.View.OnGenericMotionListener
    public boolean onGenericMotion(View view, MotionEvent motionEvent) {
        if (this.mouseHandler.onGenericMotion(motionEvent, this)) {
            return true;
        }
        int size = this.genericMotionListeners.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (this.genericMotionListeners.get(i4).onGenericMotion(view, motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i4, android.view.KeyEvent keyEvent) {
        int size = this.keyListeners.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (this.keyListeners.get(i5).onKey(view, i4, keyEvent)) {
                return true;
            }
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() > 0) {
            return isCatchKey(i4);
        }
        synchronized (this) {
            try {
                if (keyEvent.getKeyCode() == 0 && keyEvent.getAction() == 2) {
                    String characters = keyEvent.getCharacters();
                    for (int i6 = 0; i6 < characters.length(); i6++) {
                        KeyEvent obtain = this.usedKeyEvents.obtain();
                        obtain.timeStamp = System.nanoTime();
                        obtain.keyCode = 0;
                        obtain.keyChar = characters.charAt(i6);
                        obtain.type = 2;
                        this.keyEvents.add(obtain);
                    }
                    return false;
                }
                char unicodeChar = (char) keyEvent.getUnicodeChar();
                if (i4 == 67) {
                    unicodeChar = '\b';
                }
                if (keyEvent.getKeyCode() >= 0 && keyEvent.getKeyCode() <= 255) {
                    int action = keyEvent.getAction();
                    if (action == 0) {
                        KeyEvent obtain2 = this.usedKeyEvents.obtain();
                        obtain2.timeStamp = System.nanoTime();
                        obtain2.keyChar = (char) 0;
                        obtain2.keyCode = keyEvent.getKeyCode();
                        obtain2.type = 0;
                        if (i4 == 4 && keyEvent.isAltPressed()) {
                            obtain2.keyCode = 255;
                            i4 = 255;
                        }
                        this.keyEvents.add(obtain2);
                        boolean[] zArr = this.pressedKeys;
                        int i7 = obtain2.keyCode;
                        if (!zArr[i7]) {
                            this.pressedKeyCount++;
                            zArr[i7] = true;
                        }
                    } else if (action == 1) {
                        long nanoTime = System.nanoTime();
                        KeyEvent obtain3 = this.usedKeyEvents.obtain();
                        obtain3.timeStamp = nanoTime;
                        obtain3.keyChar = (char) 0;
                        obtain3.keyCode = keyEvent.getKeyCode();
                        obtain3.type = 1;
                        if (i4 == 4 && keyEvent.isAltPressed()) {
                            obtain3.keyCode = 255;
                            i4 = 255;
                        }
                        this.keyEvents.add(obtain3);
                        KeyEvent obtain4 = this.usedKeyEvents.obtain();
                        obtain4.timeStamp = nanoTime;
                        obtain4.keyChar = unicodeChar;
                        obtain4.keyCode = 0;
                        obtain4.type = 2;
                        this.keyEvents.add(obtain4);
                        if (i4 == 255) {
                            boolean[] zArr2 = this.pressedKeys;
                            if (zArr2[255]) {
                                this.pressedKeyCount--;
                                zArr2[255] = false;
                            }
                        } else if (this.pressedKeys[keyEvent.getKeyCode()]) {
                            this.pressedKeyCount--;
                            this.pressedKeys[keyEvent.getKeyCode()] = false;
                        }
                    }
                    this.app.getGraphics().requestRendering();
                    return isCatchKey(i4);
                }
                return false;
            } finally {
            }
        }
    }

    @Override // com.badlogic.gdx.backends.android.keyboardheight.KeyboardHeightObserver
    public void onKeyboardHeightChanged(int i4, int i5, int i6, int i7) {
        KeyboardHeightProvider keyboardHeightProvider = ((AndroidApplication) this.app).getKeyboardHeightProvider();
        boolean z4 = keyboardHeightProvider instanceof StandardKeyboardHeightProvider;
        if (this.config.useImmersiveMode && z4) {
            i4 += getSoftButtonsBarHeight();
        }
        if (!isNativeInputOpen()) {
            Input.KeyboardHeightObserver keyboardHeightObserver = this.observer;
            if (keyboardHeightObserver != null) {
                keyboardHeightObserver.onKeyboardHeightChanged(i4);
                return;
            }
            return;
        }
        if (i4 != 0) {
            Input.KeyboardHeightObserver keyboardHeightObserver2 = this.observer;
            if (keyboardHeightObserver2 != null) {
                keyboardHeightObserver2.onKeyboardHeightChanged(getEditTextForNativeInput().getHeight() + i4);
            }
            this.relativeLayoutField.setX(0.0f);
            this.relativeLayoutField.setScaleX(1.0f);
            this.relativeLayoutField.setY(0.0f);
            if ((((Activity) this.context).getWindow().getAttributes().softInputMode & 240) != 48) {
                i4 = 0;
            }
            this.relativeLayoutField.animate().y(-i4).scaleX(((Gdx.graphics.getWidth() - i6) - i5) / Gdx.graphics.getWidth()).x((i5 - i6) / 2.0f).setDuration(100L).setListener(new Animator.AnimatorListener() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (DefaultAndroidInput.this.getEditTextForNativeInput().isPopupShowing()) {
                        DefaultAndroidInput.this.getEditTextForNativeInput().showDropDown();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
            return;
        }
        if (!z4 && (keyboardHeightProvider.getKeyboardLandscapeHeight() != 0 || keyboardHeightProvider.getKeyboardPortraitHeight() != 0)) {
            closeTextInputField(false);
        }
        if (z4 && getEditTextForNativeInput().isPopupShowing()) {
            return;
        }
        Input.KeyboardHeightObserver keyboardHeightObserver3 = this.observer;
        if (keyboardHeightObserver3 != null) {
            keyboardHeightObserver3.onKeyboardHeightChanged(0);
        }
        this.relativeLayoutField.setY(0.0f);
    }

    @Override // com.badlogic.gdx.backends.android.AndroidInput
    public void onPause() {
        unregisterSensorListeners();
    }

    @Override // com.badlogic.gdx.backends.android.AndroidInput
    public void onResume() {
        registerSensorListeners();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.requestFocus && view != null) {
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            this.requestFocus = false;
        }
        this.touchHandler.onTouch(motionEvent, this);
        int i4 = this.sleepTime;
        if (i4 != 0) {
            try {
                Thread.sleep(i4);
            } catch (InterruptedException unused) {
            }
        }
        return true;
    }

    @Override // com.badlogic.gdx.Input
    public void openTextInputField(final NativeInputConfiguration nativeInputConfiguration) {
        nativeInputConfiguration.validate();
        if (isNativeInputOpen()) {
            if (!this.closeTriggered) {
                throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ԏ"));
            }
            while (this.closeTriggered) {
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
        if (this.onscreenVisible) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("Ԑ"));
        }
        this.textInputWrapper = nativeInputConfiguration.getTextInputWrapper();
        this.multiline = nativeInputConfiguration.isMultiLine();
        this.handle.post(new Runnable() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.7
            @Override // java.lang.Runnable
            public void run() {
                if (DefaultAndroidInput.this.relativeLayoutField == null) {
                    DefaultAndroidInput.this.createDefaultEditText();
                }
                final AutoCompleteTextView editTextForNativeInput = DefaultAndroidInput.this.getEditTextForNativeInput();
                if (DefaultAndroidInput.this.isNativeInputOpen()) {
                    return;
                }
                InputMethodManager inputMethodManager = (InputMethodManager) DefaultAndroidInput.this.context.getSystemService(com.google.android.play.core.common.Application.s("ԇ"));
                if (DefaultAndroidInput.this.relativeLayoutField.getChildCount() > 1) {
                    DefaultAndroidInput.this.relativeLayoutField.removeViews(1, DefaultAndroidInput.this.relativeLayoutField.getChildCount() - 1);
                }
                editTextForNativeInput.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.7.1
                    @Override // android.widget.TextView.OnEditorActionListener
                    public boolean onEditorAction(TextView textView, int i4, android.view.KeyEvent keyEvent) {
                        if (i4 == 6) {
                            Gdx.input.closeTextInputField(true);
                        }
                        return true;
                    }
                });
                Input.OnscreenKeyboardType type = nativeInputConfiguration.getType();
                Input.OnscreenKeyboardType onscreenKeyboardType = Input.OnscreenKeyboardType.Password;
                if (type != onscreenKeyboardType) {
                    editTextForNativeInput.setTransformationMethod(null);
                }
                editTextForNativeInput.setInputType(DefaultAndroidInput.getAndroidInputType(nativeInputConfiguration.getType(), false));
                if (nativeInputConfiguration.isPreventCorrection()) {
                    editTextForNativeInput.setInputType(editTextForNativeInput.getInputType() | 524288);
                    editTextForNativeInput.setInputType(editTextForNativeInput.getInputType() & (-16385));
                } else {
                    editTextForNativeInput.setInputType(editTextForNativeInput.getInputType() | 49152);
                }
                editTextForNativeInput.setImeOptions(6);
                if (nativeInputConfiguration.isMultiLine()) {
                    editTextForNativeInput.setInputType(editTextForNativeInput.getInputType() | 131072);
                    editTextForNativeInput.setImeOptions(editTextForNativeInput.getImeOptions() | 33554432);
                    editTextForNativeInput.setWidth(Gdx.graphics.getWidth());
                    editTextForNativeInput.setLines(3);
                } else {
                    editTextForNativeInput.setImeOptions(editTextForNativeInput.getImeOptions() | 33554432);
                    editTextForNativeInput.setSingleLine();
                }
                editTextForNativeInput.setFilters(new InputFilter[0]);
                editTextForNativeInput.setText(DefaultAndroidInput.this.textInputWrapper.getText());
                editTextForNativeInput.setHint(nativeInputConfiguration.getPlaceholder());
                InputFilter inputFilter = new InputFilter() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.7.2
                    @Override // android.text.InputFilter
                    public CharSequence filter(CharSequence charSequence, int i4, int i5, Spanned spanned, int i6, int i7) {
                        StringBuilder sb = new StringBuilder(i5 - i4);
                        boolean z4 = true;
                        for (int i8 = i4; i8 < i5; i8++) {
                            char charAt = charSequence.charAt(i8);
                            if (nativeInputConfiguration.getValidator() != null) {
                                if (!nativeInputConfiguration.getValidator().validate(charAt + "")) {
                                    z4 = false;
                                }
                            }
                            sb.append(charAt);
                        }
                        if (z4) {
                            return null;
                        }
                        if (!(charSequence instanceof Spanned)) {
                            return sb;
                        }
                        SpannableString spannableString = new SpannableString(sb);
                        TextUtils.copySpansFrom((Spanned) charSequence, i4, sb.length(), null, spannableString, 0);
                        return spannableString;
                    }
                };
                InputFilter[] inputFilterArr = {inputFilter};
                if (nativeInputConfiguration.getMaxLength() != null) {
                    inputFilterArr = new InputFilter[]{inputFilter, new InputFilter.LengthFilter(nativeInputConfiguration.getMaxLength().intValue())};
                }
                editTextForNativeInput.setFilters(inputFilterArr);
                if (nativeInputConfiguration.getAutoComplete() != null) {
                    editTextForNativeInput.setAdapter(new ArrayAdapter(DefaultAndroidInput.this.context, android.R.layout.simple_dropdown_item_1line, nativeInputConfiguration.getAutoComplete()));
                } else {
                    editTextForNativeInput.setAdapter(null);
                }
                editTextForNativeInput.setBackgroundColor(-1);
                if (nativeInputConfiguration.getType() == onscreenKeyboardType) {
                    editTextForNativeInput.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    if (nativeInputConfiguration.isShowPasswordButton()) {
                        final ImageView imageView = new ImageView(DefaultAndroidInput.this.context);
                        imageView.setImageResource(R.drawable.design_ic_visibility);
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams.addRule(11);
                        layoutParams.rightMargin = 10;
                        layoutParams.height = editTextForNativeInput.getHeight();
                        layoutParams.width = editTextForNativeInput.getHeight();
                        imageView.setLayoutParams(layoutParams);
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.7.3
                            private boolean isHidding = true;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                int selectionStart = editTextForNativeInput.getSelectionStart();
                                int selectionStart2 = editTextForNativeInput.getSelectionStart();
                                boolean z4 = this.isHidding;
                                this.isHidding = !z4;
                                if (z4) {
                                    editTextForNativeInput.setTransformationMethod(null);
                                    imageView.setImageResource(R.drawable.design_ic_visibility_off);
                                } else {
                                    editTextForNativeInput.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    imageView.setImageResource(R.drawable.design_ic_visibility);
                                }
                                editTextForNativeInput.setSelection(selectionStart, selectionStart2);
                            }
                        });
                        imageView.setAlpha(0.5f);
                        imageView.setPadding(5, 5, 5, 5);
                        DefaultAndroidInput.this.relativeLayoutField.addView(imageView);
                    }
                }
                editTextForNativeInput.setSelection(DefaultAndroidInput.this.textInputWrapper.getSelectionStart(), DefaultAndroidInput.this.textInputWrapper.getSelectionEnd());
                DefaultAndroidInput.this.relativeLayoutField.setVisibility(0);
                editTextForNativeInput.requestFocus();
                inputMethodManager.showSoftInput(editTextForNativeInput, 0);
            }
        });
    }

    @Override // com.badlogic.gdx.backends.android.AndroidInput
    public void processEvents() {
        synchronized (this) {
            try {
                if (this.justTouched) {
                    this.justTouched = false;
                    int i4 = 0;
                    while (true) {
                        boolean[] zArr = this.justPressedButtons;
                        if (i4 >= zArr.length) {
                            break;
                        }
                        zArr[i4] = false;
                        i4++;
                    }
                }
                if (this.keyJustPressed) {
                    this.keyJustPressed = false;
                    int i5 = 0;
                    while (true) {
                        boolean[] zArr2 = this.justPressedKeys;
                        if (i5 >= zArr2.length) {
                            break;
                        }
                        zArr2[i5] = false;
                        i5++;
                    }
                }
                InputProcessor inputProcessor = this.processor;
                if (inputProcessor != null) {
                    int size = this.keyEvents.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        KeyEvent keyEvent = this.keyEvents.get(i6);
                        this.currentEventTimeStamp = keyEvent.timeStamp;
                        int i7 = keyEvent.type;
                        if (i7 == 0) {
                            inputProcessor.keyDown(keyEvent.keyCode);
                            this.keyJustPressed = true;
                            this.justPressedKeys[keyEvent.keyCode] = true;
                        } else if (i7 == 1) {
                            inputProcessor.keyUp(keyEvent.keyCode);
                        } else if (i7 == 2) {
                            inputProcessor.keyTyped(keyEvent.keyChar);
                        }
                        this.usedKeyEvents.free(keyEvent);
                    }
                    int size2 = this.touchEvents.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        TouchEvent touchEvent = this.touchEvents.get(i8);
                        this.currentEventTimeStamp = touchEvent.timeStamp;
                        int i9 = touchEvent.type;
                        if (i9 == 0) {
                            inputProcessor.touchDown(touchEvent.f8769x, touchEvent.f8770y, touchEvent.pointer, touchEvent.button);
                            this.justTouched = true;
                            this.justPressedButtons[touchEvent.button] = true;
                        } else if (i9 == 1) {
                            inputProcessor.touchUp(touchEvent.f8769x, touchEvent.f8770y, touchEvent.pointer, touchEvent.button);
                        } else if (i9 == 2) {
                            inputProcessor.touchDragged(touchEvent.f8769x, touchEvent.f8770y, touchEvent.pointer);
                        } else if (i9 == 3) {
                            inputProcessor.scrolled(touchEvent.scrollAmountX, touchEvent.scrollAmountY);
                        } else if (i9 == 4) {
                            inputProcessor.mouseMoved(touchEvent.f8769x, touchEvent.f8770y);
                        } else if (i9 == 5) {
                            inputProcessor.touchCancelled(touchEvent.f8769x, touchEvent.f8770y, touchEvent.pointer, touchEvent.button);
                        }
                        this.usedTouchEvents.free(touchEvent);
                    }
                } else {
                    int size3 = this.touchEvents.size();
                    for (int i10 = 0; i10 < size3; i10++) {
                        TouchEvent touchEvent2 = this.touchEvents.get(i10);
                        if (touchEvent2.type == 0) {
                            this.justTouched = true;
                        }
                        this.usedTouchEvents.free(touchEvent2);
                    }
                    int size4 = this.keyEvents.size();
                    for (int i11 = 0; i11 < size4; i11++) {
                        this.usedKeyEvents.free(this.keyEvents.get(i11));
                    }
                }
                if (this.touchEvents.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        int[] iArr = this.deltaX;
                        if (i12 >= iArr.length) {
                            break;
                        }
                        iArr[0] = 0;
                        this.deltaY[0] = 0;
                        i12++;
                    }
                }
                this.keyEvents.clear();
                this.touchEvents.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void registerSensorListeners() {
        boolean z4 = this.config.useAccelerometer;
        String s4 = com.google.android.play.core.common.Application.s("ԑ");
        if (z4) {
            SensorManager sensorManager = (SensorManager) this.context.getSystemService(s4);
            this.manager = sensorManager;
            if (sensorManager.getSensorList(1).isEmpty()) {
                this.accelerometerAvailable = false;
            } else {
                Sensor sensor = this.manager.getSensorList(1).get(0);
                SensorListener sensorListener = new SensorListener();
                this.accelerometerListener = sensorListener;
                this.accelerometerAvailable = this.manager.registerListener(sensorListener, sensor, this.config.sensorDelay);
            }
        } else {
            this.accelerometerAvailable = false;
        }
        if (this.config.useGyroscope) {
            SensorManager sensorManager2 = (SensorManager) this.context.getSystemService(s4);
            this.manager = sensorManager2;
            if (sensorManager2.getSensorList(4).isEmpty()) {
                this.gyroscopeAvailable = false;
            } else {
                Sensor sensor2 = this.manager.getSensorList(4).get(0);
                SensorListener sensorListener2 = new SensorListener();
                this.gyroscopeListener = sensorListener2;
                this.gyroscopeAvailable = this.manager.registerListener(sensorListener2, sensor2, this.config.sensorDelay);
            }
        } else {
            this.gyroscopeAvailable = false;
        }
        this.rotationVectorAvailable = false;
        if (this.config.useRotationVectorSensor) {
            if (this.manager == null) {
                this.manager = (SensorManager) this.context.getSystemService(s4);
            }
            List<Sensor> sensorList = this.manager.getSensorList(11);
            if (!sensorList.isEmpty()) {
                this.rotationVectorListener = new SensorListener();
                Iterator<Sensor> it = sensorList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Sensor next = it.next();
                    if (next.getVendor().equals(com.google.android.play.core.common.Application.s("Ԓ")) && next.getVersion() == 3) {
                        this.rotationVectorAvailable = this.manager.registerListener(this.rotationVectorListener, next, this.config.sensorDelay);
                        break;
                    }
                }
                if (!this.rotationVectorAvailable) {
                    this.rotationVectorAvailable = this.manager.registerListener(this.rotationVectorListener, sensorList.get(0), this.config.sensorDelay);
                }
            }
        }
        if (!this.config.useCompass || this.rotationVectorAvailable) {
            this.compassAvailable = false;
        } else {
            if (this.manager == null) {
                this.manager = (SensorManager) this.context.getSystemService(s4);
            }
            Sensor defaultSensor = this.manager.getDefaultSensor(2);
            if (defaultSensor != null) {
                boolean z5 = this.accelerometerAvailable;
                this.compassAvailable = z5;
                if (z5) {
                    SensorListener sensorListener3 = new SensorListener();
                    this.compassListener = sensorListener3;
                    this.compassAvailable = this.manager.registerListener(sensorListener3, defaultSensor, this.config.sensorDelay);
                }
            } else {
                this.compassAvailable = false;
            }
        }
        Gdx.app.log(com.google.android.play.core.common.Application.s("Ԏ"), com.google.android.play.core.common.Application.s("ԓ"));
    }

    @Override // com.badlogic.gdx.AbstractInput, com.badlogic.gdx.Input
    public void setCatchKey(int i4, boolean z4) {
        PredictiveBackHandler predictiveBackHandler;
        super.setCatchKey(i4, z4);
        if (i4 != 4 || (predictiveBackHandler = this.predictiveBackHandler) == null) {
            return;
        }
        if (z4) {
            predictiveBackHandler.register();
        } else {
            predictiveBackHandler.unregister();
        }
    }

    @Override // com.badlogic.gdx.Input
    public void setCursorCatched(boolean z4) {
    }

    @Override // com.badlogic.gdx.Input
    public void setCursorPosition(int i4, int i5) {
    }

    @Override // com.badlogic.gdx.Input
    public void setInputProcessor(InputProcessor inputProcessor) {
        synchronized (this) {
            this.processor = inputProcessor;
        }
    }

    @Override // com.badlogic.gdx.backends.android.AndroidInput
    public void setKeyboardAvailable(boolean z4) {
        this.keyboardAvailable = z4;
    }

    @Override // com.badlogic.gdx.Input
    public void setKeyboardHeightObserver(Input.KeyboardHeightObserver keyboardHeightObserver) {
        this.observer = keyboardHeightObserver;
    }

    @Override // com.badlogic.gdx.Input
    public void setOnscreenKeyboardVisible(boolean z4) {
        setOnscreenKeyboardVisible(z4, Input.OnscreenKeyboardType.Default);
    }

    @Override // com.badlogic.gdx.Input
    public void setOnscreenKeyboardVisible(final boolean z4, final Input.OnscreenKeyboardType onscreenKeyboardType) {
        if (isNativeInputOpen()) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("Ԕ"));
        }
        this.onscreenVisible = z4;
        this.handle.post(new Runnable() { // from class: com.badlogic.gdx.backends.android.DefaultAndroidInput.4
            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager = (InputMethodManager) DefaultAndroidInput.this.context.getSystemService(com.google.android.play.core.common.Application.s("ԅ"));
                if (!z4) {
                    inputMethodManager.hideSoftInputFromWindow(((AndroidGraphics) DefaultAndroidInput.this.app.getGraphics()).getView().getWindowToken(), 0);
                    return;
                }
                View view = ((AndroidGraphics) DefaultAndroidInput.this.app.getGraphics()).getView();
                Input.OnscreenKeyboardType onscreenKeyboardType2 = onscreenKeyboardType;
                if (onscreenKeyboardType2 == null) {
                    onscreenKeyboardType2 = Input.OnscreenKeyboardType.Default;
                }
                GLSurfaceView20 gLSurfaceView20 = (GLSurfaceView20) view;
                if (gLSurfaceView20.onscreenKeyboardType != onscreenKeyboardType2) {
                    gLSurfaceView20.onscreenKeyboardType = onscreenKeyboardType2;
                    inputMethodManager.restartInput(view);
                }
                view.setFocusable(true);
                view.setFocusableInTouchMode(true);
                inputMethodManager.showSoftInput(((AndroidGraphics) DefaultAndroidInput.this.app.getGraphics()).getView(), 0);
            }
        });
    }

    void unregisterSensorListeners() {
        SensorManager sensorManager = this.manager;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.accelerometerListener;
            if (sensorEventListener != null) {
                sensorManager.unregisterListener(sensorEventListener);
                this.accelerometerListener = null;
            }
            SensorEventListener sensorEventListener2 = this.gyroscopeListener;
            if (sensorEventListener2 != null) {
                this.manager.unregisterListener(sensorEventListener2);
                this.gyroscopeListener = null;
            }
            SensorEventListener sensorEventListener3 = this.rotationVectorListener;
            if (sensorEventListener3 != null) {
                this.manager.unregisterListener(sensorEventListener3);
                this.rotationVectorListener = null;
            }
            SensorEventListener sensorEventListener4 = this.compassListener;
            if (sensorEventListener4 != null) {
                this.manager.unregisterListener(sensorEventListener4);
                this.compassListener = null;
            }
            this.manager = null;
        }
        Gdx.app.log(com.google.android.play.core.common.Application.s("Ԏ"), com.google.android.play.core.common.Application.s("ԕ"));
    }

    @Override // com.badlogic.gdx.Input
    public void vibrate(int i4) {
        this.haptics.vibrate(i4);
    }

    @Override // com.badlogic.gdx.Input
    public void vibrate(int i4, int i5, boolean z4) {
        this.haptics.vibrate(i4, i5, z4);
    }

    @Override // com.badlogic.gdx.Input
    public void vibrate(int i4, boolean z4) {
        this.haptics.vibrate(i4);
    }

    @Override // com.badlogic.gdx.Input
    public void vibrate(Input.VibrationType vibrationType) {
        this.haptics.vibrate(vibrationType);
    }
}
