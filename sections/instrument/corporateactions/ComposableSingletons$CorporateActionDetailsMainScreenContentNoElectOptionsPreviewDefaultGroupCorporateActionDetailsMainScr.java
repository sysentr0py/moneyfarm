package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionDetailsMainScreenContentNoElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentNoElectOptionsPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionDetailsMainScreenContentNoElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentNoElectOptionsPreviewKt {
    public static final ComposableSingletons$CorporateActionDetailsMainScreenContentNoElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentNoElectOptionsPreviewKt INSTANCE = new ComposableSingletons$CorporateActionDetailsMainScreenContentNoElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentNoElectOptionsPreviewKt();

    /* renamed from: lambda$-1651389844, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f598lambda$1651389844 = ComposableLambdaKt.composableLambdaInstance(-1651389844, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenContentNoElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentNoElectOptionsPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1651389844$lambda$0;
            lambda__1651389844$lambda$0 = ComposableSingletons$CorporateActionDetailsMainScreenContentNoElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentNoElectOptionsPreviewKt.lambda__1651389844$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1651389844$lambda$0;
        }
    });

    /* renamed from: getLambda$-1651389844$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19028getLambda$1651389844$app_playStoreRelease() {
        return f598lambda$1651389844;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1651389844$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@904L62:CorporateActionDetailsMainScreenContentNoElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentNoElectOptionsPreview.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1651389844, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenContentNoElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentNoElectOptionsPreviewKt.lambda$-1651389844.<anonymous> (CorporateActionDetailsMainScreenContentNoElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentNoElectOptionsPreview.kt:15)");
            }
            CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentNoElectOptionsPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
