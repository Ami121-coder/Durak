.class public final synthetic Landroidx/media3/exoplayer/k1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/media3/exoplayer/m1;

.field public final synthetic c:Landroidx/media3/exoplayer/n2;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/m1;Landroidx/media3/exoplayer/n2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/k1;->b:Landroidx/media3/exoplayer/m1;

    iput-object p2, p0, Landroidx/media3/exoplayer/k1;->c:Landroidx/media3/exoplayer/n2;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/k1;->b:Landroidx/media3/exoplayer/m1;

    iget-object v1, p0, Landroidx/media3/exoplayer/k1;->c:Landroidx/media3/exoplayer/n2;

    invoke-static {v0, v1}, Landroidx/media3/exoplayer/m1;->h(Landroidx/media3/exoplayer/m1;Landroidx/media3/exoplayer/n2;)V

    return-void
.end method
