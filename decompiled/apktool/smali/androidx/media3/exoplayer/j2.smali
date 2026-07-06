.class public final synthetic Landroidx/media3/exoplayer/j2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/media3/exoplayer/l2$a;

.field public final synthetic c:Landroid/util/Pair;

.field public final synthetic d:Ln1/j;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/j2;->b:Landroidx/media3/exoplayer/l2$a;

    iput-object p2, p0, Landroidx/media3/exoplayer/j2;->c:Landroid/util/Pair;

    iput-object p3, p0, Landroidx/media3/exoplayer/j2;->d:Ln1/j;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/j2;->b:Landroidx/media3/exoplayer/l2$a;

    iget-object v1, p0, Landroidx/media3/exoplayer/j2;->c:Landroid/util/Pair;

    iget-object v2, p0, Landroidx/media3/exoplayer/j2;->d:Ln1/j;

    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/l2$a;->D(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/j;)V

    return-void
.end method
