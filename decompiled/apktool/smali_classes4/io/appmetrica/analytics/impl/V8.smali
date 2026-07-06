.class public final Lio/appmetrica/analytics/impl/V8;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final h:Ljava/util/Map;

.field public static final i:Lio/appmetrica/analytics/impl/V8;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/xd;

.field public final b:Lio/appmetrica/analytics/impl/so;

.field public final c:Lio/appmetrica/analytics/impl/z8;

.field public final d:Lio/appmetrica/analytics/impl/u9;

.field public final e:Lio/appmetrica/analytics/impl/Wb;

.field public final f:Lio/appmetrica/analytics/impl/Ud;

.field public final g:Lio/appmetrica/analytics/impl/O9;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sget-object v1, Lio/appmetrica/analytics/impl/ea;->c:Lio/appmetrica/analytics/impl/ea;

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lio/appmetrica/analytics/impl/ea;->d:Lio/appmetrica/analytics/impl/ea;

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lio/appmetrica/analytics/impl/ea;->b:Lio/appmetrica/analytics/impl/ea;

    const/4 v2, -0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/impl/V8;->h:Ljava/util/Map;

    new-instance v0, Lio/appmetrica/analytics/impl/V8;

    new-instance v2, Lio/appmetrica/analytics/impl/Qi;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/Qi;-><init>()V

    new-instance v3, Lio/appmetrica/analytics/impl/Ym;

    invoke-direct {v3}, Lio/appmetrica/analytics/impl/Ym;-><init>()V

    new-instance v4, Lio/appmetrica/analytics/impl/ce;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/ce;-><init>()V

    new-instance v5, Lio/appmetrica/analytics/impl/Pi;

    invoke-direct {v5}, Lio/appmetrica/analytics/impl/Pi;-><init>()V

    new-instance v6, Lio/appmetrica/analytics/impl/ka;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/ka;-><init>()V

    new-instance v7, Lio/appmetrica/analytics/impl/la;

    invoke-direct {v7}, Lio/appmetrica/analytics/impl/la;-><init>()V

    new-instance v8, Lio/appmetrica/analytics/impl/ja;

    invoke-direct {v8}, Lio/appmetrica/analytics/impl/ja;-><init>()V

    move-object v1, v0

    invoke-direct/range {v1 .. v8}, Lio/appmetrica/analytics/impl/V8;-><init>(Lio/appmetrica/analytics/impl/xd;Lio/appmetrica/analytics/impl/so;Lio/appmetrica/analytics/impl/z8;Lio/appmetrica/analytics/impl/u9;Lio/appmetrica/analytics/impl/Wb;Lio/appmetrica/analytics/impl/Ud;Lio/appmetrica/analytics/impl/O9;)V

    sput-object v0, Lio/appmetrica/analytics/impl/V8;->i:Lio/appmetrica/analytics/impl/V8;

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/U8;)V
    .locals 8

    invoke-static {p1}, Lio/appmetrica/analytics/impl/U8;->f(Lio/appmetrica/analytics/impl/U8;)Lio/appmetrica/analytics/impl/xd;

    move-result-object v1

    invoke-static {p1}, Lio/appmetrica/analytics/impl/U8;->g(Lio/appmetrica/analytics/impl/U8;)Lio/appmetrica/analytics/impl/so;

    move-result-object v2

    invoke-static {p1}, Lio/appmetrica/analytics/impl/U8;->a(Lio/appmetrica/analytics/impl/U8;)Lio/appmetrica/analytics/impl/z8;

    move-result-object v3

    invoke-static {p1}, Lio/appmetrica/analytics/impl/U8;->b(Lio/appmetrica/analytics/impl/U8;)Lio/appmetrica/analytics/impl/u9;

    move-result-object v4

    invoke-static {p1}, Lio/appmetrica/analytics/impl/U8;->c(Lio/appmetrica/analytics/impl/U8;)Lio/appmetrica/analytics/impl/Wb;

    move-result-object v5

    invoke-static {p1}, Lio/appmetrica/analytics/impl/U8;->d(Lio/appmetrica/analytics/impl/U8;)Lio/appmetrica/analytics/impl/Ud;

    move-result-object v6

    invoke-static {p1}, Lio/appmetrica/analytics/impl/U8;->e(Lio/appmetrica/analytics/impl/U8;)Lio/appmetrica/analytics/impl/O9;

    move-result-object v7

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lio/appmetrica/analytics/impl/V8;-><init>(Lio/appmetrica/analytics/impl/xd;Lio/appmetrica/analytics/impl/so;Lio/appmetrica/analytics/impl/z8;Lio/appmetrica/analytics/impl/u9;Lio/appmetrica/analytics/impl/Wb;Lio/appmetrica/analytics/impl/Ud;Lio/appmetrica/analytics/impl/O9;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/xd;Lio/appmetrica/analytics/impl/so;Lio/appmetrica/analytics/impl/z8;Lio/appmetrica/analytics/impl/u9;Lio/appmetrica/analytics/impl/Wb;Lio/appmetrica/analytics/impl/Ud;Lio/appmetrica/analytics/impl/O9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/V8;->a:Lio/appmetrica/analytics/impl/xd;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/V8;->b:Lio/appmetrica/analytics/impl/so;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/V8;->c:Lio/appmetrica/analytics/impl/z8;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/V8;->d:Lio/appmetrica/analytics/impl/u9;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/V8;->e:Lio/appmetrica/analytics/impl/Wb;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/V8;->f:Lio/appmetrica/analytics/impl/Ud;

    iput-object p7, p0, Lio/appmetrica/analytics/impl/V8;->g:Lio/appmetrica/analytics/impl/O9;

    return-void
.end method

.method public static a()Lio/appmetrica/analytics/impl/U8;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/U8;

    sget-object v1, Lio/appmetrica/analytics/impl/V8;->i:Lio/appmetrica/analytics/impl/V8;

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/U8;-><init>(Lio/appmetrica/analytics/impl/V8;)V

    return-object v0
.end method

.method public static synthetic a(Lio/appmetrica/analytics/impl/V8;)Lio/appmetrica/analytics/impl/xd;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/V8;->a:Lio/appmetrica/analytics/impl/xd;

    return-object p0
.end method

.method public static synthetic b(Lio/appmetrica/analytics/impl/V8;)Lio/appmetrica/analytics/impl/so;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/V8;->b:Lio/appmetrica/analytics/impl/so;

    return-object p0
.end method

.method public static synthetic c(Lio/appmetrica/analytics/impl/V8;)Lio/appmetrica/analytics/impl/z8;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/V8;->c:Lio/appmetrica/analytics/impl/z8;

    return-object p0
.end method

.method public static synthetic d(Lio/appmetrica/analytics/impl/V8;)Lio/appmetrica/analytics/impl/u9;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/V8;->d:Lio/appmetrica/analytics/impl/u9;

    return-object p0
.end method

.method public static synthetic e(Lio/appmetrica/analytics/impl/V8;)Lio/appmetrica/analytics/impl/Wb;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/V8;->e:Lio/appmetrica/analytics/impl/Wb;

    return-object p0
.end method

.method public static synthetic f(Lio/appmetrica/analytics/impl/V8;)Lio/appmetrica/analytics/impl/Ud;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/V8;->f:Lio/appmetrica/analytics/impl/Ud;

    return-object p0
.end method

.method public static synthetic g(Lio/appmetrica/analytics/impl/V8;)Lio/appmetrica/analytics/impl/O9;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/V8;->g:Lio/appmetrica/analytics/impl/O9;

    return-object p0
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/O8;Lio/appmetrica/analytics/impl/jh;)Lio/appmetrica/analytics/impl/f9;
    .locals 4

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/f9;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/f9;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/V8;->f:Lio/appmetrica/analytics/impl/Ud;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/O8;->l:Ljava/lang/Integer;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/O8;->m:Ljava/lang/String;

    invoke-interface {v1, v2, v3}, Lio/appmetrica/analytics/impl/Ud;->a(Ljava/lang/Integer;Ljava/lang/String;)Lio/appmetrica/analytics/impl/e9;

    move-result-object v1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/V8;->e:Lio/appmetrica/analytics/impl/Wb;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/O8;->g:Lio/appmetrica/analytics/impl/j7;

    invoke-interface {v2, v3}, Lio/appmetrica/analytics/impl/Wb;->a(Lio/appmetrica/analytics/impl/j7;)Lio/appmetrica/analytics/impl/a9;

    move-result-object v2

    if-eqz v1, :cond_0

    iput-object v1, v0, Lio/appmetrica/analytics/impl/f9;->g:Lio/appmetrica/analytics/impl/e9;

    :cond_0
    if-eqz v2, :cond_1

    iput-object v2, v0, Lio/appmetrica/analytics/impl/f9;->f:Lio/appmetrica/analytics/impl/a9;

    :cond_1
    iget-object v1, p0, Lio/appmetrica/analytics/impl/V8;->a:Lio/appmetrica/analytics/impl/xd;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/O8;->a:Ljava/lang/String;

    invoke-interface {v1, v2}, Lio/appmetrica/analytics/impl/xd;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    iput-object v1, v0, Lio/appmetrica/analytics/impl/f9;->d:Ljava/lang/String;

    :cond_2
    iget-object v1, p0, Lio/appmetrica/analytics/impl/V8;->b:Lio/appmetrica/analytics/impl/so;

    invoke-interface {v1, p1, p2}, Lio/appmetrica/analytics/impl/so;->a(Lio/appmetrica/analytics/impl/O8;Lio/appmetrica/analytics/impl/jh;)[B

    move-result-object p2

    iput-object p2, v0, Lio/appmetrica/analytics/impl/f9;->e:[B

    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->j:Ljava/lang/String;

    if-eqz p2, :cond_3

    iput-object p2, v0, Lio/appmetrica/analytics/impl/f9;->h:Ljava/lang/String;

    :cond_3
    iget-object p2, p0, Lio/appmetrica/analytics/impl/V8;->d:Lio/appmetrica/analytics/impl/u9;

    invoke-interface {p2, p1}, Lio/appmetrica/analytics/impl/u9;->a(Lio/appmetrica/analytics/impl/O8;)Ljava/lang/Integer;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    iput p2, v0, Lio/appmetrica/analytics/impl/f9;->c:I

    :cond_4
    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->c:Ljava/lang/Long;

    if-eqz p2, :cond_5

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/f9;->a:J

    :cond_5
    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->d:Ljava/lang/Long;

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/f9;->n:J

    :cond_6
    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->e:Ljava/lang/Long;

    if-eqz p2, :cond_7

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/f9;->o:J

    :cond_7
    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->f:Ljava/lang/Long;

    if-eqz p2, :cond_8

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/f9;->b:J

    :cond_8
    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->k:Ljava/lang/Integer;

    if-eqz p2, :cond_9

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    iput p2, v0, Lio/appmetrica/analytics/impl/f9;->i:I

    :cond_9
    iget-object p2, p0, Lio/appmetrica/analytics/impl/V8;->c:Lio/appmetrica/analytics/impl/z8;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/O8;->o:Lio/appmetrica/analytics/impl/J8;

    invoke-interface {p2, v1}, Lio/appmetrica/analytics/impl/z8;->a(Lio/appmetrica/analytics/impl/J8;)I

    move-result p2

    iput p2, v0, Lio/appmetrica/analytics/impl/f9;->j:I

    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->g:Lio/appmetrica/analytics/impl/j7;

    if-eqz p2, :cond_a

    new-instance v1, Lio/appmetrica/analytics/impl/i6;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/i6;-><init>()V

    iget-object p2, p2, Lio/appmetrica/analytics/impl/j7;->a:Ljava/lang/Boolean;

    invoke-virtual {v1, p2}, Lio/appmetrica/analytics/impl/me;->a(Ljava/lang/Boolean;)I

    move-result p2

    goto :goto_0

    :cond_a
    const/4 p2, -0x1

    :goto_0
    iput p2, v0, Lio/appmetrica/analytics/impl/f9;->k:I

    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->n:Ljava/lang/String;

    if-eqz p2, :cond_b

    invoke-virtual {p2}, Ljava/lang/String;->getBytes()[B

    move-result-object p2

    iput-object p2, v0, Lio/appmetrica/analytics/impl/f9;->l:[B

    :cond_b
    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->p:Lio/appmetrica/analytics/impl/ea;

    if-eqz p2, :cond_c

    sget-object v1, Lio/appmetrica/analytics/impl/V8;->h:Ljava/util/Map;

    invoke-interface {v1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    goto :goto_1

    :cond_c
    const/4 p2, 0x0

    :goto_1
    if-eqz p2, :cond_d

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    iput p2, v0, Lio/appmetrica/analytics/impl/f9;->m:I

    :cond_d
    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->q:Lio/appmetrica/analytics/impl/n9;

    if-eqz p2, :cond_11

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_10

    const/4 v1, 0x1

    if-eq p2, v1, :cond_f

    const/4 v1, 0x2

    if-eq p2, v1, :cond_e

    goto :goto_2

    :cond_e
    iput v1, v0, Lio/appmetrica/analytics/impl/f9;->p:I

    goto :goto_2

    :cond_f
    iput v1, v0, Lio/appmetrica/analytics/impl/f9;->p:I

    goto :goto_2

    :cond_10
    const/4 p2, 0x0

    iput p2, v0, Lio/appmetrica/analytics/impl/f9;->p:I

    :cond_11
    :goto_2
    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->r:Ljava/lang/Boolean;

    if-eqz p2, :cond_12

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    iput-boolean p2, v0, Lio/appmetrica/analytics/impl/f9;->q:Z

    :cond_12
    iget-object p2, p1, Lio/appmetrica/analytics/impl/O8;->s:Ljava/lang/Integer;

    if-eqz p2, :cond_13

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    int-to-long v1, p2

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/f9;->r:J

    :cond_13
    iget-object p2, p0, Lio/appmetrica/analytics/impl/V8;->g:Lio/appmetrica/analytics/impl/O9;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/O8;->t:[B

    check-cast p2, Lio/appmetrica/analytics/impl/ja;

    invoke-virtual {p2, p1}, Lio/appmetrica/analytics/impl/ja;->a([B)[Lio/appmetrica/analytics/impl/d9;

    move-result-object p1

    iput-object p1, v0, Lio/appmetrica/analytics/impl/f9;->s:[Lio/appmetrica/analytics/impl/d9;

    return-object v0
.end method
