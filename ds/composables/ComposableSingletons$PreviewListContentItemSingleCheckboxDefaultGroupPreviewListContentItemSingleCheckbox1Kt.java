package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox1Kt {
    public static final ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox1Kt INSTANCE = new ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox1Kt();

    /* renamed from: lambda$-1063318082, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f280lambda$1063318082 = ComposableLambdaKt.composableLambdaInstance(-1063318082, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1063318082$lambda$0;
            lambda__1063318082$lambda$0 = ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox1Kt.lambda__1063318082$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1063318082$lambda$0;
        }
    });

    /* renamed from: getLambda$-1063318082$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11738getLambda$1063318082$designSystem_playStoreRelease() {
        return f280lambda$1063318082;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1063318082$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@737L38:PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1063318082, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox1Kt.lambda$-1063318082.<anonymous> (PreviewListContentItemSingleCheckboxDefaultGroupPreviewListContentItemSingleCheckbox1.kt:14)");
            }
            ListContentItemKt.PreviewListContentItemSingleCheckbox(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
