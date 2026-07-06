.class public final Ln1/w;
.super Landroidx/media3/exoplayer/source/m;
.source "SourceFile"


# instance fields
.field private final f:Lv0/r;


# direct methods
.method public constructor <init>(Lv0/b0;Lv0/r;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/m;-><init>(Lv0/b0;)V

    iput-object p2, p0, Ln1/w;->f:Lv0/r;

    return-void
.end method


# virtual methods
.method public o(ILv0/b0$c;J)Lv0/b0$c;
    .locals 0

    .prologue
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/m;->o(ILv0/b0$c;J)Lv0/b0$c;

    iget-object p1, p0, Ln1/w;->f:Lv0/r;

    iput-object p1, p2, Lv0/b0$c;->c:Lv0/r;

    iget-object p1, p1, Lv0/r;->b:Lv0/r$h;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lv0/r$h;->h:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p2, Lv0/b0$c;->b:Ljava/lang/Object;

    return-object p2
.end method
