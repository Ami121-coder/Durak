.class public Lw3/g;
.super Lw3/c;
.source "SourceFile"


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb4/a;)V
    .locals 0

    invoke-static {p1, p2}, Lx3/h;->c(Landroid/content/Context;Lb4/a;)Lx3/h;

    move-result-object p1

    invoke-virtual {p1}, Lx3/h;->d()Lx3/f;

    move-result-object p1

    invoke-direct {p0, p1}, Lw3/c;-><init>(Lx3/d;)V

    return-void
.end method


# virtual methods
.method b(Lz3/p;)Z
    .locals 2

    .prologue
    iget-object v0, p1, Lz3/p;->j:Landroidx/work/b;

    invoke-virtual {v0}, Landroidx/work/b;->b()Landroidx/work/NetworkType;

    move-result-object v0

    sget-object v1, Landroidx/work/NetworkType;->d:Landroidx/work/NetworkType;

    if-eq v0, v1, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    iget-object p1, p1, Lz3/p;->j:Landroidx/work/b;

    invoke-virtual {p1}, Landroidx/work/b;->b()Landroidx/work/NetworkType;

    move-result-object p1

    sget-object v0, Landroidx/work/NetworkType;->g:Landroidx/work/NetworkType;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method bridge synthetic c(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Lv3/b;

    invoke-virtual {p0, p1}, Lw3/g;->i(Lv3/b;)Z

    move-result p1

    return p1
.end method

.method i(Lv3/b;)Z
    .locals 1

    .prologue
    invoke-virtual {p1}, Lv3/b;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lv3/b;->b()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method
