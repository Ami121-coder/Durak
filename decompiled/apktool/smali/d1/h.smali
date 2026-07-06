.class public abstract Ld1/h;
.super Ld1/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/h$a;
    }
.end annotation


# instance fields
.field public c:J

.field public d:I

.field public e:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ld1/a;-><init>()V

    return-void
.end method


# virtual methods
.method public g()V
    .locals 2

    invoke-super {p0}, Ld1/a;->g()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Ld1/h;->c:J

    const/4 v0, 0x0

    iput v0, p0, Ld1/h;->d:I

    iput-boolean v0, p0, Ld1/h;->e:Z

    return-void
.end method

.method public abstract o()V
.end method
