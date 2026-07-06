.class public interface abstract Lb/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/b$b;,
        Lb/b$a;
    }
.end annotation


# static fields
.field public static final J6:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x24

    const/16 v1, 0x2e

    const-string v2, "android$support$customtabs$ICustomTabsService"

    invoke-virtual {v2, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/b;->J6:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public abstract A(Lb/a;Landroid/net/Uri;)Z
.end method

.method public abstract E(Lb/a;Landroid/os/Bundle;)Z
.end method

.method public abstract F(Lb/a;ILandroid/net/Uri;Landroid/os/Bundle;)Z
.end method

.method public abstract a(Lb/a;Landroid/net/Uri;Landroid/os/Bundle;)Z
.end method

.method public abstract b(Lb/a;Ljava/lang/String;Landroid/os/Bundle;)I
.end method

.method public abstract f(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
.end method

.method public abstract g(Lb/a;Landroid/net/Uri;ILandroid/os/Bundle;)Z
.end method

.method public abstract i(Lb/a;Landroid/os/IBinder;Landroid/os/Bundle;)Z
.end method

.method public abstract n(Lb/a;Landroid/os/Bundle;)Z
.end method

.method public abstract p(Lb/a;Landroid/os/Bundle;)Z
.end method

.method public abstract v(Lb/a;Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/List;)Z
.end method

.method public abstract w(J)Z
.end method

.method public abstract y(Lb/a;)Z
.end method
