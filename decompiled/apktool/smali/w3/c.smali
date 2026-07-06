.class public abstract Lw3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv3/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw3/c$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/List;

.field private b:Ljava/lang/Object;

.field private c:Lx3/d;

.field private d:Lw3/c$a;


# direct methods
.method constructor <init>(Lx3/d;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lw3/c;->a:Ljava/util/List;

    iput-object p1, p0, Lw3/c;->c:Lx3/d;

    return-void
.end method

.method private h(Lw3/c$a;Ljava/lang/Object;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lw3/c;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p2, :cond_2

    invoke-virtual {p0, p2}, Lw3/c;->c(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_0

    :cond_1
    iget-object p2, p0, Lw3/c;->a:Ljava/util/List;

    invoke-interface {p1, p2}, Lw3/c$a;->a(Ljava/util/List;)V

    goto :goto_1

    :cond_2
    :goto_0
    iget-object p2, p0, Lw3/c;->a:Ljava/util/List;

    invoke-interface {p1, p2}, Lw3/c$a;->b(Ljava/util/List;)V

    :cond_3
    :goto_1
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 1

    iput-object p1, p0, Lw3/c;->b:Ljava/lang/Object;

    iget-object v0, p0, Lw3/c;->d:Lw3/c$a;

    invoke-direct {p0, v0, p1}, Lw3/c;->h(Lw3/c$a;Ljava/lang/Object;)V

    return-void
.end method

.method abstract b(Lz3/p;)Z
.end method

.method abstract c(Ljava/lang/Object;)Z
.end method

.method public d(Ljava/lang/String;)Z
    .locals 1

    .prologue
    iget-object v0, p0, Lw3/c;->b:Ljava/lang/Object;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Lw3/c;->c(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lw3/c;->a:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public e(Ljava/lang/Iterable;)V
    .locals 2

    .prologue
    iget-object v0, p0, Lw3/c;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz3/p;

    invoke-virtual {p0, v0}, Lw3/c;->b(Lz3/p;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lw3/c;->a:Ljava/util/List;

    iget-object v0, v0, Lz3/p;->a:Ljava/lang/String;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lw3/c;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lw3/c;->c:Lx3/d;

    invoke-virtual {p1, p0}, Lx3/d;->c(Lv3/a;)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, Lw3/c;->c:Lx3/d;

    invoke-virtual {p1, p0}, Lx3/d;->a(Lv3/a;)V

    :goto_1
    iget-object p1, p0, Lw3/c;->d:Lw3/c$a;

    iget-object v0, p0, Lw3/c;->b:Ljava/lang/Object;

    invoke-direct {p0, p1, v0}, Lw3/c;->h(Lw3/c$a;Ljava/lang/Object;)V

    return-void
.end method

.method public f()V
    .locals 1

    .prologue
    iget-object v0, p0, Lw3/c;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lw3/c;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, Lw3/c;->c:Lx3/d;

    invoke-virtual {v0, p0}, Lx3/d;->c(Lv3/a;)V

    :cond_0
    return-void
.end method

.method public g(Lw3/c$a;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lw3/c;->d:Lw3/c$a;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Lw3/c;->d:Lw3/c$a;

    iget-object v0, p0, Lw3/c;->b:Ljava/lang/Object;

    invoke-direct {p0, p1, v0}, Lw3/c;->h(Lw3/c$a;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
