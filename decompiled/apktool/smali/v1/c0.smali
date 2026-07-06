.class public abstract Lv1/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/s;


# instance fields
.field private final a:Lv1/s;


# direct methods
.method public constructor <init>(Lv1/s;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv1/c0;->a:Lv1/s;

    return-void
.end method


# virtual methods
.method public a(I)I
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1}, Lv1/s;->a(I)I

    move-result p1

    return p1
.end method

.method public b([BIIZ)Z
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1, p2, p3, p4}, Lv1/s;->b([BIIZ)Z

    move-result p1

    return p1
.end method

.method public c()V
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0}, Lv1/s;->c()V

    return-void
.end method

.method public d([BIIZ)Z
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1, p2, p3, p4}, Lv1/s;->d([BIIZ)Z

    move-result p1

    return p1
.end method

.method public e()J
    .locals 2

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0}, Lv1/s;->e()J

    move-result-wide v0

    return-wide v0
.end method

.method public f(I)V
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1}, Lv1/s;->f(I)V

    return-void
.end method

.method public g([BII)I
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1, p2, p3}, Lv1/s;->g([BII)I

    move-result p1

    return p1
.end method

.method public getLength()J
    .locals 2

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0}, Lv1/s;->getLength()J

    move-result-wide v0

    return-wide v0
.end method

.method public getPosition()J
    .locals 2

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0}, Lv1/s;->getPosition()J

    move-result-wide v0

    return-wide v0
.end method

.method public h(I)V
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1}, Lv1/s;->h(I)V

    return-void
.end method

.method public i(IZ)Z
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1, p2}, Lv1/s;->i(IZ)Z

    move-result p1

    return p1
.end method

.method public j([BII)V
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1, p2, p3}, Lv1/s;->j([BII)V

    return-void
.end method

.method public read([BII)I
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1, p2, p3}, Lv1/s;->read([BII)I

    move-result p1

    return p1
.end method

.method public readFully([BII)V
    .locals 1

    iget-object v0, p0, Lv1/c0;->a:Lv1/s;

    invoke-interface {v0, p1, p2, p3}, Lv1/s;->readFully([BII)V

    return-void
.end method
