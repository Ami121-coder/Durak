.class Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;-><init>(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider$1;->this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 1

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider$1;->this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;

    invoke-static {v0}, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->access$000(Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider$1;->this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;

    invoke-static {v0}, Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;->access$100(Lcom/badlogic/gdx/backends/android/keyboardheight/StandardKeyboardHeightProvider;)V

    :cond_0
    return-void
.end method
