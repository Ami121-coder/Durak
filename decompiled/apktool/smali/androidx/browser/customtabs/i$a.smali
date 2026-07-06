.class Landroidx/browser/customtabs/i$a;
.super Landroidx/browser/customtabs/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/browser/customtabs/i;-><init>(Lb/a;Landroid/app/PendingIntent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/browser/customtabs/i;


# direct methods
.method constructor <init>(Landroidx/browser/customtabs/i;)V
    .locals 0

    iput-object p1, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    invoke-direct {p0}, Landroidx/browser/customtabs/c;-><init>()V

    return-void
.end method


# virtual methods
.method public extraCallback(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1, p2}, Lb/a;->m(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string p2, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public extraCallbackWithResult(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1, p2}, Lb/a;->e(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string p2, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x0

    return-object p1
.end method

.method public onActivityLayout(IIIIILandroid/os/Bundle;)V
    .locals 8

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v1, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    move v6, p5

    move-object v7, p6

    invoke-interface/range {v1 .. v7}, Lb/a;->c(IIIIILandroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string p2, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public onActivityResized(IILandroid/os/Bundle;)V
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1, p2, p3}, Lb/a;->B(IILandroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string p2, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public onMessageChannelReady(Landroid/os/Bundle;)V
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1}, Lb/a;->K(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string v0, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public onMinimized(Landroid/os/Bundle;)V
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1}, Lb/a;->x(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string v0, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public onNavigationEvent(ILandroid/os/Bundle;)V
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1, p2}, Lb/a;->I(ILandroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string p2, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public onPostMessage(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1, p2}, Lb/a;->J(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string p2, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public onRelationshipValidationResult(ILandroid/net/Uri;ZLandroid/os/Bundle;)V
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1, p2, p3, p4}, Lb/a;->L(ILandroid/net/Uri;ZLandroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string p2, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public onUnminimized(Landroid/os/Bundle;)V
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1}, Lb/a;->z(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string v0, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public onWarmupCompleted(Landroid/os/Bundle;)V
    .locals 1

    .prologue
    :try_start_0
    iget-object v0, p0, Landroidx/browser/customtabs/i$a;->a:Landroidx/browser/customtabs/i;

    iget-object v0, v0, Landroidx/browser/customtabs/i;->a:Lb/a;

    invoke-interface {v0, p1}, Lb/a;->q(Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "CustomTabsSessionToken"

    const-string v0, "RemoteException during ICustomTabsCallback transaction"

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method
