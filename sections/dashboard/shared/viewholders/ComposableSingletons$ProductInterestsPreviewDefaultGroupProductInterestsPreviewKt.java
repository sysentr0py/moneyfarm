package com.moneyfarm.sections.dashboard.shared.viewholders;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ProductInterestsPreviewDefaultGroupProductInterestsPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ProductInterestsPreviewDefaultGroupProductInterestsPreviewKt {
    public static final ComposableSingletons$ProductInterestsPreviewDefaultGroupProductInterestsPreviewKt INSTANCE = new ComposableSingletons$ProductInterestsPreviewDefaultGroupProductInterestsPreviewKt();

    /* renamed from: lambda$-450297080, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f508lambda$450297080 = ComposableLambdaKt.composableLambdaInstance(-450297080, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ProductInterestsPreviewDefaultGroupProductInterestsPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__450297080$lambda$0;
            lambda__450297080$lambda$0 = ComposableSingletons$ProductInterestsPreviewDefaultGroupProductInterestsPreviewKt.lambda__450297080$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__450297080$lambda$0;
        }
    });

    /* renamed from: getLambda$-450297080$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18605getLambda$450297080$app_playStoreRelease() {
        return f508lambda$450297080;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__450297080$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@717L25:ProductInterestsPreviewDefaultGroupProductInterestsPreview.kt#52jspe");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-450297080, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ProductInterestsPreviewDefaultGroupProductInterestsPreviewKt.lambda$-450297080.<anonymous> (ProductInterestsPreviewDefaultGroupProductInterestsPreview.kt:14)");
            }
            ViewHolderProductInterestsKt.ProductInterestsPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
