.class public final Lio/appmetrica/analytics/impl/L0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

.field public final b:Lio/appmetrica/analytics/impl/z0;

.field public final c:Lio/appmetrica/analytics/impl/Qe;

.field public final d:Lio/appmetrica/analytics/impl/Te;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/c4;->g()Lio/appmetrica/analytics/impl/S3;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/S3;->a()Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/L0;->a:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    new-instance v0, Lio/appmetrica/analytics/impl/z0;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/z0;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/L0;->b:Lio/appmetrica/analytics/impl/z0;

    new-instance v1, Lio/appmetrica/analytics/impl/Qe;

    invoke-direct {v1, v0}, Lio/appmetrica/analytics/impl/Qe;-><init>(Lio/appmetrica/analytics/impl/z0;)V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/L0;->c:Lio/appmetrica/analytics/impl/Qe;

    new-instance v0, Lio/appmetrica/analytics/impl/Te;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Te;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/L0;->d:Lio/appmetrica/analytics/impl/Te;

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/L0;Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/L0;->b:Lio/appmetrica/analytics/impl/z0;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, Lio/appmetrica/analytics/impl/y0;->e:Lio/appmetrica/analytics/impl/y0;

    invoke-static {p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/y0;->f()Lio/appmetrica/analytics/impl/Da;

    move-result-object p0

    invoke-interface {p0}, Lio/appmetrica/analytics/impl/Da;->i()Lio/appmetrica/analytics/impl/kc;

    move-result-object p0

    invoke-static {p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    iget-object p0, p0, Lio/appmetrica/analytics/impl/kc;->a:Lio/appmetrica/analytics/impl/Ja;

    invoke-interface {p0}, Lio/appmetrica/analytics/IReporter;->getPluginExtension()Lio/appmetrica/analytics/plugins/IPluginReporter;

    move-result-object p0

    invoke-interface {p0, p1}, Lio/appmetrica/analytics/plugins/IPluginReporter;->reportUnhandledException(Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/L0;Lio/appmetrica/analytics/plugins/PluginErrorDetails;Ljava/lang/String;)V
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/L0;->b:Lio/appmetrica/analytics/impl/z0;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, Lio/appmetrica/analytics/impl/y0;->e:Lio/appmetrica/analytics/impl/y0;

    invoke-static {p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/y0;->f()Lio/appmetrica/analytics/impl/Da;

    move-result-object p0

    invoke-interface {p0}, Lio/appmetrica/analytics/impl/Da;->i()Lio/appmetrica/analytics/impl/kc;

    move-result-object p0

    invoke-static {p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    iget-object p0, p0, Lio/appmetrica/analytics/impl/kc;->a:Lio/appmetrica/analytics/impl/Ja;

    invoke-interface {p0}, Lio/appmetrica/analytics/IReporter;->getPluginExtension()Lio/appmetrica/analytics/plugins/IPluginReporter;

    move-result-object p0

    invoke-interface {p0, p1, p2}, Lio/appmetrica/analytics/plugins/IPluginReporter;->reportError(Lio/appmetrica/analytics/plugins/PluginErrorDetails;Ljava/lang/String;)V

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/L0;Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/L0;->b:Lio/appmetrica/analytics/impl/z0;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, Lio/appmetrica/analytics/impl/y0;->e:Lio/appmetrica/analytics/impl/y0;

    invoke-static {p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/y0;->f()Lio/appmetrica/analytics/impl/Da;

    move-result-object p0

    invoke-interface {p0}, Lio/appmetrica/analytics/impl/Da;->i()Lio/appmetrica/analytics/impl/kc;

    move-result-object p0

    invoke-static {p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    iget-object p0, p0, Lio/appmetrica/analytics/impl/kc;->a:Lio/appmetrica/analytics/impl/Ja;

    invoke-interface {p0}, Lio/appmetrica/analytics/IReporter;->getPluginExtension()Lio/appmetrica/analytics/plugins/IPluginReporter;

    move-result-object p0

    invoke-interface {p0, p1, p2, p3}, Lio/appmetrica/analytics/plugins/IPluginReporter;->reportError(Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V
    .locals 3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/L0;->c:Lio/appmetrica/analytics/impl/Qe;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Qe;->a:Lio/appmetrica/analytics/impl/i;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/Dn;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Qe;->b:Lio/appmetrica/analytics/impl/Dn;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Dn;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/L0;->d:Lio/appmetrica/analytics/impl/Te;

    invoke-static {p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/L0;->a:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    new-instance v1, Lio/appmetrica/analytics/impl/lp;

    invoke-direct {v1, p0, p1}, Lio/appmetrica/analytics/impl/lp;-><init>(Lio/appmetrica/analytics/impl/L0;Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/plugins/PluginErrorDetails;Ljava/lang/String;)V
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/L0;->c:Lio/appmetrica/analytics/impl/Qe;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Qe;->a:Lio/appmetrica/analytics/impl/i;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/Dn;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Qe;->b:Lio/appmetrica/analytics/impl/Dn;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/Dn;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Qe;->d:Lio/appmetrica/analytics/impl/Yd;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lio/appmetrica/analytics/plugins/PluginErrorDetails;->getStacktrace()Ljava/util/List;

    move-result-object v2

    :cond_0
    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/Yd;->a(Ljava/util/Collection;)Lio/appmetrica/analytics/impl/po;

    move-result-object v0

    iget-boolean v0, v0, Lio/appmetrica/analytics/impl/po;->a:Z

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Lio/appmetrica/analytics/impl/L0;->d:Lio/appmetrica/analytics/impl/Te;

    invoke-static {p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/L0;->a:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    new-instance v1, Lio/appmetrica/analytics/impl/mp;

    invoke-direct {v1, p0, p1, p2}, Lio/appmetrica/analytics/impl/mp;-><init>(Lio/appmetrica/analytics/impl/L0;Lio/appmetrica/analytics/plugins/PluginErrorDetails;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final a(Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V
    .locals 3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/L0;->c:Lio/appmetrica/analytics/impl/Qe;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Qe;->a:Lio/appmetrica/analytics/impl/i;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/Dn;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Qe;->c:Lio/appmetrica/analytics/impl/Dn;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Dn;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/L0;->d:Lio/appmetrica/analytics/impl/Te;

    invoke-static {p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/L0;->a:Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    new-instance v1, Lio/appmetrica/analytics/impl/kp;

    invoke-direct {v1, p0, p1, p2, p3}, Lio/appmetrica/analytics/impl/kp;-><init>(Lio/appmetrica/analytics/impl/L0;Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/plugins/PluginErrorDetails;)V

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
