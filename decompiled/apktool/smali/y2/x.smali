.class public final Ly2/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly2/d0;


# instance fields
.field private a:Landroidx/media3/common/a;

.field private b:Ly0/g0;

.field private c:Lv1/s0;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/media3/common/a$b;

    invoke-direct {v0}, Landroidx/media3/common/a$b;-><init>()V

    invoke-virtual {v0, p1}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p1

    iput-object p1, p0, Ly2/x;->a:Landroidx/media3/common/a;

    return-void
.end method

.method private c()V
    .locals 1

    iget-object v0, p0, Ly2/x;->b:Ly0/g0;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ly2/x;->c:Lv1/s0;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Ly0/b0;)V
    .locals 8

    .prologue
    invoke-direct {p0}, Ly2/x;->c()V

    iget-object v0, p0, Ly2/x;->b:Ly0/g0;

    invoke-virtual {v0}, Ly0/g0;->e()J

    move-result-wide v2

    iget-object v0, p0, Ly2/x;->b:Ly0/g0;

    invoke-virtual {v0}, Ly0/g0;->f()J

    move-result-wide v0

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v6, v2, v4

    if-eqz v6, :cond_2

    cmp-long v4, v0, v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    iget-object v4, p0, Ly2/x;->a:Landroidx/media3/common/a;

    iget-wide v5, v4, Landroidx/media3/common/a;->s:J

    cmp-long v5, v0, v5

    if-eqz v5, :cond_1

    invoke-virtual {v4}, Landroidx/media3/common/a;->a()Landroidx/media3/common/a$b;

    move-result-object v4

    invoke-virtual {v4, v0, v1}, Landroidx/media3/common/a$b;->s0(J)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v0

    iput-object v0, p0, Ly2/x;->a:Landroidx/media3/common/a;

    iget-object v1, p0, Ly2/x;->c:Lv1/s0;

    invoke-interface {v1, v0}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    :cond_1
    invoke-virtual {p1}, Ly0/b0;->a()I

    move-result v5

    iget-object v0, p0, Ly2/x;->c:Lv1/s0;

    invoke-interface {v0, p1, v5}, Lv1/s0;->e(Ly0/b0;I)V

    iget-object v1, p0, Ly2/x;->c:Lv1/s0;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v4, 0x1

    invoke-interface/range {v1 .. v7}, Lv1/s0;->a(JIIILv1/s0$a;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public b(Ly0/g0;Lv1/t;Ly2/k0$d;)V
    .locals 0

    iput-object p1, p0, Ly2/x;->b:Ly0/g0;

    invoke-virtual {p3}, Ly2/k0$d;->a()V

    invoke-virtual {p3}, Ly2/k0$d;->c()I

    move-result p1

    const/4 p3, 0x5

    invoke-interface {p2, p1, p3}, Lv1/t;->d(II)Lv1/s0;

    move-result-object p1

    iput-object p1, p0, Ly2/x;->c:Lv1/s0;

    iget-object p2, p0, Ly2/x;->a:Landroidx/media3/common/a;

    invoke-interface {p1, p2}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    return-void
.end method
