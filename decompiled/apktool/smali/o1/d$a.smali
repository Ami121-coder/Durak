.class final Lo1/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/s0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:I

.field private final b:I

.field private final c:Landroidx/media3/common/a;

.field private final d:Lv1/n;

.field public e:Landroidx/media3/common/a;

.field private f:Lv1/s0;

.field private g:J


# direct methods
.method public constructor <init>(IILandroidx/media3/common/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lo1/d$a;->a:I

    iput p2, p0, Lo1/d$a;->b:I

    iput-object p3, p0, Lo1/d$a;->c:Landroidx/media3/common/a;

    new-instance p1, Lv1/n;

    invoke-direct {p1}, Lv1/n;-><init>()V

    iput-object p1, p0, Lo1/d$a;->d:Lv1/n;

    return-void
.end method


# virtual methods
.method public a(JIIILv1/s0$a;)V
    .locals 8

    .prologue
    iget-wide v0, p0, Lo1/d$a;->g:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v0, v2

    if-eqz v2, :cond_0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    iget-object v0, p0, Lo1/d$a;->d:Lv1/n;

    iput-object v0, p0, Lo1/d$a;->f:Lv1/s0;

    :cond_0
    iget-object v0, p0, Lo1/d$a;->f:Lv1/s0;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lv1/s0;

    move-wide v2, p1

    move v4, p3

    move v5, p4

    move v6, p5

    move-object v7, p6

    invoke-interface/range {v1 .. v7}, Lv1/s0;->a(JIIILv1/s0$a;)V

    return-void
.end method

.method public b(Landroidx/media3/common/a;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lo1/d$a;->c:Landroidx/media3/common/a;

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0}, Landroidx/media3/common/a;->h(Landroidx/media3/common/a;)Landroidx/media3/common/a;

    move-result-object p1

    :cond_0
    iput-object p1, p0, Lo1/d$a;->e:Landroidx/media3/common/a;

    iget-object p1, p0, Lo1/d$a;->f:Lv1/s0;

    invoke-static {p1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lv1/s0;

    iget-object v0, p0, Lo1/d$a;->e:Landroidx/media3/common/a;

    invoke-interface {p1, v0}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    return-void
.end method

.method public c(Ly0/b0;II)V
    .locals 0

    iget-object p3, p0, Lo1/d$a;->f:Lv1/s0;

    invoke-static {p3}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lv1/s0;

    invoke-interface {p3, p1, p2}, Lv1/s0;->e(Ly0/b0;I)V

    return-void
.end method

.method public synthetic d(Lv0/i;IZ)I
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lv1/r0;->a(Lv1/s0;Lv0/i;IZ)I

    move-result p1

    return p1
.end method

.method public synthetic e(Ly0/b0;I)V
    .locals 0

    invoke-static {p0, p1, p2}, Lv1/r0;->b(Lv1/s0;Ly0/b0;I)V

    return-void
.end method

.method public f(Lv0/i;IZI)I
    .locals 0

    iget-object p4, p0, Lo1/d$a;->f:Lv1/s0;

    invoke-static {p4}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lv1/s0;

    invoke-interface {p4, p1, p2, p3}, Lv1/s0;->d(Lv0/i;IZ)I

    move-result p1

    return p1
.end method

.method public g(Lo1/f$b;J)V
    .locals 0

    .prologue
    if-nez p1, :cond_0

    iget-object p1, p0, Lo1/d$a;->d:Lv1/n;

    iput-object p1, p0, Lo1/d$a;->f:Lv1/s0;

    return-void

    :cond_0
    iput-wide p2, p0, Lo1/d$a;->g:J

    iget p2, p0, Lo1/d$a;->a:I

    iget p3, p0, Lo1/d$a;->b:I

    invoke-interface {p1, p2, p3}, Lo1/f$b;->d(II)Lv1/s0;

    move-result-object p1

    iput-object p1, p0, Lo1/d$a;->f:Lv1/s0;

    iget-object p2, p0, Lo1/d$a;->e:Landroidx/media3/common/a;

    if-eqz p2, :cond_1

    invoke-interface {p1, p2}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    :cond_1
    return-void
.end method
