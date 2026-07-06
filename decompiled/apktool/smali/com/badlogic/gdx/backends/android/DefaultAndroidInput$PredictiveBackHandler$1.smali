.class Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler$1;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onBackInvoked()V
    .locals 2

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler$1;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$1000(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Lcom/badlogic/gdx/InputProcessor;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler$1;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$PredictiveBackHandler;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$1000(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Lcom/badlogic/gdx/InputProcessor;

    move-result-object v0

    const/4 v1, 0x4

    invoke-interface {v0, v1}, Lcom/badlogic/gdx/InputProcessor;->keyDown(I)Z

    :cond_0
    return-void
.end method
