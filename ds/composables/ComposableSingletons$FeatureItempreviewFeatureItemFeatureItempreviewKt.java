package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FeatureItempreviewFeatureItemFeatureItempreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$FeatureItempreviewFeatureItemFeatureItempreviewKt {
    public static final ComposableSingletons$FeatureItempreviewFeatureItemFeatureItempreviewKt INSTANCE = new ComposableSingletons$FeatureItempreviewFeatureItemFeatureItempreviewKt();

    /* renamed from: lambda$-628976754, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f192lambda$628976754 = ComposableLambdaKt.composableLambdaInstance(-628976754, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$FeatureItempreviewFeatureItemFeatureItempreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__628976754$lambda$0;
            lambda__628976754$lambda$0 = ComposableSingletons$FeatureItempreviewFeatureItemFeatureItempreviewKt.lambda__628976754$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__628976754$lambda$0;
        }
    });

    /* renamed from: getLambda$-628976754$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11579getLambda$628976754$designSystem_playStoreRelease() {
        return f192lambda$628976754;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__628976754$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@645L21:FeatureItempreviewFeatureItemFeatureItempreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-628976754, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$FeatureItempreviewFeatureItemFeatureItempreviewKt.lambda$-628976754.<anonymous> (FeatureItempreviewFeatureItemFeatureItempreview.kt:14)");
            }
            FeatureListItemKt.FeatureItem_preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
