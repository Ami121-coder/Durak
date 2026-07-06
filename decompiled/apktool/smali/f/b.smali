.class public abstract Lf/b;
.super Lf/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf/b$a;
    }
.end annotation


# static fields
.field public static final a:Lf/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lf/b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lf/b$a;-><init>(Lkotlin/jvm/internal/i;)V

    sput-object v0, Lf/b;->a:Lf/b$a;

    return-void
.end method
