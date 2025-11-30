package com.moneyfarm.sections.productintrov3.sippv2;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ProductIntroScreenPreviewDefaultGroupProductIntroScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ProductIntroScreenPreviewDefaultGroupProductIntroScreenPreviewKt {
    public static final ComposableSingletons$ProductIntroScreenPreviewDefaultGroupProductIntroScreenPreviewKt INSTANCE = new ComposableSingletons$ProductIntroScreenPreviewDefaultGroupProductIntroScreenPreviewKt();

    /* renamed from: lambda$-1532017595, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f758lambda$1532017595 = ComposableLambdaKt.composableLambdaInstance(-1532017595, false, new Function2() { // from class: com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$ProductIntroScreenPreviewDefaultGroupProductIntroScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1532017595$lambda$0;
            lambda__1532017595$lambda$0 = ComposableSingletons$ProductIntroScreenPreviewDefaultGroupProductIntroScreenPreviewKt.lambda__1532017595$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1532017595$lambda$0;
        }
    });

    /* renamed from: getLambda$-1532017595$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20599getLambda$1532017595$app_playStoreRelease() {
        return f758lambda$1532017595;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1532017595$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@742L28:ProductIntroScreenPreviewDefaultGroupProductIntroScreenPreview.kt#3t9w6j");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1532017595, i, -1, "com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$ProductIntroScreenPreviewDefaultGroupProductIntroScreenPreviewKt.lambda$-1532017595.<anonymous> (ProductIntroScreenPreviewDefaultGroupProductIntroScreenPreview.kt:15)");
            }
            SippV2IntroScreenKt.ProductIntroScreen_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
