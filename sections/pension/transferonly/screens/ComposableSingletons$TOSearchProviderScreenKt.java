package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.sections.pension.transferonly.screens.TOSearchProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TOSearchProviderScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOSearchProviderScreenKt {
    public static final ComposableSingletons$TOSearchProviderScreenKt INSTANCE = new ComposableSingletons$TOSearchProviderScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1635043249 = ComposableLambdaKt.composableLambdaInstance(1635043249, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1635043249$lambda$4;
            lambda_1635043249$lambda$4 = ComposableSingletons$TOSearchProviderScreenKt.lambda_1635043249$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1635043249$lambda$4;
        }
    });

    /* renamed from: lambda$-1660325644, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f726lambda$1660325644 = ComposableLambdaKt.composableLambdaInstance(-1660325644, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1660325644$lambda$9;
            lambda__1660325644$lambda$9 = ComposableSingletons$TOSearchProviderScreenKt.lambda__1660325644$lambda$9((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1660325644$lambda$9;
        }
    });

    /* renamed from: lambda$-905938776, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f727lambda$905938776 = ComposableLambdaKt.composableLambdaInstance(-905938776, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__905938776$lambda$14;
            lambda__905938776$lambda$14 = ComposableSingletons$TOSearchProviderScreenKt.lambda__905938776$lambda$14((Composer) obj, ((Integer) obj2).intValue());
            return lambda__905938776$lambda$14;
        }
    });

    /* renamed from: getLambda$-1660325644$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20169getLambda$1660325644$app_playStoreRelease() {
        return f726lambda$1660325644;
    }

    /* renamed from: getLambda$-905938776$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20170getLambda$905938776$app_playStoreRelease() {
        return f727lambda$905938776;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1635043249$app_playStoreRelease() {
        return lambda$1635043249;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1635043249$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C176@7416L2,177@7444L2,172@7268L188:TOSearchProviderScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1635043249, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt.lambda$1635043249.<anonymous> (TOSearchProviderScreen.kt:172)");
            }
            MockMviViewModel mockMviViewModel = new MockMviViewModel(new TOSearchProvider.State(null, false, false, 7, null));
            ComposerKt.sourceInformationMarkerStart(composer, -681462989, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt$$ExternalSyntheticLambda5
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
            ComposerKt.sourceInformationMarkerStart(composer, -681462093, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt$$ExternalSyntheticLambda6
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
            TOSearchProviderScreenKt.TransferOnlyProviderSearch(mockMviViewModel, function0, (Function0) rememberedValue2, composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1660325644$lambda$9(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C191@7790L2,192@7818L2,187@7626L204:TOSearchProviderScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1660325644, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt.lambda$-1660325644.<anonymous> (TOSearchProviderScreen.kt:187)");
            }
            MockMviViewModel mockMviViewModel = new MockMviViewModel(new TOSearchProvider.State(null, true, false, 5, null));
            ComposerKt.sourceInformationMarkerStart(composer, -2140071498, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt$$ExternalSyntheticLambda7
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
            ComposerKt.sourceInformationMarkerStart(composer, -2140070602, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt$$ExternalSyntheticLambda8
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
            TOSearchProviderScreenKt.TransferOnlyProviderSearch(mockMviViewModel, function0, (Function0) rememberedValue2, composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__905938776$lambda$14(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C206@8158L2,207@8186L2,202@7998L200:TOSearchProviderScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-905938776, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt.lambda$-905938776.<anonymous> (TOSearchProviderScreen.kt:202)");
            }
            MockMviViewModel mockMviViewModel = new MockMviViewModel(new TOSearchProvider.State(null, false, true, 3, null));
            ComposerKt.sourceInformationMarkerStart(composer, 1271202794, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt$$ExternalSyntheticLambda3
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
            ComposerKt.sourceInformationMarkerStart(composer, 1271203690, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSearchProviderScreenKt$$ExternalSyntheticLambda4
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
            TOSearchProviderScreenKt.TransferOnlyProviderSearch(mockMviViewModel, function0, (Function0) rememberedValue2, composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
