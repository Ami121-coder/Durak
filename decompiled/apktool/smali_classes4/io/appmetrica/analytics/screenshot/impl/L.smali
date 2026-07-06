.class public final Lio/appmetrica/analytics/screenshot/impl/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/JsonParser;


# instance fields
.field public final a:Lio/appmetrica/analytics/screenshot/impl/Y;

.field public final b:Lio/appmetrica/analytics/screenshot/impl/X;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Lio/appmetrica/analytics/screenshot/impl/L;-><init>(Lio/appmetrica/analytics/screenshot/impl/Y;Lio/appmetrica/analytics/screenshot/impl/X;ILkotlin/jvm/internal/i;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/screenshot/impl/Y;Lio/appmetrica/analytics/screenshot/impl/X;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/screenshot/impl/L;->a:Lio/appmetrica/analytics/screenshot/impl/Y;

    iput-object p2, p0, Lio/appmetrica/analytics/screenshot/impl/L;->b:Lio/appmetrica/analytics/screenshot/impl/X;

    return-void
.end method

.method public synthetic constructor <init>(Lio/appmetrica/analytics/screenshot/impl/Y;Lio/appmetrica/analytics/screenshot/impl/X;ILkotlin/jvm/internal/i;)V
    .locals 6

    .prologue
    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    new-instance p1, Lio/appmetrica/analytics/screenshot/impl/Y;

    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v5}, Lio/appmetrica/analytics/screenshot/impl/Y;-><init>(Lio/appmetrica/analytics/screenshot/impl/g;Lio/appmetrica/analytics/screenshot/impl/c0;Lio/appmetrica/analytics/screenshot/impl/r;ILkotlin/jvm/internal/i;)V

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    new-instance p2, Lio/appmetrica/analytics/screenshot/impl/X;

    invoke-direct {p2}, Lio/appmetrica/analytics/screenshot/impl/X;-><init>()V

    :cond_1
    invoke-direct {p0, p1, p2}, Lio/appmetrica/analytics/screenshot/impl/L;-><init>(Lio/appmetrica/analytics/screenshot/impl/Y;Lio/appmetrica/analytics/screenshot/impl/X;)V

    return-void
.end method


# virtual methods
.method public final a(Lorg/json/JSONObject;)Lio/appmetrica/analytics/screenshot/impl/J;
    .locals 10

    .prologue
    sget-boolean v0, Lio/appmetrica/analytics/screenshot/impl/o;->a:Z

    const-string v1, "\uff7d"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1, v0}, Lio/appmetrica/analytics/coreutils/internal/parsing/RemoteConfigJsonUtils;->extractFeature(Lorg/json/JSONObject;Ljava/lang/String;Z)Z

    move-result v0

    iget-object v2, p0, Lio/appmetrica/analytics/screenshot/impl/L;->a:Lio/appmetrica/analytics/screenshot/impl/Y;

    iget-object v3, p0, Lio/appmetrica/analytics/screenshot/impl/L;->b:Lio/appmetrica/analytics/screenshot/impl/X;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-nez p1, :cond_0

    new-instance p1, Lio/appmetrica/analytics/screenshot/impl/Q;

    invoke-direct {p1}, Lio/appmetrica/analytics/screenshot/impl/Q;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/screenshot/impl/N;

    invoke-direct {v1}, Lio/appmetrica/analytics/screenshot/impl/N;-><init>()V

    iput-object v1, p1, Lio/appmetrica/analytics/screenshot/impl/Q;->a:Lio/appmetrica/analytics/screenshot/impl/N;

    new-instance v1, Lio/appmetrica/analytics/screenshot/impl/P;

    invoke-direct {v1}, Lio/appmetrica/analytics/screenshot/impl/P;-><init>()V

    iput-object v1, p1, Lio/appmetrica/analytics/screenshot/impl/Q;->b:Lio/appmetrica/analytics/screenshot/impl/P;

    new-instance v1, Lio/appmetrica/analytics/screenshot/impl/O;

    invoke-direct {v1}, Lio/appmetrica/analytics/screenshot/impl/O;-><init>()V

    sget-object v3, Lio/appmetrica/analytics/screenshot/impl/o;->b:[Ljava/lang/String;

    iput-object v3, v1, Lio/appmetrica/analytics/screenshot/impl/O;->c:[Ljava/lang/String;

    iput-object v1, p1, Lio/appmetrica/analytics/screenshot/impl/Q;->c:Lio/appmetrica/analytics/screenshot/impl/O;

    goto/16 :goto_5

    :cond_0
    new-instance v1, Lio/appmetrica/analytics/screenshot/impl/Q;

    invoke-direct {v1}, Lio/appmetrica/analytics/screenshot/impl/Q;-><init>()V

    iget-object v4, v3, Lio/appmetrica/analytics/screenshot/impl/X;->a:Lio/appmetrica/analytics/screenshot/impl/f;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "\uff7e"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    const-string v5, "\uff7f"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    if-nez v4, :cond_1

    move-object v7, v6

    goto :goto_0

    :cond_1
    new-instance v7, Lio/appmetrica/analytics/screenshot/impl/N;

    invoke-direct {v7}, Lio/appmetrica/analytics/screenshot/impl/N;-><init>()V

    invoke-static {v4, v5}, Lio/appmetrica/analytics/coreutils/internal/parsing/JsonUtils;->optBooleanOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v7, Lio/appmetrica/analytics/screenshot/impl/N;->a:Z

    :cond_2
    :goto_0
    if-eqz v7, :cond_3

    iput-object v7, v1, Lio/appmetrica/analytics/screenshot/impl/Q;->a:Lio/appmetrica/analytics/screenshot/impl/N;

    :cond_3
    iget-object v4, v3, Lio/appmetrica/analytics/screenshot/impl/X;->b:Lio/appmetrica/analytics/screenshot/impl/b0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "\uff80"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    if-nez v4, :cond_4

    move-object v7, v6

    goto :goto_1

    :cond_4
    new-instance v7, Lio/appmetrica/analytics/screenshot/impl/P;

    invoke-direct {v7}, Lio/appmetrica/analytics/screenshot/impl/P;-><init>()V

    invoke-static {v4, v5}, Lio/appmetrica/analytics/coreutils/internal/parsing/JsonUtils;->optBooleanOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v8

    if-eqz v8, :cond_5

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    iput-boolean v8, v7, Lio/appmetrica/analytics/screenshot/impl/P;->a:Z

    :cond_5
    const-string v8, "\uff81"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v4, v8}, Lio/appmetrica/analytics/coreutils/internal/parsing/JsonUtils;->optLongOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v4

    if-eqz v4, :cond_6

    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    iput-wide v8, v7, Lio/appmetrica/analytics/screenshot/impl/P;->b:J

    :cond_6
    :goto_1
    if-eqz v7, :cond_7

    iput-object v7, v1, Lio/appmetrica/analytics/screenshot/impl/Q;->b:Lio/appmetrica/analytics/screenshot/impl/P;

    :cond_7
    iget-object v3, v3, Lio/appmetrica/analytics/screenshot/impl/X;->c:Lio/appmetrica/analytics/screenshot/impl/q;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "\uff82"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-nez p1, :cond_8

    goto :goto_4

    :cond_8
    new-instance v6, Lio/appmetrica/analytics/screenshot/impl/O;

    invoke-direct {v6}, Lio/appmetrica/analytics/screenshot/impl/O;-><init>()V

    invoke-static {p1, v5}, Lio/appmetrica/analytics/coreutils/internal/parsing/JsonUtils;->optBooleanOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v3

    if-eqz v3, :cond_9

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    iput-boolean v3, v6, Lio/appmetrica/analytics/screenshot/impl/O;->a:Z

    :cond_9
    const-string v3, "\uff83"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v3

    if-eqz v3, :cond_c

    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    move-result v4

    const/4 v5, 0x0

    invoke-static {v5, v4}, Lr7/i;->p(II)Lr7/h;

    move-result-object v4

    new-instance v7, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-static {v4, v8}, La7/r;->u(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_a

    move-object v8, v4

    check-cast v8, La7/h0;

    invoke-virtual {v8}, La7/h0;->a()I

    move-result v8

    invoke-virtual {v3, v8}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_a
    new-array v3, v5, [Ljava/lang/String;

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_b

    check-cast v3, [Ljava/lang/String;

    iput-object v3, v6, Lio/appmetrica/analytics/screenshot/impl/O;->c:[Ljava/lang/String;

    goto :goto_3

    :cond_b
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "\uff84"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    :goto_3
    const-string v3, "\uff85"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {p1, v3}, Lio/appmetrica/analytics/coreutils/internal/parsing/JsonUtils;->optLongOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p1

    if-eqz p1, :cond_d

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    iput-wide v3, v6, Lio/appmetrica/analytics/screenshot/impl/O;->b:J

    :cond_d
    :goto_4
    if-eqz v6, :cond_e

    iput-object v6, v1, Lio/appmetrica/analytics/screenshot/impl/Q;->c:Lio/appmetrica/analytics/screenshot/impl/O;

    :cond_e
    move-object p1, v1

    :goto_5
    invoke-virtual {v2, p1}, Lio/appmetrica/analytics/screenshot/impl/Y;->a(Lio/appmetrica/analytics/screenshot/impl/Q;)Lio/appmetrica/analytics/screenshot/impl/W;

    move-result-object p1

    new-instance v1, Lio/appmetrica/analytics/screenshot/impl/J;

    invoke-direct {v1, v0, p1}, Lio/appmetrica/analytics/screenshot/impl/J;-><init>(ZLio/appmetrica/analytics/screenshot/impl/W;)V

    return-object v1
.end method

.method public final b(Lorg/json/JSONObject;)Lio/appmetrica/analytics/screenshot/impl/J;
    .locals 0

    invoke-static {p0, p1}, Lio/appmetrica/analytics/coreapi/internal/data/JsonParser$DefaultImpls;->parseOrNull(Lio/appmetrica/analytics/coreapi/internal/data/JsonParser;Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/screenshot/impl/J;

    return-object p1
.end method

.method public final bridge synthetic parse(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/screenshot/impl/L;->a(Lorg/json/JSONObject;)Lio/appmetrica/analytics/screenshot/impl/J;

    move-result-object p1

    return-object p1
.end method

.method public final parseOrNull(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lorg/json/JSONObject;

    invoke-static {p0, p1}, Lio/appmetrica/analytics/coreapi/internal/data/JsonParser$DefaultImpls;->parseOrNull(Lio/appmetrica/analytics/coreapi/internal/data/JsonParser;Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/screenshot/impl/J;

    return-object p1
.end method
