.class Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$2:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;->this$2:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;->this$2:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->wrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

    invoke-interface {v0}, Lcom/badlogic/gdx/input/TextInputWrapper;->shouldClose()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;->this$2:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$700(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1$1;

    invoke-direct {v1, p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1$1;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method
