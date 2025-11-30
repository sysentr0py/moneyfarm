package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TabBarPreviewThreeItemsTabBarTabBarPreviewThreeItems.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TabBarPreviewThreeItemsTabBarTabBarPreviewThreeItemsKt {
    public static final ComposableSingletons$TabBarPreviewThreeItemsTabBarTabBarPreviewThreeItemsKt INSTANCE = new ComposableSingletons$TabBarPreviewThreeItemsTabBarTabBarPreviewThreeItemsKt();
    private static Function2<Composer, Integer, Unit> lambda$692832740 = ComposableLambdaKt.composableLambdaInstance(692832740, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TabBarPreviewThreeItemsTabBarTabBarPreviewThreeItemsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_692832740$lambda$0;
            lambda_692832740$lambda$0 = ComposableSingletons$TabBarPreviewThreeItemsTabBarTabBarPreviewThreeItemsKt.lambda_692832740$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_692832740$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$692832740$designSystem_playStoreRelease() {
        return lambda$692832740;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_692832740$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@652L25:TabBarPreviewThreeItemsTabBarTabBarPreviewThreeItems.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(692832740, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TabBarPreviewThreeItemsTabBarTabBarPreviewThreeItemsKt.lambda$692832740.<anonymous> (TabBarPreviewThreeItemsTabBarTabBarPreviewThreeItems.kt:14)");
            }
            TabBarKt.TabBarPreviewThreeItems(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
