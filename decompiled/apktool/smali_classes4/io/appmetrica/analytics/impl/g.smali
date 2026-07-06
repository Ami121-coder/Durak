.class public abstract Lio/appmetrica/analytics/impl/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Y4;

.field public final b:Lio/appmetrica/analytics/impl/Pk;

.field public final c:Lio/appmetrica/analytics/impl/Tk;

.field public final d:Lio/appmetrica/analytics/impl/Ok;

.field public final e:Lio/appmetrica/analytics/impl/Sa;

.field public final f:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Pk;Lio/appmetrica/analytics/impl/Tk;Lio/appmetrica/analytics/impl/Ok;Lio/appmetrica/analytics/impl/Sa;Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/g;->a:Lio/appmetrica/analytics/impl/Y4;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/g;->b:Lio/appmetrica/analytics/impl/Pk;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/g;->d:Lio/appmetrica/analytics/impl/Ok;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/g;->e:Lio/appmetrica/analytics/impl/Sa;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/g;->f:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Dk;)Lio/appmetrica/analytics/impl/Ck;
    .locals 10

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Tk;->h()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->e:Lio/appmetrica/analytics/impl/Sa;

    const-string v1, "\uf6b6"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/IReporter;->reportEvent(Ljava/lang/String;)V

    :cond_0
    new-instance v0, Lio/appmetrica/analytics/impl/Ck;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/g;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/g;->b:Lio/appmetrica/analytics/impl/Pk;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/Pk;->a()J

    move-result-wide v5

    iget-object v3, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    const-string v7, "\uf6b7"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7, v4}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    iget-wide v7, p1, Lio/appmetrica/analytics/impl/Dk;->a:J

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    const-string v7, "\uf6b8"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7, v4}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    iget-wide v7, p1, Lio/appmetrica/analytics/impl/Dk;->a:J

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    const-string v7, "\uf6b9"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7, v4}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    const-wide/16 v7, 0x0

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    const-string v7, "\uf6ba"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7, v4}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v7, "\uf6bb"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7, v4}, Lio/appmetrica/analytics/impl/Tk;->a(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/Tk;->b()V

    iget-object v3, p0, Lio/appmetrica/analytics/impl/g;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v4, v3, Lio/appmetrica/analytics/impl/Y4;->e:Lio/appmetrica/analytics/impl/M6;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/g;->d:Lio/appmetrica/analytics/impl/Ok;

    iget-object v7, v3, Lio/appmetrica/analytics/impl/Ok;->a:Lio/appmetrica/analytics/impl/Uk;

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-wide v8, p1, Lio/appmetrica/analytics/impl/Dk;->b:J

    invoke-virtual {v3, v8, v9}, Ljava/util/concurrent/TimeUnit;->toSeconds(J)J

    move-result-wide v8

    invoke-virtual/range {v4 .. v9}, Lio/appmetrica/analytics/impl/M6;->a(JLio/appmetrica/analytics/impl/Uk;J)V

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/g;->a()Lio/appmetrica/analytics/impl/Fk;

    move-result-object p1

    new-instance v3, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-direct {v3}, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;-><init>()V

    invoke-direct {v0, v1, v2, p1, v3}, Lio/appmetrica/analytics/impl/Ck;-><init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Tk;Lio/appmetrica/analytics/impl/Fk;Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;)V

    return-object v0
.end method

.method public final bridge a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/Ck;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/Dk;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/g;->a(Lio/appmetrica/analytics/impl/Dk;)Lio/appmetrica/analytics/impl/Ck;

    move-result-object p1

    return-object p1
.end method

.method public final a()Lio/appmetrica/analytics/impl/Fk;
    .locals 3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->d:Lio/appmetrica/analytics/impl/Ok;

    new-instance v1, Lio/appmetrica/analytics/impl/Ek;

    invoke-direct {v1, v0}, Lio/appmetrica/analytics/impl/Ek;-><init>(Lio/appmetrica/analytics/impl/Ok;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Tk;->i()Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, v1, Lio/appmetrica/analytics/impl/Ek;->g:Ljava/lang/Boolean;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Tk;->c:Lio/appmetrica/analytics/impl/gb;

    const-string v2, "\uf6ba"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/gb;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v1, Lio/appmetrica/analytics/impl/Ek;->f:Ljava/lang/Long;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Tk;->c:Lio/appmetrica/analytics/impl/gb;

    const-string v2, "\uf6b9"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/gb;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v1, Lio/appmetrica/analytics/impl/Ek;->d:Ljava/lang/Long;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Tk;->c:Lio/appmetrica/analytics/impl/gb;

    const-string v2, "\uf6b7"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/gb;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v1, Lio/appmetrica/analytics/impl/Ek;->c:Ljava/lang/Long;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Tk;->c:Lio/appmetrica/analytics/impl/gb;

    const-string v2, "\uf6b8"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/gb;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v1, Lio/appmetrica/analytics/impl/Ek;->h:Ljava/lang/Long;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Tk;->c:Lio/appmetrica/analytics/impl/gb;

    const-string v2, "\uf6bc"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/gb;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v1, Lio/appmetrica/analytics/impl/Ek;->a:Ljava/lang/Long;

    new-instance v0, Lio/appmetrica/analytics/impl/Fk;

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/Fk;-><init>(Lio/appmetrica/analytics/impl/Ek;)V

    return-object v0
.end method

.method public final b()Lio/appmetrica/analytics/impl/Ck;
    .locals 5

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Tk;->h()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lio/appmetrica/analytics/impl/Ck;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/g;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/g;->c:Lio/appmetrica/analytics/impl/Tk;

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/g;->a()Lio/appmetrica/analytics/impl/Fk;

    move-result-object v3

    iget-object v4, p0, Lio/appmetrica/analytics/impl/g;->f:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-direct {v0, v1, v2, v3, v4}, Lio/appmetrica/analytics/impl/Ck;-><init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Tk;Lio/appmetrica/analytics/impl/Fk;Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;)V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method
