.class public Lt3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static final d:Ljava/lang/String;


# instance fields
.field final a:Lt3/b;

.field private final b:Landroidx/work/p;

.field private final c:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DelayedWorkTracker"

    invoke-static {v0}, Landroidx/work/k;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lt3/a;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lt3/b;Landroidx/work/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lt3/a;->a:Lt3/b;

    iput-object p2, p0, Lt3/a;->b:Landroidx/work/p;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lt3/a;->c:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public a(Lz3/p;)V
    .locals 5

    .prologue
    iget-object v0, p0, Lt3/a;->c:Ljava/util/Map;

    iget-object v1, p1, Lz3/p;->a:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Runnable;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lt3/a;->b:Landroidx/work/p;

    invoke-interface {v1, v0}, Landroidx/work/p;->a(Ljava/lang/Runnable;)V

    :cond_0
    new-instance v0, Lt3/a$a;

    invoke-direct {v0, p0, p1}, Lt3/a$a;-><init>(Lt3/a;Lz3/p;)V

    iget-object v1, p0, Lt3/a;->c:Ljava/util/Map;

    iget-object v2, p1, Lz3/p;->a:Ljava/lang/String;

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {p1}, Lz3/p;->a()J

    move-result-wide v3

    sub-long/2addr v3, v1

    iget-object p1, p0, Lt3/a;->b:Landroidx/work/p;

    invoke-interface {p1, v3, v4, v0}, Landroidx/work/p;->b(JLjava/lang/Runnable;)V

    return-void
.end method

.method public b(Ljava/lang/String;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lt3/a;->c:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Runnable;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lt3/a;->b:Landroidx/work/p;

    invoke-interface {v0, p1}, Landroidx/work/p;->a(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method
