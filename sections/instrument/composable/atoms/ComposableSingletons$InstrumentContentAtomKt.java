package com.moneyfarm.sections.instrument.composable.atoms;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.SectionInstrumentDetail;
import com.moneyfarm.sections.instrument.model.InstrumentInsight;
import com.moneyfarm.sections.instrument.model.InstrumentInsightType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentContentAtom.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentContentAtomKt {
    public static final ComposableSingletons$InstrumentContentAtomKt INSTANCE = new ComposableSingletons$InstrumentContentAtomKt();
    private static Function2<Composer, Integer, Unit> lambda$2065348950 = ComposableLambdaKt.composableLambdaInstance(2065348950, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2065348950$lambda$0;
            lambda_2065348950$lambda$0 = ComposableSingletons$InstrumentContentAtomKt.lambda_2065348950$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2065348950$lambda$0;
        }
    });

    /* renamed from: lambda$-656294528, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f594lambda$656294528 = ComposableLambdaKt.composableLambdaInstance(-656294528, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__656294528$lambda$1;
            lambda__656294528$lambda$1 = ComposableSingletons$InstrumentContentAtomKt.lambda__656294528$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__656294528$lambda$1;
        }
    });

    /* renamed from: lambda$-1568350316, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f592lambda$1568350316 = ComposableLambdaKt.composableLambdaInstance(-1568350316, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1568350316$lambda$4;
            lambda__1568350316$lambda$4 = ComposableSingletons$InstrumentContentAtomKt.lambda__1568350316$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1568350316$lambda$4;
        }
    });

    /* renamed from: lambda$-1615326604, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f593lambda$1615326604 = ComposableLambdaKt.composableLambdaInstance(-1615326604, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1615326604$lambda$5;
            lambda__1615326604$lambda$5 = ComposableSingletons$InstrumentContentAtomKt.lambda__1615326604$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1615326604$lambda$5;
        }
    });

    /* renamed from: lambda$-1386718490, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f591lambda$1386718490 = ComposableLambdaKt.composableLambdaInstance(-1386718490, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1386718490$lambda$8;
            lambda__1386718490$lambda$8 = ComposableSingletons$InstrumentContentAtomKt.lambda__1386718490$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1386718490$lambda$8;
        }
    });

    /* renamed from: lambda$-697975802, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f595lambda$697975802 = ComposableLambdaKt.composableLambdaInstance(-697975802, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__697975802$lambda$9;
            lambda__697975802$lambda$9 = ComposableSingletons$InstrumentContentAtomKt.lambda__697975802$lambda$9((Composer) obj, ((Integer) obj2).intValue());
            return lambda__697975802$lambda$9;
        }
    });

    /* renamed from: getLambda$-1386718490$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19005getLambda$1386718490$app_playStoreRelease() {
        return f591lambda$1386718490;
    }

    /* renamed from: getLambda$-1568350316$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19006getLambda$1568350316$app_playStoreRelease() {
        return f592lambda$1568350316;
    }

    /* renamed from: getLambda$-1615326604$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19007getLambda$1615326604$app_playStoreRelease() {
        return f593lambda$1615326604;
    }

    /* renamed from: getLambda$-656294528$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19008getLambda$656294528$app_playStoreRelease() {
        return f594lambda$656294528;
    }

    /* renamed from: getLambda$-697975802$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19009getLambda$697975802$app_playStoreRelease() {
        return f595lambda$697975802;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2065348950$app_playStoreRelease() {
        return lambda$2065348950;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2065348950$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2498L7,55@2655L6,51@2403L291:InstrumentContentAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2065348950, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt.lambda$2065348950.<anonymous> (InstrumentContentAtom.kt:51)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15223getPortfolioAssetsInstrumentInsightsTitleJxLJQgU(), new MfSParam[0]), fillMaxWidth$default, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8709getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 130552);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__656294528$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:InstrumentContentAtom.kt#4ltmz1");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-656294528, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt.lambda$-656294528.<anonymous> (InstrumentContentAtom.kt:114)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1615326604$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C151@6851L1040:InstrumentContentAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1615326604, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt.lambda$-1615326604.<anonymous> (InstrumentContentAtom.kt:151)");
            }
            SmithersContextKt.SmithersContext(null, f592lambda$1568350316, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1568350316$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C173@7878L2,173@7810L71:InstrumentContentAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1568350316, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt.lambda$-1568350316.<anonymous> (InstrumentContentAtom.kt:152)");
            }
            SectionInstrumentDetail.InstrumentContent instrumentContent = new SectionInstrumentDetail.InstrumentContent(InstrumentInsightType.Sectors, CollectionsKt.listOf((Object[]) new InstrumentInsightType[]{InstrumentInsightType.Sectors, InstrumentInsightType.Geography}), CollectionsKt.listOf((Object[]) new InstrumentInsight.Sector[]{new InstrumentInsight.Sector(InstrumentCollectionEntity.GroupCriteria.Sector.Finance, 0.1d), new InstrumentInsight.Sector(InstrumentCollectionEntity.GroupCriteria.Sector.NonCorporate, 0.2d), new InstrumentInsight.Sector(InstrumentCollectionEntity.GroupCriteria.Sector.Telecommunications, 0.3d)}));
            ComposerKt.sourceInformationMarkerStart(composer, 348899574, "CC(remember):InstrumentContentAtom.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1568350316$lambda$4$lambda$3$lambda$2;
                        lambda__1568350316$lambda$4$lambda$3$lambda$2 = ComposableSingletons$InstrumentContentAtomKt.lambda__1568350316$lambda$4$lambda$3$lambda$2((InstrumentInsightType) obj);
                        return lambda__1568350316$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentContentAtomKt.InstrumentContentAtom(null, instrumentContent, (Function1) rememberedValue, composer, 384, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1568350316$lambda$4$lambda$3$lambda$2(InstrumentInsightType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__697975802$lambda$9(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C182@8011L812:InstrumentContentAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-697975802, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt.lambda$-697975802.<anonymous> (InstrumentContentAtom.kt:182)");
            }
            SmithersContextKt.SmithersContext(null, f591lambda$1386718490, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1386718490$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C196@8810L2,196@8742L71:InstrumentContentAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1386718490, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt.lambda$-1386718490.<anonymous> (InstrumentContentAtom.kt:183)");
            }
            SectionInstrumentDetail.InstrumentContent instrumentContent = new SectionInstrumentDetail.InstrumentContent(InstrumentInsightType.Geography, CollectionsKt.listOf((Object[]) new InstrumentInsightType[]{InstrumentInsightType.Sectors, InstrumentInsightType.Geography}), CollectionsKt.listOf((Object[]) new InstrumentInsight.Geography[]{new InstrumentInsight.Geography(new Country("IT", "", null), 0.95d), new InstrumentInsight.Geography(new Country("GB", "", null), 0.95d), new InstrumentInsight.Geography(new Country("CA", "", null), 0.95d), new InstrumentInsight.Geography(new Country("US", "", null), 0.95d)}));
            ComposerKt.sourceInformationMarkerStart(composer, -1196582072, "CC(remember):InstrumentContentAtom.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentContentAtomKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1386718490$lambda$8$lambda$7$lambda$6;
                        lambda__1386718490$lambda$8$lambda$7$lambda$6 = ComposableSingletons$InstrumentContentAtomKt.lambda__1386718490$lambda$8$lambda$7$lambda$6((InstrumentInsightType) obj);
                        return lambda__1386718490$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentContentAtomKt.InstrumentContentAtom(null, instrumentContent, (Function1) rememberedValue, composer, 384, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1386718490$lambda$8$lambda$7$lambda$6(InstrumentInsightType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
