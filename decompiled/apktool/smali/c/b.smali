.class public interface abstract Lc/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b$b;,
        Lc/b$a;
    }
.end annotation


# static fields
.field public static final N6:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x24

    const/16 v1, 0x2e

    const-string v2, "android$support$customtabs$trusted$ITrustedWebActivityService"

    invoke-virtual {v2, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lc/b;->N6:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public abstract C()I
.end method

.method public abstract D(Landroid/os/Bundle;)Landroid/os/Bundle;
.end method

.method public abstract G(Landroid/os/Bundle;)V
.end method

.method public abstract h(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/IBinder;)Landroid/os/Bundle;
.end method

.method public abstract k()Landroid/os/Bundle;
.end method

.method public abstract o(Landroid/os/Bundle;)Landroid/os/Bundle;
.end method

.method public abstract t()Landroid/os/Bundle;
.end method
