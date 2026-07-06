.class Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$3:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1$1;->this$3:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1$1;->this$3:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;->this$2:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    const-string v1, "\u0508"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1$1;->this$3:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;

    iget-object v1, v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;->this$2:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;

    iget-object v1, v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->val$view:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    return-void
.end method
