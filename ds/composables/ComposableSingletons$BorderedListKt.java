package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.BorderedListData;
import com.moneyfarm.ds.theme.Dimens;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BorderedList.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$BorderedListKt {
    public static final ComposableSingletons$BorderedListKt INSTANCE = new ComposableSingletons$BorderedListKt();

    /* renamed from: lambda$-978113562, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f144lambda$978113562 = ComposableLambdaKt.composableLambdaInstance(-978113562, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BorderedListKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__978113562$lambda$2;
            lambda__978113562$lambda$2 = ComposableSingletons$BorderedListKt.lambda__978113562$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__978113562$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$571532970 = ComposableLambdaKt.composableLambdaInstance(571532970, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BorderedListKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_571532970$lambda$3;
            lambda_571532970$lambda$3 = ComposableSingletons$BorderedListKt.lambda_571532970$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_571532970$lambda$3;
        }
    });

    /* renamed from: getLambda$-978113562$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11494getLambda$978113562$designSystem_playStoreRelease() {
        return f144lambda$978113562;
    }

    public final Function2<Composer, Integer, Unit> getLambda$571532970$designSystem_playStoreRelease() {
        return lambda$571532970;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_571532970$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C335@12860L220:BorderedList.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(571532970, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BorderedListKt.lambda$571532970.<anonymous> (BorderedList.kt:335)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f144lambda$978113562, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__978113562$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C341@13067L3,336@12882L188:BorderedList.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-978113562, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BorderedListKt.lambda$-978113562.<anonymous> (BorderedList.kt:336)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            List<BorderedListData> previewData = BorderedListKt.previewData();
            ComposerKt.sourceInformationMarkerStart(composer, 630711113, "CC(remember):BorderedList.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BorderedListKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__978113562$lambda$2$lambda$1$lambda$0;
                        lambda__978113562$lambda$2$lambda$1$lambda$0 = ComposableSingletons$BorderedListKt.lambda__978113562$lambda$2$lambda$1$lambda$0((BorderedListData.Item) obj);
                        return lambda__978113562$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BorderedListKt.BorderedList(previewData, m1221padding3ABfNKs, false, (Function1) rememberedValue, composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__978113562$lambda$2$lambda$1$lambda$0(BorderedListData.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
