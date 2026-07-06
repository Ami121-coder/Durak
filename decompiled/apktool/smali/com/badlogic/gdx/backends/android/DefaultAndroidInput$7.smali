.class Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->openTextInputField(Lcom/badlogic/gdx/input/NativeInputConfiguration;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

.field final synthetic val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;Lcom/badlogic/gdx/input/NativeInputConfiguration;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    iput-object p2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$300(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/widget/RelativeLayout;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$400(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)V

    :cond_0
    iget-object v0, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$100(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/widget/AutoCompleteTextView;

    move-result-object v0

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v1}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$500(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    iget-object v1, v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    const-string v2, "\u0507"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$300(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/widget/RelativeLayout;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_2

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$300(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/widget/RelativeLayout;

    move-result-object v2

    iget-object v4, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v4}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$300(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/widget/RelativeLayout;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    sub-int/2addr v4, v3

    invoke-virtual {v2, v3, v4}, Landroid/view/ViewGroup;->removeViews(II)V

    :cond_2
    new-instance v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$1;

    invoke-direct {v2, p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$1;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;)V

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v2}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getType()Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    move-result-object v2

    sget-object v4, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Password:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const/4 v5, 0x0

    if-eq v2, v4, :cond_3

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    :cond_3
    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v2}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getType()Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    move-result-object v2

    const/4 v6, 0x0

    invoke-static {v2, v6}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->getAndroidInputType(Lcom/badlogic/gdx/Input$OnscreenKeyboardType;Z)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setInputType(I)V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v2}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->isPreventCorrection()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    move-result v2

    const/high16 v7, 0x80000

    or-int/2addr v2, v7

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setInputType(I)V

    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    move-result v2

    and-int/lit16 v2, v2, -0x4001

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setInputType(I)V

    goto :goto_0

    :cond_4
    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    move-result v2

    const v7, 0xc000

    or-int/2addr v2, v7

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setInputType(I)V

    :goto_0
    const/4 v2, 0x6

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setImeOptions(I)V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v2}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->isMultiLine()Z

    move-result v2

    const/high16 v7, 0x2000000

    if-eqz v2, :cond_5

    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    move-result v2

    const/high16 v8, 0x20000

    or-int/2addr v2, v8

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setInputType(I)V

    invoke-virtual {v0}, Landroid/widget/TextView;->getImeOptions()I

    move-result v2

    or-int/2addr v2, v7

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setImeOptions(I)V

    sget-object v2, Lcom/badlogic/gdx/Gdx;->graphics:Lcom/badlogic/gdx/Graphics;

    invoke-interface {v2}, Lcom/badlogic/gdx/Graphics;->getWidth()I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setWidth(I)V

    const/4 v2, 0x3

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setLines(I)V

    goto :goto_1

    :cond_5
    invoke-virtual {v0}, Landroid/widget/TextView;->getImeOptions()I

    move-result v2

    or-int/2addr v2, v7

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setImeOptions(I)V

    invoke-virtual {v0}, Landroid/widget/TextView;->setSingleLine()V

    :goto_1
    new-array v2, v6, [Landroid/text/InputFilter;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$600(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Lcom/badlogic/gdx/input/TextInputWrapper;

    move-result-object v2

    invoke-interface {v2}, Lcom/badlogic/gdx/input/TextInputWrapper;->getText()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v2}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getPlaceholder()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    new-instance v2, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$2;

    invoke-direct {v2, p0}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$2;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;)V

    new-array v7, v3, [Landroid/text/InputFilter;

    aput-object v2, v7, v6

    iget-object v8, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v8}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getMaxLength()Ljava/lang/Integer;

    move-result-object v8

    if-eqz v8, :cond_6

    const/4 v7, 0x2

    new-array v7, v7, [Landroid/text/InputFilter;

    aput-object v2, v7, v6

    new-instance v2, Landroid/text/InputFilter$LengthFilter;

    iget-object v8, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v8}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getMaxLength()Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    invoke-direct {v2, v8}, Landroid/text/InputFilter$LengthFilter;-><init>(I)V

    aput-object v2, v7, v3

    :cond_6
    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v2}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getAutoComplete()[Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_7

    new-instance v2, Landroid/widget/ArrayAdapter;

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    iget-object v3, v3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    iget-object v5, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v5}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getAutoComplete()[Ljava/lang/String;

    move-result-object v5

    const v7, 0x109000a

    invoke-direct {v2, v3, v7, v5}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;I[Ljava/lang/Object;)V

    invoke-virtual {v0, v2}, Landroid/widget/AutoCompleteTextView;->setAdapter(Landroid/widget/ListAdapter;)V

    goto :goto_2

    :cond_7
    invoke-virtual {v0, v5}, Landroid/widget/AutoCompleteTextView;->setAdapter(Landroid/widget/ListAdapter;)V

    :goto_2
    const/4 v2, -0x1

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v2}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getType()Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    move-result-object v2

    if-ne v2, v4, :cond_8

    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v2}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->isShowPasswordButton()Z

    move-result v2

    if-eqz v2, :cond_8

    new-instance v2, Landroid/widget/ImageView;

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    iget-object v3, v3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->context:Landroid/content/Context;

    invoke-direct {v2, v3}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    sget v3, Lcom/badlogic/gdx/backends/android/R$drawable;->design_ic_visibility:I

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    new-instance v3, Landroid/widget/RelativeLayout$LayoutParams;

    const/4 v4, -0x2

    invoke-direct {v3, v4, v4}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v4, 0xb

    invoke-virtual {v3, v4}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    const/16 v4, 0xa

    iput v4, v3, Landroid/widget/RelativeLayout$LayoutParams;->rightMargin:I

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v4

    iput v4, v3, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v4

    iput v4, v3, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v3, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;

    invoke-direct {v3, p0, v0, v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$3;-><init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;Landroid/widget/AutoCompleteTextView;Landroid/widget/ImageView;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/high16 v3, 0x3f000000    # 0.5f

    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    const/4 v3, 0x5

    invoke-virtual {v2, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v3}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$300(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/widget/RelativeLayout;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_8
    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$600(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Lcom/badlogic/gdx/input/TextInputWrapper;

    move-result-object v2

    invoke-interface {v2}, Lcom/badlogic/gdx/input/TextInputWrapper;->getSelectionStart()I

    move-result v2

    iget-object v3, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v3}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$600(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Lcom/badlogic/gdx/input/TextInputWrapper;

    move-result-object v3

    invoke-interface {v3}, Lcom/badlogic/gdx/input/TextInputWrapper;->getSelectionEnd()I

    move-result v3

    invoke-virtual {v0, v2, v3}, Landroid/widget/EditText;->setSelection(II)V

    iget-object v2, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->this$0:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;

    invoke-static {v2}, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;->access$300(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput;)Landroid/widget/RelativeLayout;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    invoke-virtual {v1, v0, v6}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    return-void
.end method
