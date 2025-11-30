package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FeatureItemctaButtonpreviewFeatureItemFeatureItemctaButtonpreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$FeatureItemctaButtonpreviewFeatureItemFeatureItemctaButtonpreviewKt {
    public static final ComposableSingletons$FeatureItemctaButtonpreviewFeatureItemFeatureItemctaButtonpreviewKt INSTANCE = new ComposableSingletons$FeatureItemctaButtonpreviewFeatureItemFeatureItemctaButtonpreviewKt();

    /* renamed from: lambda$-1709716170, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f190lambda$1709716170 = ComposableLambdaKt.composableLambdaInstance(-1709716170, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$FeatureItemctaButtonpreviewFeatureItemFeatureItemctaButtonpreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1709716170$lambda$0;
            lambda__1709716170$lambda$0 = ComposableSingletons$FeatureItemctaButtonpreviewFeatureItemFeatureItemctaButtonpreviewKt.lambda__1709716170$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1709716170$lambda$0;
        }
    });

    /* renamed from: getLambda$-1709716170$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11577getLambda$1709716170$designSystem_playStoreRelease() {
        return f190lambda$1709716170;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1709716170$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@693L31:FeatureItemctaButtonpreviewFeatureItemFeatureItemctaButtonpreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1709716170, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$FeatureItemctaButtonpreviewFeatureItemFeatureItemctaButtonpreviewKt.lambda$-1709716170.<anonymous> (FeatureItemctaButtonpreviewFeatureItemFeatureItemctaButtonpreview.kt:14)");
            }
            FeatureListItemKt.FeatureItem_ctaButton_preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
