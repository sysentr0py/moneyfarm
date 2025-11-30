package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionDetailsMainScreenSkeletonPreviewDefaultGroupCorporateActionDetailsMainScreenSkeletonPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionDetailsMainScreenSkeletonPreviewDefaultGroupCorporateActionDetailsMainScreenSkeletonPreviewKt {
    public static final ComposableSingletons$CorporateActionDetailsMainScreenSkeletonPreviewDefaultGroupCorporateActionDetailsMainScreenSkeletonPreviewKt INSTANCE = new ComposableSingletons$CorporateActionDetailsMainScreenSkeletonPreviewDefaultGroupCorporateActionDetailsMainScreenSkeletonPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1546626860 = ComposableLambdaKt.composableLambdaInstance(1546626860, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenSkeletonPreviewDefaultGroupCorporateActionDetailsMainScreenSkeletonPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1546626860$lambda$0;
            lambda_1546626860$lambda$0 = ComposableSingletons$CorporateActionDetailsMainScreenSkeletonPreviewDefaultGroupCorporateActionDetailsMainScreenSkeletonPreviewKt.lambda_1546626860$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1546626860$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1546626860$app_playStoreRelease() {
        return lambda$1546626860;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1546626860$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@839L49:CorporateActionDetailsMainScreenSkeletonPreviewDefaultGroupCorporateActionDetailsMainScreenSkeletonPreview.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1546626860, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenSkeletonPreviewDefaultGroupCorporateActionDetailsMainScreenSkeletonPreviewKt.lambda$1546626860.<anonymous> (CorporateActionDetailsMainScreenSkeletonPreviewDefaultGroupCorporateActionDetailsMainScreenSkeletonPreview.kt:15)");
            }
            CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenSkeletonPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
