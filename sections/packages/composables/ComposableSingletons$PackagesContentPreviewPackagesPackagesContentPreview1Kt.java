package com.moneyfarm.sections.packages.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PackagesContentPreviewPackagesPackagesContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PackagesContentPreviewPackagesPackagesContentPreview1Kt {
    public static final ComposableSingletons$PackagesContentPreviewPackagesPackagesContentPreview1Kt INSTANCE = new ComposableSingletons$PackagesContentPreviewPackagesPackagesContentPreview1Kt();

    /* renamed from: lambda$-835956354, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f693lambda$835956354 = ComposableLambdaKt.composableLambdaInstance(-835956354, false, new Function2() { // from class: com.moneyfarm.sections.packages.composables.ComposableSingletons$PackagesContentPreviewPackagesPackagesContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__835956354$lambda$0;
            lambda__835956354$lambda$0 = ComposableSingletons$PackagesContentPreviewPackagesPackagesContentPreview1Kt.lambda__835956354$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__835956354$lambda$0;
        }
    });

    /* renamed from: getLambda$-835956354$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19972getLambda$835956354$app_playStoreRelease() {
        return f693lambda$835956354;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__835956354$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@684L24:PackagesContentPreviewPackagesPackagesContentPreview1.kt#zajh0g");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-835956354, i, -1, "com.moneyfarm.sections.packages.composables.ComposableSingletons$PackagesContentPreviewPackagesPackagesContentPreview1Kt.lambda$-835956354.<anonymous> (PackagesContentPreviewPackagesPackagesContentPreview1.kt:14)");
            }
            PackagesContentKt.PackagesContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
