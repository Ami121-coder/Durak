.class public Lv1/m0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/m0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv1/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private final a:J

.field private final b:Lv1/m0$a;


# direct methods
.method public constructor <init>(J)V
    .locals 2

    const-wide/16 v0, 0x0

    invoke-direct {p0, p1, p2, v0, v1}, Lv1/m0$b;-><init>(JJ)V

    return-void
.end method

.method public constructor <init>(JJ)V
    .locals 2

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lv1/m0$b;->a:J

    new-instance p1, Lv1/m0$a;

    const-wide/16 v0, 0x0

    cmp-long p2, p3, v0

    if-nez p2, :cond_0

    sget-object p2, Lv1/n0;->c:Lv1/n0;

    goto :goto_0

    :cond_0
    new-instance p2, Lv1/n0;

    invoke-direct {p2, v0, v1, p3, p4}, Lv1/n0;-><init>(JJ)V

    :goto_0
    invoke-direct {p1, p2}, Lv1/m0$a;-><init>(Lv1/n0;)V

    iput-object p1, p0, Lv1/m0$b;->b:Lv1/m0$a;

    return-void
.end method


# virtual methods
.method public d(J)Lv1/m0$a;
    .locals 0

    iget-object p1, p0, Lv1/m0$b;->b:Lv1/m0$a;

    return-object p1
.end method

.method public h()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public k()J
    .locals 2

    iget-wide v0, p0, Lv1/m0$b;->a:J

    return-wide v0
.end method
