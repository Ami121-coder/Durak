.class Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;

.field final synthetic val$selection:I

.field final synthetic val$text:Ljava/lang/String;

.field final synthetic val$view:Landroid/view/View;

.field wrapper:Lcom/badlogic/gdx/input/TextInputWrapper;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;Ljava/lang/String;ILandroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;

    iput-object p2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->val$text:Ljava/lang/String;

    iput p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->val$selection:I

    iput-object p4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->val$view:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object p1, p1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {p1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$600(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Lcom/badlogic/gdx/input/TextInputWrapper;

    move-result-object p1

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->wrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->wrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->val$text:Ljava/lang/String;

    invoke-interface {v0, v1}, Lcom/badlogic/gdx/input/TextInputWrapper;->setText(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->wrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

    iget v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->val$selection:I

    invoke-interface {v0, v1}, Lcom/badlogic/gdx/input/TextInputWrapper;->setPosition(I)V

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;

    iget-boolean v1, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;->val$sendReturn:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-virtual {v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getInputProcessor()Lcom/badlogic/gdx/InputProcessor;

    move-result-object v0

    const/16 v1, 0x42

    invoke-interface {v0, v1}, Lcom/badlogic/gdx/InputProcessor;->keyDown(I)Z

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;

    iget-object v0, v0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-virtual {v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getInputProcessor()Lcom/badlogic/gdx/InputProcessor;

    move-result-object v0

    const/16 v1, 0xd

    invoke-interface {v0, v1}, Lcom/badlogic/gdx/InputProcessor;->keyTyped(C)Z

    :cond_0
    sget-object v0, Lcom/badlogic/gdx/Gdx;->app:Lcom/badlogic/gdx/Application;

    new-instance v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;

    invoke-direct {v1, p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1$1;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$8$1;)V

    invoke-interface {v0, v1}, Lcom/badlogic/gdx/Application;->postRunnable(Ljava/lang/Runnable;)V

    return-void
.end method
