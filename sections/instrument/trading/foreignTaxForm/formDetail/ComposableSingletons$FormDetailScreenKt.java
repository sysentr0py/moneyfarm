package com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormDetailScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FormDetailScreenKt {
    public static final ComposableSingletons$FormDetailScreenKt INSTANCE = new ComposableSingletons$FormDetailScreenKt();

    /* renamed from: lambda$-448984177, reason: not valid java name */
    private static Function3<AnimatedVisibilityScope, Composer, Integer, Unit> f656lambda$448984177 = ComposableLambdaKt.composableLambdaInstance(-448984177, false, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.ComposableSingletons$FormDetailScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__448984177$lambda$0;
            lambda__448984177$lambda$0 = ComposableSingletons$FormDetailScreenKt.lambda__448984177$lambda$0((AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__448984177$lambda$0;
        }
    });

    /* renamed from: getLambda$-448984177$app_playStoreRelease, reason: not valid java name */
    public final Function3<AnimatedVisibilityScope, Composer, Integer, Unit> m19555getLambda$448984177$app_playStoreRelease() {
        return f656lambda$448984177;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__448984177$lambda$0(AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C123@6029L102:FormDetailScreen.kt#emzlzl");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-448984177, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.ComposableSingletons$FormDetailScreenKt.lambda$-448984177.<anonymous> (FormDetailScreen.kt:123)");
        }
        ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM()), 0L, Dp.m8848constructorimpl(2), 0L, 0, composer, 384, 26);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
