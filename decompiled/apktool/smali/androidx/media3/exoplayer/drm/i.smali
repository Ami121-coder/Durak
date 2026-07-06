.class public interface abstract Landroidx/media3/exoplayer/drm/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/i$b;
    }
.end annotation


# static fields
.field public static final a:Landroidx/media3/exoplayer/drm/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/media3/exoplayer/drm/i$a;

    invoke-direct {v0}, Landroidx/media3/exoplayer/drm/i$a;-><init>()V

    sput-object v0, Landroidx/media3/exoplayer/drm/i;->a:Landroidx/media3/exoplayer/drm/i;

    return-void
.end method


# virtual methods
.method public abstract a(Landroid/os/Looper;Le1/s3;)V
.end method

.method public abstract b(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/common/a;)Landroidx/media3/exoplayer/drm/DrmSession;
.end method

.method public abstract c(Landroidx/media3/common/a;)I
.end method

.method public abstract d(Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/common/a;)Landroidx/media3/exoplayer/drm/i$b;
.end method

.method public abstract prepare()V
.end method

.method public abstract release()V
.end method
