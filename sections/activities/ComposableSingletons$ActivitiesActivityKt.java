package com.moneyfarm.sections.activities;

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
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: ActivitiesActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ActivitiesActivityKt {
    public static final ComposableSingletons$ActivitiesActivityKt INSTANCE = new ComposableSingletons$ActivitiesActivityKt();
    private static Function2<Composer, Integer, Unit> lambda$1099465292 = ComposableLambdaKt.composableLambdaInstance(1099465292, false, new Function2() { // from class: com.moneyfarm.sections.activities.ComposableSingletons$ActivitiesActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1099465292$lambda$0;
            lambda_1099465292$lambda$0 = ComposableSingletons$ActivitiesActivityKt.lambda_1099465292$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1099465292$lambda$0;
        }
    });

    /* renamed from: lambda$-1699804500, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f467lambda$1699804500 = ComposableLambdaKt.composableLambdaInstance(-1699804500, false, new Function2() { // from class: com.moneyfarm.sections.activities.ComposableSingletons$ActivitiesActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1699804500$lambda$1;
            lambda__1699804500$lambda$1 = ComposableSingletons$ActivitiesActivityKt.lambda__1699804500$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1699804500$lambda$1;
        }
    });

    /* renamed from: getLambda$-1699804500$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18164getLambda$1699804500$app_playStoreRelease() {
        return f467lambda$1699804500;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1099465292$app_playStoreRelease() {
        return lambda$1099465292;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1099465292$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C369@14938L58:ActivitiesActivity.kt#lnq2o8");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1099465292, i, -1, "com.moneyfarm.sections.activities.ComposableSingletons$ActivitiesActivityKt.lambda$1099465292.<anonymous> (ActivitiesActivity.kt:369)");
            }
            TextKt.m2626Text4IGK_g(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12958getActivityListFilterTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1699804500$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C376@15438L27:ActivitiesActivity.kt#lnq2o8");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1699804500, i, -1, "com.moneyfarm.sections.activities.ComposableSingletons$ActivitiesActivityKt.lambda$-1699804500.<anonymous> (ActivitiesActivity.kt:376)");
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
}
