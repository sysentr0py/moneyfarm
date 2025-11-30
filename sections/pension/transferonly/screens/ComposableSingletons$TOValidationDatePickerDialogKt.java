package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TOValidationDatePickerDialog.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOValidationDatePickerDialogKt {
    public static final ComposableSingletons$TOValidationDatePickerDialogKt INSTANCE = new ComposableSingletons$TOValidationDatePickerDialogKt();

    /* renamed from: lambda$-1970499247, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f728lambda$1970499247 = ComposableLambdaKt.composableLambdaInstance(-1970499247, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOValidationDatePickerDialogKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1970499247$lambda$2;
            lambda__1970499247$lambda$2 = ComposableSingletons$TOValidationDatePickerDialogKt.lambda__1970499247$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1970499247$lambda$2;
        }
    });

    /* renamed from: getLambda$-1970499247$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20171getLambda$1970499247$app_playStoreRelease() {
        return f728lambda$1970499247;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1970499247$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1534L11,39@1452L93:TOValidationDatePickerDialog.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1970499247, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOValidationDatePickerDialogKt.lambda$-1970499247.<anonymous> (TOValidationDatePickerDialog.kt:39)");
            }
            TransferOnlyStateHolder transferOnlyStateHolder = new TransferOnlyStateHolder();
            ComposerKt.sourceInformationMarkerStart(composer, 430804124, "CC(remember):TOValidationDatePickerDialog.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOValidationDatePickerDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOValidationDatePickerDialogKt.TOValidationDatePickerDialog(transferOnlyStateHolder, (Function0) rememberedValue, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
