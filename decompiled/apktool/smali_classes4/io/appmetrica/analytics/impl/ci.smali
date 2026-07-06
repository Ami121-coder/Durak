.class public final Lio/appmetrica/analytics/impl/ci;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/impl/fi;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/fi;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ci;->a:Lio/appmetrica/analytics/impl/fi;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ci;->a:Lio/appmetrica/analytics/impl/fi;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/fi;->a:Lio/appmetrica/analytics/impl/z0;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/fi;->d:Landroid/content/Context;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/fi;->e:Lio/appmetrica/analytics/ReporterConfig;

    invoke-static {v1, v2, v0}, Lio/appmetrica/analytics/impl/fi;->a(Lio/appmetrica/analytics/impl/z0;Landroid/content/Context;Lio/appmetrica/analytics/ReporterConfig;)Lio/appmetrica/analytics/impl/Sa;

    move-result-object v0

    invoke-interface {v0}, Lio/appmetrica/analytics/IReporter;->clearAppEnvironment()V

    return-void
.end method
