package com.moneyfarm.sections.quickactions;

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
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.platform.NestedScrollInteropConnectionKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.QuickActionListItemKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: XODiscoveryPickerSheetFragment.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\b\u001aI\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"ShareInvestingDiscoveryPickerSheet", "", "uiState", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel;", "onNavigateRequest", "Lkotlin/Function2;", "Lcom/moneyfarm/router/AppRoute;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "(Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "PickerItem", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "item", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;", "privateMode", "", "isPlaceholder", "(Lcom/moneyfarm/core/strings/SmithersContext;Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XODiscoveryPickerSheetFragmentKt {
    public static final Unit PickerItem$lambda$11(SmithersContext smithersContext, XODiscoveryPickerUIModel.Item item, boolean z, boolean z2, Function2 function2, int i, Composer composer, int i2) {
        PickerItem(smithersContext, item, z, z2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ShareInvestingDiscoveryPickerSheet$lambda$6(XODiscoveryPickerUIModel xODiscoveryPickerUIModel, Function2 function2, int i, Composer composer, int i2) {
        ShareInvestingDiscoveryPickerSheet(xODiscoveryPickerUIModel, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$ShareInvestingDiscoveryPickerSheet(XODiscoveryPickerUIModel xODiscoveryPickerUIModel, Function2 function2, Composer composer, int i) {
        ShareInvestingDiscoveryPickerSheet(xODiscoveryPickerUIModel, function2, composer, i);
    }

    public static final void ShareInvestingDiscoveryPickerSheet(final XODiscoveryPickerUIModel xODiscoveryPickerUIModel, final Function2<? super AppRoute, ? super ITrackableEvent, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-176993940);
        ComposerKt.sourceInformation(startRestartGroup, "C(ShareInvestingDiscoveryPickerSheet)N(uiState,onNavigateRequest)92@3858L1620,92@3843L1635:XODiscoveryPickerSheetFragment.kt#fgoeut");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(xODiscoveryPickerUIModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-176993940, i2, -1, "com.moneyfarm.sections.quickactions.ShareInvestingDiscoveryPickerSheet (XODiscoveryPickerSheetFragment.kt:92)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(784149872, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ShareInvestingDiscoveryPickerSheet$lambda$5;
                    ShareInvestingDiscoveryPickerSheet$lambda$5 = XODiscoveryPickerSheetFragmentKt.ShareInvestingDiscoveryPickerSheet$lambda$5(XODiscoveryPickerUIModel.this, function2, (Composer) obj, ((Integer) obj2).intValue());
                    return ShareInvestingDiscoveryPickerSheet$lambda$5;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ShareInvestingDiscoveryPickerSheet$lambda$6;
                    ShareInvestingDiscoveryPickerSheet$lambda$6 = XODiscoveryPickerSheetFragmentKt.ShareInvestingDiscoveryPickerSheet$lambda$6(XODiscoveryPickerUIModel.this, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ShareInvestingDiscoveryPickerSheet$lambda$6;
                }
            });
        }
    }

    public static final Unit ShareInvestingDiscoveryPickerSheet$lambda$5(final XODiscoveryPickerUIModel xODiscoveryPickerUIModel, final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@3880L1596,93@3864L1612:XODiscoveryPickerSheetFragment.kt#fgoeut");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(784149872, i, -1, "com.moneyfarm.sections.quickactions.ShareInvestingDiscoveryPickerSheet.<anonymous> (XODiscoveryPickerSheetFragment.kt:93)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(2114812560, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4;
                    ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4 = XODiscoveryPickerSheetFragmentKt.ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4(XODiscoveryPickerUIModel.this, function2, (Composer) obj, ((Integer) obj2).intValue());
                    return ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4(final XODiscoveryPickerUIModel xODiscoveryPickerUIModel, final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@3910L39,98@4049L1421,96@3959L1511:XODiscoveryPickerSheetFragment.kt#fgoeut");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2114812560, i, -1, "com.moneyfarm.sections.quickactions.ShareInvestingDiscoveryPickerSheet.<anonymous>.<anonymous> (XODiscoveryPickerSheetFragment.kt:94)");
            }
            BottomSheetContentKt.BottomSheetContent(NestedScrollModifierKt.nestedScroll$default(Modifier.INSTANCE, NestedScrollInteropConnectionKt.rememberNestedScrollInteropConnection(null, composer, 0, 1), null, 2, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-758134615, true, new Function3() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3;
                    ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3 = XODiscoveryPickerSheetFragmentKt.ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3(XODiscoveryPickerUIModel.this, function2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3;
                }
            }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3(final XODiscoveryPickerUIModel xODiscoveryPickerUIModel, final Function2 function2, ColumnScope BottomSheetContent, Composer composer, int i) {
        final List<XODiscoveryPickerUIModel.Item> pickerPlaceholderItems;
        boolean z;
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C99@4086L7,117@4867L10,118@4921L6,114@4656L304,122@5090L370,120@4973L487:XODiscoveryPickerSheetFragment.kt#fgoeut");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-758134615, i, -1, "com.moneyfarm.sections.quickactions.ShareInvestingDiscoveryPickerSheet.<anonymous>.<anonymous>.<anonymous> (XODiscoveryPickerSheetFragment.kt:99)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            LiveDataResult<List<XODiscoveryPickerUIModel.Item>> items = xODiscoveryPickerUIModel != null ? xODiscoveryPickerUIModel.getItems() : null;
            if ((items instanceof LiveDataResult.ErrorException) || (items instanceof LiveDataResult.Failure)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            if ((items instanceof LiveDataResult.Loading) || items == null) {
                pickerPlaceholderItems = XODiscoveryPickerSheetFragment.INSTANCE.getPickerPlaceholderItems();
                z = true;
            } else {
                if (!(items instanceof LiveDataResult.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                pickerPlaceholderItems = (List) ((LiveDataResult.Success) items).getData();
                z = false;
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13475getDashboardShareInvestingSelectorModalTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1577108987, "CC(remember):XODiscoveryPickerSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(pickerPlaceholderItems) | composer.changedInstance(smithersContext) | composer.changedInstance(xODiscoveryPickerUIModel) | composer.changed(z) | composer.changed(function2);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                final boolean z2 = z;
                Object obj = new Function1() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                        ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1 = XODiscoveryPickerSheetFragmentKt.ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(pickerPlaceholderItems, smithersContext, xODiscoveryPickerUIModel, z2, function2, (LazyListScope) obj2);
                        return ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(null, null, null, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer, 0, 495);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void PickerItem(final SmithersContext smithersContext, final XODiscoveryPickerUIModel.Item item, final boolean z, final boolean z2, final Function2<? super AppRoute, ? super ITrackableEvent, Unit> function2, Composer composer, final int i) {
        int i2;
        Function0 function0;
        Composer startRestartGroup = composer.startRestartGroup(-624623881);
        ComposerKt.sourceInformation(startRestartGroup, "C(PickerItem)N(sm,item,privateMode,isPlaceholder,onNavigateRequest)140@5719L65,141@5808L2126,139@5682L3079:XODiscoveryPickerSheetFragment.kt#fgoeut");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(item) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-624623881, i2, -1, "com.moneyfarm.sections.quickactions.PickerItem (XODiscoveryPickerSheetFragment.kt:139)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-745360896, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PickerItem$lambda$7;
                    PickerItem$lambda$7 = XODiscoveryPickerSheetFragmentKt.PickerItem$lambda$7(XODiscoveryPickerUIModel.Item.this, z2, (Composer) obj, ((Integer) obj2).intValue());
                    return PickerItem$lambda$7;
                }
            }, startRestartGroup, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1429591201, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PickerItem$lambda$8;
                    PickerItem$lambda$8 = XODiscoveryPickerSheetFragmentKt.PickerItem$lambda$8(XODiscoveryPickerUIModel.Item.this, smithersContext, z, z2, (Composer) obj, ((Integer) obj2).intValue());
                    return PickerItem$lambda$8;
                }
            }, startRestartGroup, 54);
            if (z2) {
                startRestartGroup.startReplaceGroup(1925728623);
                startRestartGroup.endReplaceGroup();
                function0 = null;
            } else {
                startRestartGroup.startReplaceGroup(1925784671);
                ComposerKt.sourceInformation(startRestartGroup, "189@8021L724");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1031953835, "CC(remember):XODiscoveryPickerSheetFragment.kt#9igjgp");
                boolean z3 = ((i2 & b.p) == 32) | ((i2 & 57344) == 16384);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z3 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit PickerItem$lambda$10$lambda$9;
                            PickerItem$lambda$10$lambda$9 = XODiscoveryPickerSheetFragmentKt.PickerItem$lambda$10$lambda$9(XODiscoveryPickerUIModel.Item.this, function2);
                            return PickerItem$lambda$10$lambda$9;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endReplaceGroup();
            }
            QuickActionListItemKt.QuickActionListItem(rememberComposableLambda, rememberComposableLambda2, null, null, function0, null, false, false, startRestartGroup, 54, 236);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PickerItem$lambda$11;
                    PickerItem$lambda$11 = XODiscoveryPickerSheetFragmentKt.PickerItem$lambda$11(SmithersContext.this, item, z, z2, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PickerItem$lambda$11;
                }
            });
        }
    }

    public static final Unit PickerItem$lambda$7(XODiscoveryPickerUIModel.Item item, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C140@5757L24,140@5721L61:XODiscoveryPickerSheetFragment.kt#fgoeut");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745360896, i, -1, "com.moneyfarm.sections.quickactions.PickerItem.<anonymous> (XODiscoveryPickerSheetFragment.kt:140)");
            }
            TextKt.m2626Text4IGK_g(item.getName(), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z, 0L, null, 0L, null, null, composer, 6, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit PickerItem$lambda$8(XODiscoveryPickerUIModel.Item item, SmithersContext smithersContext, boolean z, boolean z2, Composer composer, int i) {
        String str;
        String repeat;
        boolean z3;
        ComposerKt.sourceInformation(composer, "C184@7888L35,184@7857L67:XODiscoveryPickerSheetFragment.kt#fgoeut");
        boolean z4 = true;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1429591201, i, -1, "com.moneyfarm.sections.quickactions.PickerItem.<anonymous> (XODiscoveryPickerSheetFragment.kt:142)");
            }
            if (item instanceof XODiscoveryPickerUIModel.Item.XoApplication) {
                str = isNotAttached.getDescription(((XODiscoveryPickerUIModel.Item.XoApplication) item).getXoProductEntity().getValue()) + " • " + smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13474getDashboardShareInvestingSelectorModalPortfolioDraftJxLJQgU(), new MfSParam[0]);
            } else if (item instanceof XODiscoveryPickerUIModel.Item.Portfolio) {
                XODiscoveryPickerUIModel.Item.Portfolio portfolio = (XODiscoveryPickerUIModel.Item.Portfolio) item;
                LiveDataResult<BigDecimal> tradableCash = portfolio.getTradableCash();
                if ((tradableCash instanceof LiveDataResult.ErrorException) || (tradableCash instanceof LiveDataResult.Failure)) {
                    str = smithersContext.mo10998smithersCeaDx_A(portfolio.m20637getPortfolioTypeLabelJxLJQgU(), new MfSParam[0]);
                } else if (tradableCash instanceof LiveDataResult.Loading) {
                    repeat = StringsKt.repeat(StringUtils.SPACE, 50);
                    z3 = true;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if (!z3 && !z2) {
                        z4 = false;
                    }
                    TextKt.m2626Text4IGK_g(repeat, MfShimmerKt.m12098mfShimmerFAJjwEA(companion, z4, 0L, null, 0L, null, null, composer, 6, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    if (!(tradableCash instanceof LiveDataResult.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{smithersContext.mo10998smithersCeaDx_A(portfolio.m20637getPortfolioTypeLabelJxLJQgU(), new MfSParam[0]), z ? null : smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13473x5f00523c(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, (BigDecimal) ((LiveDataResult.Success) portfolio.getTradableCash()).getData(), false, null, 6, null)))}), " • ", null, null, 0, null, null, 62, null);
                }
            } else {
                if (!(item instanceof XODiscoveryPickerUIModel.Item.AdviceXApplication)) {
                    throw new NoWhenBranchMatchedException();
                }
                str = isNotAttached.getDescription(ProductEntity.GiaAdviceAndExecution) + " • " + smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13474getDashboardShareInvestingSelectorModalPortfolioDraftJxLJQgU(), new MfSParam[0]);
            }
            repeat = str;
            z3 = false;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            if (!z3) {
                z4 = false;
            }
            TextKt.m2626Text4IGK_g(repeat, MfShimmerKt.m12098mfShimmerFAJjwEA(companion2, z4, 0L, null, 0L, null, null, composer, 6, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit PickerItem$lambda$10$lambda$9(XODiscoveryPickerUIModel.Item item, Function2 function2) {
        Pair pair;
        if (item instanceof XODiscoveryPickerUIModel.Item.XoApplication) {
            pair = TuplesKt.to(new AppRoute.RouteToDiscoverXOProduct(((XODiscoveryPickerUIModel.Item.XoApplication) item).getXoProductEntity(), null, null, 6, null), new TrackableEvent.ShareInvestingSelectDiscoverInstruments());
        } else if (item instanceof XODiscoveryPickerUIModel.Item.Portfolio) {
            XODiscoveryPickerUIModel.Item.Portfolio portfolio = (XODiscoveryPickerUIModel.Item.Portfolio) item;
            pair = TuplesKt.to(new AppRoute.RouteToDiscoverXOPortfolio(portfolio.getProductId(), portfolio.getPortfolioId(), null, 4, null), new TrackableEvent.ShareInvestingSelectDiscoverInstruments());
        } else {
            if (!(item instanceof XODiscoveryPickerUIModel.Item.AdviceXApplication)) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(new AppRoute.RouteToDiscoverGSProduct(null, 1, null), null);
        }
        function2.invoke(pair.component1(), (TrackableEvent.ShareInvestingSelectDiscoverInstruments) pair.component2());
        return Unit.INSTANCE;
    }

    public static final Unit ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(final List list, final SmithersContext smithersContext, final XODiscoveryPickerUIModel xODiscoveryPickerUIModel, final boolean z, final Function2 function2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final XODiscoveryPickerSheetFragmentKt$ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$1 xODiscoveryPickerSheetFragmentKt$ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(XODiscoveryPickerUIModel.Item item) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((XODiscoveryPickerUIModel.Item) obj);
            }
        };
        LazyColumn.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragmentKt$ShareInvestingDiscoveryPickerSheet$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$$inlined$items$default$4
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
                XODiscoveryPickerUIModel.Item item = (XODiscoveryPickerUIModel.Item) list.get(i);
                composer.startReplaceGroup(-2119696713);
                ComposerKt.sourceInformation(composer, "CN(it)*124@5143L285:XODiscoveryPickerSheetFragment.kt#fgoeut");
                SmithersContext smithersContext2 = smithersContext;
                XODiscoveryPickerUIModel xODiscoveryPickerUIModel2 = xODiscoveryPickerUIModel;
                XODiscoveryPickerSheetFragmentKt.PickerItem(smithersContext2, item, xODiscoveryPickerUIModel2 != null && xODiscoveryPickerUIModel2.getPrivateMode(), z, function2, composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}
