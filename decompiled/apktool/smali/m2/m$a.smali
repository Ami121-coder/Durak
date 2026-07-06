.class final Lm2/m$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm2/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field public final a:Lm2/s;

.field public final b:Lm2/v;

.field public final c:Lv1/s0;

.field public final d:Lv1/t0;

.field public e:I


# direct methods
.method public constructor <init>(Lm2/s;Lm2/v;Lv1/s0;)V
    .locals 0

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2/m$a;->a:Lm2/s;

    iput-object p2, p0, Lm2/m$a;->b:Lm2/v;

    iput-object p3, p0, Lm2/m$a;->c:Lv1/s0;

    iget-object p1, p1, Lm2/s;->f:Landroidx/media3/common/a;

    iget-object p1, p1, Landroidx/media3/common/a;->n:Ljava/lang/String;

    const-string p2, "audio/true-hd"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Lv1/t0;

    invoke-direct {p1}, Lv1/t0;-><init>()V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Lm2/m$a;->d:Lv1/t0;

    return-void
.end method
