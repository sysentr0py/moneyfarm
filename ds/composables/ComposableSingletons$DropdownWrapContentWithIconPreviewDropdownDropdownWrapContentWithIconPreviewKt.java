package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DropdownWrapContentWithIconPreviewDropdownDropdownWrapContentWithIconPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$DropdownWrapContentWithIconPreviewDropdownDropdownWrapContentWithIconPreviewKt {
    public static final ComposableSingletons$DropdownWrapContentWithIconPreviewDropdownDropdownWrapContentWithIconPreviewKt INSTANCE = new ComposableSingletons$DropdownWrapContentWithIconPreviewDropdownDropdownWrapContentWithIconPreviewKt();

    /* renamed from: lambda$-167028732, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f178lambda$167028732 = ComposableLambdaKt.composableLambdaInstance(-167028732, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DropdownWrapContentWithIconPreviewDropdownDropdownWrapContentWithIconPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__167028732$lambda$0;
            lambda__167028732$lambda$0 = ComposableSingletons$DropdownWrapContentWithIconPreviewDropdownDropdownWrapContentWithIconPreviewKt.lambda__167028732$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__167028732$lambda$0;
        }
    });

    /* renamed from: getLambda$-167028732$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11555getLambda$167028732$designSystem_playStoreRelease() {
        return f178lambda$167028732;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__167028732$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@713L36:DropdownWrapContentWithIconPreviewDropdownDropdownWrapContentWithIconPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-167028732, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$DropdownWrapContentWithIconPreviewDropdownDropdownWrapContentWithIconPreviewKt.lambda$-167028732.<anonymous> (DropdownWrapContentWithIconPreviewDropdownDropdownWrapContentWithIconPreview.kt:14)");
            }
            DropdownKt.DropdownWrapContentWithIconPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
