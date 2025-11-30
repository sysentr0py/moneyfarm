package com.moneyfarm.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.DSExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: InfoBox.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$InfoBoxKt {
    public static final ComposableSingletons$InfoBoxKt INSTANCE = new ComposableSingletons$InfoBoxKt();
    private static Function2<Composer, Integer, Unit> lambda$1858257345 = ComposableLambdaKt.composableLambdaInstance(1858257345, false, new Function2() { // from class: com.moneyfarm.ui.ComposableSingletons$InfoBoxKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1858257345$lambda$2;
            lambda_1858257345$lambda$2 = ComposableSingletons$InfoBoxKt.lambda_1858257345$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1858257345$lambda$2;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1858257345$app_playStoreRelease() {
        return lambda$1858257345;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1858257345$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@2537L2,63@2452L87:InfoBox.kt#q3bo49");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1858257345, i, -1, "com.moneyfarm.ui.ComposableSingletons$InfoBoxKt.lambda$1858257345.<anonymous> (InfoBox.kt:63)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -921083549, "CC(remember):InfoBox.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ui.ComposableSingletons$InfoBoxKt$$ExternalSyntheticLambda0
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
            InfoBoxKt.m21228InfoBoxEVJuX4I(null, DSExtensionsKt.LOREM_IPSUM_LONG, "pippo", null, false, 0L, 0L, (Function0) rememberedValue, composer, 12583344, 121);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
