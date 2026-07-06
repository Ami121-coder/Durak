.class Lcom/badlogic/gdx/utils/JsonString$JsonObject;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/badlogic/gdx/utils/JsonString;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "JsonObject"
.end annotation


# instance fields
.field final array:Z

.field needsComma:Z

.field final synthetic this$0:Lcom/badlogic/gdx/utils/JsonString;


# direct methods
.method constructor <init>(Lcom/badlogic/gdx/utils/JsonString;Z)V
    .locals 0

    .prologue
    iput-object p1, p0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->this$0:Lcom/badlogic/gdx/utils/JsonString;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->array:Z

    iget-object p1, p1, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    if-eqz p2, :cond_0

    const/16 p2, 0x5b

    goto :goto_0

    :cond_0
    const/16 p2, 0x7b

    :goto_0
    invoke-virtual {p1, p2}, Lcom/badlogic/gdx/utils/StringBuilder;->append(C)Lcom/badlogic/gdx/utils/StringBuilder;

    return-void
.end method


# virtual methods
.method close()V
    .locals 2

    .prologue
    iget-object v0, p0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->this$0:Lcom/badlogic/gdx/utils/JsonString;

    iget-object v0, v0, Lcom/badlogic/gdx/utils/JsonString;->buffer:Lcom/badlogic/gdx/utils/StringBuilder;

    iget-boolean v1, p0, Lcom/badlogic/gdx/utils/JsonString$JsonObject;->array:Z

    if-eqz v1, :cond_0

    const/16 v1, 0x5d

    goto :goto_0

    :cond_0
    const/16 v1, 0x7d

    :goto_0
    invoke-virtual {v0, v1}, Lcom/badlogic/gdx/utils/StringBuilder;->append(C)Lcom/badlogic/gdx/utils/StringBuilder;

    return-void
.end method
