package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ColoredSpacePreviewColoredAreaColoredSpacePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ColoredSpacePreviewColoredAreaColoredSpacePreviewKt {
    public static final ComposableSingletons$ColoredSpacePreviewColoredAreaColoredSpacePreviewKt INSTANCE = new ComposableSingletons$ColoredSpacePreviewColoredAreaColoredSpacePreviewKt();

    /* renamed from: lambda$-2044503314, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f166lambda$2044503314 = ComposableLambdaKt.composableLambdaInstance(-2044503314, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ColoredSpacePreviewColoredAreaColoredSpacePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2044503314$lambda$0;
            lambda__2044503314$lambda$0 = ComposableSingletons$ColoredSpacePreviewColoredAreaColoredSpacePreviewKt.lambda__2044503314$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2044503314$lambda$0;
        }
    });

    /* renamed from: getLambda$-2044503314$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11533getLambda$2044503314$designSystem_playStoreRelease() {
        return f166lambda$2044503314;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2044503314$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@647L21:ColoredSpacePreviewColoredAreaColoredSpacePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2044503314, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ColoredSpacePreviewColoredAreaColoredSpacePreviewKt.lambda$-2044503314.<anonymous> (ColoredSpacePreviewColoredAreaColoredSpacePreview.kt:14)");
            }
            ColoredAreaKt.ColoredSpacePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
