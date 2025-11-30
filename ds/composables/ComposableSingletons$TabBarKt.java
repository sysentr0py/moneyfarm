package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: TabBar.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TabBarKt {
    public static final ComposableSingletons$TabBarKt INSTANCE = new ComposableSingletons$TabBarKt();

    /* renamed from: lambda$-139344972, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f361lambda$139344972 = ComposableLambdaKt.composableLambdaInstance(-139344972, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TabBarKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__139344972$lambda$2;
            lambda__139344972$lambda$2 = ComposableSingletons$TabBarKt.lambda__139344972$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__139344972$lambda$2;
        }
    });

    /* renamed from: lambda$-1700549342, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f362lambda$1700549342 = ComposableLambdaKt.composableLambdaInstance(-1700549342, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TabBarKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1700549342$lambda$5;
            lambda__1700549342$lambda$5 = ComposableSingletons$TabBarKt.lambda__1700549342$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1700549342$lambda$5;
        }
    });

    /* renamed from: getLambda$-139344972$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11886getLambda$139344972$designSystem_playStoreRelease() {
        return f361lambda$139344972;
    }

    /* renamed from: getLambda$-1700549342$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11887getLambda$1700549342$designSystem_playStoreRelease() {
        return f362lambda$1700549342;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__139344972$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C125@4940L3,121@4750L193:TabBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-139344972, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TabBarKt.lambda$-139344972.<anonymous> (TabBar.kt:121)");
            }
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Find, Check & Transfer", "Transfer only"});
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -766525641, "CC(remember):TabBar.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TabBarKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__139344972$lambda$2$lambda$1$lambda$0;
                        lambda__139344972$lambda$2$lambda$1$lambda$0 = ComposableSingletons$TabBarKt.lambda__139344972$lambda$2$lambda$1$lambda$0(((Integer) obj).intValue());
                        return lambda__139344972$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TabBarKt.TabBar(listOf, m1222paddingVpY3zN4, 0, (Function1) rememberedValue, composer, 3126, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__139344972$lambda$2$lambda$1$lambda$0(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1700549342$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C140@5317L3,135@5118L202:TabBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1700549342, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TabBarKt.lambda$-1700549342.<anonymous> (TabBar.kt:135)");
            }
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Tab1", "Tab2", "Tab3"});
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -2140338619, "CC(remember):TabBar.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TabBarKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1700549342$lambda$5$lambda$4$lambda$3;
                        lambda__1700549342$lambda$5$lambda$4$lambda$3 = ComposableSingletons$TabBarKt.lambda__1700549342$lambda$5$lambda$4$lambda$3(((Integer) obj).intValue());
                        return lambda__1700549342$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TabBarKt.TabBar(listOf, m1222paddingVpY3zN4, 1, (Function1) rememberedValue, composer, 3510, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1700549342$lambda$5$lambda$4$lambda$3(int i) {
        return Unit.INSTANCE;
    }
}
