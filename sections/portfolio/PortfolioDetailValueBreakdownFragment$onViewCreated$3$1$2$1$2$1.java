package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.common.ComposeBottomSheetCollector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailValueBreakdownFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class PortfolioDetailValueBreakdownFragment$onViewCreated$3$1$2$1$2$1 extends FunctionReferenceImpl implements Function1<ComposeBottomSheetCollector.UIContent, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioDetailValueBreakdownFragment$onViewCreated$3$1$2$1$2$1(Object obj) {
        super(1, obj, PortfolioDetailViewModel.class, "showCustomInfoBottomSheet", "showCustomInfoBottomSheet(Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ComposeBottomSheetCollector.UIContent uIContent) {
        invoke2(uIContent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ComposeBottomSheetCollector.UIContent uIContent) {
        ((PortfolioDetailViewModel) this.receiver).showCustomInfoBottomSheet(uIContent);
    }
}
