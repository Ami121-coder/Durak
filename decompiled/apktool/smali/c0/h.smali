.class public abstract Lc0/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc0/h$b;,
        Lc0/h$a;,
        Lc0/h$c;
    }
.end annotation


# direct methods
.method public static a(Landroid/content/Context;Landroid/os/CancellationSignal;[Lc0/h$b;)Landroid/graphics/Typeface;
    .locals 1

    const/4 v0, 0x0

    invoke-static {p0, p1, p2, v0}, Landroidx/core/graphics/e;->b(Landroid/content/Context;Landroid/os/CancellationSignal;[Lc0/h$b;I)Landroid/graphics/Typeface;

    move-result-object p0

    return-object p0
.end method

.method public static b(Landroid/content/Context;Landroid/os/CancellationSignal;Lc0/f;)Lc0/h$a;
    .locals 0

    invoke-static {p0, p2, p1}, Lc0/e;->e(Landroid/content/Context;Lc0/f;Landroid/os/CancellationSignal;)Lc0/h$a;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroid/content/Context;Lc0/f;IZILandroid/os/Handler;Lc0/h$c;)Landroid/graphics/Typeface;
    .locals 1

    .prologue
    new-instance v0, Lc0/a;

    invoke-direct {v0, p6, p5}, Lc0/a;-><init>(Lc0/h$c;Landroid/os/Handler;)V

    if-eqz p3, :cond_0

    invoke-static {p0, p1, v0, p2, p4}, Lc0/g;->e(Landroid/content/Context;Lc0/f;Lc0/a;II)Landroid/graphics/Typeface;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p3, 0x0

    invoke-static {p0, p1, p2, p3, v0}, Lc0/g;->d(Landroid/content/Context;Lc0/f;ILjava/util/concurrent/Executor;Lc0/a;)Landroid/graphics/Typeface;

    move-result-object p0

    return-object p0
.end method
