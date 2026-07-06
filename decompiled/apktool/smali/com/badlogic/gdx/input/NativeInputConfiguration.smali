.class public Lcom/badlogic/gdx/input/NativeInputConfiguration;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private autoComplete:[Ljava/lang/String;

.field private isMultiLine:Z

.field private maxLength:Ljava/lang/Integer;

.field private placeholder:Ljava/lang/String;

.field private preventCorrection:Z

.field private showPasswordButton:Z

.field private textInputWrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

.field private type:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

.field private validator:Lcom/badlogic/gdx/Input$InputStringValidator;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Default:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    iput-object v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->type:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->preventCorrection:Z

    iput-boolean v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->isMultiLine:Z

    const-string v1, ""

    iput-object v1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->placeholder:Ljava/lang/String;

    iput-boolean v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->showPasswordButton:Z

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->autoComplete:[Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getAutoComplete()[Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->autoComplete:[Ljava/lang/String;

    return-object v0
.end method

.method public getMaxLength()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->maxLength:Ljava/lang/Integer;

    return-object v0
.end method

.method public getPlaceholder()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->placeholder:Ljava/lang/String;

    return-object v0
.end method

.method public getTextInputWrapper()Lcom/badlogic/gdx/input/TextInputWrapper;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->textInputWrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

    return-object v0
.end method

.method public getType()Lcom/badlogic/gdx/Input$OnscreenKeyboardType;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->type:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    return-object v0
.end method

.method public getValidator()Lcom/badlogic/gdx/Input$InputStringValidator;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->validator:Lcom/badlogic/gdx/Input$InputStringValidator;

    return-object v0
.end method

.method public isMultiLine()Z
    .locals 1

    iget-boolean v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->isMultiLine:Z

    return v0
.end method

.method public isPreventCorrection()Z
    .locals 1

    iget-boolean v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->preventCorrection:Z

    return v0
.end method

.method public isShowPasswordButton()Z
    .locals 1

    iget-boolean v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->showPasswordButton:Z

    return v0
.end method

.method public setAutoComplete([Ljava/lang/String;)Lcom/badlogic/gdx/input/NativeInputConfiguration;
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->autoComplete:[Ljava/lang/String;

    return-object p0
.end method

.method public setMaxLength(Ljava/lang/Integer;)Lcom/badlogic/gdx/input/NativeInputConfiguration;
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->maxLength:Ljava/lang/Integer;

    return-object p0
.end method

.method public setMultiLine(Z)Lcom/badlogic/gdx/input/NativeInputConfiguration;
    .locals 0

    iput-boolean p1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->isMultiLine:Z

    return-object p0
.end method

.method public setPlaceholder(Ljava/lang/String;)Lcom/badlogic/gdx/input/NativeInputConfiguration;
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->placeholder:Ljava/lang/String;

    return-object p0
.end method

.method public setPreventCorrection(Z)Lcom/badlogic/gdx/input/NativeInputConfiguration;
    .locals 0

    iput-boolean p1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->preventCorrection:Z

    return-object p0
.end method

.method public setShowPasswordButton(Z)Lcom/badlogic/gdx/input/NativeInputConfiguration;
    .locals 0

    iput-boolean p1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->showPasswordButton:Z

    return-object p0
.end method

.method public setTextInputWrapper(Lcom/badlogic/gdx/input/TextInputWrapper;)Lcom/badlogic/gdx/input/NativeInputConfiguration;
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->textInputWrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

    return-object p0
.end method

.method public setType(Lcom/badlogic/gdx/Input$OnscreenKeyboardType;)Lcom/badlogic/gdx/input/NativeInputConfiguration;
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->type:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    return-object p0
.end method

.method public setValidator(Lcom/badlogic/gdx/Input$InputStringValidator;)Lcom/badlogic/gdx/input/NativeInputConfiguration;
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->validator:Lcom/badlogic/gdx/Input$InputStringValidator;

    return-object p0
.end method

.method public validate()V
    .locals 4

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->type:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    if-nez v0, :cond_0

    const-string v1, "\u09c6"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->textInputWrapper:Lcom/badlogic/gdx/input/TextInputWrapper;

    if-nez v2, :cond_1

    const-string v1, "\u09c7"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_1
    iget-boolean v2, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->showPasswordButton:Z

    if-eqz v2, :cond_2

    sget-object v2, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Password:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    if-eq v0, v2, :cond_2

    const-string v1, "\u09c8"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_2
    iget-object v2, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->placeholder:Ljava/lang/String;

    if-nez v2, :cond_3

    const-string v1, "\u09c9"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_3
    iget-object v2, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->autoComplete:[Ljava/lang/String;

    if-eqz v2, :cond_4

    sget-object v3, Lcom/badlogic/gdx/Input$OnscreenKeyboardType;->Default:Lcom/badlogic/gdx/Input$OnscreenKeyboardType;

    if-eq v0, v3, :cond_4

    const-string v1, "\u09ca"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_4
    if-eqz v2, :cond_5

    iget-boolean v0, p0, Lcom/badlogic/gdx/input/NativeInputConfiguration;->isMultiLine:Z

    if-eqz v0, :cond_5

    const-string v1, "\u09cb"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_5
    if-nez v1, :cond_6

    return-void

    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "\u09cc"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
