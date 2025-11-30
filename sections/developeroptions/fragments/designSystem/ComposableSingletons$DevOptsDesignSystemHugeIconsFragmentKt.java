package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIconsTypeface;
import com.moneyfarm.ds.composables.IconFontBrowserScreenKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DevOptsDesignSystemHugeIconsFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DevOptsDesignSystemHugeIconsFragmentKt {
    public static final ComposableSingletons$DevOptsDesignSystemHugeIconsFragmentKt INSTANCE = new ComposableSingletons$DevOptsDesignSystemHugeIconsFragmentKt();
    private static Function2<Composer, Integer, Unit> lambda$925847876 = ComposableLambdaKt.composableLambdaInstance(925847876, false, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.ComposableSingletons$DevOptsDesignSystemHugeIconsFragmentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_925847876$lambda$0;
            lambda_925847876$lambda$0 = ComposableSingletons$DevOptsDesignSystemHugeIconsFragmentKt.lambda_925847876$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_925847876$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2139190080 = ComposableLambdaKt.composableLambdaInstance(2139190080, false, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.ComposableSingletons$DevOptsDesignSystemHugeIconsFragmentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2139190080$lambda$1;
            lambda_2139190080$lambda$1 = ComposableSingletons$DevOptsDesignSystemHugeIconsFragmentKt.lambda_2139190080$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2139190080$lambda$1;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2139190080$app_playStoreRelease() {
        return lambda$2139190080;
    }

    public final Function2<Composer, Integer, Unit> getLambda$925847876$app_playStoreRelease() {
        return lambda$925847876;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2139190080$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C27@1180L143:DevOptsDesignSystemHugeIconsFragment.kt#gtztbd");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2139190080, i, -1, "com.moneyfarm.sections.developeroptions.fragments.designSystem.ComposableSingletons$DevOptsDesignSystemHugeIconsFragmentKt.lambda$2139190080.<anonymous> (DevOptsDesignSystemHugeIconsFragment.kt:27)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, lambda$925847876, composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_925847876$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C28@1296L11,28@1213L96:DevOptsDesignSystemHugeIconsFragment.kt#gtztbd");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(925847876, i, -1, "com.moneyfarm.sections.developeroptions.fragments.designSystem.ComposableSingletons$DevOptsDesignSystemHugeIconsFragmentKt.lambda$925847876.<anonymous> (DevOptsDesignSystemHugeIconsFragment.kt:28)");
            }
            IconFontBrowserScreenKt.IconFontBrowserScreen(HugeIconsTypeface.INSTANCE, WindowInsetsPaddingKt.consumeWindowInsets(Modifier.INSTANCE, WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composer, 6)), composer, HugeIconsTypeface.$stable, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
