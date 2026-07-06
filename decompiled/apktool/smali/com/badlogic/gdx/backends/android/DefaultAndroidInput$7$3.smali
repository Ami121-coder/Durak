.class Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private isHidding:Z

.field final synthetic this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;

.field final synthetic val$editText:Landroid/widget/AutoCompleteTextView;

.field final synthetic val$imageView:Landroid/widget/ImageView;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;Landroid/widget/AutoCompleteTextView;Landroid/widget/ImageView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;

    iput-object p2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->val$editText:Landroid/widget/AutoCompleteTextView;

    iput-object p3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->val$imageView:Landroid/widget/ImageView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->isHidding:Z

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .prologue
    iget-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->val$editText:Landroid/widget/AutoCompleteTextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionStart()I

    move-result p1

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->val$editText:Landroid/widget/AutoCompleteTextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getSelectionStart()I

    move-result v0

    iget-boolean v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->isHidding:Z

    xor-int/lit8 v2, v1, 0x1

    iput-boolean v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->isHidding:Z

    if-nez v1, :cond_0

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->val$editText:Landroid/widget/AutoCompleteTextView;

    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->val$imageView:Landroid/widget/ImageView;

    sget v2, Lcom/badlogic/gdx/backends/android/R$drawable;->design_ic_visibility:I

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->val$editText:Landroid/widget/AutoCompleteTextView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->val$imageView:Landroid/widget/ImageView;

    sget v2, Lcom/badlogic/gdx/backends/android/R$drawable;->design_ic_visibility_off:I

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    :goto_0
    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;->val$editText:Landroid/widget/AutoCompleteTextView;

    invoke-virtual {v1, p1, v0}, Landroid/widget/EditText;->setSelection(II)V

    return-void
.end method
