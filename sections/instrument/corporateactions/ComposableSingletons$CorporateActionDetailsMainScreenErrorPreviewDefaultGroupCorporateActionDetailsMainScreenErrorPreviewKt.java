package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionDetailsMainScreenErrorPreviewDefaultGroupCorporateActionDetailsMainScreenErrorPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionDetailsMainScreenErrorPreviewDefaultGroupCorporateActionDetailsMainScreenErrorPreviewKt {
    public static final ComposableSingletons$CorporateActionDetailsMainScreenErrorPreviewDefaultGroupCorporateActionDetailsMainScreenErrorPreviewKt INSTANCE = new ComposableSingletons$CorporateActionDetailsMainScreenErrorPreviewDefaultGroupCorporateActionDetailsMainScreenErrorPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1501860396 = ComposableLambdaKt.composableLambdaInstance(1501860396, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenErrorPreviewDefaultGroupCorporateActionDetailsMainScreenErrorPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1501860396$lambda$0;
            lambda_1501860396$lambda$0 = ComposableSingletons$CorporateActionDetailsMainScreenErrorPreviewDefaultGroupCorporateActionDetailsMainScreenErrorPreviewKt.lambda_1501860396$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1501860396$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1501860396$app_playStoreRelease() {
        return lambda$1501860396;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1501860396$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@824L46:CorporateActionDetailsMainScreenErrorPreviewDefaultGroupCorporateActionDetailsMainScreenErrorPreview.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1501860396, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenErrorPreviewDefaultGroupCorporateActionDetailsMainScreenErrorPreviewKt.lambda$1501860396.<anonymous> (CorporateActionDetailsMainScreenErrorPreviewDefaultGroupCorporateActionDetailsMainScreenErrorPreview.kt:15)");
            }
            CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenErrorPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
