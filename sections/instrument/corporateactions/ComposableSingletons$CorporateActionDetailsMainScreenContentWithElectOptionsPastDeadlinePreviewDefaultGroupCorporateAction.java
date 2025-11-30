package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewKt {
    public static final ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewKt INSTANCE = new ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewKt();

    /* renamed from: lambda$-1680246484, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f599lambda$1680246484 = ComposableLambdaKt.composableLambdaInstance(-1680246484, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1680246484$lambda$0;
            lambda__1680246484$lambda$0 = ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewKt.lambda__1680246484$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1680246484$lambda$0;
        }
    });

    /* renamed from: getLambda$-1680246484$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19029getLambda$1680246484$app_playStoreRelease() {
        return f599lambda$1680246484;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1680246484$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C17@998L76:CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1680246484, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewKt.lambda$-1680246484.<anonymous> (CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview.kt:17)");
            }
            CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentWithElectOptionsPastDeadlinePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
