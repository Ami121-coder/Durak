.class Landroidx/media3/exoplayer/o2$a;
.super Landroidx/media3/exoplayer/source/m;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/o2;->E(Ln1/u;)Landroidx/media3/exoplayer/o2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private final f:Lv0/b0$c;

.field final synthetic g:Landroidx/media3/exoplayer/o2;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/o2;Lv0/b0;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/o2$a;->g:Landroidx/media3/exoplayer/o2;

    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/source/m;-><init>(Lv0/b0;)V

    new-instance p1, Lv0/b0$c;

    invoke-direct {p1}, Lv0/b0$c;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/o2$a;->f:Lv0/b0$c;

    return-void
.end method


# virtual methods
.method public g(ILv0/b0$b;Z)Lv0/b0$b;
    .locals 10

    .prologue
    invoke-super {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/m;->g(ILv0/b0$b;Z)Lv0/b0$b;

    move-result-object p1

    iget p3, p1, Lv0/b0$b;->c:I

    iget-object v0, p0, Landroidx/media3/exoplayer/o2$a;->f:Lv0/b0$c;

    invoke-super {p0, p3, v0}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object p3

    invoke-virtual {p3}, Lv0/b0$c;->f()Z

    move-result p3

    if-eqz p3, :cond_0

    iget-object v1, p2, Lv0/b0$b;->a:Ljava/lang/Object;

    iget-object v2, p2, Lv0/b0$b;->b:Ljava/lang/Object;

    iget v3, p2, Lv0/b0$b;->c:I

    iget-wide v4, p2, Lv0/b0$b;->d:J

    iget-wide v6, p2, Lv0/b0$b;->e:J

    sget-object v8, Lv0/a;->g:Lv0/a;

    const/4 v9, 0x1

    move-object v0, p1

    invoke-virtual/range {v0 .. v9}, Lv0/b0$b;->t(Ljava/lang/Object;Ljava/lang/Object;IJJLv0/a;Z)Lv0/b0$b;

    goto :goto_0

    :cond_0
    const/4 p2, 0x1

    iput-boolean p2, p1, Lv0/b0$b;->f:Z

    :goto_0
    return-object p1
.end method
