package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.NavController;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* compiled from: XOAllAssetsFiltersSheet.kt */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001a\u001b\u0010\r\u001a\u00020\u000e*\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010\u0011\u001a)\u0010\u0012\u001a\u00020\u0001*\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0003¢\u0006\u0002\u0010\u0016\u001aK\u0010\u001b\u001a\u00020\u0001*\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u001e2\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0015\u0012\u0004\u0012\u00020\u00010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\"H\u0003¢\u0006\u0002\u0010#\u001a\r\u0010$\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010%\"\u001a\u0010\b\u001a\u00020\t*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u0017\u001a\u00020\u0018*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006&²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"XOAllAssetsFiltersSheet", "", "Landroidx/compose/foundation/layout/ColumnScope;", "navController", "Landroidx/navigation/NavController;", "viewModel", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsFiltersSheetViewModel;", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/navigation/NavController;Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsFiltersSheetViewModel;Landroidx/compose/runtime/Composer;I)V", "showAsAum", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getShowAsAum", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)Z", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "assetType", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)Ljava/lang/String;", "SortOrderIndicator", "Landroidx/compose/foundation/layout/RowScope;", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "(Landroidx/compose/foundation/layout/RowScope;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/domain/entities/SortTypeEntity;Landroidx/compose/runtime/Composer;I)V", "reverse", "Lcom/moneyfarm/domain/entities/SortTypeEntity$Order;", "getReverse", "(Lcom/moneyfarm/domain/entities/SortTypeEntity$Order;)Lcom/moneyfarm/domain/entities/SortTypeEntity$Order;", "XOAllAssetsFiltersSheetContent", XODiscoveryRoute.AllAssetsFilters.SELECT_ASSET_TYPE_PARAM, "uiState", "Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;", "onSetSort", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "(Landroidx/compose/foundation/layout/ColumnScope;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "XOAllAssetsFiltersSheetContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOAllAssetsFiltersSheetKt {

    /* compiled from: XOAllAssetsFiltersSheet.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.ETF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetTypeEntity.RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InstrumentsSortFieldEntity.values().length];
            try {
                iArr2[InstrumentsSortFieldEntity.Name.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[InstrumentsSortFieldEntity.Capitalization.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[InstrumentsSortFieldEntity.LatestPrice.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SortTypeEntity.Order.values().length];
            try {
                iArr3[SortTypeEntity.Order.Ascending.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[SortTypeEntity.Order.Descending.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortOrderIndicator$lambda$5(RowScope rowScope, AssetTypeEntity assetTypeEntity, SortTypeEntity sortTypeEntity, int i, Composer composer, int i2) {
        SortOrderIndicator(rowScope, assetTypeEntity, sortTypeEntity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsFiltersSheet$lambda$4(ColumnScope columnScope, NavController navController, XOAllAssetsFiltersSheetViewModel xOAllAssetsFiltersSheetViewModel, int i, Composer composer, int i2) {
        XOAllAssetsFiltersSheet(columnScope, navController, xOAllAssetsFiltersSheetViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsFiltersSheetContent$lambda$11(ColumnScope columnScope, AssetTypeEntity assetTypeEntity, XOFiltersUIModel xOFiltersUIModel, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        XOAllAssetsFiltersSheetContent(columnScope, assetTypeEntity, xOFiltersUIModel, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsFiltersSheetContentPreview$lambda$12(int i, Composer composer, int i2) {
        XOAllAssetsFiltersSheetContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void XOAllAssetsFiltersSheet(ColumnScope columnScope, final NavController navController, final XOAllAssetsFiltersSheetViewModel viewModel, Composer composer, final int i) {
        int i2;
        final ColumnScope columnScope2;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(2083344116);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOAllAssetsFiltersSheet)N(navController,viewModel)36@1745L29,41@1874L21,42@1905L145,38@1780L276:XOAllAssetsFiltersSheet.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(columnScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(navController) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            columnScope2 = columnScope;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2083344116, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheet (XOAllAssetsFiltersSheet.kt:35)");
            }
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getFiltersUIStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            AssetTypeEntity selectedAssetType = viewModel.getSelectedAssetType();
            XOFiltersUIModel XOAllAssetsFiltersSheet$lambda$0 = XOAllAssetsFiltersSheet$lambda$0(collectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 638945641, "CC(remember):XOAllAssetsFiltersSheet.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            XOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheet$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new XOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheet$1$1(viewModel);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Function1 function1 = (Function1) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 638946757, "CC(remember):XOAllAssetsFiltersSheet.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(navController) | startRestartGroup.changed(collectAsStateWithLifecycle);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit XOAllAssetsFiltersSheet$lambda$3$lambda$2;
                        XOAllAssetsFiltersSheet$lambda$3$lambda$2 = XOAllAssetsFiltersSheetKt.XOAllAssetsFiltersSheet$lambda$3$lambda$2(NavController.this, collectAsStateWithLifecycle);
                        return XOAllAssetsFiltersSheet$lambda$3$lambda$2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            columnScope2 = columnScope;
            XOAllAssetsFiltersSheetContent(columnScope2, selectedAssetType, XOAllAssetsFiltersSheet$lambda$0, function1, (Function0) rememberedValue2, startRestartGroup, i2 & 14);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsFiltersSheet$lambda$4;
                    XOAllAssetsFiltersSheet$lambda$4 = XOAllAssetsFiltersSheetKt.XOAllAssetsFiltersSheet$lambda$4(ColumnScope.this, navController, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsFiltersSheet$lambda$4;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsFiltersSheet$lambda$3$lambda$2(NavController navController, State state) {
        XOAllAssetsFiltersSheetResultBridge.INSTANCE.setResult(navController, XOAllAssetsFiltersSheet$lambda$0(state).getSelectedSort());
        navController.navigateUp();
        return Unit.INSTANCE;
    }

    private static final boolean getShowAsAum(AssetTypeEntity assetTypeEntity) {
        switch (assetTypeEntity == null ? -1 : WhenMappings.$EnumSwitchMapping$0[assetTypeEntity.ordinal()]) {
            case -1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return false;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
                return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String labelKey(InstrumentsSortFieldEntity instrumentsSortFieldEntity, AssetTypeEntity assetTypeEntity) {
        int i = WhenMappings.$EnumSwitchMapping$1[instrumentsSortFieldEntity.ordinal()];
        if (i == 1) {
            return MfSSmithersKey.INSTANCE.m13520x72fa73ba();
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return MfSSmithersKey.INSTANCE.m13529getDiscoverExecutionOnlyCollectionsSortModalPriceTitleJxLJQgU();
        }
        if (getShowAsAum(assetTypeEntity)) {
            return MfSSmithersKey.INSTANCE.m13523getDiscoverExecutionOnlyCollectionsSortModalAumTitleJxLJQgU();
        }
        return MfSSmithersKey.INSTANCE.m13526xe9991507();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SortOrderIndicator(final RowScope rowScope, final AssetTypeEntity assetTypeEntity, final SortTypeEntity<InstrumentsSortFieldEntity> sortTypeEntity, Composer composer, final int i) {
        int i2;
        String m13521xb422deaa;
        HugeIcons icon;
        Composer startRestartGroup = composer.startRestartGroup(-208621172);
        ComposerKt.sourceInformation(startRestartGroup, "C(SortOrderIndicator)N(assetType,sort)104@4615L7,112@4866L6,113@4922L10,110@4798L146,119@5127L6,115@4949L217:XOAllAssetsFiltersSheet.kt#6i9sck");
        if ((i & 48) == 0) {
            i2 = (startRestartGroup.changed(assetTypeEntity == null ? -1 : assetTypeEntity.ordinal()) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(sortTypeEntity) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-208621172, i2, -1, "com.moneyfarm.sections.instrument.discovery.SortOrderIndicator (XOAllAssetsFiltersSheet.kt:73)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$1[sortTypeEntity.getField().ordinal()];
            if (i3 == 1) {
                int i4 = WhenMappings.$EnumSwitchMapping$2[sortTypeEntity.getOrderBy().ordinal()];
                if (i4 == 1) {
                    m13521xb422deaa = MfSSmithersKey.INSTANCE.m13521xb422deaa();
                } else {
                    if (i4 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m13521xb422deaa = MfSSmithersKey.INSTANCE.m13522x531fcd04();
                }
            } else if (i3 != 2) {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int i5 = WhenMappings.$EnumSwitchMapping$2[sortTypeEntity.getOrderBy().ordinal()];
                if (i5 == 1) {
                    m13521xb422deaa = MfSSmithersKey.INSTANCE.m13530x86f1810();
                } else {
                    if (i5 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m13521xb422deaa = MfSSmithersKey.INSTANCE.m13531x885ac05e();
                }
            } else if (getShowAsAum(assetTypeEntity)) {
                int i6 = WhenMappings.$EnumSwitchMapping$2[sortTypeEntity.getOrderBy().ordinal()];
                if (i6 == 1) {
                    m13521xb422deaa = MfSSmithersKey.INSTANCE.m13524getDiscoverExecutionOnlyCollectionsSortModalAumValueAscJxLJQgU();
                } else {
                    if (i6 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m13521xb422deaa = MfSSmithersKey.INSTANCE.m13525getDiscoverExecutionOnlyCollectionsSortModalAumValueDescJxLJQgU();
                }
            } else {
                int i7 = WhenMappings.$EnumSwitchMapping$2[sortTypeEntity.getOrderBy().ordinal()];
                if (i7 == 1) {
                    m13521xb422deaa = MfSSmithersKey.INSTANCE.m13527x9a179e3d();
                } else {
                    if (i7 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m13521xb422deaa = MfSSmithersKey.INSTANCE.m13528x2bc2ffd1();
                }
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            int i8 = WhenMappings.$EnumSwitchMapping$2[sortTypeEntity.getOrderBy().ordinal()];
            if (i8 == 1) {
                icon = HugeIcons.INSTANCE.getIcon("arrow-up-02");
            } else {
                if (i8 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                icon = HugeIcons.INSTANCE.getIcon("arrow-down-02");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(m13521xb422deaa, new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
            startRestartGroup = startRestartGroup;
            UniconKt.m12227UniconfWhpE4E(icon, null, SizeKt.m1273size3ABfNKs(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), Dimens.IconSize.INSTANCE.m12337getUniconSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, startRestartGroup, HugeIcons.$stable | 48, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SortOrderIndicator$lambda$5;
                    SortOrderIndicator$lambda$5 = XOAllAssetsFiltersSheetKt.SortOrderIndicator$lambda$5(RowScope.this, assetTypeEntity, sortTypeEntity, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SortOrderIndicator$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SortTypeEntity.Order getReverse(SortTypeEntity.Order order) {
        int i = WhenMappings.$EnumSwitchMapping$2[order.ordinal()];
        if (i == 1) {
            return SortTypeEntity.Order.Descending;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return SortTypeEntity.Order.Ascending;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void XOAllAssetsFiltersSheetContent(final ColumnScope columnScope, final AssetTypeEntity assetTypeEntity, final XOFiltersUIModel xOFiltersUIModel, final Function1<? super SortTypeEntity<InstrumentsSortFieldEntity>, Unit> function1, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(2112924414);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOAllAssetsFiltersSheetContent)N(selectedAssetType,uiState,onSetSort,onDismiss)135@5664L7,139@5798L6,140@5856L10,137@5677L199,144@5951L1214,144@5882L1283,176@7171L150:XOAllAssetsFiltersSheet.kt#6i9sck");
        if ((i & 48) == 0) {
            i2 = (startRestartGroup.changed(assetTypeEntity == null ? -1 : assetTypeEntity.ordinal()) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(xOFiltersUIModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9361) != 9360, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2112924414, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetContent (XOAllAssetsFiltersSheet.kt:134)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13532getDiscoverExecutionOnlyCollectionsSortModalTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65530);
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -999150244, "CC(remember):XOAllAssetsFiltersSheet.kt#9igjgp");
            boolean changedInstance = ((i2 & 7168) == 2048) | ((i2 & 896) == 256) | startRestartGroup.changedInstance(smithersContext) | ((i2 & b.p) == 32);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit XOAllAssetsFiltersSheetContent$lambda$10$lambda$9;
                        XOAllAssetsFiltersSheetContent$lambda$10$lambda$9 = XOAllAssetsFiltersSheetKt.XOAllAssetsFiltersSheetContent$lambda$10$lambda$9(XOFiltersUIModel.this, function1, smithersContext, assetTypeEntity, (LazyListScope) obj);
                        return XOAllAssetsFiltersSheetContent$lambda$10$lambda$9;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            LazyDslKt.LazyColumn(m1223paddingVpY3zN4$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer2, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13895getGenericCtaApplyJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, false, false, function0, composer2, ((i2 << 12) & 234881024) | 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsFiltersSheetContent$lambda$11;
                    XOAllAssetsFiltersSheetContent$lambda$11 = XOAllAssetsFiltersSheetKt.XOAllAssetsFiltersSheetContent$lambda$11(ColumnScope.this, assetTypeEntity, xOFiltersUIModel, function1, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsFiltersSheetContent$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOAllAssetsFiltersSheetContent$lambda$10$lambda$9(final XOFiltersUIModel xOFiltersUIModel, final Function1 function1, final SmithersContext smithersContext, final AssetTypeEntity assetTypeEntity, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<InstrumentsSortFieldEntity> supportedSortOptions = xOFiltersUIModel.getSupportedSortOptions();
        final XOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheetContent$lambda$10$lambda$9$$inlined$items$default$1 xOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheetContent$lambda$10$lambda$9$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheetContent$lambda$10$lambda$9$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(InstrumentsSortFieldEntity instrumentsSortFieldEntity) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((InstrumentsSortFieldEntity) obj);
            }
        };
        LazyColumn.items(supportedSortOptions.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheetContent$lambda$10$lambda$9$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(supportedSortOptions.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheetContent$lambda$10$lambda$9$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                String labelKey;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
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
                final InstrumentsSortFieldEntity instrumentsSortFieldEntity = (InstrumentsSortFieldEntity) supportedSortOptions.get(i);
                composer.startReplaceGroup(-1325668883);
                ComposerKt.sourceInformation(composer, "CN(it)*150@6146L314,148@6074L1075:XOAllAssetsFiltersSheet.kt#6i9sck");
                final boolean z = xOFiltersUIModel.getSelectedSort().getField() == instrumentsSortFieldEntity;
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1705328002, "CC(remember):XOAllAssetsFiltersSheet.kt#9igjgp");
                boolean changed = composer.changed(z) | composer.changed(function1) | composer.changed(xOFiltersUIModel) | composer.changed(instrumentsSortFieldEntity.ordinal());
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function1 function12 = function1;
                    final XOFiltersUIModel xOFiltersUIModel2 = xOFiltersUIModel;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$XOAllAssetsFiltersSheetContent$1$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            SortTypeEntity.Order reverse;
                            if (z) {
                                Function1<SortTypeEntity<InstrumentsSortFieldEntity>, Unit> function13 = function12;
                                SortTypeEntity<InstrumentsSortFieldEntity> selectedSort = xOFiltersUIModel2.getSelectedSort();
                                reverse = XOAllAssetsFiltersSheetKt.getReverse(xOFiltersUIModel2.getSelectedSort().getOrderBy());
                                function13.invoke(SortTypeEntity.copy$default(selectedSort, null, reverse, 1, null));
                                return;
                            }
                            Function1<SortTypeEntity<InstrumentsSortFieldEntity>, Unit> function14 = function12;
                            InstrumentsSortFieldEntity instrumentsSortFieldEntity2 = instrumentsSortFieldEntity;
                            function14.invoke(new SortTypeEntity<>(instrumentsSortFieldEntity2, instrumentsSortFieldEntity2.getPreferredOrder()));
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m1261heightInVpY3zN4$default = SizeKt.m1261heightInVpY3zN4$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null), 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), Dimens.IconSize.INSTANCE.m12333getUniconBgSizeD9Ej5fM(), 0.0f, 2, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1261heightInVpY3zN4$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 2017533754, "C164@6839L10,165@6900L6,162@6718L225:XOAllAssetsFiltersSheet.kt#6i9sck");
                SmithersContext smithersContext2 = smithersContext;
                labelKey = XOAllAssetsFiltersSheetKt.labelKey(instrumentsSortFieldEntity, assetTypeEntity);
                boolean z2 = z;
                TextKt.m2626Text4IGK_g(smithersContext2.mo10998smithersCeaDx_A(labelKey, new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
                if (z2) {
                    composer.startReplaceGroup(2017782652);
                    ComposerKt.sourceInformation(composer, "169@6999L38,170@7058L59");
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
                    XOAllAssetsFiltersSheetKt.SortOrderIndicator(rowScopeInstance, assetTypeEntity, xOFiltersUIModel.getSelectedSort(), composer, 6);
                } else {
                    composer.startReplaceGroup(2010855578);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    public static final void XOAllAssetsFiltersSheetContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1278932781);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOAllAssetsFiltersSheetContentPreview)185@7401L663:XOAllAssetsFiltersSheet.kt#6i9sck");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1278932781, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetContentPreview (XOAllAssetsFiltersSheet.kt:185)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$XOAllAssetsFiltersSheetKt.INSTANCE.m19163getLambda$74249257$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOAllAssetsFiltersSheetContentPreview$lambda$12;
                    XOAllAssetsFiltersSheetContentPreview$lambda$12 = XOAllAssetsFiltersSheetKt.XOAllAssetsFiltersSheetContentPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return XOAllAssetsFiltersSheetContentPreview$lambda$12;
                }
            });
        }
    }

    private static final XOFiltersUIModel XOAllAssetsFiltersSheet$lambda$0(State<XOFiltersUIModel> state) {
        return state.getValue();
    }
}
