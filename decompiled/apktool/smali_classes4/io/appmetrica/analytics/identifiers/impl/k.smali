.class public abstract Lio/appmetrica/analytics/identifiers/impl/k;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroid/content/Intent;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroid/content/Intent;

    const-string v1, "\uf653"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, "\uf654"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/identifiers/impl/k;->a:Landroid/content/Intent;

    return-void
.end method

.method public static final synthetic a()Landroid/content/Intent;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/identifiers/impl/k;->a:Landroid/content/Intent;

    return-object v0
.end method
