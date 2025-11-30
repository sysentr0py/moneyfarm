package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SimpleCardWithHeaderAndLinkPreviewDefaultGroupSimpleCardWithHeaderAndLinkPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$SimpleCardWithHeaderAndLinkPreviewDefaultGroupSimpleCardWithHeaderAndLinkPreviewKt {
    public static final ComposableSingletons$SimpleCardWithHeaderAndLinkPreviewDefaultGroupSimpleCardWithHeaderAndLinkPreviewKt INSTANCE = new ComposableSingletons$SimpleCardWithHeaderAndLinkPreviewDefaultGroupSimpleCardWithHeaderAndLinkPreviewKt();

    /* renamed from: lambda$-1343681933, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f869lambda$1343681933 = ComposableLambdaKt.composableLambdaInstance(-1343681933, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$SimpleCardWithHeaderAndLinkPreviewDefaultGroupSimpleCardWithHeaderAndLinkPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1343681933$lambda$0;
            lambda__1343681933$lambda$0 = ComposableSingletons$SimpleCardWithHeaderAndLinkPreviewDefaultGroupSimpleCardWithHeaderAndLinkPreviewKt.lambda__1343681933$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1343681933$lambda$0;
        }
    });

    /* renamed from: getLambda$-1343681933$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21319getLambda$1343681933$app_playStoreRelease() {
        return f869lambda$1343681933;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1343681933$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@718L36:SimpleCardWithHeaderAndLinkPreviewDefaultGroupSimpleCardWithHeaderAndLinkPreview.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1343681933, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$SimpleCardWithHeaderAndLinkPreviewDefaultGroupSimpleCardWithHeaderAndLinkPreviewKt.lambda$-1343681933.<anonymous> (SimpleCardWithHeaderAndLinkPreviewDefaultGroupSimpleCardWithHeaderAndLinkPreview.kt:14)");
            }
            SimpleCardWithHeaderKt.SimpleCardWithHeaderAndLinkPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
