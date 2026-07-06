.class public final Lio/appmetrica/analytics/impl/Sh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/ReporterConfig;

.field public final synthetic b:Lio/appmetrica/analytics/impl/fi;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/fi;Lio/appmetrica/analytics/ReporterConfig;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Sh;->b:Lio/appmetrica/analytics/impl/fi;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Sh;->a:Lio/appmetrica/analytics/ReporterConfig;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Sh;->b:Lio/appmetrica/analytics/impl/fi;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Sh;->a:Lio/appmetrica/analytics/ReporterConfig;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/fi;->a:Lio/appmetrica/analytics/impl/z0;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/fi;->d:Landroid/content/Context;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/y0;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/y0;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/y0;->f()Lio/appmetrica/analytics/impl/Da;

    move-result-object v0

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/impl/Da;->a(Lio/appmetrica/analytics/ReporterConfig;)V

    return-void
.end method
