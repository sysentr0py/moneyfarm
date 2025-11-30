package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaProviderPicker.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaProviderPickerKt {
    public static final ComposableSingletons$TransferIsaProviderPickerKt INSTANCE = new ComposableSingletons$TransferIsaProviderPickerKt();

    /* renamed from: lambda$-1781190999, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f832lambda$1781190999 = ComposableLambdaKt.composableLambdaInstance(-1781190999, false, new Function3() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1781190999$lambda$0;
            lambda__1781190999$lambda$0 = ComposableSingletons$TransferIsaProviderPickerKt.lambda__1781190999$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1781190999$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$999800567 = ComposableLambdaKt.composableLambdaInstance(999800567, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_999800567$lambda$5;
            lambda_999800567$lambda$5 = ComposableSingletons$TransferIsaProviderPickerKt.lambda_999800567$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_999800567$lambda$5;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1893426107 = ComposableLambdaKt.composableLambdaInstance(1893426107, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1893426107$lambda$6;
            lambda_1893426107$lambda$6 = ComposableSingletons$TransferIsaProviderPickerKt.lambda_1893426107$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1893426107$lambda$6;
        }
    });

    /* renamed from: getLambda$-1781190999$app_playStoreRelease, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m20990getLambda$1781190999$app_playStoreRelease() {
        return f832lambda$1781190999;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1893426107$app_playStoreRelease() {
        return lambda$1893426107;
    }

    public final Function2<Composer, Integer, Unit> getLambda$999800567$app_playStoreRelease() {
        return lambda$999800567;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1781190999$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C110@4480L8:TransferIsaProviderPicker.kt#m1fsll");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1781190999, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerKt.lambda$-1781190999.<anonymous> (TransferIsaProviderPicker.kt:110)");
            }
            TransferIsaProviderPickerKt.Loader(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1893426107$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C193@6831L272:TransferIsaProviderPicker.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1893426107, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerKt.lambda$1893426107.<anonymous> (TransferIsaProviderPicker.kt:193)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$999800567, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_999800567$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C197@7036L2,198@7077L2,194@6853L240:TransferIsaProviderPicker.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(999800567, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerKt.lambda$999800567.<anonymous> (TransferIsaProviderPicker.kt:194)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            TransferIsaProviderPickerUiState transferIsaProviderPickerContent = TransferIsaProviderPickerKt.transferIsaProviderPickerContent();
            ComposerKt.sourceInformationMarkerStart(composer, -1264323111, "CC(remember):TransferIsaProviderPicker.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_999800567$lambda$5$lambda$2$lambda$1;
                        lambda_999800567$lambda$5$lambda$2$lambda$1 = ComposableSingletons$TransferIsaProviderPickerKt.lambda_999800567$lambda$5$lambda$2$lambda$1((String) obj);
                        return lambda_999800567$lambda$5$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1264321799, "CC(remember):TransferIsaProviderPicker.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_999800567$lambda$5$lambda$4$lambda$3;
                        lambda_999800567$lambda$5$lambda$4$lambda$3 = ComposableSingletons$TransferIsaProviderPickerKt.lambda_999800567$lambda$5$lambda$4$lambda$3((ProviderEntity) obj);
                        return lambda_999800567$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TransferIsaProviderPickerKt.TransferIsaProviderPicker(transferIsaProviderPickerContent, function1, (Function1) rememberedValue2, m1221padding3ABfNKs, composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_999800567$lambda$5$lambda$2$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_999800567$lambda$5$lambda$4$lambda$3(ProviderEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
