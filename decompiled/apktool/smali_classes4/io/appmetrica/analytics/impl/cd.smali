.class public final Lio/appmetrica/analytics/impl/cd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:Lio/appmetrica/analytics/impl/tl;

.field public final c:Ljava/lang/String;

.field public final d:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;Lio/appmetrica/analytics/impl/yd;Ljava/lang/String;Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/cd;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/cd;->b:Lio/appmetrica/analytics/impl/tl;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/cd;->c:Ljava/lang/String;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/cd;->d:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/cd;Ljava/util/List;)V
    .locals 4

    sget-object v0, Lio/appmetrica/analytics/impl/nj;->a:Lio/appmetrica/analytics/impl/Pj;

    new-instance v1, Lio/appmetrica/analytics/impl/ed;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/cd;->b:Lio/appmetrica/analytics/impl/tl;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/cd;->c:Ljava/lang/String;

    iget-object p0, p0, Lio/appmetrica/analytics/impl/cd;->d:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-direct {v1, v2, v3, p0, p1}, Lio/appmetrica/analytics/impl/ed;-><init>(Lio/appmetrica/analytics/impl/tl;Ljava/lang/String;Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;Ljava/util/List;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p0, Lio/appmetrica/analytics/impl/Dj;

    invoke-direct {p0, v1}, Lio/appmetrica/analytics/impl/Dj;-><init>(Lio/appmetrica/analytics/impl/Sj;)V

    invoke-virtual {v0, p0}, Lio/appmetrica/analytics/impl/Pj;->a(Lio/appmetrica/analytics/impl/Ra;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/cd;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lio/appmetrica/analytics/impl/eq;

    invoke-direct {v1, p0, p1}, Lio/appmetrica/analytics/impl/eq;-><init>(Lio/appmetrica/analytics/impl/cd;Ljava/util/List;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
