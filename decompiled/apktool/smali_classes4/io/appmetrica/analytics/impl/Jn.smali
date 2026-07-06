.class public final Lio/appmetrica/analytics/impl/Jn;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/F3;

.field public final b:Lio/appmetrica/analytics/impl/Co;

.field public final c:Lio/appmetrica/analytics/coreutils/internal/toggle/ConjunctiveCompositeThreadSafeToggle;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/coreapi/internal/control/Toggle;)V
    .locals 5

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/F3;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v1

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/oa;->y()Lio/appmetrica/analytics/impl/Ye;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/F3;-><init>(Lio/appmetrica/analytics/impl/Ye;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Jn;->a:Lio/appmetrica/analytics/impl/F3;

    new-instance v1, Lio/appmetrica/analytics/impl/Co;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/Co;-><init>()V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/Jn;->b:Lio/appmetrica/analytics/impl/Co;

    new-instance v2, Lio/appmetrica/analytics/coreutils/internal/toggle/ConjunctiveCompositeThreadSafeToggle;

    if-nez p1, :cond_0

    new-instance p1, Lio/appmetrica/analytics/impl/uo;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/uo;-><init>()V

    :cond_0
    const/4 v3, 0x3

    new-array v3, v3, [Lio/appmetrica/analytics/coreapi/internal/control/Toggle;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    const/4 v0, 0x1

    aput-object v1, v3, v0

    const/4 v0, 0x2

    aput-object p1, v3, v0

    invoke-static {v3}, La7/r;->m([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    const-string v0, "\uf824"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, p1, v0}, Lio/appmetrica/analytics/coreutils/internal/toggle/ConjunctiveCompositeThreadSafeToggle;-><init>(Ljava/util/List;Ljava/lang/String;)V

    iput-object v2, p0, Lio/appmetrica/analytics/impl/Jn;->c:Lio/appmetrica/analytics/coreutils/internal/toggle/ConjunctiveCompositeThreadSafeToggle;

    return-void
.end method
