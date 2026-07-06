.class public Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;
.super Lcom/badlogic/gdx/AbstractInput;
.source "SourceFile"

# interfaces
.implements Lcom/badlogic/gdx/backends/android/AndroidInput;
.implements Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;,
        Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;,
        Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;,
        Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$SensorListener;
    }
.end annotation


# static fields
.field public static final NUM_TOUCHES:I = 0x14


# instance fields
.field final R:[F

.field public accelerometerAvailable:Z

.field private accelerometerListener:Landroid/hardware/SensorEventListener;

.field protected final accelerometerValues:[F

.field final app:Lcom/badlogic/gdx/Application;

.field private azimuth:F

.field button:[I

.field closeTriggered:Z

.field private compassAvailable:Z

.field private compassListener:Landroid/hardware/SensorEventListener;

.field private final config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

.field final context:Landroid/content/Context;

.field private currentEventTimeStamp:J

.field deltaX:[I

.field deltaY:[I

.field private final genericMotionListeners:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/View$OnGenericMotionListener;",
            ">;"
        }
    .end annotation
.end field

.field public gyroscopeAvailable:Z

.field private gyroscopeListener:Landroid/hardware/SensorEventListener;

.field protected final gyroscopeValues:[F

.field private handle:Landroid/os/Handler;

.field protected final haptics:Lcom/badlogic/gdx/backends/android/AndroidHaptics;

.field final hasMultitouch:Z

.field private justPressedButtons:[Z

.field private justTouched:Z

.field keyEvents:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;",
            ">;"
        }
    .end annotation
.end field

.field keyListeners:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/View$OnKeyListener;",
            ">;"
        }
    .end annotation
.end field

.field keyboardAvailable:Z

.field protected final magneticFieldValues:[F

.field private manager:Landroid/hardware/SensorManager;

.field private final mouseHandler:Lcom/badlogic/gdx/backends/android/AndroidMouseHandler;

.field private multiline:Z

.field protected final nativeOrientation:Lcom/badlogic/gdx/Input$Orientation;

.field private observer:Lcom/badlogic/gdx/Input$KeyboardHeightObserver;

.field private onscreenVisible:Z

.field final orientation:[F

.field private pitch:F

.field private predictiveBackHandler:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;

.field pressure:[F

.field private processor:Lcom/badlogic/gdx/InputProcessor;

.field realId:[I

.field private relativeLayoutField:Landroid/widget/RelativeLayout;

.field requestFocus:Z

.field private roll:F

.field private rotationVectorAvailable:Z

.field private rotationVectorListener:Landroid/hardware/SensorEventListener;

.field protected final rotationVectorValues:[F

.field private sleepTime:I

.field private textInputWrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

.field touchEvents:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;",
            ">;"
        }
    .end annotation
.end field

.field protected final touchHandler:Lcom/badlogic/gdx/backends/android/AndroidTouchHandler;

.field touchX:[I

.field touchY:[I

.field touched:[Z

.field usedKeyEvents:Lcom/badlogic/gdx/utils/Pool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/badlogic/gdx/utils/Pool<",
            "Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;",
            ">;"
        }
    .end annotation
.end field

.field usedTouchEvents:Lcom/badlogic/gdx/utils/Pool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/badlogic/gdx/utils/Pool<",
            "Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/badlogic/gdx/Application;Landroid/content/Context;Ljava/lang/Object;Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;)V
    .locals 5

    .prologue
    invoke-direct {p0}, Lcom/badlogic/gdx/AbstractInput;-><init>()V

    new-instance v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$1;

    const/16 v1, 0x10

    const/16 v2, 0x3e8

    invoke-direct {v0, p0, v1, v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$1;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;II)V

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedKeyEvents:Lcom/badlogic/gdx/utils/Pool;

    new-instance v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$2;

    invoke-direct {v0, p0, v1, v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$2;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;II)V

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedTouchEvents:Lcom/badlogic/gdx/utils/Pool;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyListeners:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchEvents:Ljava/util/ArrayList;

    const/16 v0, 0x14

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchX:[I

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchY:[I

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaX:[I

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaY:[I

    new-array v1, v0, [Z

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touched:[Z

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->button:[I

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->realId:[I

    new-array v1, v0, [F

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->pressure:[F

    new-array v0, v0, [Z

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justPressedButtons:[Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerAvailable:Z

    const/4 v1, 0x3

    new-array v2, v1, [F

    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerValues:[F

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeAvailable:Z

    new-array v2, v1, [F

    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeValues:[F

    iput v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->sleepTime:I

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassAvailable:Z

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    new-array v2, v1, [F

    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->magneticFieldValues:[F

    new-array v2, v1, [F

    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorValues:[F

    const/4 v2, 0x0

    iput v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->azimuth:F

    iput v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->pitch:F

    iput v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->roll:F

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justTouched:Z

    const-wide/16 v2, 0x0

    iput-wide v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->currentEventTimeStamp:J

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->genericMotionListeners:Ljava/util/ArrayList;

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->requestFocus:Z

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->onscreenVisible:Z

    const/4 v3, 0x0

    iput-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->closeTriggered:Z

    const/16 v4, 0x9

    new-array v4, v4, [F

    iput-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->R:[F

    new-array v1, v1, [F

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->orientation:[F

    instance-of v1, p3, Landroid/view/View;

    if-eqz v1, :cond_0

    check-cast p3, Landroid/view/View;

    invoke-virtual {p3, p0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    invoke-virtual {p3, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    invoke-virtual {p3, v2}, Landroid/view/View;->setFocusable(Z)V

    invoke-virtual {p3, v2}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    invoke-virtual {p3}, Landroid/view/View;->requestFocus()Z

    invoke-virtual {p3, p0}, Landroid/view/View;->setOnGenericMotionListener(Landroid/view/View$OnGenericMotionListener;)V

    :cond_0
    iput-object p4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    new-instance p3, Lcom/badlogic/gdx/backends/android/AndroidMouseHandler;

    invoke-direct {p3}, Lcom/badlogic/gdx/backends/android/AndroidMouseHandler;-><init>()V

    iput-object p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->mouseHandler:Lcom/badlogic/gdx/backends/android/AndroidMouseHandler;

    :goto_0
    iget-object p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->realId:[I

    array-length v1, p3

    if-ge v0, v1, :cond_1

    const/4 v1, -0x1

    aput v1, p3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    new-instance p3, Landroid/os/Handler;

    invoke-direct {p3}, Landroid/os/Handler;-><init>()V

    iput-object p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->handle:Landroid/os/Handler;

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->app:Lcom/badlogic/gdx/Application;

    iput-object p2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    iget p3, p4, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->touchSleepTime:I

    iput p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->sleepTime:I

    new-instance p3, Lcom/badlogic/gdx/backends/android/AndroidTouchHandler;

    invoke-direct {p3}, Lcom/badlogic/gdx/backends/android/AndroidTouchHandler;-><init>()V

    iput-object p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchHandler:Lcom/badlogic/gdx/backends/android/AndroidTouchHandler;

    invoke-virtual {p3, p2}, Lcom/badlogic/gdx/backends/android/AndroidTouchHandler;->supportsMultitouch(Landroid/content/Context;)Z

    move-result p3

    iput-boolean p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->hasMultitouch:Z

    new-instance p3, Lcom/badlogic/gdx/backends/android/AndroidHaptics;

    invoke-direct {p3, p2}, Lcom/badlogic/gdx/backends/android/AndroidHaptics;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->haptics:Lcom/badlogic/gdx/backends/android/AndroidHaptics;

    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p4, 0x21

    if-lt p3, p4, :cond_2

    instance-of p2, p2, Landroid/app/Activity;

    if-eqz p2, :cond_2

    new-instance p2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;

    invoke-direct {p2, p0, v3}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$1;)V

    iput-object p2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->predictiveBackHandler:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;

    :cond_2
    invoke-virtual {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getRotation()I

    move-result p2

    invoke-interface {p1}, Lcom/badlogic/gdx/Application;->getGraphics()Lcom/badlogic/gdx/Graphics;

    move-result-object p1

    invoke-interface {p1}, Lcom/badlogic/gdx/Graphics;->getDisplayMode()Lcom/badlogic/gdx/Graphics$DisplayMode;

    move-result-object p1

    if-eqz p2, :cond_3

    const/16 p3, 0xb4

    if-ne p2, p3, :cond_4

    :cond_3
    iget p3, p1, Lcom/badlogic/gdx/Graphics$DisplayMode;->width:I

    iget p4, p1, Lcom/badlogic/gdx/Graphics$DisplayMode;->height:I

    if-ge p3, p4, :cond_7

    :cond_4
    const/16 p3, 0x5a

    if-eq p2, p3, :cond_5

    const/16 p3, 0x10e

    if-ne p2, p3, :cond_6

    :cond_5
    iget p2, p1, Lcom/badlogic/gdx/Graphics$DisplayMode;->width:I

    iget p1, p1, Lcom/badlogic/gdx/Graphics$DisplayMode;->height:I

    if-gt p2, p1, :cond_6

    goto :goto_1

    :cond_6
    sget-object p1, Lcom/badlogic/gdx/Input$Orientation;->Portrait:Lcom/badlogic/gdx/Input$Orientation;

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->nativeOrientation:Lcom/badlogic/gdx/Input$Orientation;

    goto :goto_2

    :cond_7
    :goto_1
    sget-object p1, Lcom/badlogic/gdx/Input$Orientation;->Landscape:Lcom/badlogic/gdx/Input$Orientation;

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->nativeOrientation:Lcom/badlogic/gdx/Input$Orientation;

    :goto_2
    const/16 p1, 0xff

    invoke-virtual {p0, p1, v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->setCatchKey(IZ)V

    return-void
.end method

.method static synthetic access$100(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/widget/AutoCompleteTextView;
    .locals 0

    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getEditTextForNativeInput()Landroid/widget/AutoCompleteTextView;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$1000(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Lcom/badlogic/gdx/InputProcessor;
    .locals 0

    iget-object p0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->processor:Lcom/badlogic/gdx/InputProcessor;

    return-object p0
.end method

.method static synthetic access$200(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Z
    .locals 0

    iget-boolean p0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->multiline:Z

    return p0
.end method

.method static synthetic access$300(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/widget/RelativeLayout;
    .locals 0

    iget-object p0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    return-object p0
.end method

.method static synthetic access$400(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)V
    .locals 0

    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->createDefaultEditText()V

    return-void
.end method

.method static synthetic access$500(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Z
    .locals 0

    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->isNativeInputOpen()Z

    move-result p0

    return p0
.end method

.method static synthetic access$600(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Lcom/badlogic/gdx/input/TextInputWrapper;
    .locals 0

    iget-object p0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->textInputWrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

    return-object p0
.end method

.method static synthetic access$700(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/os/Handler;
    .locals 0

    iget-object p0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->handle:Landroid/os/Handler;

    return-object p0
.end method

.method private createDefaultEditText()V
    .locals 6

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->app:Lcom/badlogic/gdx/Application;

    invoke-interface {v0}, Lcom/badlogic/gdx/Application;->getGraphics()Lcom/badlogic/gdx/Graphics;

    move-result-object v0

    check-cast v0, Lcom/badlogic/gdx/backends/android/AndroidGraphics;

    invoke-virtual {v0}, Lcom/badlogic/gdx/backends/android/AndroidGraphics;->getView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    new-instance v1, Landroid/widget/RelativeLayout;

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    const/16 v2, 0x50

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setGravity(I)V

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    new-instance v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$6;

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    invoke-direct {v2, p0, v3, v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$6;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;Landroid/content/Context;Landroid/widget/RelativeLayout;)V

    new-instance v3, Landroid/widget/RelativeLayout$LayoutParams;

    const/4 v4, -0x1

    const/4 v5, -0x2

    invoke-direct {v3, v4, v5}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v3, 0x4

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {v1}, Landroid/widget/RelativeLayout;->requestLayout()V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    return-void
.end method

.method public static getAndroidInputType(Lcom/badlogic/gdx/Input$OnscreenKeyboardType;Z)I
    .locals 3

    .prologue
    sget-object v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$9;->$SwitchMap$com$badlogic$gdx$Input$OnscreenKeyboardType:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x2

    const/4 v1, 0x1

    if-eq p0, v1, :cond_5

    const/4 v2, 0x3

    if-eq p0, v0, :cond_4

    if-eq p0, v2, :cond_3

    const/4 v0, 0x4

    if-eq p0, v0, :cond_2

    const/4 v0, 0x5

    if-eq p0, v0, :cond_1

    if-eqz p1, :cond_0

    const v0, 0x80091

    goto :goto_0

    :cond_0
    move v0, v1

    goto :goto_0

    :cond_1
    const/16 v0, 0x11

    goto :goto_0

    :cond_2
    const/16 v0, 0x81

    goto :goto_0

    :cond_3
    const/16 v0, 0x21

    goto :goto_0

    :cond_4
    move v0, v2

    :cond_5
    :goto_0
    return v0
.end method

.method private getEditTextForNativeInput()Landroid/widget/AutoCompleteTextView;
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/AutoCompleteTextView;

    return-object v0
.end method

.method private getSoftButtonsBarHeight()I
    .locals 3

    .prologue
    sget-object v0, Lcom/badlogic/gdx/Gdx;->app:Lcom/badlogic/gdx/Application;

    check-cast v0, Lcom/badlogic/gdx/backends/android/AndroidApplication;

    new-instance v1, Landroid/util/DisplayMetrics;

    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v2

    invoke-interface {v2}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    iget v2, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    iget v0, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    if-le v0, v2, :cond_0

    sub-int/2addr v0, v2

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method private isNativeInputOpen()Z
    .locals 1

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private resize([F)[F
    .locals 3

    array-length v0, p1

    add-int/lit8 v0, v0, 0x2

    new-array v0, v0, [F

    const/4 v1, 0x0

    array-length v2, p1

    invoke-static {p1, v1, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v0
.end method

.method private resize([I)[I
    .locals 3

    array-length v0, p1

    add-int/lit8 v0, v0, 0x2

    new-array v0, v0, [I

    const/4 v1, 0x0

    array-length v2, p1

    invoke-static {p1, v1, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v0
.end method

.method private resize([Z)[Z
    .locals 3

    array-length v0, p1

    add-int/lit8 v0, v0, 0x2

    new-array v0, v0, [Z

    const/4 v1, 0x0

    array-length v2, p1

    invoke-static {p1, v1, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v0
.end method

.method private updateOrientation()V
    .locals 4

    .prologue
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->R:[F

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorValues:[F

    invoke-static {v0, v1}, Landroid/hardware/SensorManager;->getRotationMatrixFromVector([F[F)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->R:[F

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerValues:[F

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->magneticFieldValues:[F

    const/4 v3, 0x0

    invoke-static {v0, v3, v1, v2}, Landroid/hardware/SensorManager;->getRotationMatrix([F[F[F[F)Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->R:[F

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->orientation:[F

    invoke-static {v0, v1}, Landroid/hardware/SensorManager;->getOrientation([F[F)[F

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->orientation:[F

    const/4 v1, 0x0

    aget v0, v0, v1

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide v0

    double-to-float v0, v0

    iput v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->azimuth:F

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->orientation:[F

    const/4 v1, 0x1

    aget v0, v0, v1

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide v0

    double-to-float v0, v0

    iput v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->pitch:F

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->orientation:[F

    const/4 v1, 0x2

    aget v0, v0, v1

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide v0

    double-to-float v0, v0

    iput v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->roll:F

    return-void
.end method


# virtual methods
.method public addGenericMotionListener(Landroid/view/View$OnGenericMotionListener;)V
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->genericMotionListeners:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public addKeyListener(Landroid/view/View$OnKeyListener;)V
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyListeners:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public closeTextInputField(Z)V
    .locals 2

    .prologue
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->closeTriggered:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->isNativeInputOpen()Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->closeTriggered:Z

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->handle:Landroid/os/Handler;

    new-instance v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;

    invoke-direct {v1, p0, p1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;Z)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public getAccelerometerX()F
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerValues:[F

    const/4 v1, 0x0

    aget v0, v0, v1

    return v0
.end method

.method public getAccelerometerY()F
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerValues:[F

    const/4 v1, 0x1

    aget v0, v0, v1

    return v0
.end method

.method public getAccelerometerZ()F
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerValues:[F

    const/4 v1, 0x2

    aget v0, v0, v1

    return v0
.end method

.method public getAzimuth()F
    .locals 1

    .prologue
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassAvailable:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->updateOrientation()V

    iget v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->azimuth:F

    return v0
.end method

.method public getCurrentEventTime()J
    .locals 2

    iget-wide v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->currentEventTimeStamp:J

    return-wide v0
.end method

.method public getDeltaX()I
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaX:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    return v0
.end method

.method public getDeltaX(I)I
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaX:[I

    aget p1, v0, p1

    return p1
.end method

.method public getDeltaY()I
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaY:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    return v0
.end method

.method public getDeltaY(I)I
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaY:[I

    aget p1, v0, p1

    return p1
.end method

.method public getFreePointerIndex()I
    .locals 4

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->realId:[I

    array-length v0, v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->realId:[I

    aget v2, v2, v1

    const/4 v3, -0x1

    if-ne v2, v3, :cond_0

    return v1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->pressure:[F

    invoke-direct {p0, v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->resize([F)[F

    move-result-object v1

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->pressure:[F

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->realId:[I

    invoke-direct {p0, v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->resize([I)[I

    move-result-object v1

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->realId:[I

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchX:[I

    invoke-direct {p0, v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->resize([I)[I

    move-result-object v1

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchX:[I

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchY:[I

    invoke-direct {p0, v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->resize([I)[I

    move-result-object v1

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchY:[I

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaX:[I

    invoke-direct {p0, v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->resize([I)[I

    move-result-object v1

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaX:[I

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaY:[I

    invoke-direct {p0, v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->resize([I)[I

    move-result-object v1

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaY:[I

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touched:[Z

    invoke-direct {p0, v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->resize([Z)[Z

    move-result-object v1

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touched:[Z

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->button:[I

    invoke-direct {p0, v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->resize([I)[I

    move-result-object v1

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->button:[I

    return v0
.end method

.method public getGyroscopeX()F
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeValues:[F

    const/4 v1, 0x0

    aget v0, v0, v1

    return v0
.end method

.method public getGyroscopeY()F
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeValues:[F

    const/4 v1, 0x1

    aget v0, v0, v1

    return v0
.end method

.method public getGyroscopeZ()F
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeValues:[F

    const/4 v1, 0x2

    aget v0, v0, v1

    return v0
.end method

.method public getInputProcessor()Lcom/badlogic/gdx/InputProcessor;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->processor:Lcom/badlogic/gdx/InputProcessor;

    return-object v0
.end method

.method public getMaxPointers()I
    .locals 1

    const/16 v0, 0x14

    return v0
.end method

.method public getNativeOrientation()Lcom/badlogic/gdx/Input$Orientation;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->nativeOrientation:Lcom/badlogic/gdx/Input$Orientation;

    return-object v0
.end method

.method public getPitch()F
    .locals 1

    .prologue
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassAvailable:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->updateOrientation()V

    iget v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->pitch:F

    return v0
.end method

.method public getPressure()F
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getPressure(I)F

    move-result v0

    return v0
.end method

.method public getPressure(I)F
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->pressure:[F

    aget p1, v0, p1

    return p1
.end method

.method public getRoll()F
    .locals 1

    .prologue
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassAvailable:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->updateOrientation()V

    iget v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->roll:F

    return v0
.end method

.method public getRotation()I
    .locals 2

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getRotation()I

    move-result v0

    goto :goto_0

    :cond_0
    const-string v1, "\u0509"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getRotation()I

    move-result v0

    :goto_0
    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    const/16 v0, 0x10e

    return v0

    :cond_2
    const/16 v0, 0xb4

    return v0

    :cond_3
    const/16 v0, 0x5a

    return v0
.end method

.method public getRotationMatrix([F)V
    .locals 3

    .prologue
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorValues:[F

    invoke-static {p1, v0}, Landroid/hardware/SensorManager;->getRotationMatrixFromVector([F[F)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerValues:[F

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->magneticFieldValues:[F

    const/4 v2, 0x0

    invoke-static {p1, v2, v0, v1}, Landroid/hardware/SensorManager;->getRotationMatrix([F[F[F[F)Z

    :goto_0
    return-void
.end method

.method public getTextInput(Lcom/badlogic/gdx/Input$TextInputListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    sget-object v5, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Default:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v5}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getTextInput(Lcom/badlogic/gdx/Input$TextInputListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/badlogic/gdx/Input$OnscreenKeyboardType;)V

    return-void
.end method

.method public getTextInput(Lcom/badlogic/gdx/Input$TextInputListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/badlogic/gdx/Input$OnscreenKeyboardType;)V
    .locals 9

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->handle:Landroid/os/Handler;

    new-instance v8, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$3;

    move-object v1, v8

    move-object v2, p0

    move-object v3, p2

    move-object v4, p5

    move-object v5, p4

    move-object v6, p3

    move-object v7, p1

    invoke-direct/range {v1 .. v7}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$3;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;Ljava/lang/String;Lcom/badlogic/gdx/Input$OnscreenKeyboardType;Ljava/lang/String;Ljava/lang/String;Lcom/badlogic/gdx/Input$TextInputListener;)V

    invoke-virtual {v0, v8}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public getX()I
    .locals 2

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchX:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public getX(I)I
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchX:[I

    aget p1, v0, p1

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public getY()I
    .locals 2

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchY:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public getY(I)I
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchY:[I

    aget p1, v0, p1

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public isButtonJustPressed(I)Z
    .locals 1

    .prologue
    if-ltz p1, :cond_1

    const/16 v0, 0x14

    if-le p1, v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justPressedButtons:[Z

    aget-boolean p1, v0, p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public isButtonPressed(I)Z
    .locals 4

    .prologue
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->hasMultitouch:Z

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    move v0, v2

    :goto_0
    const/16 v3, 0x14

    if-ge v0, v3, :cond_1

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touched:[Z

    aget-boolean v3, v3, v0

    if-eqz v3, :cond_0

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->button:[I

    aget v3, v3, v0

    if-ne v3, p1, :cond_0

    monitor-exit p0

    return v1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touched:[Z

    aget-boolean v0, v0, v2

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->button:[I

    aget v0, v0, v2

    if-ne v0, p1, :cond_2

    goto :goto_1

    :cond_2
    move v1, v2

    :goto_1
    monitor-exit p0

    return v1

    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public isCursorCatched()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isPeripheralAvailable(Lcom/badlogic/gdx/Input$Peripheral;)Z
    .locals 2

    .prologue
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->Accelerometer:Lcom/badlogic/gdx/Input$Peripheral;

    if-ne p1, v0, :cond_0

    iget-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerAvailable:Z

    return p1

    :cond_0
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->Gyroscope:Lcom/badlogic/gdx/Input$Peripheral;

    if-ne p1, v0, :cond_1

    iget-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeAvailable:Z

    return p1

    :cond_1
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->Compass:Lcom/badlogic/gdx/Input$Peripheral;

    if-ne p1, v0, :cond_2

    iget-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassAvailable:Z

    return p1

    :cond_2
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->HardwareKeyboard:Lcom/badlogic/gdx/Input$Peripheral;

    if-ne p1, v0, :cond_3

    iget-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyboardAvailable:Z

    return p1

    :cond_3
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->OnscreenKeyboard:Lcom/badlogic/gdx/Input$Peripheral;

    const/4 v1, 0x1

    if-ne p1, v0, :cond_4

    return v1

    :cond_4
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->Vibrator:Lcom/badlogic/gdx/Input$Peripheral;

    if-ne p1, v0, :cond_5

    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->haptics:Lcom/badlogic/gdx/backends/android/AndroidHaptics;

    invoke-virtual {p1}, Lcom/badlogic/gdx/backends/android/AndroidHaptics;->hasVibratorAvailable()Z

    move-result p1

    return p1

    :cond_5
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->HapticFeedback:Lcom/badlogic/gdx/Input$Peripheral;

    if-ne p1, v0, :cond_6

    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->haptics:Lcom/badlogic/gdx/backends/android/AndroidHaptics;

    invoke-virtual {p1}, Lcom/badlogic/gdx/backends/android/AndroidHaptics;->hasHapticsSupport()Z

    move-result p1

    return p1

    :cond_6
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->MultitouchScreen:Lcom/badlogic/gdx/Input$Peripheral;

    if-ne p1, v0, :cond_7

    iget-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->hasMultitouch:Z

    return p1

    :cond_7
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->RotationVector:Lcom/badlogic/gdx/Input$Peripheral;

    if-ne p1, v0, :cond_8

    iget-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    return p1

    :cond_8
    sget-object v0, Lcom/badlogic/gdx/Input$Peripheral;->Pressure:Lcom/badlogic/gdx/Input$Peripheral;

    if-ne p1, v0, :cond_9

    return v1

    :cond_9
    const/4 p1, 0x0

    return p1
.end method

.method public isTouched()Z
    .locals 3

    .prologue
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->hasMultitouch:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    move v0, v1

    :goto_0
    const/16 v2, 0x14

    if-ge v0, v2, :cond_1

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touched:[Z

    aget-boolean v2, v2, v0

    if-eqz v2, :cond_0

    monitor-exit p0

    const/4 v0, 0x1

    return v0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touched:[Z

    aget-boolean v0, v0, v1

    monitor-exit p0

    return v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public isTouched(I)Z
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touched:[Z

    aget-boolean p1, v0, p1

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public justTouched()Z
    .locals 1

    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justTouched:Z

    return v0
.end method

.method public lookUpPointerIndex(I)I
    .locals 5

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->realId:[I

    array-length v0, v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->realId:[I

    aget v3, v3, v2

    if-ne v3, p1, :cond_0

    return v2

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    :goto_1
    if-ge v1, v0, :cond_2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, "\u050a"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->realId:[I

    aget v4, v4, v1

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, "\u050b"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    sget-object v0, Lcom/badlogic/gdx/Gdx;->app:Lcom/badlogic/gdx/Application;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "\u050c"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "\u050d"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "\u050e"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Lcom/badlogic/gdx/Application;->log(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, -0x1

    return p1
.end method

.method public onDreamingStarted()V
    .locals 0

    invoke-virtual {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->registerSensorListeners()V

    return-void
.end method

.method public onDreamingStopped()V
    .locals 0

    invoke-virtual {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->unregisterSensorListeners()V

    return-void
.end method

.method public onGenericMotion(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 5

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->mouseHandler:Lcom/badlogic/gdx/backends/android/AndroidMouseHandler;

    invoke-virtual {v0, p2, p0}, Lcom/badlogic/gdx/backends/android/AndroidMouseHandler;->onGenericMotion(Landroid/view/MotionEvent;Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->genericMotionListeners:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_2

    iget-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->genericMotionListeners:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View$OnGenericMotionListener;

    invoke-interface {v4, p1, p2}, Landroid/view/View$OnGenericMotionListener;->onGenericMotion(Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result v4

    if-eqz v4, :cond_1

    return v1

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return v2
.end method

.method public onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 9

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyListeners:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    const/4 v3, 0x1

    if-ge v2, v0, :cond_1

    iget-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyListeners:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View$OnKeyListener;

    invoke-interface {v4, p1, p2, p3}, Landroid/view/View$OnKeyListener;->onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z

    move-result v4

    if-eqz v4, :cond_0

    return v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    if-nez p1, :cond_2

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result p1

    if-lez p1, :cond_2

    invoke-virtual {p0, p2}, Lcom/badlogic/gdx/AbstractInput;->isCatchKey(I)Z

    move-result p1

    return p1

    :cond_2
    monitor-enter p0

    :try_start_0
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p1

    const/4 v0, 0x2

    if-nez p1, :cond_4

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    if-ne p1, v0, :cond_4

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getCharacters()Ljava/lang/String;

    move-result-object p1

    move p2, v1

    :goto_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p3

    if-ge p2, p3, :cond_3

    iget-object p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedKeyEvents:Lcom/badlogic/gdx/utils/Pool;

    invoke-virtual {p3}, Lcom/badlogic/gdx/utils/Pool;->obtain()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    iput-wide v2, p3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->timeStamp:J

    iput v1, p3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    iput-char v2, p3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyChar:C

    iput v0, p3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->type:I

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    invoke-virtual {v2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 p2, p2, 0x1

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_3
    monitor-exit p0

    return v1

    :cond_4
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getUnicodeChar()I

    move-result p1

    int-to-char p1, p1

    const/16 v2, 0x43

    if-ne p2, v2, :cond_5

    const/16 p1, 0x8

    :cond_5
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v2

    if-ltz v2, :cond_d

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v2

    const/16 v4, 0xff

    if-le v2, v4, :cond_6

    goto/16 :goto_3

    :cond_6
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result v2

    const/4 v5, 0x4

    if-eqz v2, :cond_a

    if-eq v2, v3, :cond_7

    goto/16 :goto_2

    :cond_7
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedKeyEvents:Lcom/badlogic/gdx/utils/Pool;

    invoke-virtual {v2}, Lcom/badlogic/gdx/utils/Pool;->obtain()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;

    iput-wide v6, v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->timeStamp:J

    iput-char v1, v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyChar:C

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v8

    iput v8, v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    iput v3, v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->type:I

    if-ne p2, v5, :cond_8

    invoke-virtual {p3}, Landroid/view/KeyEvent;->isAltPressed()Z

    move-result v5

    if-eqz v5, :cond_8

    iput v4, v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    move p2, v4

    :cond_8
    iget-object v5, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedKeyEvents:Lcom/badlogic/gdx/utils/Pool;

    invoke-virtual {v2}, Lcom/badlogic/gdx/utils/Pool;->obtain()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;

    iput-wide v6, v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->timeStamp:J

    iput-char p1, v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyChar:C

    iput v1, v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    iput v0, v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->type:I

    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-ne p2, v4, :cond_9

    iget-object p1, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeys:[Z

    aget-boolean p3, p1, v4

    if-eqz p3, :cond_c

    iget p3, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeyCount:I

    sub-int/2addr p3, v3

    iput p3, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeyCount:I

    aput-boolean v1, p1, v4

    goto :goto_2

    :cond_9
    iget-object p1, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeys:[Z

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    aget-boolean p1, p1, v0

    if-eqz p1, :cond_c

    iget p1, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeyCount:I

    sub-int/2addr p1, v3

    iput p1, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeyCount:I

    iget-object p1, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeys:[Z

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p3

    aput-boolean v1, p1, p3

    goto :goto_2

    :cond_a
    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedKeyEvents:Lcom/badlogic/gdx/utils/Pool;

    invoke-virtual {p1}, Lcom/badlogic/gdx/utils/Pool;->obtain()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    iput-wide v6, p1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->timeStamp:J

    iput-char v1, p1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyChar:C

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    iput v0, p1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    iput v1, p1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->type:I

    if-ne p2, v5, :cond_b

    invoke-virtual {p3}, Landroid/view/KeyEvent;->isAltPressed()Z

    move-result p3

    if-eqz p3, :cond_b

    iput v4, p1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    move p2, v4

    :cond_b
    iget-object p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p3, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeys:[Z

    iget p1, p1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    aget-boolean v0, p3, p1

    if-nez v0, :cond_c

    iget v0, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeyCount:I

    add-int/2addr v0, v3

    iput v0, p0, Lcom/badlogic/gdx/AbstractInput;->pressedKeyCount:I

    aput-boolean v3, p3, p1

    :cond_c
    :goto_2
    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->app:Lcom/badlogic/gdx/Application;

    invoke-interface {p1}, Lcom/badlogic/gdx/Application;->getGraphics()Lcom/badlogic/gdx/Graphics;

    move-result-object p1

    invoke-interface {p1}, Lcom/badlogic/gdx/Graphics;->requestRendering()V

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, p2}, Lcom/badlogic/gdx/AbstractInput;->isCatchKey(I)Z

    move-result p1

    return p1

    :cond_d
    :goto_3
    :try_start_1
    monitor-exit p0

    return v1

    :goto_4
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public onKeyboardHeightChanged(IIII)V
    .locals 3

    .prologue
    iget-object p4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->app:Lcom/badlogic/gdx/Application;

    check-cast p4, Lcom/badlogic/gdx/backends/android/AndroidApplication;

    invoke-virtual {p4}, Lcom/badlogic/gdx/backends/android/AndroidApplication;->getKeyboardHeightProvider()Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightProvider;

    move-result-object p4

    instance-of v0, p4, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget-boolean v1, v1, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->useImmersiveMode:Z

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getSoftButtonsBarHeight()I

    move-result v1

    add-int/2addr p1, v1

    :cond_0
    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->isNativeInputOpen()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object p2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->observer:Lcom/badlogic/gdx/Input$KeyboardHeightObserver;

    if-eqz p2, :cond_1

    invoke-interface {p2, p1}, Lcom/badlogic/gdx/Input$KeyboardHeightObserver;->onKeyboardHeightChanged(I)V

    :cond_1
    return-void

    :cond_2
    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez p1, :cond_7

    if-nez v0, :cond_4

    invoke-interface {p4}, Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightProvider;->getKeyboardLandscapeHeight()I

    move-result p1

    if-nez p1, :cond_3

    invoke-interface {p4}, Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightProvider;->getKeyboardPortraitHeight()I

    move-result p1

    if-eqz p1, :cond_4

    :cond_3
    invoke-virtual {p0, v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->closeTextInputField(Z)V

    :cond_4
    if-eqz v0, :cond_5

    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getEditTextForNativeInput()Landroid/widget/AutoCompleteTextView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/AutoCompleteTextView;->isPopupShowing()Z

    move-result p1

    if-eqz p1, :cond_5

    return-void

    :cond_5
    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->observer:Lcom/badlogic/gdx/Input$KeyboardHeightObserver;

    if-eqz p1, :cond_6

    invoke-interface {p1, v2}, Lcom/badlogic/gdx/Input$KeyboardHeightObserver;->onKeyboardHeightChanged(I)V

    :cond_6
    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setY(F)V

    return-void

    :cond_7
    iget-object p4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->observer:Lcom/badlogic/gdx/Input$KeyboardHeightObserver;

    if-eqz p4, :cond_8

    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getEditTextForNativeInput()Landroid/widget/AutoCompleteTextView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    add-int/2addr v0, p1

    invoke-interface {p4, v0}, Lcom/badlogic/gdx/Input$KeyboardHeightObserver;->onKeyboardHeightChanged(I)V

    :cond_8
    iget-object p4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    invoke-virtual {p4, v1}, Landroid/view/View;->setX(F)V

    iget-object p4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p4, v0}, Landroid/view/View;->setScaleX(F)V

    iget-object p4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    invoke-virtual {p4, v1}, Landroid/view/View;->setY(F)V

    iget-object p4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    check-cast p4, Landroid/app/Activity;

    invoke-virtual {p4}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p4

    invoke-virtual {p4}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object p4

    iget p4, p4, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    and-int/lit16 p4, p4, 0xf0

    const/16 v0, 0x30

    if-eq p4, v0, :cond_9

    move p1, v2

    :cond_9
    iget-object p4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->relativeLayoutField:Landroid/widget/RelativeLayout;

    invoke-virtual {p4}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p4

    neg-int p1, p1

    int-to-float p1, p1

    invoke-virtual {p4, p1}, Landroid/view/ViewPropertyAnimator;->y(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    sget-object p4, Lcom/badlogic/gdx/Gdx;->graphics:Lcom/badlogic/gdx/Graphics;

    invoke-interface {p4}, Lcom/badlogic/gdx/Graphics;->getWidth()I

    move-result p4

    int-to-float p4, p4

    int-to-float v0, p3

    sub-float/2addr p4, v0

    int-to-float v0, p2

    sub-float/2addr p4, v0

    sget-object v0, Lcom/badlogic/gdx/Gdx;->graphics:Lcom/badlogic/gdx/Graphics;

    invoke-interface {v0}, Lcom/badlogic/gdx/Graphics;->getWidth()I

    move-result v0

    int-to-float v0, v0

    div-float/2addr p4, v0

    invoke-virtual {p1, p4}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    sub-int/2addr p2, p3

    int-to-float p2, p2

    const/high16 p3, 0x40000000    # 2.0f

    div-float/2addr p2, p3

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->x(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/16 p2, 0x64

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    new-instance p2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$5;

    invoke-direct {p2, p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$5;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)V

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-virtual {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->unregisterSensorListeners()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-virtual {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->registerSensorListeners()V

    return-void
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .prologue
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->requestFocus:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->requestFocus:Z

    :cond_0
    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchHandler:Lcom/badlogic/gdx/backends/android/AndroidTouchHandler;

    invoke-virtual {p1, p2, p0}, Lcom/badlogic/gdx/backends/android/AndroidTouchHandler;->onTouch(Landroid/view/MotionEvent;Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)V

    iget p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->sleepTime:I

    if-eqz p1, :cond_1

    int-to-long p1, p1

    :try_start_0
    invoke-static {p1, p2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    return v1
.end method

.method public openTextInputField(Lcom/badlogic/gdx/input/NativeInputConfiguration;)V
    .locals 2

    .prologue
    invoke-virtual {p1}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->validate()V

    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->isNativeInputOpen()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->closeTriggered:Z

    if-eqz v0, :cond_0

    :goto_0
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->closeTriggered:Z

    if-eqz v0, :cond_1

    const-wide/16 v0, 0x1

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    return-void

    :cond_0
    new-instance p1, Lcom/badlogic/gdx/utils/GdxRuntimeException;

    const-string v0, "\u050f"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lcom/badlogic/gdx/utils/GdxRuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->onscreenVisible:Z

    if-nez v0, :cond_2

    invoke-virtual {p1}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getTextInputWrapper()Lcom/badlogic/gdx/input/TextInputWrapper;

    move-result-object v0

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->textInputWrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

    invoke-virtual {p1}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->isMultiLine()Z

    move-result v0

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->multiline:Z

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->handle:Landroid/os/Handler;

    new-instance v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;

    invoke-direct {v1, p0, p1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;Lcom/badlogic/gdx/input/NativeInputConfiguration;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_2
    new-instance p1, Lcom/badlogic/gdx/utils/GdxRuntimeException;

    const-string v0, "\u0510"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lcom/badlogic/gdx/utils/GdxRuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public processEvents()V
    .locals 11

    .prologue
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justTouched:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iput-boolean v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justTouched:Z

    move v0, v1

    :goto_0
    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justPressedButtons:[Z

    array-length v3, v2

    if-ge v0, v3, :cond_0

    aput-boolean v1, v2, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_9

    :cond_0
    iget-boolean v0, p0, Lcom/badlogic/gdx/AbstractInput;->keyJustPressed:Z

    if-eqz v0, :cond_1

    iput-boolean v1, p0, Lcom/badlogic/gdx/AbstractInput;->keyJustPressed:Z

    move v0, v1

    :goto_1
    iget-object v2, p0, Lcom/badlogic/gdx/AbstractInput;->justPressedKeys:[Z

    array-length v3, v2

    if-ge v0, v3, :cond_1

    aput-boolean v1, v2, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->processor:Lcom/badlogic/gdx/InputProcessor;

    const/4 v2, 0x1

    if-eqz v0, :cond_c

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    move v4, v1

    :goto_2
    const/4 v5, 0x2

    if-ge v4, v3, :cond_5

    iget-object v6, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;

    iget-wide v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->timeStamp:J

    iput-wide v7, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->currentEventTimeStamp:J

    iget v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->type:I

    if-eqz v7, :cond_4

    if-eq v7, v2, :cond_3

    if-eq v7, v5, :cond_2

    goto :goto_3

    :cond_2
    iget-char v5, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyChar:C

    invoke-interface {v0, v5}, Lcom/badlogic/gdx/InputProcessor;->keyTyped(C)Z

    goto :goto_3

    :cond_3
    iget v5, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    invoke-interface {v0, v5}, Lcom/badlogic/gdx/InputProcessor;->keyUp(I)Z

    goto :goto_3

    :cond_4
    iget v5, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    invoke-interface {v0, v5}, Lcom/badlogic/gdx/InputProcessor;->keyDown(I)Z

    iput-boolean v2, p0, Lcom/badlogic/gdx/AbstractInput;->keyJustPressed:Z

    iget-object v5, p0, Lcom/badlogic/gdx/AbstractInput;->justPressedKeys:[Z

    iget v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$KeyEvent;->keyCode:I

    aput-boolean v2, v5, v7

    :goto_3
    iget-object v5, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedKeyEvents:Lcom/badlogic/gdx/utils/Pool;

    invoke-virtual {v5, v6}, Lcom/badlogic/gdx/utils/Pool;->free(Ljava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_5
    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchEvents:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    move v4, v1

    :goto_4
    if-ge v4, v3, :cond_f

    iget-object v6, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchEvents:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;

    iget-wide v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->timeStamp:J

    iput-wide v7, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->currentEventTimeStamp:J

    iget v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->type:I

    if-eqz v7, :cond_b

    if-eq v7, v2, :cond_a

    if-eq v7, v5, :cond_9

    const/4 v8, 0x3

    if-eq v7, v8, :cond_8

    const/4 v8, 0x4

    if-eq v7, v8, :cond_7

    const/4 v8, 0x5

    if-eq v7, v8, :cond_6

    goto :goto_5

    :cond_6
    iget v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->x:I

    iget v8, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->y:I

    iget v9, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->pointer:I

    iget v10, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->button:I

    invoke-interface {v0, v7, v8, v9, v10}, Lcom/badlogic/gdx/InputProcessor;->touchCancelled(IIII)Z

    goto :goto_5

    :cond_7
    iget v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->x:I

    iget v8, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->y:I

    invoke-interface {v0, v7, v8}, Lcom/badlogic/gdx/InputProcessor;->mouseMoved(II)Z

    goto :goto_5

    :cond_8
    iget v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->scrollAmountX:I

    int-to-float v7, v7

    iget v8, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->scrollAmountY:I

    int-to-float v8, v8

    invoke-interface {v0, v7, v8}, Lcom/badlogic/gdx/InputProcessor;->scrolled(FF)Z

    goto :goto_5

    :cond_9
    iget v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->x:I

    iget v8, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->y:I

    iget v9, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->pointer:I

    invoke-interface {v0, v7, v8, v9}, Lcom/badlogic/gdx/InputProcessor;->touchDragged(III)Z

    goto :goto_5

    :cond_a
    iget v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->x:I

    iget v8, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->y:I

    iget v9, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->pointer:I

    iget v10, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->button:I

    invoke-interface {v0, v7, v8, v9, v10}, Lcom/badlogic/gdx/InputProcessor;->touchUp(IIII)Z

    goto :goto_5

    :cond_b
    iget v7, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->x:I

    iget v8, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->y:I

    iget v9, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->pointer:I

    iget v10, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->button:I

    invoke-interface {v0, v7, v8, v9, v10}, Lcom/badlogic/gdx/InputProcessor;->touchDown(IIII)Z

    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justTouched:Z

    iget-object v7, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justPressedButtons:[Z

    iget v8, v6, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->button:I

    aput-boolean v2, v7, v8

    :goto_5
    iget-object v7, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedTouchEvents:Lcom/badlogic/gdx/utils/Pool;

    invoke-virtual {v7, v6}, Lcom/badlogic/gdx/utils/Pool;->free(Ljava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :cond_c
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchEvents:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    move v3, v1

    :goto_6
    if-ge v3, v0, :cond_e

    iget-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchEvents:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;

    iget v5, v4, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$TouchEvent;->type:I

    if-nez v5, :cond_d

    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->justTouched:Z

    :cond_d
    iget-object v5, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedTouchEvents:Lcom/badlogic/gdx/utils/Pool;

    invoke-virtual {v5, v4}, Lcom/badlogic/gdx/utils/Pool;->free(Ljava/lang/Object;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_6

    :cond_e
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    move v2, v1

    :goto_7
    if-ge v2, v0, :cond_f

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->usedKeyEvents:Lcom/badlogic/gdx/utils/Pool;

    iget-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/badlogic/gdx/utils/Pool;->free(Ljava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_7

    :cond_f
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchEvents:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_10

    move v0, v1

    :goto_8
    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaX:[I

    array-length v3, v2

    if-ge v0, v3, :cond_10

    aput v1, v2, v1

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->deltaY:[I

    aput v1, v2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_8

    :cond_10
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyEvents:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->touchEvents:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    monitor-exit p0

    return-void

    :goto_9
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method registerSensorListeners()V
    .locals 7

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget-boolean v0, v0, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->useAccelerometer:Z

    const-string v1, "\u0511"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/SensorManager;

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, Landroid/hardware/SensorManager;->getSensorList(I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerAvailable:Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    invoke-virtual {v0, v3}, Landroid/hardware/SensorManager;->getSensorList(I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/Sensor;

    new-instance v3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$SensorListener;

    invoke-direct {v3, p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$SensorListener;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)V

    iput-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerListener:Landroid/hardware/SensorEventListener;

    iget-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    iget-object v5, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget v5, v5, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->sensorDelay:I

    invoke-virtual {v4, v3, v0, v5}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    move-result v0

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerAvailable:Z

    goto :goto_0

    :cond_1
    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerAvailable:Z

    :goto_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget-boolean v0, v0, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->useGyroscope:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/SensorManager;

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    const/4 v3, 0x4

    invoke-virtual {v0, v3}, Landroid/hardware/SensorManager;->getSensorList(I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeAvailable:Z

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    invoke-virtual {v0, v3}, Landroid/hardware/SensorManager;->getSensorList(I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/Sensor;

    new-instance v3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$SensorListener;

    invoke-direct {v3, p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$SensorListener;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)V

    iput-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeListener:Landroid/hardware/SensorEventListener;

    iget-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    iget-object v5, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget v5, v5, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->sensorDelay:I

    invoke-virtual {v4, v3, v0, v5}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    move-result v0

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeAvailable:Z

    goto :goto_1

    :cond_3
    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeAvailable:Z

    :goto_1
    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget-boolean v0, v0, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->useRotationVectorSensor:Z

    if-eqz v0, :cond_7

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    if-nez v0, :cond_4

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/SensorManager;

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    :cond_4
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    const/16 v3, 0xb

    invoke-virtual {v0, v3}, Landroid/hardware/SensorManager;->getSensorList(I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_7

    new-instance v3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$SensorListener;

    invoke-direct {v3, p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$SensorListener;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)V

    iput-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorListener:Landroid/hardware/SensorEventListener;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/hardware/Sensor;

    invoke-virtual {v4}, Landroid/hardware/Sensor;->getVendor()Ljava/lang/String;

    move-result-object v5

    const-string v6, "\u0512"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-virtual {v4}, Landroid/hardware/Sensor;->getVersion()I

    move-result v5

    const/4 v6, 0x3

    if-ne v5, v6, :cond_5

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    iget-object v5, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorListener:Landroid/hardware/SensorEventListener;

    iget-object v6, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget v6, v6, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->sensorDelay:I

    invoke-virtual {v3, v5, v4, v6}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    move-result v3

    iput-boolean v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    :cond_6
    iget-boolean v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    if-nez v3, :cond_7

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    iget-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorListener:Landroid/hardware/SensorEventListener;

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/Sensor;

    iget-object v5, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget v5, v5, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->sensorDelay:I

    invoke-virtual {v3, v4, v0, v5}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    move-result v0

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    :cond_7
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget-boolean v0, v0, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->useCompass:Z

    if-eqz v0, :cond_a

    iget-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorAvailable:Z

    if-nez v0, :cond_a

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    if-nez v0, :cond_8

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/SensorManager;

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    :cond_8
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object v0

    if-eqz v0, :cond_9

    iget-boolean v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerAvailable:Z

    iput-boolean v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassAvailable:Z

    if-eqz v1, :cond_b

    new-instance v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$SensorListener;

    invoke-direct {v1, p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$SensorListener;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)V

    iput-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassListener:Landroid/hardware/SensorEventListener;

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->config:Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;

    iget v3, v3, Lcom/badlogic/gdx/backends/android/AndroidApplicationConfiguration;->sensorDelay:I

    invoke-virtual {v2, v1, v0, v3}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    move-result v0

    iput-boolean v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassAvailable:Z

    goto :goto_2

    :cond_9
    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassAvailable:Z

    goto :goto_2

    :cond_a
    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassAvailable:Z

    :cond_b
    :goto_2
    sget-object v0, Lcom/badlogic/gdx/Gdx;->app:Lcom/badlogic/gdx/Application;

    const-string v1, "\u050e"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\u0513"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/badlogic/gdx/Application;->log(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setCatchKey(IZ)V
    .locals 1

    .prologue
    invoke-super {p0, p1, p2}, Lcom/badlogic/gdx/AbstractInput;->setCatchKey(IZ)V

    const/4 v0, 0x4

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->predictiveBackHandler:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    invoke-static {p1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;->access$800(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;)V

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;->access$900(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public setCursorCatched(Z)V
    .locals 0

    return-void
.end method

.method public setCursorPosition(II)V
    .locals 0

    return-void
.end method

.method public setInputProcessor(Lcom/badlogic/gdx/InputProcessor;)V
    .locals 0

    .prologue
    monitor-enter p0

    :try_start_0
    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->processor:Lcom/badlogic/gdx/InputProcessor;

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public setKeyboardAvailable(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->keyboardAvailable:Z

    return-void
.end method

.method public setKeyboardHeightObserver(Lcom/badlogic/gdx/Input$KeyboardHeightObserver;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->observer:Lcom/badlogic/gdx/Input$KeyboardHeightObserver;

    return-void
.end method

.method public setOnscreenKeyboardVisible(Z)V
    .locals 1

    sget-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Default:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    invoke-virtual {p0, p1, v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->setOnscreenKeyboardVisible(ZLcom/badlogic/gdx/Input$OnscreenKeyboardType;)V

    return-void
.end method

.method public setOnscreenKeyboardVisible(ZLcom/badlogic/gdx/Input$OnscreenKeyboardType;)V
    .locals 2

    .prologue
    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->isNativeInputOpen()Z

    move-result v0

    if-nez v0, :cond_0

    iput-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->onscreenVisible:Z

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->handle:Landroid/os/Handler;

    new-instance v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$4;

    invoke-direct {v1, p0, p1, p2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$4;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;ZLcom/badlogic/gdx/Input$OnscreenKeyboardType;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_0
    new-instance p1, Lcom/badlogic/gdx/utils/GdxRuntimeException;

    const-string p2, "\u0514"

    invoke-static {p2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/badlogic/gdx/utils/GdxRuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method unregisterSensorListeners()V
    .locals 3

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    if-eqz v0, :cond_4

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerListener:Landroid/hardware/SensorEventListener;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->accelerometerListener:Landroid/hardware/SensorEventListener;

    :cond_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeListener:Landroid/hardware/SensorEventListener;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    invoke-virtual {v1, v0}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->gyroscopeListener:Landroid/hardware/SensorEventListener;

    :cond_1
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorListener:Landroid/hardware/SensorEventListener;

    if-eqz v0, :cond_2

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    invoke-virtual {v1, v0}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->rotationVectorListener:Landroid/hardware/SensorEventListener;

    :cond_2
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassListener:Landroid/hardware/SensorEventListener;

    if-eqz v0, :cond_3

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    invoke-virtual {v1, v0}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->compassListener:Landroid/hardware/SensorEventListener;

    :cond_3
    iput-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->manager:Landroid/hardware/SensorManager;

    :cond_4
    sget-object v0, Lcom/badlogic/gdx/Gdx;->app:Lcom/badlogic/gdx/Application;

    const-string v1, "\u050e"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\u0515"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/badlogic/gdx/Application;->log(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public vibrate(I)V
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->haptics:Lcom/badlogic/gdx/backends/android/AndroidHaptics;

    invoke-virtual {v0, p1}, Lcom/badlogic/gdx/backends/android/AndroidHaptics;->vibrate(I)V

    return-void
.end method

.method public vibrate(IIZ)V
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->haptics:Lcom/badlogic/gdx/backends/android/AndroidHaptics;

    invoke-virtual {v0, p1, p2, p3}, Lcom/badlogic/gdx/backends/android/AndroidHaptics;->vibrate(IIZ)V

    return-void
.end method

.method public vibrate(IZ)V
    .locals 0

    iget-object p2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->haptics:Lcom/badlogic/gdx/backends/android/AndroidHaptics;

    invoke-virtual {p2, p1}, Lcom/badlogic/gdx/backends/android/AndroidHaptics;->vibrate(I)V

    return-void
.end method

.method public vibrate(Lcom/badlogic/gdx/Input$VibrationType;)V
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->haptics:Lcom/badlogic/gdx/backends/android/AndroidHaptics;

    invoke-virtual {v0, p1}, Lcom/badlogic/gdx/backends/android/AndroidHaptics;->vibrate(Lcom/badlogic/gdx/Input$VibrationType;)V

    return-void
.end method
