package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PageSize;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: CuratedCollectionsCarousel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0081\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010\u001fR\u0015\u0010\u0004\u001a\u00020\u00058Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/CuratedCollectionsCarousel;", "", "<init>", "()V", "LargeImageSize", "Landroidx/compose/ui/unit/Dp;", "getLargeImageSize-D9Ej5fM", "()F", "PreviewEntries", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections$Item;", "getPreviewEntries$annotations", "getPreviewEntries", "()Ljava/util/List;", "ShimmerEntries", "getShimmerEntries", "invoke", "", "collections", "onCollectionClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "shimmer", "", "invoke$app_playStoreRelease", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "LargeImageCard", "collection", "onClick", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections$Item;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CuratedCollectionsCarousel {
    public static final int $stable = 0;
    public static final CuratedCollectionsCarousel INSTANCE = new CuratedCollectionsCarousel();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeImageCard$lambda$10(CuratedCollectionsCarousel curatedCollectionsCarousel, XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item item, Function0 function0, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        curatedCollectionsCarousel.LargeImageCard(item, function0, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getPreviewEntries$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6(CuratedCollectionsCarousel curatedCollectionsCarousel, List list, Function1 function1, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        curatedCollectionsCarousel.invoke$app_playStoreRelease(list, function1, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private CuratedCollectionsCarousel() {
    }

    public final List<XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item> getPreviewEntries() {
        return CollectionsKt.listOf((Object[]) new XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item[]{new XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item("", "Curated stuff", DSExtensionsKt.LOREM_IPSUM_LONG, null), new XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item("", "More curated stuff", DSExtensionsKt.LOREM_IPSUM_LONG, null)});
    }

    public final List<XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item> getShimmerEntries() {
        XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item item = new XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item("", StringsKt.repeat(StringUtils.SPACE, 32), StringsKt.repeat(StringUtils.SPACE, 200), null);
        return CollectionsKt.listOf((Object[]) new XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item[]{item, item});
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void invoke$app_playStoreRelease(final List<XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item> collections, final Function1<? super XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item, Unit> onCollectionClick, Modifier modifier, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        final boolean z2;
        final Modifier.Companion companion;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(collections, "collections");
        Intrinsics.checkNotNullParameter(onCollectionClick, "onCollectionClick");
        Composer startRestartGroup = composer.startRestartGroup(1391386866);
        ComposerKt.sourceInformation(startRestartGroup, "C(invoke)N(collections,onCollectionClick,modifier,shimmer)76@2872L918,74@2787L1003:CuratedCollectionsCarousel.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(collections) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onCollectionClick) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
                if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    companion = modifier2;
                } else {
                    companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1391386866, i3, -1, "com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel.invoke (CuratedCollectionsCarousel.kt:73)");
                    }
                    CompositionLocalKt.CompositionLocalProvider(OverscrollKt.getLocalOverscrollFactory().provides(null), ComposableLambdaKt.rememberComposableLambda(1120003506, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit invoke$lambda$5;
                            invoke$lambda$5 = CuratedCollectionsCarousel.invoke$lambda$5(collections, companion, z2, onCollectionClick, (Composer) obj, ((Integer) obj2).intValue());
                            return invoke$lambda$5;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                final boolean z3 = z2;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit invoke$lambda$6;
                            invoke$lambda$6 = CuratedCollectionsCarousel.invoke$lambda$6(CuratedCollectionsCarousel.this, collections, onCollectionClick, companion, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return invoke$lambda$6;
                        }
                    });
                    return;
                }
                return;
            }
            z2 = z;
            if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            }
            final boolean z32 = z2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
        }
        final boolean z322 = z2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5(final List list, Modifier modifier, final boolean z, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C77@2922L20,77@2903L39,90@3512L268,79@2956L824:CuratedCollectionsCarousel.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1120003506, i, -1, "com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel.invoke.<anonymous> (CuratedCollectionsCarousel.kt:77)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1713420410, "CC(remember):CuratedCollectionsCarousel.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(list);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int size;
                        size = list.size();
                        return Integer.valueOf(size);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PagerKt.m1525HorizontalPager8jOkeI(PagerStateKt.rememberPagerState(0, 0.0f, (Function0) rememberedValue, composer, 0, 3), modifier, PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), list.size() > 1 ? CustomPageSize.INSTANCE : PageSize.Fill.INSTANCE, 0, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Alignment.INSTANCE.getTop(), null, !z, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-777254989, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit invoke$lambda$5$lambda$4;
                    invoke$lambda$5$lambda$4 = CuratedCollectionsCarousel.invoke$lambda$5$lambda$4(list, function1, z, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return invoke$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 1572864, 24576, 16016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(List list, final Function1 function1, boolean z, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation(composer, "CN(it)95@3676L33,93@3580L186:CuratedCollectionsCarousel.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-777254989, i2, -1, "com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel.invoke.<anonymous>.<anonymous> (CuratedCollectionsCarousel.kt:91)");
        }
        final XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item item = (XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item) list.get(i);
        CuratedCollectionsCarousel curatedCollectionsCarousel = INSTANCE;
        XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item item2 = (XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item) list.get(i);
        ComposerKt.sourceInformationMarkerStart(composer, 382270356, "CC(remember):CuratedCollectionsCarousel.kt#9igjgp");
        boolean changed = composer.changed(function1) | composer.changed(item);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2;
                    invoke$lambda$5$lambda$4$lambda$3$lambda$2 = CuratedCollectionsCarousel.invoke$lambda$5$lambda$4$lambda$3$lambda$2(Function1.this, item);
                    return invoke$lambda$5$lambda$4$lambda$3$lambda$2;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        curatedCollectionsCarousel.LargeImageCard(item2, (Function0) rememberedValue, null, z, composer, 24576, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(Function1 function1, XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item item) {
        function1.invoke(item);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void LargeImageCard(final XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item item, final Function0<Unit> function0, Modifier modifier, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function02;
        Modifier modifier2;
        int i4;
        boolean z2;
        final Modifier modifier3;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        final boolean z4;
        Modifier modifier4;
        Composer startRestartGroup = composer.startRestartGroup(2126030702);
        ComposerKt.sourceInformation(startRestartGroup, "C(LargeImageCard)N(collection,onClick,modifier,shimmer)107@4091L1628,103@3943L1776:CuratedCollectionsCarousel.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(item) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            function02 = function0;
            i3 |= startRestartGroup.changedInstance(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
                if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z3 = z2;
                } else {
                    if (i5 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        z4 = false;
                    } else {
                        z4 = false;
                        modifier4 = modifier2;
                    }
                    if (i4 == 0) {
                        z4 = z2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2126030702, i3, -1, "com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel.LargeImageCard (CuratedCollectionsCarousel.kt:103)");
                    }
                    Modifier modifier5 = modifier4;
                    CardSimpleKt.CardSimple(ClickableKt.m687clickableoSLSa3U$default(modifier4, false, null, null, null, function02, 15, null), CardBorder.Default.INSTANCE, CardStyle.Tertiary.INSTANCE, ComposableLambdaKt.rememberComposableLambda(1880051680, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit LargeImageCard$lambda$9;
                            LargeImageCard$lambda$9 = CuratedCollectionsCarousel.LargeImageCard$lambda$9(XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item.this, z4, (Composer) obj, ((Integer) obj2).intValue());
                            return LargeImageCard$lambda$9;
                        }
                    }, startRestartGroup, 54), startRestartGroup, (CardStyle.Tertiary.$stable << 6) | 3120, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z4;
                    modifier3 = modifier5;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit LargeImageCard$lambda$10;
                            LargeImageCard$lambda$10 = CuratedCollectionsCarousel.LargeImageCard$lambda$10(CuratedCollectionsCarousel.this, item, function0, modifier3, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return LargeImageCard$lambda$10;
                        }
                    });
                    return;
                }
                return;
            }
            z2 = z;
            if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeImageCard$lambda$9(XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item item, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C108@4101L1612:CuratedCollectionsCarousel.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1880051680, i, -1, "com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel.LargeImageCard.<anonymous> (CuratedCollectionsCarousel.kt:108)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, bottom, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1718240915, "C113@4349L6,115@4376L1056,140@5460L243:CuratedCollectionsCarousel.kt#6i9sck");
            CornerBasedShape medium = MoneyfarmTheme.INSTANCE.getShapes(composer, MoneyfarmTheme.$stable).getMedium();
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1302500387, "C121@4636L40,122@4721L6,123@4791L10,119@4542L284,129@5011L132,133@5188L6,137@5384L10,125@4843L575:CuratedCollectionsCarousel.kt#6i9sck");
            CornerBasedShape cornerBasedShape = medium;
            TextKt.m2626Text4IGK_g(item.getCollectionTitle(), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z, 0L, cornerBasedShape, 0L, null, null, composer, 6, 58), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65528);
            String description = item.getDescription();
            if (description == null) {
                description = "";
            }
            TextKt.m2626Text4IGK_g(description, MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), z, 0L, cornerBasedShape, 0L, null, null, composer, 6, 58), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m8756getEllipsisgIe3tQ8(), false, 4, 4, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 27696, 38904);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            XOPageCommonUI.INSTANCE.m19309RemoteIconhYmLsZ8(item.getIcon(), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(116)), 0L, cornerBasedShape, z, null, composer, 12582960, 72);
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

    /* renamed from: getLargeImageSize-D9Ej5fM, reason: not valid java name */
    private final float m19185getLargeImageSizeD9Ej5fM() {
        return Dp.m8848constructorimpl(116);
    }
}
