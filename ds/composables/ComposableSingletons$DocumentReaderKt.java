package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocumentReader.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$DocumentReaderKt {
    public static final ComposableSingletons$DocumentReaderKt INSTANCE = new ComposableSingletons$DocumentReaderKt();

    /* renamed from: lambda$-230210143, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f174lambda$230210143 = ComposableLambdaKt.composableLambdaInstance(-230210143, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DocumentReaderKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__230210143$lambda$0;
            lambda__230210143$lambda$0 = ComposableSingletons$DocumentReaderKt.lambda__230210143$lambda$0((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__230210143$lambda$0;
        }
    });

    /* renamed from: lambda$-1746198080, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f173lambda$1746198080 = ComposableLambdaKt.composableLambdaInstance(-1746198080, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DocumentReaderKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1746198080$lambda$5;
            lambda__1746198080$lambda$5 = ComposableSingletons$DocumentReaderKt.lambda__1746198080$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1746198080$lambda$5;
        }
    });

    /* renamed from: getLambda$-1746198080$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11547getLambda$1746198080$designSystem_playStoreRelease() {
        return f173lambda$1746198080;
    }

    /* renamed from: getLambda$-230210143$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m11548getLambda$230210143$designSystem_playStoreRelease() {
        return f174lambda$230210143;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1746198080$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@2285L3,78@2392L3,74@2193L215:DocumentReader.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1746198080, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$DocumentReaderKt.lambda$-1746198080.<anonymous> (DocumentReader.kt:74)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1235861123, "CC(remember):DocumentReader.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DocumentReaderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1235864547, "CC(remember):DocumentReader.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DocumentReaderKt$$ExternalSyntheticLambda3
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
            DocumentReaderKt.DocumentReader("Download", function0, "This is the text attached to the checkbox", (Function0) rememberedValue2, null, null, f174lambda$230210143, composer, 1576374, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__230210143$lambda$0(ColumnScope DocumentReader, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DocumentReader, "$this$DocumentReader");
        ComposerKt.sourceInformation(composer, "C:DocumentReader.kt#o4hur0");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-230210143, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$DocumentReaderKt.lambda$-230210143.<anonymous> (DocumentReader.kt:79)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
