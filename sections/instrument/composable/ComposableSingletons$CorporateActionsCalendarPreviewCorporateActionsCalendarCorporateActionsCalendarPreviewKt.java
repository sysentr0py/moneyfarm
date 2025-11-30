package com.moneyfarm.sections.instrument.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreviewKt {
    public static final ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreviewKt INSTANCE = new ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreviewKt();

    /* renamed from: lambda$-200903369, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f576lambda$200903369 = ComposableLambdaKt.composableLambdaInstance(-200903369, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__200903369$lambda$0;
            lambda__200903369$lambda$0 = ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreviewKt.lambda__200903369$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__200903369$lambda$0;
        }
    });

    /* renamed from: getLambda$-200903369$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18963getLambda$200903369$app_playStoreRelease() {
        return f576lambda$200903369;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__200903369$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@778L33:CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview.kt#rko8ef");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-200903369, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreviewKt.lambda$-200903369.<anonymous> (CorporateActionsCalendarPreviewCorporateActionsCalendarCorporateActionsCalendarPreview.kt:14)");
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
