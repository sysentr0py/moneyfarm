package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: DropdownButton.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$DropdownButtonKt {
    public static final ComposableSingletons$DropdownButtonKt INSTANCE = new ComposableSingletons$DropdownButtonKt();

    /* renamed from: lambda$-63158026, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f175lambda$63158026 = ComposableLambdaKt.composableLambdaInstance(-63158026, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DropdownButtonKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__63158026$lambda$2;
            lambda__63158026$lambda$2 = ComposableSingletons$DropdownButtonKt.lambda__63158026$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__63158026$lambda$2;
        }
    });

    /* renamed from: getLambda$-63158026$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11549getLambda$63158026$designSystem_playStoreRelease() {
        return f175lambda$63158026;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__63158026$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@2397L3,65@2337L63:DropdownButton.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-63158026, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$DropdownButtonKt.lambda$-63158026.<anonymous> (DropdownButton.kt:65)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -565318727, "CC(remember):DropdownButton.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DropdownButtonKt$$ExternalSyntheticLambda0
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
            DropdownButtonKt.DropdownButton("", null, "Select something", (Function0) rememberedValue, composer, 3462, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
