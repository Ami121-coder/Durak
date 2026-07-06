.class abstract Lq1/n$i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq1/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x40a
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq1/n$i$a;
    }
.end annotation


# instance fields
.field public final b:I

.field public final c:Lv0/c0;

.field public final d:I

.field public final e:Landroidx/media3/common/a;


# direct methods
.method public constructor <init>(ILv0/c0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lq1/n$i;->b:I

    iput-object p2, p0, Lq1/n$i;->c:Lv0/c0;

    iput p3, p0, Lq1/n$i;->d:I

    invoke-virtual {p2, p3}, Lv0/c0;->a(I)Landroidx/media3/common/a;

    move-result-object p1

    iput-object p1, p0, Lq1/n$i;->e:Landroidx/media3/common/a;

    return-void
.end method


# virtual methods
.method public abstract a()I
.end method

.method public abstract b(Lq1/n$i;)Z
.end method
