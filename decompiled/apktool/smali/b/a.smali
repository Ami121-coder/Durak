.class public interface abstract Lb/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a$b;,
        Lb/a$a;
    }
.end annotation


# static fields
.field public static final I6:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x24

    const/16 v1, 0x2e

    const-string v2, "android$support$customtabs$ICustomTabsCallback"

    invoke-virtual {v2, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a;->I6:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public abstract B(IILandroid/os/Bundle;)V
.end method

.method public abstract I(ILandroid/os/Bundle;)V
.end method

.method public abstract J(Ljava/lang/String;Landroid/os/Bundle;)V
.end method

.method public abstract K(Landroid/os/Bundle;)V
.end method

.method public abstract L(ILandroid/net/Uri;ZLandroid/os/Bundle;)V
.end method

.method public abstract c(IIIIILandroid/os/Bundle;)V
.end method

.method public abstract e(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
.end method

.method public abstract m(Ljava/lang/String;Landroid/os/Bundle;)V
.end method

.method public abstract q(Landroid/os/Bundle;)V
.end method

.method public abstract x(Landroid/os/Bundle;)V
.end method

.method public abstract z(Landroid/os/Bundle;)V
.end method
