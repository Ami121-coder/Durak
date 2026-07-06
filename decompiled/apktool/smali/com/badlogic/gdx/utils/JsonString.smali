.class public Lcom/badlogic/gdx/utils/JsonString;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/badlogic/gdx/utils/JsonString$JsonObject;
    }
.end annotation


# instance fields
.field final buffer:Lcom/badlogic/gdx/utils/StringBuilder;

.field private current:Lcom/badlogic/gdx/utils/JsonString$JsonObject;

.field private named:Z

.field private outputType:Lcom/badlogic/gdx/utils/JsonWriter$OutputType;

.field private quoteLongValues:Z

.field private final stack:Lcom/badlogic/gdx/utils/Array;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/badlogic/gdx/utils/Array<",
            "Lcom/badlogic/gdx/utils/JsonString$JsonObject;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/badlogic/gdx/utils/Array;

    invoke-direct {v0}, Lcom/badlogic/gdx/utils/Array;-><init>()V

    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->stack:Lcom/badlogic/gdx/utils/Array;

    sget-object v0, Lcom/badlogic/gdx/utils/JsonWriter$OutputType;->json:Lcom/badlogic/gdx/utils/JsonWriter$OutputType;

    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->outputType:Lcom/badlogic/gdx/utils/JsonWriter$OutputType;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonString;->quoteLongValues:Z

    new-instance v0, Lcom/badlogic/gdx/utils/StringBuilder;

    invoke-direct {v0}, Lcom/badlogic/gdx/utils/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    return-void
.end method

.method private requireCommaOrName()V
    .locals 2

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->current:Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-boolean v1, v0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->array:Z

    if-eqz v1, :cond_2

    iget-boolean v1, v0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->needsComma:Z

    if-nez v1, :cond_1

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->needsComma:Z

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Lcom/badlogic/gdx/utils/StringBuilder;->append(C)Lcom/badlogic/gdx/utils/StringBuilder;

    goto :goto_0

    :cond_2
    iget-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonString;->named:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonString;->named:Z

    :goto_0
    return-void

    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "\u0d75"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public array()Lcom/badlogic/gdx/utils/JsonString;
    .locals 3

    invoke-direct {p0}, Lcom/badlogic/gdx/utils/JsonString;->requireCommaOrName()V

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->stack:Lcom/badlogic/gdx/utils/Array;

    new-instance v1, Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lcom/badlogic/gdx/utils/JsonString$JsonObject;-><init>(Lcom/badlogic/gdx/utils/JsonString;Z)V

    iput-object v1, p0, Lcom/badlogic/gdx/utils/JsonString;->current:Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    invoke-virtual {v0, v1}, Lcom/badlogic/gdx/utils/Array;->add(Ljava/lang/Object;)V

    return-object p0
.end method

.method public array(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;
    .locals 0

    invoke-virtual {p0, p1}, Lcom/badlogic/gdx/utils/JsonString;->name(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;

    move-result-object p1

    invoke-virtual {p1}, Lcom/badlogic/gdx/utils/JsonString;->array()Lcom/badlogic/gdx/utils/JsonString;

    move-result-object p1

    return-object p1
.end method

.method public close()Lcom/badlogic/gdx/utils/JsonString;
    .locals 1

    .prologue
    :goto_0
    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->stack:Lcom/badlogic/gdx/utils/Array;

    iget v0, v0, Lcom/badlogic/gdx/utils/Array;->size:I

    if-lez v0, :cond_0

    invoke-virtual {p0}, Lcom/badlogic/gdx/utils/JsonString;->pop()Lcom/badlogic/gdx/utils/JsonString;

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public getBuffer()Lcom/badlogic/gdx/utils/StringBuilder;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    return-object v0
.end method

.method public json(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;
    .locals 1

    invoke-direct {p0}, Lcom/badlogic/gdx/utils/JsonString;->requireCommaOrName()V

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    invoke-virtual {v0, p1}, Lcom/badlogic/gdx/utils/StringBuilder;->append(Ljava/lang/String;)Lcom/badlogic/gdx/utils/StringBuilder;

    return-object p0
.end method

.method public json(Ljava/lang/String;Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;
    .locals 0

    invoke-virtual {p0, p1}, Lcom/badlogic/gdx/utils/JsonString;->name(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/badlogic/gdx/utils/JsonString;->json(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;

    move-result-object p1

    return-object p1
.end method

.method public name(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;
    .locals 3

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->current:Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    if-eqz v0, :cond_1

    iget-boolean v1, v0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->array:Z

    if-nez v1, :cond_1

    iget-boolean v1, v0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->needsComma:Z

    const/4 v2, 0x1

    if-nez v1, :cond_0

    iput-boolean v2, v0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->needsComma:Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Lcom/badlogic/gdx/utils/StringBuilder;->append(C)Lcom/badlogic/gdx/utils/StringBuilder;

    :goto_0
    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    iget-object v1, p0, Lcom/badlogic/gdx/utils/JsonString;->outputType:Lcom/badlogic/gdx/utils/JsonWriter$OutputType;

    invoke-virtual {v1, p1}, Lcom/badlogic/gdx/utils/JsonWriter$OutputType;->quoteName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/badlogic/gdx/utils/StringBuilder;->append(Ljava/lang/String;)Lcom/badlogic/gdx/utils/StringBuilder;

    iget-object p1, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    const/16 v0, 0x3a

    invoke-virtual {p1, v0}, Lcom/badlogic/gdx/utils/StringBuilder;->append(C)Lcom/badlogic/gdx/utils/StringBuilder;

    iput-boolean v2, p0, Lcom/badlogic/gdx/utils/JsonString;->named:Z

    return-object p0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "\u0d76"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public object()Lcom/badlogic/gdx/utils/JsonString;
    .locals 3

    invoke-direct {p0}, Lcom/badlogic/gdx/utils/JsonString;->requireCommaOrName()V

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->stack:Lcom/badlogic/gdx/utils/Array;

    new-instance v1, Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/badlogic/gdx/utils/JsonString$JsonObject;-><init>(Lcom/badlogic/gdx/utils/JsonString;Z)V

    iput-object v1, p0, Lcom/badlogic/gdx/utils/JsonString;->current:Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    invoke-virtual {v0, v1}, Lcom/badlogic/gdx/utils/Array;->add(Ljava/lang/Object;)V

    return-object p0
.end method

.method public object(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;
    .locals 0

    invoke-virtual {p0, p1}, Lcom/badlogic/gdx/utils/JsonString;->name(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;

    move-result-object p1

    invoke-virtual {p1}, Lcom/badlogic/gdx/utils/JsonString;->object()Lcom/badlogic/gdx/utils/JsonString;

    move-result-object p1

    return-object p1
.end method

.method public pop()Lcom/badlogic/gdx/utils/JsonString;
    .locals 2

    .prologue
    iget-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonString;->named:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->stack:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/Array;->pop()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->close()V

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->stack:Lcom/badlogic/gdx/utils/Array;

    iget v1, v0, Lcom/badlogic/gdx/utils/Array;->size:I

    if-nez v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/Array;->peek()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    :goto_0
    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->current:Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    return-object p0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "\u0d77"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public reset()V
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/StringBuilder;->clear()V

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->stack:Lcom/badlogic/gdx/utils/Array;

    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/Array;->clear()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->current:Lcom/badlogic/gdx/utils/JsonString$JsonObject;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonString;->named:Z

    return-void
.end method

.method public set(Ljava/lang/String;Ljava/lang/Object;)Lcom/badlogic/gdx/utils/JsonString;
    .locals 0

    invoke-virtual {p0, p1}, Lcom/badlogic/gdx/utils/JsonString;->name(Ljava/lang/String;)Lcom/badlogic/gdx/utils/JsonString;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/badlogic/gdx/utils/JsonString;->value(Ljava/lang/Object;)Lcom/badlogic/gdx/utils/JsonString;

    move-result-object p1

    return-object p1
.end method

.method public setOutputType(Lcom/badlogic/gdx/utils/JsonWriter$OutputType;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/utils/JsonString;->outputType:Lcom/badlogic/gdx/utils/JsonWriter$OutputType;

    return-void
.end method

.method public setQuoteLongValues(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/badlogic/gdx/utils/JsonString;->quoteLongValues:Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    invoke-virtual {v0}, Lcom/badlogic/gdx/utils/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public value(Ljava/lang/Object;)Lcom/badlogic/gdx/utils/JsonString;
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/badlogic/gdx/utils/Null;
        .end annotation
    .end param

    .prologue
    iget-boolean v0, p0, Lcom/badlogic/gdx/utils/JsonString;->quoteLongValues:Z

    if-eqz v0, :cond_1

    instance-of v0, p1, Ljava/lang/Long;

    if-nez v0, :cond_0

    instance-of v0, p1, Ljava/lang/Double;

    if-nez v0, :cond_0

    instance-of v0, p1, Ljava/math/BigDecimal;

    if-nez v0, :cond_0

    instance-of v0, p1, Ljava/math/BigInteger;

    if-eqz v0, :cond_1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_1
    instance-of v0, p1, Ljava/lang/Number;

    if-eqz v0, :cond_2

    move-object v0, p1

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v3

    long-to-double v5, v1

    cmpl-double v0, v3, v5

    if-nez v0, :cond_2

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/badlogic/gdx/utils/JsonString;->requireCommaOrName()V

    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    iget-object v1, p0, Lcom/badlogic/gdx/utils/JsonString;->outputType:Lcom/badlogic/gdx/utils/JsonWriter$OutputType;

    invoke-virtual {v1, p1}, Lcom/badlogic/gdx/utils/JsonWriter$OutputType;->quoteValue(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/badlogic/gdx/utils/StringBuilder;->append(Ljava/lang/String;)Lcom/badlogic/gdx/utils/StringBuilder;

    return-object p0
.end method
