.class public final Lv1/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/s0;


# instance fields
.field private final a:[B


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x1000

    new-array v0, v0, [B

    iput-object v0, p0, Lv1/n;->a:[B

    return-void
.end method


# virtual methods
.method public a(JIIILv1/s0$a;)V
    .locals 0

    return-void
.end method

.method public b(Landroidx/media3/common/a;)V
    .locals 0

    return-void
.end method

.method public c(Ly0/b0;II)V
    .locals 0

    invoke-virtual {p1, p2}, Ly0/b0;->V(I)V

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
    .locals 1

    .prologue
    iget-object p4, p0, Lv1/n;->a:[B

    array-length p4, p4

    invoke-static {p4, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    iget-object p4, p0, Lv1/n;->a:[B

    const/4 v0, 0x0

    invoke-interface {p1, p4, v0, p2}, Lv0/i;->read([BII)I

    move-result p1

    const/4 p2, -0x1

    if-ne p1, p2, :cond_1

    if-eqz p3, :cond_0

    return p2

    :cond_0
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_1
    return p1
.end method
