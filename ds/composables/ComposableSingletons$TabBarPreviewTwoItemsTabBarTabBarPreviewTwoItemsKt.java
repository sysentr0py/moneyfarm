package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TabBarPreviewTwoItemsTabBarTabBarPreviewTwoItems.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TabBarPreviewTwoItemsTabBarTabBarPreviewTwoItemsKt {
    public static final ComposableSingletons$TabBarPreviewTwoItemsTabBarTabBarPreviewTwoItemsKt INSTANCE = new ComposableSingletons$TabBarPreviewTwoItemsTabBarTabBarPreviewTwoItemsKt();

    /* renamed from: lambda$-265425180, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f363lambda$265425180 = ComposableLambdaKt.composableLambdaInstance(-265425180, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TabBarPreviewTwoItemsTabBarTabBarPreviewTwoItemsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__265425180$lambda$0;
            lambda__265425180$lambda$0 = ComposableSingletons$TabBarPreviewTwoItemsTabBarTabBarPreviewTwoItemsKt.lambda__265425180$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__265425180$lambda$0;
        }
    });

    /* renamed from: getLambda$-265425180$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11889getLambda$265425180$designSystem_playStoreRelease() {
        return f363lambda$265425180;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__265425180$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@642L23:TabBarPreviewTwoItemsTabBarTabBarPreviewTwoItems.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-265425180, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TabBarPreviewTwoItemsTabBarTabBarPreviewTwoItemsKt.lambda$-265425180.<anonymous> (TabBarPreviewTwoItemsTabBarTabBarPreviewTwoItems.kt:14)");
            }
            TabBarKt.TabBarPreviewTwoItems(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
