.class public abstract Lq1/d0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq1/d0$a;
    }
.end annotation


# instance fields
.field private a:Lq1/d0$a;

.field private b:Lr1/e;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method protected final b()Lr1/e;
    .locals 1

    iget-object v0, p0, Lq1/d0;->b:Lr1/e;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr1/e;

    return-object v0
.end method

.method public abstract c()Landroidx/media3/exoplayer/s2$a;
.end method

.method public d(Lq1/d0$a;Lr1/e;)V
    .locals 0

    iput-object p1, p0, Lq1/d0;->a:Lq1/d0$a;

    iput-object p2, p0, Lq1/d0;->b:Lr1/e;

    return-void
.end method

.method protected final e()V
    .locals 1

    .prologue
    iget-object v0, p0, Lq1/d0;->a:Lq1/d0$a;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lq1/d0$a;->b()V

    :cond_0
    return-void
.end method

.method protected final f(Landroidx/media3/exoplayer/q2;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lq1/d0;->a:Lq1/d0$a;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lq1/d0$a;->a(Landroidx/media3/exoplayer/q2;)V

    :cond_0
    return-void
.end method

.method public abstract g()Z
.end method

.method public abstract h(Ljava/lang/Object;)V
.end method

.method public i()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lq1/d0;->a:Lq1/d0$a;

    iput-object v0, p0, Lq1/d0;->b:Lr1/e;

    return-void
.end method

.method public abstract j([Landroidx/media3/exoplayer/s2;Ln1/y;Landroidx/media3/exoplayer/source/r$b;Lv0/b0;)Lq1/e0;
.end method

.method public abstract k(Lv0/b;)V
.end method
