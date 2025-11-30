package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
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
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.QuickActionListItemKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionDetailsOptionsPickerSheet.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"CorporateActionDetailsOptionsPickerSheet", "", "Landroidx/compose/foundation/layout/ColumnScope;", "navController", "Landroidx/navigation/NavController;", "route", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$OptionsPicker;", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/navigation/NavController;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$OptionsPicker;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionDetailsOptionsPickerSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsOptionsPickerSheet$lambda$4(ColumnScope columnScope, NavController navController, CorporateActionDetailsRoute.OptionsPicker optionsPicker, int i, Composer composer, int i2) {
        CorporateActionDetailsOptionsPickerSheet(columnScope, navController, optionsPicker, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CorporateActionDetailsOptionsPickerSheet(final ColumnScope columnScope, final NavController navController, final CorporateActionDetailsRoute.OptionsPicker route, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(route, "route");
        Composer startRestartGroup = composer.startRestartGroup(1946832997);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsOptionsPickerSheet)N(navController,route)22@1021L7,27@1250L10,28@1296L6,24@1034L293,32@1433L1061,30@1332L1162:CorporateActionDetailsOptionsPickerSheet.kt#plyec");
        if ((i & 48) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(route) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1946832997, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheet (CorporateActionDetailsOptionsPickerSheet.kt:21)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15201x9f5f199b(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, 0, 0, 65528);
            startRestartGroup = startRestartGroup;
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1699210998, "CC(remember):CorporateActionDetailsOptionsPickerSheet.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(route) | startRestartGroup.changedInstance(smithersContext) | startRestartGroup.changedInstance(navController);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2;
                        CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2 = CorporateActionDetailsOptionsPickerSheetKt.CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2(CorporateActionDetailsRoute.OptionsPicker.this, navController, smithersContext, (LazyListScope) obj);
                        return CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyDslKt.LazyColumn(null, null, null, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, 495);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsOptionsPickerSheet$lambda$4;
                    CorporateActionDetailsOptionsPickerSheet$lambda$4 = CorporateActionDetailsOptionsPickerSheetKt.CorporateActionDetailsOptionsPickerSheet$lambda$4(ColumnScope.this, navController, route, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsOptionsPickerSheet$lambda$4;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2(final CorporateActionDetailsRoute.OptionsPicker optionsPicker, final NavController navController, final SmithersContext smithersContext, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<CorporateActionPortfolioElectOptionsUIModel> options = optionsPicker.getOptions();
        final CorporateActionDetailsOptionsPickerSheetKt$CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2$$inlined$items$default$1 corporateActionDetailsOptionsPickerSheetKt$CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheetKt$CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(CorporateActionPortfolioElectOptionsUIModel corporateActionPortfolioElectOptionsUIModel) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((CorporateActionPortfolioElectOptionsUIModel) obj);
            }
        };
        LazyColumn.items(options.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheetKt$CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(options.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheetKt$CorporateActionDetailsOptionsPickerSheet$lambda$3$lambda$2$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final CorporateActionPortfolioElectOptionsUIModel corporateActionPortfolioElectOptionsUIModel = (CorporateActionPortfolioElectOptionsUIModel) options.get(i);
                composer.startReplaceGroup(925653230);
                ComposerKt.sourceInformation(composer, "CN(it)*35@1523L17,36@1572L447,45@2047L417,34@1478L1000:CorporateActionDetailsOptionsPickerSheet.kt#plyec");
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-315892970, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheetKt$CorporateActionDetailsOptionsPickerSheet$1$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C35@1525L13:CorporateActionDetailsOptionsPickerSheet.kt#plyec");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-315892970, i4, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsOptionsPickerSheet.kt:35)");
                        }
                        TextKt.m2626Text4IGK_g(CorporateActionPortfolioElectOptionsUIModel.this.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54);
                final SmithersContext smithersContext2 = smithersContext;
                ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1347354187, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheetKt$CorporateActionDetailsOptionsPickerSheet$1$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C37@1594L407:CorporateActionDetailsOptionsPickerSheet.kt#plyec");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1347354187, i4, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsOptionsPickerSheet.kt:37)");
                        }
                        TextKt.m2626Text4IGK_g(CorporateActionPortfolioElectOptionsUIModel.this.getPortfolioTypeDescription() + " • " + smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15200x8cdd6d06(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, CorporateActionPortfolioElectOptionsUIModel.this.getOption().getElectableQuantity(), 0, 0, 6, null))), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -524311922, "CC(remember):CorporateActionDetailsOptionsPickerSheet.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(navController) | composer.changedInstance(optionsPicker) | composer.changed(corporateActionPortfolioElectOptionsUIModel);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final NavController navController2 = navController;
                    final CorporateActionDetailsRoute.OptionsPicker optionsPicker2 = optionsPicker;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsOptionsPickerSheetKt$CorporateActionDetailsOptionsPickerSheet$1$1$1$3$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            NavController.navigate$default(NavController.this, new CorporateActionDetailsRoute.ElectOption(optionsPicker2.getInstrumentId(), optionsPicker2.getCorporateActionId(), corporateActionPortfolioElectOptionsUIModel.getPortfolioId(), corporateActionPortfolioElectOptionsUIModel.getOption()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                QuickActionListItemKt.QuickActionListItem(rememberComposableLambda, rememberComposableLambda2, null, null, (Function0) rememberedValue, null, false, false, composer, 54, 236);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}
