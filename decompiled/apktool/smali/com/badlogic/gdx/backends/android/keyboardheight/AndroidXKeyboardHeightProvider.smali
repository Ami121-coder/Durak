.class public Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightProvider;


# static fields
.field private static keyboardLandscapeHeight:I

.field private static keyboardPortraitHeight:I


# instance fields
.field private final activity:Landroid/app/Activity;

.field private observer:Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

.field private view:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->activity:Landroid/app/Activity;

    return-void
.end method

.method static synthetic access$000(Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;)Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;
    .locals 0

    iget-object p0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->observer:Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

    return-object p0
.end method

.method static synthetic access$100(Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;)Landroid/app/Activity;
    .locals 0

    iget-object p0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$202(I)I
    .locals 0

    sput p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->keyboardPortraitHeight:I

    return p0
.end method

.method static synthetic access$302(I)I
    .locals 0

    sput p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->keyboardLandscapeHeight:I

    return p0
.end method


# virtual methods
.method public close()V
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->view:Landroid/view/View;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/core/view/x0;->w0(Landroid/view/View;Landroidx/core/view/h0;)V

    return-void
.end method

.method public getKeyboardLandscapeHeight()I
    .locals 1

    sget v0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->keyboardLandscapeHeight:I

    return v0
.end method

.method public getKeyboardPortraitHeight()I
    .locals 1

    sget v0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->keyboardPortraitHeight:I

    return v0
.end method

.method public setKeyboardHeightObserver(Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->observer:Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

    return-void
.end method

.method public start()V
    .locals 2

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->activity:Landroid/app/Activity;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->view:Landroid/view/View;

    new-instance v1, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider$1;

    invoke-direct {v1, p0}, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider$1;-><init>(Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;)V

    invoke-static {v0, v1}, Landroidx/core/view/x0;->w0(Landroid/view/View;Landroidx/core/view/h0;)V

    return-void
.end method
