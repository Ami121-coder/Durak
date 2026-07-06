.class public final synthetic Landroidx/media3/exoplayer/i2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/media3/exoplayer/l2$a;

.field public final synthetic c:Landroid/util/Pair;

.field public final synthetic d:Ln1/i;

.field public final synthetic e:Ln1/j;

.field public final synthetic f:Ljava/io/IOException;

.field public final synthetic g:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/i2;->b:Landroidx/media3/exoplayer/l2$a;

    iput-object p2, p0, Landroidx/media3/exoplayer/i2;->c:Landroid/util/Pair;

    iput-object p3, p0, Landroidx/media3/exoplayer/i2;->d:Ln1/i;

    iput-object p4, p0, Landroidx/media3/exoplayer/i2;->e:Ln1/j;

    iput-object p5, p0, Landroidx/media3/exoplayer/i2;->f:Ljava/io/IOException;

    iput-boolean p6, p0, Landroidx/media3/exoplayer/i2;->g:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Landroidx/media3/exoplayer/i2;->b:Landroidx/media3/exoplayer/l2$a;

    iget-object v1, p0, Landroidx/media3/exoplayer/i2;->c:Landroid/util/Pair;

    iget-object v2, p0, Landroidx/media3/exoplayer/i2;->d:Ln1/i;

    iget-object v3, p0, Landroidx/media3/exoplayer/i2;->e:Ln1/j;

    iget-object v4, p0, Landroidx/media3/exoplayer/i2;->f:Ljava/io/IOException;

    iget-boolean v5, p0, Landroidx/media3/exoplayer/i2;->g:Z

    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/l2$a;->F(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    return-void
.end method
