package com.moneyfarm.sections.thematics.fragments.recap;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThematicsRecapFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class ThematicsRecapFragment$suitabilityReportAdapter$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ThematicsRecapFragment$suitabilityReportAdapter$2$1(Object obj) {
        super(0, obj, ThematicsRecapViewModel.class, "generateSuitabilityReport", "generateSuitabilityReport()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((ThematicsRecapViewModel) this.receiver).generateSuitabilityReport();
    }
}
