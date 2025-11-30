package com.moneyfarm.sections.wizard.components.portfolioPreview.composables;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioPreviewExAnteBreakdownScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class PortfolioPreviewExAnteBreakdownScreenKt$PortfolioPreviewExAnteBreakdownScreen$2$2$1$1$1$1$2$1$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    final /* synthetic */ Context $context;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPreviewExAnteBreakdownScreenKt$PortfolioPreviewExAnteBreakdownScreen$2$2$1$1$1$1$2$1$1(Context context) {
        super(2, Intrinsics.Kotlin.class, "onShowInfoBottomSheet", "PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$onShowInfoBottomSheet(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", 0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        isNotAttached.showInfoSheet(this.$context, p0, p1);
    }
}
