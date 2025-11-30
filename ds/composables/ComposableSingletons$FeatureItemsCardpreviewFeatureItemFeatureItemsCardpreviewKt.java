package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FeatureItemsCardpreviewFeatureItemFeatureItemsCardpreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$FeatureItemsCardpreviewFeatureItemFeatureItemsCardpreviewKt {
    public static final ComposableSingletons$FeatureItemsCardpreviewFeatureItemFeatureItemsCardpreviewKt INSTANCE = new ComposableSingletons$FeatureItemsCardpreviewFeatureItemFeatureItemsCardpreviewKt();

    /* renamed from: lambda$-1647523398, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f193lambda$1647523398 = ComposableLambdaKt.composableLambdaInstance(-1647523398, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$FeatureItemsCardpreviewFeatureItemFeatureItemsCardpreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1647523398$lambda$0;
            lambda__1647523398$lambda$0 = ComposableSingletons$FeatureItemsCardpreviewFeatureItemFeatureItemsCardpreviewKt.lambda__1647523398$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1647523398$lambda$0;
        }
    });

    /* renamed from: getLambda$-1647523398$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11580getLambda$1647523398$designSystem_playStoreRelease() {
        return f193lambda$1647523398;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1647523398$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@670L26:FeatureItemsCardpreviewFeatureItemFeatureItemsCardpreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1647523398, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$FeatureItemsCardpreviewFeatureItemFeatureItemsCardpreviewKt.lambda$-1647523398.<anonymous> (FeatureItemsCardpreviewFeatureItemFeatureItemsCardpreview.kt:14)");
            }
            FeatureListItemKt.FeatureItemsCard_preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
