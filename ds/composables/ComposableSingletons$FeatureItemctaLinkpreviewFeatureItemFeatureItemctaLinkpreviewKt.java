package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FeatureItemctaLinkpreviewFeatureItemFeatureItemctaLinkpreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$FeatureItemctaLinkpreviewFeatureItemFeatureItemctaLinkpreviewKt {
    public static final ComposableSingletons$FeatureItemctaLinkpreviewFeatureItemFeatureItemctaLinkpreviewKt INSTANCE = new ComposableSingletons$FeatureItemctaLinkpreviewFeatureItemFeatureItemctaLinkpreviewKt();

    /* renamed from: lambda$-2057624618, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f191lambda$2057624618 = ComposableLambdaKt.composableLambdaInstance(-2057624618, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$FeatureItemctaLinkpreviewFeatureItemFeatureItemctaLinkpreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2057624618$lambda$0;
            lambda__2057624618$lambda$0 = ComposableSingletons$FeatureItemctaLinkpreviewFeatureItemFeatureItemctaLinkpreviewKt.lambda__2057624618$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2057624618$lambda$0;
        }
    });

    /* renamed from: getLambda$-2057624618$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11578getLambda$2057624618$designSystem_playStoreRelease() {
        return f191lambda$2057624618;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2057624618$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@683L29:FeatureItemctaLinkpreviewFeatureItemFeatureItemctaLinkpreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2057624618, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$FeatureItemctaLinkpreviewFeatureItemFeatureItemctaLinkpreviewKt.lambda$-2057624618.<anonymous> (FeatureItemctaLinkpreviewFeatureItemFeatureItemctaLinkpreview.kt:14)");
            }
            FeatureListItemKt.FeatureItem_ctaLink_preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
