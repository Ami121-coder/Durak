.class public abstract Lio/appmetrica/analytics/impl/k6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Ga;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/j6;

.field public final b:Lio/appmetrica/analytics/ICrashTransformer;

.field public final c:Lio/appmetrica/analytics/impl/N9;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/j6;Lio/appmetrica/analytics/ICrashTransformer;Lio/appmetrica/analytics/impl/N9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/k6;->a:Lio/appmetrica/analytics/impl/j6;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/k6;->b:Lio/appmetrica/analytics/ICrashTransformer;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/k6;->c:Lio/appmetrica/analytics/impl/N9;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/ICrashTransformer;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/k6;->b:Lio/appmetrica/analytics/ICrashTransformer;

    return-object v0
.end method

.method public final a(Ljava/lang/Throwable;Lio/appmetrica/analytics/impl/V;)V
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/k6;->a:Lio/appmetrica/analytics/impl/j6;

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/j6;->a(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/k6;->b:Lio/appmetrica/analytics/ICrashTransformer;

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/ICrashTransformer;->process(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/k6;->c:Lio/appmetrica/analytics/impl/N9;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/N9;->b:Lio/appmetrica/analytics/impl/Um;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Bi;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/k6;->c:Lio/appmetrica/analytics/impl/N9;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/N9;->c:Lio/appmetrica/analytics/impl/X2;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/Bi;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    const/4 v2, 0x0

    invoke-static {p1, p2, v2, v0, v1}, Lio/appmetrica/analytics/impl/Sn;->a(Ljava/lang/Throwable;Lio/appmetrica/analytics/impl/V;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Lio/appmetrica/analytics/impl/Pn;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lio/appmetrica/analytics/impl/Ah;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/Ah;->d:Lio/appmetrica/analytics/impl/Vn;

    check-cast p2, Lio/appmetrica/analytics/impl/gc;

    iget-object v0, p2, Lio/appmetrica/analytics/impl/Vn;->a:Lio/appmetrica/analytics/impl/Ua;

    invoke-interface {v0}, Lio/appmetrica/analytics/impl/Ua;->a()Lio/appmetrica/analytics/impl/Ta;

    move-result-object v0

    iget-object p2, p2, Lio/appmetrica/analytics/impl/gc;->b:Lio/appmetrica/analytics/AppMetricaConfig;

    invoke-interface {v0, p2}, Lio/appmetrica/analytics/impl/Ta;->a(Lio/appmetrica/analytics/AppMetricaConfig;)Lio/appmetrica/analytics/impl/Va;

    move-result-object p2

    invoke-interface {p2, p1}, Lio/appmetrica/analytics/impl/Va;->a(Lio/appmetrica/analytics/impl/Pn;)V

    :cond_1
    return-void
.end method

.method public final b()Lio/appmetrica/analytics/impl/j6;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/k6;->a:Lio/appmetrica/analytics/impl/j6;

    return-object v0
.end method
