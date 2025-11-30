package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentsFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class InvestmentsFragment$initAdapter$1$onCreateViewHolder$2 extends FunctionReferenceImpl implements Function1<List<? extends QuickActionUIModel<InvestmentsCustomClickAction>>, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InvestmentsFragment$initAdapter$1$onCreateViewHolder$2(Object obj) {
        super(1, obj, InvestmentsFragment$initAdapter$1.class, "showCollapsedActions", "showCollapsedActions(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends QuickActionUIModel<InvestmentsCustomClickAction>> list) {
        invoke2((List<QuickActionUIModel<InvestmentsCustomClickAction>>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<QuickActionUIModel<InvestmentsCustomClickAction>> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InvestmentsFragment$initAdapter$1) this.receiver).showCollapsedActions(p0);
    }
}
