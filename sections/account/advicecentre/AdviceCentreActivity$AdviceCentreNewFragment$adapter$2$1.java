package com.moneyfarm.sections.account.advicecentre;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.models.UiModelCta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AdviceCentreActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class AdviceCentreActivity$AdviceCentreNewFragment$adapter$2$1 extends FunctionReferenceImpl implements Function1<UiModelCta.Action, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AdviceCentreActivity$AdviceCentreNewFragment$adapter$2$1(Object obj) {
        super(1, obj, AdviceCentreViewModel.class, "onAction", "onAction(Lcom/moneyfarm/ui/models/UiModelCta$Action;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UiModelCta.Action action) {
        invoke2(action);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UiModelCta.Action p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AdviceCentreViewModel) this.receiver).onAction(p0);
    }
}
