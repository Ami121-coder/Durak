.class final Lp1/b;
.super Lp2/j;
.source "SourceFile"


# instance fields
.field private final p:Lp2/s;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lp2/s;)V
    .locals 0

    invoke-direct {p0, p1}, Lp2/j;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lp1/b;->p:Lp2/s;

    return-void
.end method


# virtual methods
.method protected C([BIZ)Lp2/k;
    .locals 1

    .prologue
    if-eqz p3, :cond_0

    iget-object p3, p0, Lp1/b;->p:Lp2/s;

    invoke-interface {p3}, Lp2/s;->reset()V

    :cond_0
    iget-object p3, p0, Lp1/b;->p:Lp2/s;

    const/4 v0, 0x0

    invoke-interface {p3, p1, v0, p2}, Lp2/s;->b([BII)Lp2/k;

    move-result-object p1

    return-object p1
.end method
