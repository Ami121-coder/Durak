.class Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/InputFilter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$2;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public filter(Ljava/lang/CharSequence;IILandroid/text/Spanned;II)Ljava/lang/CharSequence;
    .locals 6

    .prologue
    new-instance p4, Ljava/lang/StringBuilder;

    sub-int p5, p3, p2

    invoke-direct {p4, p5}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 p5, 0x1

    move p6, p2

    :goto_0
    if-ge p6, p3, :cond_2

    invoke-interface {p1, p6}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$2;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;

    iget-object v1, v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v1}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getValidator()Lcom/badlogic/gdx/Input$InputStringValidator;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7$2;->this$1:Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;

    iget-object v1, v1, Lcom/badlogic/gdx/backends/android/DefaultAndroidInput$7;->val$configuration:Lcom/badlogic/gdx/input/NativeInputConfiguration;

    invoke-virtual {v1}, Lcom/badlogic/gdx/input/NativeInputConfiguration;->getValidator()Lcom/badlogic/gdx/Input$InputStringValidator;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/badlogic/gdx/Input$InputStringValidator;->validate(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    const/4 p5, 0x0

    goto :goto_2

    :cond_1
    :goto_1
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :goto_2
    add-int/lit8 p6, p6, 0x1

    goto :goto_0

    :cond_2
    if-eqz p5, :cond_3

    const/4 p1, 0x0

    return-object p1

    :cond_3
    instance-of p3, p1, Landroid/text/Spanned;

    if-eqz p3, :cond_4

    new-instance p3, Landroid/text/SpannableString;

    invoke-direct {p3, p4}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object v0, p1

    check-cast v0, Landroid/text/Spanned;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    const/4 v3, 0x0

    const/4 v5, 0x0

    move v1, p2

    move-object v4, p3

    invoke-static/range {v0 .. v5}, Landroid/text/TextUtils;->copySpansFrom(Landroid/text/Spanned;IILjava/lang/Class;Landroid/text/Spannable;I)V

    return-object p3

    :cond_4
    return-object p4
.end method
