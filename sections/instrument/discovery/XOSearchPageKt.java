package com.moneyfarm.sections.instrument.discovery;

import android.app.Activity;
import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.NavController;
import androidx.paging.LoadState;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentModel;
import com.moneyfarm.sections.instrument.discovery.XOSearchPageCustomListItem;
import com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: XOSearchPage.kt */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\bH\u0003¢\u0006\u0002\u0010\t\u001a/\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0002\u0010\u0017¨\u0006\u0018²\u0006\u0018\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0018\u00010\u001aX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0005X\u008a\u0084\u0002"}, d2 = {"EmptyState", "", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "label", "", "cta", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/layout/PaddingValues;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "XOSearchPage", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "navController", "Landroidx/navigation/NavController;", "parentViewModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "viewModel", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel;", "(Lcom/moneyfarm/ds/delegators/AppRouter;Landroidx/navigation/NavController;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageViewModel;Landroidx/compose/runtime/Composer;II)V", "SearchResultsHeader", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "(Lcom/moneyfarm/core/strings/SmithersContext;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "uiState", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageCustomListItem;", "query"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOSearchPageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyState$lambda$1(PaddingValues paddingValues, String str, Function2 function2, int i, int i2, Composer composer, int i3) {
        EmptyState(paddingValues, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultsHeader$lambda$26(SmithersContext smithersContext, int i, Composer composer, int i2) {
        SearchResultsHeader(smithersContext, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$25(AppRouter appRouter, NavController navController, XODiscoveryParentViewModel xODiscoveryParentViewModel, XOSearchPageViewModel xOSearchPageViewModel, int i, int i2, Composer composer, int i3) {
        XOSearchPage(appRouter, navController, xODiscoveryParentViewModel, xOSearchPageViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void EmptyState(final PaddingValues paddingValues, final String str, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        Function2<? super Composer, ? super Integer, Unit> function22;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-699936283);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmptyState)N(padding,label,cta)45@2120L674:XOSearchPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(paddingValues) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            function22 = function2;
            i3 |= startRestartGroup.changedInstance(function22) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                function23 = function22;
            } else {
                Function2<? super Composer, ? super Integer, Unit> function24 = i4 != 0 ? null : function22;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-699936283, i3, -1, "com.moneyfarm.sections.instrument.discovery.EmptyState (XOSearchPage.kt:45)");
                }
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), paddingValues), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                Arrangement.Vertical m1082spacedByD5KLDUw = Arrangement.INSTANCE.m1082spacedByD5KLDUw(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Alignment.INSTANCE.getCenterVertically());
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1082spacedByD5KLDUw, centerHorizontally, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -200125071, "C60@2559L6,56@2417L180,64@2654L6,66@2752L10,62@2602L172:XOSearchPage.kt#6i9sck");
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("search-01"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(40)), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12358getLight0d7_KjU(), false, 0, startRestartGroup, HugeIcons.$stable | 432, 48);
                Function2<? super Composer, ? super Integer, Unit> function25 = function24;
                TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, (i3 >> 3) & 14, 0, 65018);
                startRestartGroup = startRestartGroup;
                if (function25 == null) {
                    startRestartGroup.startReplaceGroup(-199772386);
                } else {
                    startRestartGroup.startReplaceGroup(1656123715);
                    ComposerKt.sourceInformation(startRestartGroup, "68@2784L8");
                    function25.invoke(startRestartGroup, Integer.valueOf((i3 >> 6) & 14));
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function23 = function25;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmptyState$lambda$1;
                        EmptyState$lambda$1 = XOSearchPageKt.EmptyState$lambda$1(PaddingValues.this, str, function23, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return EmptyState$lambda$1;
                    }
                });
                return;
            }
            return;
        }
        function22 = function2;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void XOSearchPage(AppRouter appRouter, final NavController navController, final XODiscoveryParentViewModel parentViewModel, final XOSearchPageViewModel viewModel, Composer composer, final int i, final int i2) {
        final AppRouter appRouter2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(parentViewModel, "parentViewModel");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-1044313940);
        ComposerKt.sourceInformation(startRestartGroup, "C(XOSearchPage)N(appRouter,navController,parentViewModel,viewModel)73@3009L7,74@3058L29,75@3131L29,77@3176L29,80@3240L1836,121@5083L2180,79@3211L4052:XOSearchPage.kt#6i9sck");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                appRouter2 = appRouter;
                if (startRestartGroup.changedInstance(appRouter2)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            } else {
                appRouter2 = appRouter;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            appRouter2 = appRouter;
            i3 = i;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(parentViewModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(viewModel) ? 2048 : 1024;
        }
        if (startRestartGroup.shouldExecute((i3 & 1155) != 1154, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "72@2857L12");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                startRestartGroup.startReplaceableGroup(-1168520582);
                Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(855682618);
                boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                startRestartGroup.endReplaceableGroup();
                startRestartGroup.endReplaceableGroup();
                i3 &= -15;
                appRouter2 = (AppRouter) rememberedValue;
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1044313940, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOSearchPage (XOSearchPage.kt:72)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            final State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSearchQueryFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            XOPageCommonUI.INSTANCE.BindToParent(viewModel, parentViewModel, startRestartGroup, ((i3 >> 3) & b.p) | ((i3 >> 9) & 14) | 384);
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(2121374827, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOSearchPage$lambda$14;
                    XOSearchPage$lambda$14 = XOSearchPageKt.XOSearchPage$lambda$14(XOSearchPageViewModel.this, smithersContext, collectAsStateWithLifecycle2, collectAsStateWithLifecycle, (Composer) obj, ((Integer) obj2).intValue());
                    return XOSearchPage$lambda$14;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1532607004, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit XOSearchPage$lambda$24;
                    XOSearchPage$lambda$24 = XOSearchPageKt.XOSearchPage$lambda$24(XODiscoveryParentViewModel.this, appRouter2, collectAsStateWithLifecycle, collectAsStateWithLifecycle2, smithersContext, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return XOSearchPage$lambda$24;
                }
            }, startRestartGroup, 54), startRestartGroup, 3072, 100663296, 262135);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        final AppRouter appRouter3 = appRouter2;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOSearchPage$lambda$25;
                    XOSearchPage$lambda$25 = XOSearchPageKt.XOSearchPage$lambda$25(AppRouter.this, navController, parentViewModel, viewModel, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return XOSearchPage$lambda$25;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$14(final XOSearchPageViewModel xOSearchPageViewModel, final SmithersContext smithersContext, State state, State state2, Composer composer, int i) {
        ComposableLambda rememberComposableLambda;
        ComposableLambda composableLambda;
        ComposerKt.sourceInformation(composer, "C81@3291L7,82@3340L7,83@3402L29,87@3525L19,89@3654L47,90@3730L29,92@3844L112,85@3445L1246,112@4726L340,112@4705L361:XOSearchPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2121374827, i, -1, "com.moneyfarm.sections.instrument.discovery.XOSearchPage.<anonymous> (XOSearchPage.kt:81)");
            }
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final FocusManager focusManager = (FocusManager) consume;
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Intrinsics.checkNotNull(consume2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            ComponentActivity componentActivity = (ComponentActivity) consume2;
            ComposerKt.sourceInformationMarkerStart(composer, -1468251640, "CC(remember):XOSearchPage.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new FocusRequester();
                composer.updateRememberedValue(rememberedValue);
            }
            FocusRequester focusRequester = (FocusRequester) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            String XOSearchPage$lambda$3 = XOSearchPage$lambda$3(state);
            ComposerKt.sourceInformationMarkerStart(composer, -1468247714, "CC(remember):XOSearchPage.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(xOSearchPageViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = (KFunction) new XOSearchPageKt$XOSearchPage$1$1$1(xOSearchPageViewModel);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function1 function1 = (Function1) ((KFunction) rememberedValue2);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]);
            Object onBackPressedDispatcher = componentActivity.getOnBackPressedDispatcher();
            ComposerKt.sourceInformationMarkerStart(composer, -1468243558, "CC(remember):XOSearchPage.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(onBackPressedDispatcher);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = (KFunction) new XOSearchPageKt$XOSearchPage$1$2$1(onBackPressedDispatcher);
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function0 = (Function0) ((KFunction) rememberedValue3);
            ComposerKt.sourceInformationMarkerStart(composer, -1468241144, "CC(remember):XOSearchPage.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(focusManager);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit XOSearchPage$lambda$14$lambda$8$lambda$7;
                        XOSearchPage$lambda$14$lambda$8$lambda$7 = XOSearchPageKt.XOSearchPage$lambda$14$lambda$8$lambda$7(FocusManager.this);
                        return XOSearchPage$lambda$14$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0 function02 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(2092430131, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOSearchPage$lambda$14$lambda$9;
                    XOSearchPage$lambda$14$lambda$9 = XOSearchPageKt.XOSearchPage$lambda$14$lambda$9(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return XOSearchPage$lambda$14$lambda$9;
                }
            }, composer, 54);
            LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>> XOSearchPage$lambda$2 = XOSearchPage$lambda$2(state2);
            LiveDataResult.Success success = XOSearchPage$lambda$2 instanceof LiveDataResult.Success ? (LiveDataResult.Success) XOSearchPage$lambda$2 : null;
            final XOPagingUIModel xOPagingUIModel = success != null ? (XOPagingUIModel) success.getData() : null;
            if (xOPagingUIModel == null) {
                composer.startReplaceGroup(1729478668);
                composer.endReplaceGroup();
                composableLambda = null;
            } else {
                composer.startReplaceGroup(1729478669);
                ComposerKt.sourceInformation(composer, "");
                if (xOPagingUIModel.getSelectableAssetTypes() == null) {
                    composer.startReplaceGroup(826845986);
                    composer.endReplaceGroup();
                    rememberComposableLambda = null;
                } else {
                    composer.startReplaceGroup(826917751);
                    ComposerKt.sourceInformation(composer, "99@4174L463");
                    rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(265552643, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit XOSearchPage$lambda$14$lambda$12$lambda$11;
                            XOSearchPage$lambda$14$lambda$12$lambda$11 = XOSearchPageKt.XOSearchPage$lambda$14$lambda$12$lambda$11(SmithersContext.this, xOPagingUIModel, xOSearchPageViewModel, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return XOSearchPage$lambda$14$lambda$12$lambda$11;
                        }
                    }, composer, 54);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                composableLambda = rememberComposableLambda;
            }
            MfToolbarKt.MfSearchToolbar(XOSearchPage$lambda$3, function1, mo10998smithersCeaDx_A, function0, null, function02, focusRequester, rememberComposableLambda2, composableLambda, composer, 14155776, 16);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1468208961, "CC(remember):XOSearchPage.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = (Function2) new XOSearchPageKt$XOSearchPage$1$6$1(focusRequester, null);
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$14$lambda$8$lambda$7(FocusManager focusManager) {
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$14$lambda$9(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@3866L72:XOSearchPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2092430131, i, -1, "com.moneyfarm.sections.instrument.discovery.XOSearchPage.<anonymous>.<anonymous> (XOSearchPage.kt:93)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13610getDiscoverExecutionOnlySearchPlaceholderJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$14$lambda$12$lambda$11(SmithersContext smithersContext, XOPagingUIModel xOPagingUIModel, XOSearchPageViewModel xOSearchPageViewModel, ColumnScope let, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(let, "$this$let");
        ComposerKt.sourceInformation(composer, "C105@4555L26,100@4219L392:XOSearchPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(265552643, i, -1, "com.moneyfarm.sections.instrument.discovery.XOSearchPage.<anonymous>.<anonymous>.<anonymous> (XOSearchPage.kt:100)");
            }
            XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null);
            List<XODiscoveryParentModel.AssetTypeConfig> selectableAssetTypes = xOPagingUIModel.getSelectableAssetTypes();
            AssetTypeEntity activeAssetType = xOPagingUIModel.getActiveAssetType();
            ComposerKt.sourceInformationMarkerStart(composer, 1793031677, "CC(remember):XOSearchPage.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(xOSearchPageViewModel);
            XOSearchPageKt$XOSearchPage$1$5$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new XOSearchPageKt$XOSearchPage$1$5$1$1$1(xOSearchPageViewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            xOPageCommonUI.AssetTypeChips(m1223paddingVpY3zN4$default, smithersContext, selectableAssetTypes, activeAssetType, (Function1) ((KFunction) rememberedValue), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$24(final XODiscoveryParentViewModel xODiscoveryParentViewModel, final AppRouter appRouter, State state, State state2, final SmithersContext smithersContext, PaddingValues scaffoldPadding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(scaffoldPadding, "scaffoldPadding");
        ComposerKt.sourceInformation(composer, "CN(scaffoldPadding)122@5139L7,132@5486L27,127@5282L175,134@5584L147,139@5766L1481,124@5171L2086:XOSearchPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(scaffoldPadding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1532607004, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOSearchPage.<anonymous> (XOSearchPage.kt:122)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Context context = (Context) consume;
            XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
            LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>> XOSearchPage$lambda$2 = XOSearchPage$lambda$2(state);
            ComposerKt.sourceInformationMarkerStart(composer, 338464607, "CC(remember):XOSearchPage.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(xODiscoveryParentViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = (KFunction) new XOSearchPageKt$XOSearchPage$2$1$1(xODiscoveryParentViewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            KFunction kFunction = (KFunction) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            String XOSearchPage$lambda$3 = XOSearchPage$lambda$3(state2);
            ComposerKt.sourceInformationMarkerStart(composer, 338458227, "CC(remember):XOSearchPage.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(xODiscoveryParentViewModel) | composer.changedInstance(appRouter) | composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit XOSearchPage$lambda$24$lambda$18$lambda$17;
                        XOSearchPage$lambda$24$lambda$18$lambda$17 = XOSearchPageKt.XOSearchPage$lambda$24$lambda$18$lambda$17(XODiscoveryParentViewModel.this, appRouter, context, (String) obj);
                        return XOSearchPage$lambda$24$lambda$18$lambda$17;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            xOPageCommonUI.Content(null, scaffoldPadding, XOSearchPage$lambda$2, (Function1) rememberedValue2, (Function0) kFunction, ComposableLambdaKt.rememberComposableLambda(-49792131, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit XOSearchPage$lambda$24$lambda$19;
                    XOSearchPage$lambda$24$lambda$19 = XOSearchPageKt.XOSearchPage$lambda$24$lambda$19(SmithersContext.this, (XOSearchPageCustomListItem) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return XOSearchPage$lambda$24$lambda$19;
                }
            }, composer, 54), XOSearchPage$lambda$3, ComposableLambdaKt.rememberComposableLambda(-1148444560, true, new Function5() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    Unit XOSearchPage$lambda$24$lambda$23;
                    XOSearchPage$lambda$24$lambda$23 = XOSearchPageKt.XOSearchPage$lambda$24$lambda$23(SmithersContext.this, appRouter, context, (PaddingValues) obj, (LoadState.Error) obj2, (Function0) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    return XOSearchPage$lambda$24$lambda$23;
                }
            }, composer, 54), composer, ((i2 << 3) & b.p) | 113442816, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$24$lambda$18$lambda$17(XODiscoveryParentViewModel xODiscoveryParentViewModel, AppRouter appRouter, Context context, String instrumentId) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        AppRoute instrumentRoute = XOPageViewModelCommon.INSTANCE.getInstrumentRoute(xODiscoveryParentViewModel, instrumentId);
        if (instrumentRoute != null) {
            AppRouter.navigateTo$default(appRouter, context, instrumentRoute, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$24$lambda$19(SmithersContext smithersContext, XOSearchPageCustomListItem it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):XOSearchPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? composer.changed(it) : composer.changedInstance(it) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-49792131, i, -1, "com.moneyfarm.sections.instrument.discovery.XOSearchPage.<anonymous>.<anonymous> (XOSearchPage.kt:135)");
            }
            if (!Intrinsics.areEqual(it, XOSearchPageCustomListItem.Header.INSTANCE)) {
                composer.startReplaceGroup(-605596944);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(-605594823);
            ComposerKt.sourceInformation(composer, "136@5671L28");
            SearchResultsHeader(smithersContext, composer, 0);
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$24$lambda$23(final SmithersContext smithersContext, final AppRouter appRouter, final Context context, PaddingValues padding, LoadState.Error error, Function0 retryPaging, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(retryPaging, "retryPaging");
        ComposerKt.sourceInformation(composer, "CN(padding,error,retryPaging):XOSearchPage.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1148444560, i, -1, "com.moneyfarm.sections.instrument.discovery.XOSearchPage.<anonymous>.<anonymous> (XOSearchPage.kt:140)");
        }
        Throwable error2 = error.getError();
        if (error2 instanceof XOSearchPageViewModel.PagingError.NoResults) {
            composer.startReplaceGroup(151378266);
            ComposerKt.sourceInformation(composer, "144@6093L687,141@5906L874");
            EmptyState(padding, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13545getDiscoverExecutionOnlySearchEmptyStatusPlaceholderJxLJQgU(), new MfSParam[0]), ComposableLambdaKt.rememberComposableLambda(1106277307, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit XOSearchPage$lambda$24$lambda$23$lambda$22;
                    XOSearchPage$lambda$24$lambda$23$lambda$22 = XOSearchPageKt.XOSearchPage$lambda$24$lambda$23$lambda$22(SmithersContext.this, appRouter, context, (Composer) obj, ((Integer) obj2).intValue());
                    return XOSearchPage$lambda$24$lambda$23$lambda$22;
                }
            }, composer, 54), composer, (i & 14) | 384, 0);
            composer.endReplaceGroup();
        } else if (error2 instanceof XOSearchPageViewModel.PagingError.NoQuery) {
            composer.startReplaceGroup(151407773);
            ComposerKt.sourceInformation(composer, "159@6850L173");
            EmptyState(padding, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13609getDiscoverExecutionOnlySearchHintLabelJxLJQgU(), new MfSParam[0]), null, composer, i & 14, 4);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(151414723);
            ComposerKt.sourceInformation(composer, "164@7068L147");
            XOPageCommonUI.INSTANCE.ErrorScreen(PaddingKt.padding(Modifier.INSTANCE, padding), retryPaging, composer, ((i >> 3) & b.p) | 384, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$24$lambda$23$lambda$22(SmithersContext smithersContext, final AppRouter appRouter, final Context context, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C147@6276L456,145@6119L639:XOSearchPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1106277307, i, -1, "com.moneyfarm.sections.instrument.discovery.XOSearchPage.<anonymous>.<anonymous>.<anonymous> (XOSearchPage.kt:145)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13544getDiscoverExecutionOnlySearchEmptyStatusCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -2019391069, "CC(remember):XOSearchPage.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(appRouter) | composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit XOSearchPage$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20;
                        XOSearchPage$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20 = XOSearchPageKt.XOSearchPage$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(AppRouter.this, context);
                        return XOSearchPage$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, null, null, null, null, false, (Function0) rememberedValue, composer, 0, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XOSearchPage$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(AppRouter appRouter, Context context) {
        AppRouter.navigateTo$default(appRouter, context, new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.Generic, null, AppRoute.ModalRouteContactUs.CALL_REASON_XO, false, 10, null), false, 4, null);
        return Unit.INSTANCE;
    }

    private static final void SearchResultsHeader(final SmithersContext smithersContext, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1727661513);
        ComposerKt.sourceInformation(startRestartGroup, "C(SearchResultsHeader)N(sm)179@7525L6,180@7583L10,176@7338L268:XOSearchPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1727661513, i2, -1, "com.moneyfarm.sections.instrument.discovery.SearchResultsHeader (XOSearchPage.kt:175)");
            }
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13612getDiscoverExecutionOnlySearchResultTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), composer2, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchResultsHeader$lambda$26;
                    SearchResultsHeader$lambda$26 = XOSearchPageKt.SearchResultsHeader$lambda$26(SmithersContext.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchResultsHeader$lambda$26;
                }
            });
        }
    }

    private static final LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>> XOSearchPage$lambda$2(State<? extends LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>>> state) {
        return state.getValue();
    }

    private static final String XOSearchPage$lambda$3(State<String> state) {
        return state.getValue();
    }
}
