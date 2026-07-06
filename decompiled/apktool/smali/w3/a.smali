.class public Lw3/a;
.super Lw3/c;
.source "SourceFile"


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb4/a;)V
    .locals 0

    invoke-static {p1, p2}, Lx3/h;->c(Landroid/content/Context;Lb4/a;)Lx3/h;

    move-result-object p1

    invoke-virtual {p1}, Lx3/h;->a()Lx3/a;

    move-result-object p1

    invoke-direct {p0, p1}, Lw3/c;-><init>(Lx3/d;)V

    return-void
.end method


# virtual methods
.method b(Lz3/p;)Z
    .locals 0

    iget-object p1, p1, Lz3/p;->j:Landroidx/work/b;

    invoke-virtual {p1}, Landroidx/work/b;->g()Z

    move-result p1

    return p1
.end method

.method bridge synthetic c(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lw3/a;->i(Ljava/lang/Boolean;)Z

    move-result p1

    return p1
.end method

.method i(Ljava/lang/Boolean;)Z
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method
