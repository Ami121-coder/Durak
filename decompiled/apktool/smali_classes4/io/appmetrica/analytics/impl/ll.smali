.class public final Lio/appmetrica/analytics/impl/ll;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/backport/FunctionWithThrowable;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/impl/ml;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/ml;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ll;->a:Lio/appmetrica/analytics/impl/ml;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    check-cast p1, Landroid/telephony/TelephonyManager;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ll;->a:Lio/appmetrica/analytics/impl/ml;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/ml;->b:Lio/appmetrica/analytics/coreapi/internal/system/PermissionExtractor;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/ml;->a:Landroid/content/Context;

    const-string v2, "\ufc5d"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Lio/appmetrica/analytics/coreapi/internal/system/PermissionExtractor;->hasPermission(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/telephony/TelephonyManager;->isNetworkRoaming()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method
