package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOSafeguardUnsureBottomSheet.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOSafeguardUnsureBottomSheetKt {
    public static final ComposableSingletons$TOSafeguardUnsureBottomSheetKt INSTANCE = new ComposableSingletons$TOSafeguardUnsureBottomSheetKt();

    /* renamed from: lambda$-718032977, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f724lambda$718032977 = ComposableLambdaKt.composableLambdaInstance(-718032977, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSafeguardUnsureBottomSheetKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__718032977$lambda$4;
            lambda__718032977$lambda$4 = ComposableSingletons$TOSafeguardUnsureBottomSheetKt.lambda__718032977$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__718032977$lambda$4;
        }
    });

    /* renamed from: getLambda$-718032977$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20162getLambda$718032977$app_playStoreRelease() {
        return f724lambda$718032977;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__718032977$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C80@3203L2,81@3231L2,78@3076L167:TOSafeguardUnsureBottomSheet.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-718032977, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSafeguardUnsureBottomSheetKt.lambda$-718032977.<anonymous> (TOSafeguardUnsureBottomSheet.kt:78)");
            }
            TransferOnlyRoute.TO2FCTransfer tO2FCTransfer = new TransferOnlyRoute.TO2FCTransfer("", "", "");
            ComposerKt.sourceInformationMarkerStart(composer, 1460048145, "CC(remember):TOSafeguardUnsureBottomSheet.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSafeguardUnsureBottomSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__718032977$lambda$4$lambda$1$lambda$0;
                        lambda__718032977$lambda$4$lambda$1$lambda$0 = ComposableSingletons$TOSafeguardUnsureBottomSheetKt.lambda__718032977$lambda$4$lambda$1$lambda$0((TransferOnlyRoute.TO2FCTransfer) obj);
                        return lambda__718032977$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1460049041, "CC(remember):TOSafeguardUnsureBottomSheet.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSafeguardUnsureBottomSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOSafeguardUnsureBottomSheetKt.TOSafeguardUnsureBottomSheet(tO2FCTransfer, function1, (Function0) rememberedValue2, composer, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__718032977$lambda$4$lambda$1$lambda$0(TransferOnlyRoute.TO2FCTransfer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
