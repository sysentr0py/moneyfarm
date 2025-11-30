package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionBottomCtawithoutSippPreviewDefaultGroupPensionBottomCtawithoutSippPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionBottomCtawithoutSippPreviewDefaultGroupPensionBottomCtawithoutSippPreviewKt {
    public static final ComposableSingletons$PensionBottomCtawithoutSippPreviewDefaultGroupPensionBottomCtawithoutSippPreviewKt INSTANCE = new ComposableSingletons$PensionBottomCtawithoutSippPreviewDefaultGroupPensionBottomCtawithoutSippPreviewKt();

    /* renamed from: lambda$-1582332892, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f704lambda$1582332892 = ComposableLambdaKt.composableLambdaInstance(-1582332892, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionBottomCtawithoutSippPreviewDefaultGroupPensionBottomCtawithoutSippPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1582332892$lambda$0;
            lambda__1582332892$lambda$0 = ComposableSingletons$PensionBottomCtawithoutSippPreviewDefaultGroupPensionBottomCtawithoutSippPreviewKt.lambda__1582332892$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1582332892$lambda$0;
        }
    });

    /* renamed from: getLambda$-1582332892$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20065getLambda$1582332892$app_playStoreRelease() {
        return f704lambda$1582332892;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1582332892$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@752L38:PensionBottomCtawithoutSippPreviewDefaultGroupPensionBottomCtawithoutSippPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1582332892, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionBottomCtawithoutSippPreviewDefaultGroupPensionBottomCtawithoutSippPreviewKt.lambda$-1582332892.<anonymous> (PensionBottomCtawithoutSippPreviewDefaultGroupPensionBottomCtawithoutSippPreview.kt:14)");
            }
            PensionComponentsKt.PensionBottomCta_withoutSipp_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
