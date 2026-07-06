.class public abstract Lc/a$a;
.super Landroid/os/Binder;
.source "SourceFile"

# interfaces
.implements Lc/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/a$a$a;
    }
.end annotation


# direct methods
.method public static N(Landroid/os/IBinder;)Lc/a;
    .locals 2

    .prologue
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    sget-object v0, Lc/a;->M6:Ljava/lang/String;

    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    if-eqz v0, :cond_1

    instance-of v1, v0, Lc/a;

    if-eqz v1, :cond_1

    check-cast v0, Lc/a;

    return-object v0

    :cond_1
    new-instance v0, Lc/a$a$a;

    invoke-direct {v0, p0}, Lc/a$a$a;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method
