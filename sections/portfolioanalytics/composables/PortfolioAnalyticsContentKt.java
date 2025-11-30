package com.moneyfarm.sections.portfolioanalytics.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.TextFieldImplKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.core.utils.EmptyStateExtensionsKt;
import com.moneyfarm.ds.composables.BorderedListKt;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.composables.charts.PieChartKt;
import com.moneyfarm.ds.composables.models.BorderedListData;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.PieChartData;
import com.moneyfarm.ds.composables.shapes.DonutShape;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: PortfolioAnalyticsContent.kt */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aÄ\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010 \u001a\r\u0010!\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010 \u001a\r\u0010\"\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010 \u001a\r\u0010#\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010 \u001a\r\u0010$\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010 \u001a\r\u0010%\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010 \u001a\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003H\u0007¨\u0006'"}, d2 = {"PortfolioAnalyticsContent", "", "pieChartData", "", "Lcom/moneyfarm/ds/composables/models/PieChartData;", "segmentedControlItems", "", "segmentedControlSelectedItem", "", "onSegmentedControlItemSelected", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "borderedListData", "Lcom/moneyfarm/ds/composables/models/BorderedListData;", "onBorderedListAction", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Item;", "modifier", "Landroidx/compose/ui/Modifier;", "loading", "", "error", "privateMode", "footer", "segmentedControlWidth", "Landroidx/compose/ui/unit/Dp;", "onErrorRetry", "Lkotlin/Function0;", "PortfolioAnalyticsContent--luiLJQ", "(Ljava/util/List;Ljava/util/List;ILkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZZLjava/lang/String;Landroidx/compose/ui/unit/Dp;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "PortfolioAnalyticsContentSuccessData", "(Landroidx/compose/runtime/Composer;I)V", "PortfolioAnalyticsContentSuccessPreview", "PortfolioAnalyticsContentLoadingData", "PortfolioAnalyticsContentLoadingPreview", "PortfolioAnalyticsContentErrorData", "PortfolioAnalyticsContentErrorPreview", "previewData", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioAnalyticsContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentErrorData$lambda$29(int i, Composer composer, int i2) {
        PortfolioAnalyticsContentErrorData(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentErrorPreview$lambda$30(int i, Composer composer, int i2) {
        PortfolioAnalyticsContentErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentLoadingData$lambda$21(int i, Composer composer, int i2) {
        PortfolioAnalyticsContentLoadingData(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentLoadingPreview$lambda$22(int i, Composer composer, int i2) {
        PortfolioAnalyticsContentLoadingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentSuccessData$lambda$13(int i, Composer composer, int i2) {
        PortfolioAnalyticsContentSuccessData(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentSuccessPreview$lambda$14(int i, Composer composer, int i2) {
        PortfolioAnalyticsContentSuccessPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContent__luiLJQ$lambda$6(List list, List list2, int i, Function1 function1, List list3, Function1 function12, Modifier modifier, boolean z, boolean z2, boolean z3, String str, Dp dp, Function0 function0, int i2, int i3, int i4, Composer composer, int i5) {
        m20414PortfolioAnalyticsContentluiLJQ(list, list2, i, function1, list3, function12, modifier, z, z2, z3, str, dp, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021e  */
    /* renamed from: PortfolioAnalyticsContent--luiLJQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m20414PortfolioAnalyticsContentluiLJQ(final List<PieChartData> pieChartData, final List<String> segmentedControlItems, final int i, final Function1<? super Integer, Unit> onSegmentedControlItemSelected, final List<? extends BorderedListData> borderedListData, final Function1<? super BorderedListData.Item, Unit> onBorderedListAction, Modifier modifier, boolean z, boolean z2, boolean z3, final String str, Dp dp, final Function0<Unit> onErrorRetry, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Composer composer2;
        final boolean z4;
        final boolean z5;
        final Dp dp2;
        final Modifier modifier3;
        final boolean z6;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(pieChartData, "pieChartData");
        Intrinsics.checkNotNullParameter(segmentedControlItems, "segmentedControlItems");
        Intrinsics.checkNotNullParameter(onSegmentedControlItemSelected, "onSegmentedControlItemSelected");
        Intrinsics.checkNotNullParameter(borderedListData, "borderedListData");
        Intrinsics.checkNotNullParameter(onBorderedListAction, "onBorderedListAction");
        Intrinsics.checkNotNullParameter(onErrorRetry, "onErrorRetry");
        Composer startRestartGroup = composer.startRestartGroup(-270228700);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioAnalyticsContent)N(pieChartData,segmentedControlItems,segmentedControlSelectedItem,onSegmentedControlItemSelected,borderedListData,onBorderedListAction,modifier,loading,error,privateMode,footer,segmentedControlWidth:c#ui.unit.Dp,onErrorRetry)58@2509L2422,55@2426L2505:PortfolioAnalyticsContent.kt#9ovmz3");
        if ((i2 & 6) == 0) {
            i5 = (startRestartGroup.changedInstance(pieChartData) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= startRestartGroup.changedInstance(segmentedControlItems) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i6 = i;
            i5 |= startRestartGroup.changed(i6) ? 256 : 128;
        } else {
            i6 = i;
        }
        if ((i2 & 3072) == 0) {
            i5 |= startRestartGroup.changedInstance(onSegmentedControlItemSelected) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= startRestartGroup.changedInstance(borderedListData) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= startRestartGroup.changedInstance(onBorderedListAction) ? 131072 : 65536;
        }
        int i14 = i4 & 64;
        if (i14 != 0) {
            i5 |= 1572864;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i2 & 1572864) == 0) {
                i5 |= startRestartGroup.changed(modifier2) ? 1048576 : 524288;
            }
        }
        int i15 = i4 & 128;
        if (i15 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            i5 |= startRestartGroup.changed(z) ? 8388608 : 4194304;
        }
        int i16 = i4 & 256;
        if (i16 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            i7 = i16;
            i5 |= startRestartGroup.changed(z2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            i8 = i4 & 512;
            if (i8 == 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                i9 = i8;
                i5 |= startRestartGroup.changed(z3) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                if ((i3 & 6) == 0) {
                    i10 = i3 | (startRestartGroup.changed(str) ? 4 : 2);
                } else {
                    i10 = i3;
                }
                i11 = i4 & 2048;
                if (i11 != 0) {
                    i10 |= 48;
                } else if ((i3 & 48) == 0) {
                    i12 = i11;
                    i10 |= startRestartGroup.changed(dp) ? 32 : 16;
                    if ((i3 & 384) == 0) {
                        i10 |= startRestartGroup.changedInstance(onErrorRetry) ? 256 : 128;
                    }
                    i13 = i10;
                    if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i13 & 147) != 146, i5 & 1)) {
                        composer2 = startRestartGroup;
                        composer2.skipToGroupEnd();
                        z4 = z;
                        z5 = z2;
                        dp2 = dp;
                        modifier3 = modifier2;
                        z6 = z3;
                    } else {
                        Modifier modifier4 = i14 != 0 ? Modifier.INSTANCE : modifier2;
                        final boolean z7 = i15 != 0 ? false : z;
                        boolean z8 = i7 != 0 ? false : z2;
                        z6 = i9 != 0 ? false : z3;
                        final Dp dp3 = i12 != 0 ? null : dp;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-270228700, i5, i13, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContent (PortfolioAnalyticsContent.kt:54)");
                        }
                        int i17 = i5;
                        final boolean z9 = z8;
                        final int i18 = i6;
                        Dp dp4 = dp3;
                        z4 = z7;
                        z5 = z9;
                        composer2 = startRestartGroup;
                        Modifier modifier5 = modifier4;
                        CardSimpleKt.CardSimple(modifier5, CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-163245966, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit PortfolioAnalyticsContent__luiLJQ$lambda$5;
                                PortfolioAnalyticsContent__luiLJQ$lambda$5 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContent__luiLJQ$lambda$5(pieChartData, dp3, segmentedControlItems, i18, onSegmentedControlItemSelected, z7, z9, onErrorRetry, borderedListData, z6, onBorderedListAction, str, (Composer) obj, ((Integer) obj2).intValue());
                                return PortfolioAnalyticsContent__luiLJQ$lambda$5;
                            }
                        }, startRestartGroup, 54), composer2, ((i17 >> 18) & 14) | 3120, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier5;
                        dp2 = dp4;
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit PortfolioAnalyticsContent__luiLJQ$lambda$6;
                                PortfolioAnalyticsContent__luiLJQ$lambda$6 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContent__luiLJQ$lambda$6(pieChartData, segmentedControlItems, i, onSegmentedControlItemSelected, borderedListData, onBorderedListAction, modifier3, z4, z5, z6, str, dp2, onErrorRetry, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                return PortfolioAnalyticsContent__luiLJQ$lambda$6;
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 = i11;
                if ((i3 & 384) == 0) {
                }
                i13 = i10;
                if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i13 & 147) != 146, i5 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i9 = i8;
            if ((i3 & 6) == 0) {
            }
            i11 = i4 & 2048;
            if (i11 != 0) {
            }
            i12 = i11;
            if ((i3 & 384) == 0) {
            }
            i13 = i10;
            if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i13 & 147) != 146, i5 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i7 = i16;
        i8 = i4 & 512;
        if (i8 == 0) {
        }
        i9 = i8;
        if ((i3 & 6) == 0) {
        }
        i11 = i4 & 2048;
        if (i11 != 0) {
        }
        i12 = i11;
        if ((i3 & 384) == 0) {
        }
        i13 = i10;
        if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i13 & 147) != 146, i5 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x017d, code lost:
    
        if (r0 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit PortfolioAnalyticsContent__luiLJQ$lambda$5(List list, Dp dp, List list2, int i, Function1 function1, boolean z, boolean z2, Function0 function0, List list3, boolean z3, Function1 function12, String str, Composer composer, int i2) {
        int i3;
        Modifier fillMaxWidth$default;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C59@2519L2406:PortfolioAnalyticsContent.kt#9ovmz3");
        if (!composer2.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-163245966, i2, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContent.<anonymous> (PortfolioAnalyticsContent.kt:59)");
            }
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, centerHorizontally, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1222paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -510848380, "C69@2896L437,83@3347L391:PortfolioAnalyticsContent.kt#9ovmz3");
            composer2.startReplaceGroup(-986308841);
            ComposerKt.sourceInformation(composer2, "");
            Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(TextFieldImplKt.AnimationDuration));
            if (z) {
                composer2.startReplaceGroup(-26786270);
                ComposerKt.sourceInformation(composer2, "74@3073L63");
                i3 = 24;
                m1273size3ABfNKs = MfShimmerKt.m12098mfShimmerFAJjwEA(m1273size3ABfNKs, true, 0L, new DonutShape(Dp.m8848constructorimpl(24), null), 0L, null, null, composer, 48, 58);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                i3 = 24;
                composer2.startReplaceGroup(-26661278);
                composer2.endReplaceGroup();
            }
            composer2.endReplaceGroup();
            PieChartKt.m12291PieChartuFdPcIQ(list, Dp.m8848constructorimpl(i3), m1273size3ABfNKs, composer2, 48, 0);
            if (dp != null) {
                fillMaxWidth$default = SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, dp.m8862unboximpl());
            }
            fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            SegmentedControlKt.SegmentedControl(Variant.Secondary.INSTANCE, list2, fillMaxWidth$default, i, function1, composer, Variant.Secondary.$stable, 0);
            if (z) {
                composer.startReplaceGroup(-510024060);
                ComposerKt.sourceInformation(composer, "94@3786L130");
                BorderedListKt.BorderedListSkeleton(5, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 54, 0);
                composer.endReplaceGroup();
            } else if (z2) {
                composer.startReplaceGroup(-509864751);
                ComposerKt.sourceInformation(composer, "103@4129L41,99@3943L245");
                EmptyStateKt.m12026EmptyState8iNrtrE(EmptyStateExtensionsKt.rememberError(EmptyStateData.INSTANCE, null, null, null, null, function0, composer, 6, 15), PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0, composer, EmptyStateData.Error.$stable, 4);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-509582217);
                ComposerKt.sourceInformation(composer, "107@4236L251");
                BorderedListKt.BorderedList(list3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), z3, function12, composer, 48, 0);
                String str2 = str;
                String str3 = (str2 == null || str2.length() == 0) ? null : str;
                if (str3 == null) {
                    composer.startReplaceGroup(-509258919);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-509258918);
                    ComposerKt.sourceInformation(composer, "*118@4741L6,119@4817L10,115@4581L280");
                    TextKt.m2626Text4IGK_g(str3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12687getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getFooter1(), composer, 48, 0, 65528);
                    composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void PortfolioAnalyticsContentSuccessData(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-130998140);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioAnalyticsContentSuccessData)155@5980L2,157@6057L2,159@6158L2,131@5015L1151:PortfolioAnalyticsContent.kt#9ovmz3");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-130998140, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentSuccessData (PortfolioAnalyticsContent.kt:130)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            List listOf = CollectionsKt.listOf((Object[]) new PieChartData[]{new PieChartData("Bonds", "", "34%", 34.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$PortfolioAnalyticsContentSuccessData$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer2, Integer num) {
                    return Color.m6094boximpl(m20415invokeWaAFU9c(composer2, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m20415invokeWaAFU9c(Composer composer2, int i2) {
                    composer2.startReplaceGroup(1826705604);
                    ComposerKt.sourceInformation(composer2, "C139@5310L6:PortfolioAnalyticsContent.kt#9ovmz3");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1826705604, i2, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentSuccessData.<anonymous> (PortfolioAnalyticsContent.kt:139)");
                    }
                    long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceGroup();
                    return m12414getMain0d7_KjU;
                }
            }), new PieChartData("Equity", "", "59%", 59.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$PortfolioAnalyticsContentSuccessData$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer2, Integer num) {
                    return Color.m6094boximpl(m20416invokeWaAFU9c(composer2, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m20416invokeWaAFU9c(Composer composer2, int i2) {
                    composer2.startReplaceGroup(130682245);
                    ComposerKt.sourceInformation(composer2, "C145@5535L6:PortfolioAnalyticsContent.kt#9ovmz3");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(130682245, i2, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentSuccessData.<anonymous> (PortfolioAnalyticsContent.kt:145)");
                    }
                    long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getAllocation().getEquity().m12422getMain0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceGroup();
                    return m12422getMain0d7_KjU;
                }
            }), new PieChartData("Cash and other", "", "7%", 7.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$PortfolioAnalyticsContentSuccessData$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer2, Integer num) {
                    return Color.m6094boximpl(m20417invokeWaAFU9c(composer2, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m20417invokeWaAFU9c(Composer composer2, int i2) {
                    composer2.startReplaceGroup(-1565341114);
                    ComposerKt.sourceInformation(composer2, "C151@5768L6:PortfolioAnalyticsContent.kt#9ovmz3");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1565341114, i2, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentSuccessData.<anonymous> (PortfolioAnalyticsContent.kt:151)");
                    }
                    long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceGroup();
                    return m12430getMain0d7_KjU;
                }
            })});
            List listOf2 = CollectionsKt.listOf((Object[]) new String[]{"Type", "Asset class", "Sectors", "Geography"});
            List<BorderedListData> previewData = previewData();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1335127514, "CC(remember):PortfolioAnalyticsContent.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PortfolioAnalyticsContentSuccessData$lambda$8$lambda$7;
                        PortfolioAnalyticsContentSuccessData$lambda$8$lambda$7 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentSuccessData$lambda$8$lambda$7(((Integer) obj).intValue());
                        return PortfolioAnalyticsContentSuccessData$lambda$8$lambda$7;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1335125050, "CC(remember):PortfolioAnalyticsContent.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PortfolioAnalyticsContentSuccessData$lambda$10$lambda$9;
                        PortfolioAnalyticsContentSuccessData$lambda$10$lambda$9 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentSuccessData$lambda$10$lambda$9((BorderedListData.Item) obj);
                        return PortfolioAnalyticsContentSuccessData$lambda$10$lambda$9;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1335121818, "CC(remember):PortfolioAnalyticsContent.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m20414PortfolioAnalyticsContentluiLJQ(listOf, listOf2, 1, function1, previewData, function12, fillMaxWidth$default, false, false, false, "Available cash is not included in portfolio analytics", null, (Function0) rememberedValue3, startRestartGroup, PieChartData.$stable | 1772976, 390, 2944);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsContentSuccessData$lambda$13;
                    PortfolioAnalyticsContentSuccessData$lambda$13 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentSuccessData$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioAnalyticsContentSuccessData$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentSuccessData$lambda$8$lambda$7(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentSuccessData$lambda$10$lambda$9(BorderedListData.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void PortfolioAnalyticsContentSuccessPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(212635830);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioAnalyticsContentSuccessPreview)166@6261L69:PortfolioAnalyticsContent.kt#9ovmz3");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(212635830, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentSuccessPreview (PortfolioAnalyticsContent.kt:165)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$PortfolioAnalyticsContentKt.INSTANCE.getLambda$1937264601$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsContentSuccessPreview$lambda$14;
                    PortfolioAnalyticsContentSuccessPreview$lambda$14 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentSuccessPreview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioAnalyticsContentSuccessPreview$lambda$14;
                }
            });
        }
    }

    public static final void PortfolioAnalyticsContentLoadingData(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(890423037);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioAnalyticsContentLoadingData)180@6715L2,182@6790L2,184@6891L2,174@6414L485:PortfolioAnalyticsContent.kt#9ovmz3");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(890423037, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentLoadingData (PortfolioAnalyticsContent.kt:173)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            List emptyList = CollectionsKt.emptyList();
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Type", "Asset class", "Sectors", "Geography"});
            List emptyList2 = CollectionsKt.emptyList();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 998058847, "CC(remember):PortfolioAnalyticsContent.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PortfolioAnalyticsContentLoadingData$lambda$16$lambda$15;
                        PortfolioAnalyticsContentLoadingData$lambda$16$lambda$15 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentLoadingData$lambda$16$lambda$15(((Integer) obj).intValue());
                        return PortfolioAnalyticsContentLoadingData$lambda$16$lambda$15;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 998061247, "CC(remember):PortfolioAnalyticsContent.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PortfolioAnalyticsContentLoadingData$lambda$18$lambda$17;
                        PortfolioAnalyticsContentLoadingData$lambda$18$lambda$17 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentLoadingData$lambda$18$lambda$17((BorderedListData.Item) obj);
                        return PortfolioAnalyticsContentLoadingData$lambda$18$lambda$17;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 998064479, "CC(remember):PortfolioAnalyticsContent.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m20414PortfolioAnalyticsContentluiLJQ(emptyList, listOf, 1, function1, emptyList2, function12, fillMaxWidth$default, true, false, false, "Available cash is not included in portfolio analytics", null, (Function0) rememberedValue3, startRestartGroup, 14380470, 390, 2816);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsContentLoadingData$lambda$21;
                    PortfolioAnalyticsContentLoadingData$lambda$21 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentLoadingData$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioAnalyticsContentLoadingData$lambda$21;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentLoadingData$lambda$16$lambda$15(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentLoadingData$lambda$18$lambda$17(BorderedListData.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void PortfolioAnalyticsContentLoadingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-472372323);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioAnalyticsContentLoadingPreview)191@6994L69:PortfolioAnalyticsContent.kt#9ovmz3");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-472372323, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentLoadingPreview (PortfolioAnalyticsContent.kt:190)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$PortfolioAnalyticsContentKt.INSTANCE.getLambda$1252256448$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsContentLoadingPreview$lambda$22;
                    PortfolioAnalyticsContentLoadingPreview$lambda$22 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentLoadingPreview$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioAnalyticsContentLoadingPreview$lambda$22;
                }
            });
        }
    }

    public static final void PortfolioAnalyticsContentErrorData(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1381179511);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioAnalyticsContentErrorData)205@7486L2,207@7561L2,209@7662L2,199@7154L516:PortfolioAnalyticsContent.kt#9ovmz3");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1381179511, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentErrorData (PortfolioAnalyticsContent.kt:198)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            List<PieChartData> empty_pie_chart_data = PortfolioAnalyticsUtils.INSTANCE.getEMPTY_PIE_CHART_DATA();
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Type", "Asset class", "Sectors", "Geography"});
            List emptyList = CollectionsKt.emptyList();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -168602197, "CC(remember):PortfolioAnalyticsContent.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PortfolioAnalyticsContentErrorData$lambda$24$lambda$23;
                        PortfolioAnalyticsContentErrorData$lambda$24$lambda$23 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentErrorData$lambda$24$lambda$23(((Integer) obj).intValue());
                        return PortfolioAnalyticsContentErrorData$lambda$24$lambda$23;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -168599797, "CC(remember):PortfolioAnalyticsContent.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PortfolioAnalyticsContentErrorData$lambda$26$lambda$25;
                        PortfolioAnalyticsContentErrorData$lambda$26$lambda$25 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentErrorData$lambda$26$lambda$25((BorderedListData.Item) obj);
                        return PortfolioAnalyticsContentErrorData$lambda$26$lambda$25;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -168596565, "CC(remember):PortfolioAnalyticsContent.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m20414PortfolioAnalyticsContentluiLJQ(empty_pie_chart_data, listOf, 1, function1, emptyList, function12, fillMaxWidth$default, false, true, false, "Available cash is not included in portfolio analytics", null, (Function0) rememberedValue3, startRestartGroup, 102460848, 390, 2688);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsContentErrorData$lambda$29;
                    PortfolioAnalyticsContentErrorData$lambda$29 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentErrorData$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioAnalyticsContentErrorData$lambda$29;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentErrorData$lambda$24$lambda$23(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsContentErrorData$lambda$26$lambda$25(BorderedListData.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void PortfolioAnalyticsContentErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2015803281);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioAnalyticsContentErrorPreview)216@7763L67:PortfolioAnalyticsContent.kt#9ovmz3");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2015803281, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentErrorPreview (PortfolioAnalyticsContent.kt:215)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$PortfolioAnalyticsContentKt.INSTANCE.getLambda$1007543156$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsContentErrorPreview$lambda$30;
                    PortfolioAnalyticsContentErrorPreview$lambda$30 = PortfolioAnalyticsContentKt.PortfolioAnalyticsContentErrorPreview$lambda$30(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioAnalyticsContentErrorPreview$lambda$30;
                }
            });
        }
    }

    public static final List<BorderedListData> previewData() {
        return CollectionsKt.listOf((Object[]) new BorderedListData.WrapperItem[]{new BorderedListData.WrapperItem(new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$previewData$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20418invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20418invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-667583552);
                ComposerKt.sourceInformation(composer, "C224@7961L6:PortfolioAnalyticsContent.kt#9ovmz3");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-667583552, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.previewData.<anonymous> (PortfolioAnalyticsContent.kt:224)");
                }
                long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12422getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12422getMain0d7_KjU;
            }
        }, CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Primary, "Equity", "59%", null, null, null, null, CollectionsKt.listOf((Object[]) new BorderedListData.Item[]{new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Emerging Markets Equity", "26.55%", null, null, null, new BorderedListData.Action.Expandable(false), CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Hidden item", "", null, null, null, null, null, 248, null)), 56, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Developed Markets Equity", "32.45%", null, null, null, new BorderedListData.Action.Expandable(false), CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Hidden item", "", null, null, null, null, null, 248, null)), 56, null)}), MenuKt.InTransitionDuration, null))), new BorderedListData.WrapperItem(new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$previewData$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20419invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20419invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(1685205279);
                ComposerKt.sourceInformation(composer, "C262@9400L6:PortfolioAnalyticsContent.kt#9ovmz3");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1685205279, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.previewData.<anonymous> (PortfolioAnalyticsContent.kt:262)");
                }
                long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12414getMain0d7_KjU;
            }
        }, CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Primary, "Bonds", "34%", null, null, null, null, CollectionsKt.listOf((Object[]) new BorderedListData.Item[]{new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Money Market & short-term Gov. Bonds", "18.86%", null, null, null, new BorderedListData.Action.Expandable(false), CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Hidden item", "", null, null, null, null, null, 248, null)), 56, null), new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Inflation Linked Bonds", "15.14%", null, null, null, new BorderedListData.Action.Expandable(false), CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Hidden item", "", null, null, null, null, null, 248, null)), 56, null)}), MenuKt.InTransitionDuration, null))), new BorderedListData.WrapperItem(new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsContentKt$previewData$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20420invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20420invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-256973186);
                ComposerKt.sourceInformation(composer, "C300@10847L6:PortfolioAnalyticsContent.kt#9ovmz3");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-256973186, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.previewData.<anonymous> (PortfolioAnalyticsContent.kt:300)");
                }
                long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12430getMain0d7_KjU;
            }
        }, CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Primary, "Cash and other", "7%", null, null, null, null, CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Commodities and Real Estate", "7%", null, null, null, new BorderedListData.Action.Expandable(false), CollectionsKt.listOf(new BorderedListData.Item(BorderedListData.Item.Style.Secondary, "Hidden item", "", null, null, null, null, null, 248, null)), 56, null)), MenuKt.InTransitionDuration, null)))});
    }
}
