package com.moneyfarm.sections.instrument.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview1Kt {
    public static final ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview1Kt INSTANCE = new ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview1Kt();

    /* renamed from: lambda$-377386529, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f575lambda$377386529 = ComposableLambdaKt.composableLambdaInstance(-377386529, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__377386529$lambda$0;
            lambda__377386529$lambda$0 = ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview1Kt.lambda__377386529$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__377386529$lambda$0;
        }
    });

    /* renamed from: getLambda$-377386529$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18961getLambda$377386529$app_playStoreRelease() {
        return f575lambda$377386529;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__377386529$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@779L33:CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview1.kt#rko8ef");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-377386529, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview1Kt.lambda$-377386529.<anonymous> (CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview1.kt:14)");
            }
            CorporateActionsCalendarKt.CorporateActionsCalendarPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
