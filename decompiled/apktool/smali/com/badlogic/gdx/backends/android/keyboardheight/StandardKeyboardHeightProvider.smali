.class public Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;
.super Landroid/widget/PopupWindow;
.source "SourceFile"

# interfaces
.implements Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightProvider;


# static fields
.field private static final TAG:Ljava/lang/String;

.field private static keyboardLandscapeHeight:I

.field private static keyboardPortraitHeight:I


# instance fields
.field private activity:Landroid/app/Activity;

.field private observer:Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

.field private parentView:Landroid/view/View;

.field private popupView:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\u0526"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->TAG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 2

    invoke-direct {p0, p1}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->activity:Landroid/app/Activity;

    const-string v0, "\u0525"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/LayoutInflater;

    new-instance v0, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/LayoutInflater;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {p1, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->popupView:Landroid/view/View;

    invoke-virtual {p0, v0}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    const/16 p1, 0x15

    invoke-virtual {p0, p1}, Landroid/widget/PopupWindow;->setSoftInputMode(I)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/widget/PopupWindow;->setInputMethodMode(I)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/widget/PopupWindow;->setWidth(I)V

    invoke-virtual {p0, v1}, Landroid/widget/PopupWindow;->setHeight(I)V

    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->popupView:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    new-instance v0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider$1;

    invoke-direct {v0, p0}, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider$1;-><init>(Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;)V

    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    return-void
.end method

.method static synthetic access$000(Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;)Landroid/view/View;
    .locals 0

    iget-object p0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->popupView:Landroid/view/View;

    return-object p0
.end method

.method static synthetic access$100(Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;)V
    .locals 0

    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->handleOnGlobalLayout()V

    return-void
.end method

.method private getScreenOrientation()I
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->activity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    return v0
.end method

.method private handleOnGlobalLayout()V
    .locals 5

    .prologue
    new-instance v0, Landroid/graphics/Point;

    invoke-direct {v0}, Landroid/graphics/Point;-><init>()V

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v1

    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/Display;->getSize(Landroid/graphics/Point;)V

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->popupView:Landroid/view/View;

    invoke-virtual {v2, v1}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    invoke-direct {p0}, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->getScreenOrientation()I

    move-result v2

    iget v3, v0, Landroid/graphics/Point;->y:I

    iget v4, v1, Landroid/graphics/Rect;->bottom:I

    sub-int/2addr v3, v4

    iget v4, v1, Landroid/graphics/Rect;->left:I

    iget v0, v0, Landroid/graphics/Point;->x:I

    iget v1, v1, Landroid/graphics/Rect;->right:I

    sub-int/2addr v0, v1

    add-int/2addr v0, v4

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    if-nez v3, :cond_0

    const/4 v1, 0x0

    invoke-direct {p0, v1, v4, v0, v2}, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->notifyKeyboardHeightChanged(IIII)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    if-ne v2, v1, :cond_1

    sput v3, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->keyboardPortraitHeight:I

    invoke-direct {p0, v3, v4, v0, v2}, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->notifyKeyboardHeightChanged(IIII)V

    goto :goto_0

    :cond_1
    sput v3, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->keyboardLandscapeHeight:I

    invoke-direct {p0, v3, v4, v0, v2}, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->notifyKeyboardHeightChanged(IIII)V

    :goto_0
    return-void
.end method

.method private notifyKeyboardHeightChanged(IIII)V
    .locals 1

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->observer:Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2, p3, p4}, Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;->onKeyboardHeightChanged(IIII)V

    :cond_0
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->observer:Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

    invoke-virtual {p0}, Landroid/widget/PopupWindow;->dismiss()V

    return-void
.end method

.method public getKeyboardLandscapeHeight()I
    .locals 1

    sget v0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->keyboardLandscapeHeight:I

    return v0
.end method

.method public getKeyboardPortraitHeight()I
    .locals 1

    sget v0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->keyboardPortraitHeight:I

    return v0
.end method

.method public setKeyboardHeightObserver(Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->observer:Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

    return-void
.end method

.method public start()V
    .locals 2

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->activity:Landroid/app/Activity;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->parentView:Landroid/view/View;

    invoke-virtual {p0}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->parentView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {p0, v0}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->parentView:Landroid/view/View;

    invoke-virtual {p0, v0, v1, v1, v1}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V

    :cond_0
    return-void
.end method
