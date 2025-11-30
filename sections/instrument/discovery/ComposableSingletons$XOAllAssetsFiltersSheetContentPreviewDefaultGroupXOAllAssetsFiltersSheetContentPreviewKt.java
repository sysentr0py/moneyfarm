package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: XOAllAssetsFiltersSheetContentPreviewDefaultGroupXOAllAssetsFiltersSheetContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$XOAllAssetsFiltersSheetContentPreviewDefaultGroupXOAllAssetsFiltersSheetContentPreviewKt {
    public static final ComposableSingletons$XOAllAssetsFiltersSheetContentPreviewDefaultGroupXOAllAssetsFiltersSheetContentPreviewKt INSTANCE = new ComposableSingletons$XOAllAssetsFiltersSheetContentPreviewDefaultGroupXOAllAssetsFiltersSheetContentPreviewKt();

    /* renamed from: lambda$-1981921038, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f617lambda$1981921038 = ComposableLambdaKt.composableLambdaInstance(-1981921038, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetContentPreviewDefaultGroupXOAllAssetsFiltersSheetContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1981921038$lambda$0;
            lambda__1981921038$lambda$0 = ComposableSingletons$XOAllAssetsFiltersSheetContentPreviewDefaultGroupXOAllAssetsFiltersSheetContentPreviewKt.lambda__1981921038$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1981921038$lambda$0;
        }
    });

    /* renamed from: getLambda$-1981921038$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19159getLambda$1981921038$app_playStoreRelease() {
        return f617lambda$1981921038;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1981921038$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@771L39:XOAllAssetsFiltersSheetContentPreviewDefaultGroupXOAllAssetsFiltersSheetContentPreview.kt#6i9sck");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1981921038, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetContentPreviewDefaultGroupXOAllAssetsFiltersSheetContentPreviewKt.lambda$-1981921038.<anonymous> (XOAllAssetsFiltersSheetContentPreviewDefaultGroupXOAllAssetsFiltersSheetContentPreview.kt:14)");
            }
            XOAllAssetsFiltersSheetKt.XOAllAssetsFiltersSheetContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
