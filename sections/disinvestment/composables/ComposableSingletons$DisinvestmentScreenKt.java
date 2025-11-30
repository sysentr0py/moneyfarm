package com.moneyfarm.sections.disinvestment.composables;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavBackStackEntry;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.sections.disinvestment.copies.DisinvestmentCopies;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DisinvestmentScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DisinvestmentScreenKt {
    public static final ComposableSingletons$DisinvestmentScreenKt INSTANCE = new ComposableSingletons$DisinvestmentScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$251447566 = ComposableLambdaKt.composableLambdaInstance(251447566, false, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_251447566$lambda$0;
            lambda_251447566$lambda$0 = ComposableSingletons$DisinvestmentScreenKt.lambda_251447566$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_251447566$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1833957683 = ComposableLambdaKt.composableLambdaInstance(1833957683, false, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1833957683$lambda$1;
            lambda_1833957683$lambda$1 = ComposableSingletons$DisinvestmentScreenKt.lambda_1833957683$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1833957683$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1318758986 = ComposableLambdaKt.composableLambdaInstance(1318758986, false, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1318758986$lambda$2;
            lambda_1318758986$lambda$2 = ComposableSingletons$DisinvestmentScreenKt.lambda_1318758986$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1318758986$lambda$2;
        }
    });

    /* renamed from: lambda$-49480675, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f514lambda$49480675 = ComposableLambdaKt.composableLambdaInstance(-49480675, false, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__49480675$lambda$3;
            lambda__49480675$lambda$3 = ComposableSingletons$DisinvestmentScreenKt.lambda__49480675$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__49480675$lambda$3;
        }
    });

    /* renamed from: lambda$-1236767903, reason: not valid java name */
    private static Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> f513lambda$1236767903 = ComposableLambdaKt.composableLambdaInstance(-1236767903, false, new Function4() { // from class: com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            Unit lambda__1236767903$lambda$4;
            lambda__1236767903$lambda$4 = ComposableSingletons$DisinvestmentScreenKt.lambda__1236767903$lambda$4((AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            return lambda__1236767903$lambda$4;
        }
    });

    /* renamed from: getLambda$-1236767903$app_playStoreRelease, reason: not valid java name */
    public final Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> m18734getLambda$1236767903$app_playStoreRelease() {
        return f513lambda$1236767903;
    }

    /* renamed from: getLambda$-49480675$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18735getLambda$49480675$app_playStoreRelease() {
        return f514lambda$49480675;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1318758986$app_playStoreRelease() {
        return lambda$1318758986;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1833957683$app_playStoreRelease() {
        return lambda$1833957683;
    }

    public final Function2<Composer, Integer, Unit> getLambda$251447566$app_playStoreRelease() {
        return lambda$251447566;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_251447566$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C79@3554L38:DisinvestmentScreen.kt#vmrg1q");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(251447566, i, -1, "com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt.lambda$251447566.<anonymous> (DisinvestmentScreen.kt:79)");
            }
            TextKt.m2626Text4IGK_g(DisinvestmentCopies.INSTANCE.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1833957683$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C87@4013L26:DisinvestmentScreen.kt#vmrg1q");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1833957683, i, -1, "com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt.lambda$1833957683.<anonymous> (DisinvestmentScreen.kt:87)");
            }
            NavBackButtonKt.NavBackButtonDefaultIcon(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1318758986$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C92@4314L27:DisinvestmentScreen.kt#vmrg1q");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1318758986, i, -1, "com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt.lambda$1318758986.<anonymous> (DisinvestmentScreen.kt:92)");
            }
            NavBackButtonKt.NavCloseButtonDefaultIcon(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__49480675$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C99@4606L97:DisinvestmentScreen.kt#vmrg1q");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-49480675, i, -1, "com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt.lambda$-49480675.<anonymous> (DisinvestmentScreen.kt:99)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("customer-support"), DisinvestmentCopies.INSTANCE.getContactUsTitle(), null, 0L, false, 0, composer, HugeIcons.$stable, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1236767903$lambda$4(AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):DisinvestmentScreen.kt#vmrg1q");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1236767903, i, -1, "com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentScreenKt.lambda$-1236767903.<anonymous> (DisinvestmentScreen.kt:129)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
