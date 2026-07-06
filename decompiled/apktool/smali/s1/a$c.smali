.class final Ls1/a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/Loader$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final b:Ls1/a$b;


# direct methods
.method public constructor <init>(Ls1/a$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls1/a$c;->b:Ls1/a$b;

    return-void
.end method


# virtual methods
.method public f(Landroidx/media3/exoplayer/upstream/Loader$e;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 0

    .prologue
    iget-object p1, p0, Ls1/a$c;->b:Ls1/a$b;

    if-eqz p1, :cond_0

    invoke-interface {p1, p6}, Ls1/a$b;->a(Ljava/io/IOException;)V

    :cond_0
    sget-object p1, Landroidx/media3/exoplayer/upstream/Loader;->f:Landroidx/media3/exoplayer/upstream/Loader$c;

    return-object p1
.end method

.method public k(Landroidx/media3/exoplayer/upstream/Loader$e;JJ)V
    .locals 0

    .prologue
    iget-object p1, p0, Ls1/a$c;->b:Ls1/a$b;

    if-eqz p1, :cond_1

    invoke-static {}, Ls1/a;->k()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Ls1/a$c;->b:Ls1/a$b;

    new-instance p2, Ljava/io/IOException;

    new-instance p3, Ljava/util/ConcurrentModificationException;

    invoke-direct {p3}, Ljava/util/ConcurrentModificationException;-><init>()V

    invoke-direct {p2, p3}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    invoke-interface {p1, p2}, Ls1/a$b;->a(Ljava/io/IOException;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Ls1/a$c;->b:Ls1/a$b;

    invoke-interface {p1}, Ls1/a$b;->b()V

    :cond_1
    :goto_0
    return-void
.end method

.method public l(Landroidx/media3/exoplayer/upstream/Loader$e;JJZ)V
    .locals 0

    return-void
.end method
