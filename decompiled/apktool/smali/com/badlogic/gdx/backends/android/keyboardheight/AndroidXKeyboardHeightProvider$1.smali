.class Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/core/view/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->start()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider$1;->this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/k1;)Landroidx/core/view/k1;
    .locals 4

    .prologue
    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider$1;->this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;

    invoke-static {p1}, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->access$000(Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;)Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p2

    :cond_0
    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider$1;->this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;

    invoke-static {p1}, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->access$100(Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;)Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    invoke-static {}, Landroidx/core/view/k1$m;->b()I

    move-result v0

    invoke-virtual {p2, v0}, Landroidx/core/view/k1;->o(I)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {}, Landroidx/core/view/k1$m;->b()I

    move-result v0

    invoke-virtual {p2, v0}, Landroidx/core/view/k1;->f(I)Landroidx/core/graphics/b;

    move-result-object v0

    const/4 v1, 0x1

    if-ne p1, v1, :cond_1

    iget v1, v0, Landroidx/core/graphics/b;->d:I

    invoke-static {v1}, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->access$202(I)I

    goto :goto_0

    :cond_1
    iget v1, v0, Landroidx/core/graphics/b;->d:I

    invoke-static {v1}, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->access$302(I)I

    :goto_0
    const/4 v1, -0x1

    invoke-virtual {p2, v1}, Landroidx/core/view/k1;->f(I)Landroidx/core/graphics/b;

    move-result-object v2

    iget v2, v2, Landroidx/core/graphics/b;->a:I

    invoke-virtual {p2, v1}, Landroidx/core/view/k1;->f(I)Landroidx/core/graphics/b;

    move-result-object v1

    iget v1, v1, Landroidx/core/graphics/b;->c:I

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider$1;->this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;

    invoke-static {v3}, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->access$000(Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;)Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

    move-result-object v3

    iget v0, v0, Landroidx/core/graphics/b;->d:I

    invoke-interface {v3, v0, v2, v1, p1}, Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;->onKeyboardHeightChanged(IIII)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider$1;->this$0:Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;

    invoke-static {v0}, Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;->access$000(Lcom/badlogic/gdx/backends/android/keyboardheight/AndroidXKeyboardHeightProvider;)Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v0, v1, v1, v1, p1}, Lcom/badlogic/gdx/backends/android/keyboardheight/KeyboardHeightObserver;->onKeyboardHeightChanged(IIII)V

    :goto_1
    return-object p2
.end method
