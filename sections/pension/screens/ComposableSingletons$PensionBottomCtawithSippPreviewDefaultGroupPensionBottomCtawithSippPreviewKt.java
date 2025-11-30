package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionBottomCtawithSippPreviewDefaultGroupPensionBottomCtawithSippPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionBottomCtawithSippPreviewDefaultGroupPensionBottomCtawithSippPreviewKt {
    public static final ComposableSingletons$PensionBottomCtawithSippPreviewDefaultGroupPensionBottomCtawithSippPreviewKt INSTANCE = new ComposableSingletons$PensionBottomCtawithSippPreviewDefaultGroupPensionBottomCtawithSippPreviewKt();

    /* renamed from: lambda$-1383916700, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f703lambda$1383916700 = ComposableLambdaKt.composableLambdaInstance(-1383916700, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionBottomCtawithSippPreviewDefaultGroupPensionBottomCtawithSippPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1383916700$lambda$0;
            lambda__1383916700$lambda$0 = ComposableSingletons$PensionBottomCtawithSippPreviewDefaultGroupPensionBottomCtawithSippPreviewKt.lambda__1383916700$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1383916700$lambda$0;
        }
    });

    /* renamed from: getLambda$-1383916700$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20064getLambda$1383916700$app_playStoreRelease() {
        return f703lambda$1383916700;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1383916700$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@737L35:PensionBottomCtawithSippPreviewDefaultGroupPensionBottomCtawithSippPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1383916700, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionBottomCtawithSippPreviewDefaultGroupPensionBottomCtawithSippPreviewKt.lambda$-1383916700.<anonymous> (PensionBottomCtawithSippPreviewDefaultGroupPensionBottomCtawithSippPreview.kt:14)");
            }
            PensionComponentsKt.PensionBottomCta_withSipp_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
