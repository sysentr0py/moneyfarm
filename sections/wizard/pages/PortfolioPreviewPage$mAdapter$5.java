package com.moneyfarm.sections.wizard.pages;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioPreviewPage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class PortfolioPreviewPage$mAdapter$5 extends FunctionReferenceImpl implements Function3<ViewGroup, View, View[], Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioPreviewPage$mAdapter$5(Object obj) {
        super(3, obj, PortfolioPreviewPage.class, "setupStickyTab", "setupStickyTab(Landroid/view/ViewGroup;Landroid/view/View;[Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup, View view, View[] viewArr) {
        invoke2(viewGroup, view, viewArr);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ViewGroup viewGroup, View view, View[] p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((PortfolioPreviewPage) this.receiver).setupStickyTab(viewGroup, view, p2);
    }
}
