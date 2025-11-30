package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.ProgressIndicatorKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.paging.LoadState;
import androidx.paging.PagingLoggerKt;
import androidx.paging.compose.LazyPagingItems;
import androidx.paging.compose.LazyPagingItemsKt;
import androidx.profileinstaller.ProfileVerifier;
import coil3.compose.AsyncImagePainter;
import coil3.compose.SingletonAsyncImageKt;
import coil3.compose.SingletonSubcomposeAsyncImageKt;
import coil3.compose.SubcomposeAsyncImageKt;
import coil3.compose.SubcomposeAsyncImageScope;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.PaddingUtilsKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.ListItemKt;
import com.moneyfarm.ds.composables.MfChipGroupKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.MiniCardPreviewKt;
import com.moneyfarm.ds.composables.SliceModifierKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmColors;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.PerformanceUtilsKt;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentModel;
import com.moneyfarm.sections.instrument.discovery.XOPagingUIModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Device;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: XOPageCommonUI.kt */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0012JË\u0001\u0010\u0013\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u001b\u0018\u00010\u001a2!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u000e0\u001d2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0#2&\u0010$\u001a\"\u0012\u0013\u0012\u0011H\u0014¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u000e0\u001d¢\u0006\u0002\b&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001e2)\u0010(\u001a%\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0#\u0012\u0004\u0012\u00020\u000e0)¢\u0006\u0002\b&H\u0007¢\u0006\u0002\u0010+J%\u0010,\u001a\u00020\u000e2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0#2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010.J¹\u0001\u0010/\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010\u001e2\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u001b002!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u000e0\u001d2&\u0010$\u001a\"\u0012\u0013\u0012\u0011H\u0014¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u000e0\u001d¢\u0006\u0002\b&2)\u0010(\u001a%\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0#\u0012\u0004\u0012\u00020\u000e0)¢\u0006\u0002\b&H\u0003¢\u0006\u0002\u00101JM\u00102\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u000207062\b\u00108\u001a\u0004\u0018\u00010\u00062\u0014\u00109\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u000e0\u001dH\u0007¢\u0006\u0002\u0010:J%\u0010;\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0#H\u0007¢\u0006\u0002\u0010<J\u0015\u0010=\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010>J\u0017\u0010?\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010@JU\u0010A\u001a\u00020\u000e2\b\u0010B\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010E\u001a\u00020F2\b\b\u0002\u0010G\u001a\u00020H2\b\b\u0002\u0010I\u001a\u00020J2\b\b\u0002\u0010K\u001a\u00020\u0016H\u0007¢\u0006\u0004\bL\u0010MJ7\u0010N\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020O2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010P\u001a\u00020J2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0#H\u0007¢\u0006\u0002\u0010QJQ\u0010R\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020J2\u0006\u0010T\u001a\u00020J2\b\u0010'\u001a\u0004\u0018\u00010\u001e2\u0006\u0010U\u001a\u00020V2\b\b\u0002\u0010W\u001a\u00020J2\b\b\u0002\u0010X\u001a\u00020J2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0#H\u0007¢\u0006\u0002\u0010YJ\r\u0010Z\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010[R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\t\u001a\u00020\n8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\\\u001a\u00020F*\u00020]8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006`²\u0006\n\u0010a\u001a\u00020bX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOPageCommonUI;", "", "<init>", "()V", "chipLabelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getChipLabelKey-RrGMBwU", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)Ljava/lang/String;", "TintedCollectionGroupIconPadding", "Landroidx/compose/ui/unit/Dp;", "getTintedCollectionGroupIconPadding-D9Ej5fM", "()F", "BindToParent", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryChildViewModel;", "parent", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryChildViewModel;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;Landroidx/compose/runtime/Composer;I)V", "Content", "CustomListItem", "modifier", "Landroidx/compose/ui/Modifier;", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "uiState", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "onInstrumentClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "id", "onRetryClick", "Lkotlin/Function0;", "customListItemContent", "item", "Landroidx/compose/runtime/Composable;", "searchQuery", "pagingErrorContent", "Lkotlin/Function3;", "Landroidx/paging/LoadState$Error;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/domain/entities/LiveDataResult;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;II)V", "SearchButton", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", PagingLoggerKt.LOG_TAG, "Lcom/moneyfarm/domain/entities/LiveDataResult$Success;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Ljava/lang/String;Lcom/moneyfarm/domain/entities/LiveDataResult$Success;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;II)V", "AssetTypeChips", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "supportedTypes", "", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel$AssetTypeConfig;", "selected", "onSelectionChange", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/core/strings/SmithersContext;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ErrorScreen", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "LoadingScreen", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "CollectionGroupCardShimmer", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RemoteIcon", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;", "contentDescription", "tintColour", "Landroidx/compose/ui/graphics/Color;", "shimmerShape", "Landroidx/compose/ui/graphics/Shape;", "forceShimmer", "", "imageContentModifier", "RemoteIcon-hYmLsZ8", "(Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CollectionGroupCard", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Item;", "singleLine", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Item;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "AssetItem", "isTop", "isBottom", "data", "Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;", "shimmer", "compactStyle", "(ZZLjava/lang/String;Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PromoIcon", "(Landroidx/compose/runtime/Composer;I)V", "getPerformanceColor", "", "getGetPerformanceColor", "(DLandroidx/compose/runtime/Composer;I)J", "app_playStoreRelease", "state", "Lcoil3/compose/AsyncImagePainter$State;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOPageCommonUI {
    public static final int $stable = 0;
    public static final XOPageCommonUI INSTANCE = new XOPageCommonUI();

    /* compiled from: XOPageCommonUI.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.ETF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 4;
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
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetItem$lambda$43(XOPageCommonUI xOPageCommonUI, boolean z, boolean z2, String str, XOAssetItemUIModel xOAssetItemUIModel, boolean z3, boolean z4, Function0 function0, int i, int i2, Composer composer, int i3) {
        xOPageCommonUI.AssetItem(z, z2, str, xOAssetItemUIModel, z3, z4, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTypeChips$lambda$18(XOPageCommonUI xOPageCommonUI, Modifier modifier, SmithersContext smithersContext, List list, AssetTypeEntity assetTypeEntity, Function1 function1, int i, int i2, Composer composer, int i3) {
        xOPageCommonUI.AssetTypeChips(modifier, smithersContext, list, assetTypeEntity, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BindToParent$lambda$1(XOPageCommonUI xOPageCommonUI, XODiscoveryChildViewModel xODiscoveryChildViewModel, XODiscoveryParentViewModel xODiscoveryParentViewModel, int i, Composer composer, int i2) {
        xOPageCommonUI.BindToParent(xODiscoveryChildViewModel, xODiscoveryParentViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroupCard$lambda$30(XOPageCommonUI xOPageCommonUI, XOCollectionGroupUIModel.Item item, Modifier modifier, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        xOPageCommonUI.CollectionGroupCard(item, modifier, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroupCardShimmer$lambda$22(XOPageCommonUI xOPageCommonUI, Modifier modifier, int i, int i2, Composer composer, int i3) {
        xOPageCommonUI.CollectionGroupCardShimmer(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$2(XOPageCommonUI xOPageCommonUI, Modifier modifier, PaddingValues paddingValues, LiveDataResult liveDataResult, Function1 function1, Function0 function0, Function3 function3, String str, Function5 function5, int i, int i2, Composer composer, int i3) {
        xOPageCommonUI.Content(modifier, paddingValues, liveDataResult, function1, function0, function3, str, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorScreen$lambda$19(XOPageCommonUI xOPageCommonUI, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        xOPageCommonUI.ErrorScreen(modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingScreen$lambda$21(XOPageCommonUI xOPageCommonUI, Modifier modifier, int i, Composer composer, int i2) {
        xOPageCommonUI.LoadingScreen(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Paging$lambda$10(XOPageCommonUI xOPageCommonUI, Modifier modifier, PaddingValues paddingValues, String str, LiveDataResult.Success success, Function1 function1, Function3 function3, Function5 function5, int i, int i2, Composer composer, int i3) {
        xOPageCommonUI.Paging(modifier, paddingValues, str, success, function1, function3, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromoIcon$lambda$44(XOPageCommonUI xOPageCommonUI, int i, Composer composer, int i2) {
        xOPageCommonUI.PromoIcon(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteIcon_hYmLsZ8$lambda$26(XOPageCommonUI xOPageCommonUI, RemoteIconUIModel remoteIconUIModel, String str, Modifier modifier, long j, Shape shape, boolean z, Modifier modifier2, int i, int i2, Composer composer, int i3) {
        xOPageCommonUI.m19309RemoteIconhYmLsZ8(remoteIconUIModel, str, modifier, j, shape, z, modifier2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchButton$lambda$3(XOPageCommonUI xOPageCommonUI, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        xOPageCommonUI.SearchButton(function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private XOPageCommonUI() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getChipLabelKey-RrGMBwU, reason: not valid java name */
    public final String m19307getChipLabelKeyRrGMBwU(AssetTypeEntity assetTypeEntity) {
        switch (WhenMappings.$EnumSwitchMapping$0[assetTypeEntity.ordinal()]) {
            case 1:
                return MfSSmithersKey.INSTANCE.m13565getDiscoverExecutionOnlySearchFilterEtfLabelJxLJQgU();
            case 2:
                return MfSSmithersKey.INSTANCE.m13556getDiscoverExecutionOnlySearchFilterBondLabelJxLJQgU();
            case 3:
                return MfSSmithersKey.INSTANCE.m13590getDiscoverExecutionOnlySearchFilterMutualFundLabelJxLJQgU();
            case 4:
                return MfSSmithersKey.INSTANCE.m13601getDiscoverExecutionOnlySearchFilterStockLabelJxLJQgU();
            case 5:
            case 6:
            case 7:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void BindToParent(final XODiscoveryChildViewModel xODiscoveryChildViewModel, final XODiscoveryParentViewModel parent, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(xODiscoveryChildViewModel, "<this>");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Composer startRestartGroup = composer.startRestartGroup(-1433814764);
        ComposerKt.sourceInformation(startRestartGroup, "C(BindToParent)N(parent)81@3715L7,83@3768L150,83@3742L176:XOPageCommonUI.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(xODiscoveryChildViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(parent) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1433814764, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.BindToParent (XOPageCommonUI.kt:80)");
            }
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Lifecycle lifecycle = ((LifecycleOwner) consume).getLifecycle();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 788520170, "CC(remember):XOPageCommonUI.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(parent) | startRestartGroup.changedInstance(lifecycle) | startRestartGroup.changedInstance(xODiscoveryChildViewModel);
            XOPageCommonUI$BindToParent$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new XOPageCommonUI$BindToParent$1$1(parent, lifecycle, xODiscoveryChildViewModel, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(lifecycle, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BindToParent$lambda$1;
                    BindToParent$lambda$1 = XOPageCommonUI.BindToParent$lambda$1(XOPageCommonUI.this, xODiscoveryChildViewModel, parent, i, (Composer) obj, ((Integer) obj2).intValue());
                    return BindToParent$lambda$1;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <CustomListItem> void Content(Modifier modifier, PaddingValues padding, final LiveDataResult<XOPagingUIModel<CustomListItem>> liveDataResult, final Function1<? super String, Unit> onInstrumentClick, final Function0<Unit> onRetryClick, final Function3<? super CustomListItem, ? super Composer, ? super Integer, Unit> customListItemContent, String str, final Function5<? super PaddingValues, ? super LoadState.Error, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> pagingErrorContent, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str2;
        PaddingValues paddingValues;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(onInstrumentClick, "onInstrumentClick");
        Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
        Intrinsics.checkNotNullParameter(customListItemContent, "customListItemContent");
        Intrinsics.checkNotNullParameter(pagingErrorContent, "pagingErrorContent");
        Composer startRestartGroup = composer.startRestartGroup(-1160043746);
        ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(modifier,padding,uiState,onInstrumentClick,onRetryClick,customListItemContent,searchQuery,pagingErrorContent):XOPageCommonUI.kt#6i9sck");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(padding) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(liveDataResult) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onInstrumentClick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onRetryClick) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(customListItemContent) ? 131072 : 65536;
        }
        int i5 = i2 & 64;
        if (i5 != 0) {
            i3 |= 1572864;
        } else if ((1572864 & i) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 1048576 : 524288;
            if ((12582912 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(pagingErrorContent) ? 8388608 : 4194304;
            }
            if ((100663296 & i) == 0) {
                i3 |= startRestartGroup.changed(this) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if (startRestartGroup.shouldExecute((38347923 & i3) == 38347922, i3 & 1)) {
                paddingValues = padding;
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                String str3 = i5 != 0 ? null : str2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1160043746, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.Content (XOPageCommonUI.kt:101)");
                }
                if ((liveDataResult instanceof LiveDataResult.ErrorException) || (liveDataResult instanceof LiveDataResult.Failure)) {
                    modifier4 = companion;
                    paddingValues = padding;
                    str2 = str3;
                    startRestartGroup.startReplaceGroup(1889475327);
                    ComposerKt.sourceInformation(startRestartGroup, "102@4498L97");
                    ErrorScreen(PaddingKt.padding(modifier4, paddingValues), onRetryClick, startRestartGroup, ((i3 >> 9) & b.p) | ((i3 >> 18) & 896), 0);
                    startRestartGroup.endReplaceGroup();
                } else if ((liveDataResult instanceof LiveDataResult.Loading) || liveDataResult == null) {
                    modifier4 = companion;
                    paddingValues = padding;
                    str2 = str3;
                    startRestartGroup.startReplaceGroup(1889480209);
                    ComposerKt.sourceInformation(startRestartGroup, "108@4652L51");
                    LoadingScreen(PaddingKt.padding(modifier4, paddingValues), startRestartGroup, (i3 >> 21) & b.p);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (!(liveDataResult instanceof LiveDataResult.Success)) {
                        startRestartGroup.startReplaceGroup(1889473065);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(1889483351);
                    ComposerKt.sourceInformation(startRestartGroup, "110@4742L313");
                    int i6 = (i3 & WebSocketProtocol.PAYLOAD_SHORT) | ((i3 >> 12) & 896) | ((i3 << 3) & 57344) | (458752 & i3);
                    int i7 = i3 >> 3;
                    Paging(companion, padding, str3, (LiveDataResult.Success) liveDataResult, onInstrumentClick, customListItemContent, pagingErrorContent, startRestartGroup, (i7 & 29360128) | i6 | (3670016 & i7), 0);
                    modifier4 = companion;
                    paddingValues = padding;
                    str2 = str3;
                    startRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            final String str4 = str2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                final PaddingValues paddingValues2 = paddingValues;
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$2;
                        Content$lambda$2 = XOPageCommonUI.Content$lambda$2(XOPageCommonUI.this, modifier3, paddingValues2, liveDataResult, onInstrumentClick, onRetryClick, customListItemContent, str4, pagingErrorContent, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$2;
                    }
                });
                return;
            }
            return;
        }
        str2 = str;
        if ((12582912 & i) == 0) {
        }
        if ((100663296 & i) == 0) {
        }
        if (startRestartGroup.shouldExecute((38347923 & i3) == 38347922, i3 & 1)) {
        }
        final String str42 = str2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public final void SearchButton(final Function0<Unit> onClick, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1428737301);
        ComposerKt.sourceInformation(startRestartGroup, "C(SearchButton)N(onClick,modifier)122@5154L306:XOPageCommonUI.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(onClick) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1428737301, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.SearchButton (XOPageCommonUI.kt:122)");
            }
            Modifier modifier3 = companion;
            IconButtonKt.IconButton(onClick, modifier3, false, null, ComposableSingletons$XOPageCommonUIKt.INSTANCE.getLambda$1075110137$app_playStoreRelease(), startRestartGroup, (i3 & 14) | 24576 | (i3 & b.p), 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SearchButton$lambda$3;
                    SearchButton$lambda$3 = XOPageCommonUI.SearchButton$lambda$3(XOPageCommonUI.this, onClick, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return SearchButton$lambda$3;
                }
            });
        }
    }

    private final <CustomListItem> void Paging(Modifier modifier, final PaddingValues paddingValues, final String str, final LiveDataResult.Success<XOPagingUIModel<CustomListItem>> success, final Function1<? super String, Unit> function1, final Function3<? super CustomListItem, ? super Composer, ? super Integer, Unit> function3, final Function5<? super PaddingValues, ? super LoadState.Error, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function5, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function5<? super PaddingValues, ? super LoadState.Error, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function52;
        final Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(1202870025);
        ComposerKt.sourceInformation(startRestartGroup, "C(Paging)N(modifier,padding,searchQuery,uiState,onInstrumentClick,customListItemContent,pagingErrorContent)143@5967L26:XOPageCommonUI.kt#6i9sck");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(paddingValues) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(success) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            function52 = function5;
            i3 |= startRestartGroup.changedInstance(function52) ? 1048576 : 524288;
        } else {
            function52 = function5;
        }
        if ((i & 12582912) == 0) {
            i3 |= startRestartGroup.changed(this) ? 8388608 : 4194304;
        }
        if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1202870025, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.Paging (XOPageCommonUI.kt:142)");
            }
            final LazyPagingItems collectAsLazyPagingItems = LazyPagingItemsKt.collectAsLazyPagingItems(success.getData().getPagingDataFlow(), null, startRestartGroup, 0, 1);
            LoadState refresh = collectAsLazyPagingItems.getLoadState().getRefresh();
            if (!(refresh instanceof LoadState.Error)) {
                if (Intrinsics.areEqual(refresh, LoadState.Loading.INSTANCE)) {
                    startRestartGroup.startReplaceGroup(611914236);
                    ComposerKt.sourceInformation(startRestartGroup, "147@6178L51");
                    LoadingScreen(PaddingKt.padding(modifier4, paddingValues), startRestartGroup, (i3 >> 18) & b.p);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (!(refresh instanceof LoadState.NotLoading)) {
                        startRestartGroup.startReplaceGroup(611910476);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(611918712);
                    ComposerKt.sourceInformation(startRestartGroup, "156@6589L1295,148@6269L1615");
                    PaddingValues plus = PaddingUtilsKt.plus(paddingValues, PaddingKt.m1217PaddingValuesa9UjIt4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()));
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 611928632, "CC(remember):XOPageCommonUI.kt#9igjgp");
                    boolean changedInstance = startRestartGroup.changedInstance(collectAsLazyPagingItems) | ((i3 & 896) == 256) | ((57344 & i3) == 16384) | ((458752 & i3) == 131072);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit Paging$lambda$9$lambda$8;
                                Paging$lambda$9$lambda$8 = XOPageCommonUI.Paging$lambda$9$lambda$8(LazyPagingItems.this, str, function1, function3, (LazyListScope) obj);
                                return Paging$lambda$9$lambda$8;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    LazyDslKt.LazyColumn(modifier4, null, plus, false, null, null, null, false, null, (Function1) rememberedValue, startRestartGroup, i3 & 14, TypedValues.PositionType.TYPE_PERCENT_X);
                    startRestartGroup.endReplaceGroup();
                }
            } else {
                startRestartGroup.startReplaceGroup(611911392);
                ComposerKt.sourceInformation(startRestartGroup, "146@6131L12,146@6089L55");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 611912693, "CC(remember):XOPageCommonUI.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(collectAsLazyPagingItems);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = (KFunction) new XOPageCommonUI$Paging$1$1(collectAsLazyPagingItems);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                function52.invoke(paddingValues, refresh, (KFunction) rememberedValue2, startRestartGroup, Integer.valueOf(((i3 >> 3) & 14) | ((i3 >> 9) & 7168)));
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Paging$lambda$10;
                    Paging$lambda$10 = XOPageCommonUI.Paging$lambda$10(XOPageCommonUI.this, modifier3, paddingValues, str, success, function1, function3, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Paging$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Paging$lambda$9$lambda$8(final LazyPagingItems lazyPagingItems, final String str, final Function1 function1, final Function3 function3, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, lazyPagingItems.getItemCount(), null, null, ComposableLambdaKt.composableLambdaInstance(-217755673, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit Paging$lambda$9$lambda$8$lambda$7;
                Paging$lambda$9$lambda$8$lambda$7 = XOPageCommonUI.Paging$lambda$9$lambda$8$lambda$7(LazyPagingItems.this, str, function1, function3, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return Paging$lambda$9$lambda$8$lambda$7;
            }
        }), 6, null);
        if (lazyPagingItems.getLoadState().getAppend() instanceof LoadState.Loading) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$XOPageCommonUIKt.INSTANCE.getLambda$941491705$app_playStoreRelease(), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Paging$lambda$9$lambda$8$lambda$7(LazyPagingItems lazyPagingItems, String str, final Function1 function1, Function3 function3, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(index):XOPageCommonUI.kt#6i9sck");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-217755673, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.Paging.<anonymous>.<anonymous>.<anonymous> (XOPageCommonUI.kt:158)");
            }
            final XOPagingUIModel.ListItem listItem = (XOPagingUIModel.ListItem) lazyPagingItems.get(i);
            if (listItem instanceof XOPagingUIModel.ListItem.Asset) {
                composer.startReplaceGroup(-1758501632);
                ComposerKt.sourceInformation(composer, "165@7126L44,160@6783L387");
                XOPageCommonUI xOPageCommonUI = INSTANCE;
                boolean z = i == 0 || !(lazyPagingItems.get(i + (-1)) instanceof XOPagingUIModel.ListItem.Asset);
                int i4 = i + 1;
                boolean z2 = i4 == lazyPagingItems.getItemCount() || !(lazyPagingItems.get(i4) instanceof XOPagingUIModel.ListItem.Asset);
                XOAssetItemUIModel m19317unboximpl = ((XOPagingUIModel.ListItem.Asset) listItem).m19317unboximpl();
                ComposerKt.sourceInformationMarkerStart(composer, 1190211667, "CC(remember):XOPageCommonUI.kt#9igjgp");
                boolean changed = composer.changed(function1) | composer.changedInstance(listItem);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit Paging$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                            Paging$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = XOPageCommonUI.Paging$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1.this, listItem);
                            return Paging$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                xOPageCommonUI.AssetItem(z, z2, str, m19317unboximpl, false, false, (Function0) rememberedValue, composer, 12582912, 48);
                composer.endReplaceGroup();
            } else if (listItem == null) {
                composer.startReplaceGroup(1190214955);
                composer.endReplaceGroup();
            } else {
                if (!(listItem instanceof XOPagingUIModel.ListItem.Custom)) {
                    composer.startReplaceGroup(1190197434);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(1190217128);
                ComposerKt.sourceInformation(composer, "169@7297L33");
                function3.invoke(((XOPagingUIModel.ListItem.Custom) listItem).getContent(), composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Paging$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1 function1, XOPagingUIModel.ListItem listItem) {
        function1.invoke(((XOPagingUIModel.ListItem.Asset) listItem).m19317unboximpl().getInstrumentId());
        return Unit.INSTANCE;
    }

    public final void AssetTypeChips(Modifier modifier, final SmithersContext sm, final List<XODiscoveryParentModel.AssetTypeConfig> supportedTypes, final AssetTypeEntity assetTypeEntity, final Function1<? super AssetTypeEntity, Unit> onSelectionChange, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Intrinsics.checkNotNullParameter(sm, "sm");
        Intrinsics.checkNotNullParameter(supportedTypes, "supportedTypes");
        Intrinsics.checkNotNullParameter(onSelectionChange, "onSelectionChange");
        Composer startRestartGroup = composer.startRestartGroup(-774493412);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetTypeChips)N(modifier,sm,supportedTypes,selected,onSelectionChange)198@8296L539,195@8178L657:XOPageCommonUI.kt#6i9sck");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(sm) : startRestartGroup.changedInstance(sm) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(supportedTypes) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(assetTypeEntity == null ? -1 : assetTypeEntity.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onSelectionChange) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-774493412, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.AssetTypeChips (XOPageCommonUI.kt:195)");
            }
            PaddingValues m1216PaddingValuesYgX7TsA$default = PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1258813705, "CC(remember):XOPageCommonUI.kt#9igjgp");
            boolean changedInstance = ((i3 & 7168) == 2048) | ((i3 & b.p) == 32 || ((i3 & 64) != 0 && startRestartGroup.changedInstance(sm))) | ((57344 & i3) == 16384) | startRestartGroup.changedInstance(supportedTypes);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AssetTypeChips$lambda$17$lambda$16;
                        AssetTypeChips$lambda$17$lambda$16 = XOPageCommonUI.AssetTypeChips$lambda$17$lambda$16(supportedTypes, assetTypeEntity, sm, onSelectionChange, (LazyListScope) obj);
                        return AssetTypeChips$lambda$17$lambda$16;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MfChipGroupKt.MfChipGroup(modifier2, m1216PaddingValuesYgX7TsA$default, (Function1) rememberedValue, startRestartGroup, i3 & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier3 = modifier2;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetTypeChips$lambda$18;
                    AssetTypeChips$lambda$18 = XOPageCommonUI.AssetTypeChips$lambda$18(XOPageCommonUI.this, modifier3, sm, supportedTypes, assetTypeEntity, onSelectionChange, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetTypeChips$lambda$18;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTypeChips$lambda$17$lambda$16(final List list, final AssetTypeEntity assetTypeEntity, final SmithersContext smithersContext, final Function1 function1, LazyListScope MfChipGroup) {
        Intrinsics.checkNotNullParameter(MfChipGroup, "$this$MfChipGroup");
        LazyListScope.item$default(MfChipGroup, null, null, ComposableLambdaKt.composableLambdaInstance(-1166340172, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit AssetTypeChips$lambda$17$lambda$16$lambda$13;
                AssetTypeChips$lambda$17$lambda$16$lambda$13 = XOPageCommonUI.AssetTypeChips$lambda$17$lambda$16$lambda$13(AssetTypeEntity.this, smithersContext, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return AssetTypeChips$lambda$17$lambda$16$lambda$13;
            }
        }), 3, null);
        final XOPageCommonUI$AssetTypeChips$lambda$17$lambda$16$$inlined$items$default$1 xOPageCommonUI$AssetTypeChips$lambda$17$lambda$16$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$AssetTypeChips$lambda$17$lambda$16$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(XODiscoveryParentModel.AssetTypeConfig assetTypeConfig) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((XODiscoveryParentModel.AssetTypeConfig) obj);
            }
        };
        MfChipGroup.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$AssetTypeChips$lambda$17$lambda$16$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$AssetTypeChips$lambda$17$lambda$16$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                String m19307getChipLabelKeyRrGMBwU;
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
                final XODiscoveryParentModel.AssetTypeConfig assetTypeConfig = (XODiscoveryParentModel.AssetTypeConfig) list.get(i);
                composer.startReplaceGroup(-1443365290);
                ComposerKt.sourceInformation(composer, "CN(it)*212@8775L30,208@8596L223:XOPageCommonUI.kt#6i9sck");
                boolean z = assetTypeEntity == assetTypeConfig.getType();
                SmithersContext smithersContext2 = smithersContext;
                m19307getChipLabelKeyRrGMBwU = XOPageCommonUI.INSTANCE.m19307getChipLabelKeyRrGMBwU(assetTypeConfig.getType());
                String mo10998smithersCeaDx_A = smithersContext2.mo10998smithersCeaDx_A(m19307getChipLabelKeyRrGMBwU, new MfSParam[0]);
                boolean enabled = assetTypeConfig.getEnabled();
                ComposerKt.sourceInformationMarkerStart(composer, -323649300, "CC(remember):XOPageCommonUI.kt#9igjgp");
                boolean changed = composer.changed(function1) | composer.changed(assetTypeConfig);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function1 function12 = function1;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$AssetTypeChips$1$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function12.invoke(assetTypeConfig.getType());
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                MfChipGroupKt.MfChip(z, mo10998smithersCeaDx_A, null, enabled, null, (Function0) rememberedValue, composer, 0, 20);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTypeChips$lambda$17$lambda$16$lambda$13(AssetTypeEntity assetTypeEntity, SmithersContext smithersContext, final Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C203@8499L27,200@8325L215:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1166340172, i, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.AssetTypeChips.<anonymous>.<anonymous>.<anonymous> (XOPageCommonUI.kt:200)");
            }
            boolean z = assetTypeEntity == null;
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13547getDiscoverExecutionOnlySearchFilterAllLabelJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 133565007, "CC(remember):XOPageCommonUI.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AssetTypeChips$lambda$17$lambda$16$lambda$13$lambda$12$lambda$11;
                        AssetTypeChips$lambda$17$lambda$16$lambda$13$lambda$12$lambda$11 = XOPageCommonUI.AssetTypeChips$lambda$17$lambda$16$lambda$13$lambda$12$lambda$11(Function1.this);
                        return AssetTypeChips$lambda$17$lambda$16$lambda$13$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChip(z, mo10998smithersCeaDx_A, null, false, null, (Function0) rememberedValue, composer, 0, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTypeChips$lambda$17$lambda$16$lambda$13$lambda$12$lambda$11(Function1 function1) {
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    public final void ErrorScreen(Modifier modifier, final Function0<Unit> onRetryClick, Composer composer, final int i, final int i2) {
        int i3;
        Composer composer2;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
        Composer startRestartGroup = composer.startRestartGroup(1637088699);
        ComposerKt.sourceInformation(startRestartGroup, "C(ErrorScreen)N(modifier,onRetryClick)219@8963L7,221@8980L490:XOPageCommonUI.kt#6i9sck");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onRetryClick) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1637088699, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.ErrorScreen (XOPageCommonUI.kt:218)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            composer2 = startRestartGroup;
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]), onRetryClick, 1, null), PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0, composer2, EmptyStateData.Error.$stable, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ErrorScreen$lambda$19;
                    ErrorScreen$lambda$19 = XOPageCommonUI.ErrorScreen$lambda$19(XOPageCommonUI.this, modifier2, onRetryClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ErrorScreen$lambda$19;
                }
            });
        }
    }

    public final void LoadingScreen(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(-822475717);
        ComposerKt.sourceInformation(startRestartGroup, "C(LoadingScreen)N(modifier)235@9538L141:XOPageCommonUI.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-822475717, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.LoadingScreen (XOPageCommonUI.kt:235)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1484929369, "C239@9646L27:XOPageCommonUI.kt#6i9sck");
            ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, startRestartGroup, 0, 31);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LoadingScreen$lambda$21;
                    LoadingScreen$lambda$21 = XOPageCommonUI.LoadingScreen$lambda$21(XOPageCommonUI.this, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LoadingScreen$lambda$21;
                }
            });
        }
    }

    public final void CollectionGroupCardShimmer(final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-1845842401);
        ComposerKt.sourceInformation(startRestartGroup, "C(CollectionGroupCardShimmer)N(modifier)243@9765L468:XOPageCommonUI.kt#6i9sck");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1845842401, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.CollectionGroupCardShimmer (XOPageCommonUI.kt:243)");
            }
            MiniCardPreviewKt.MiniCardPreview(ComposableSingletons$XOPageCommonUIKt.INSTANCE.getLambda$1722548064$app_playStoreRelease(), ComposableSingletons$XOPageCommonUIKt.INSTANCE.getLambda$967897226$app_playStoreRelease(), modifier2, null, ComposableSingletons$XOPageCommonUIKt.INSTANCE.m19181getLambda$178513587$app_playStoreRelease(), startRestartGroup, ((i3 << 6) & 896) | 24630, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CollectionGroupCardShimmer$lambda$22;
                    CollectionGroupCardShimmer$lambda$22 = XOPageCommonUI.CollectionGroupCardShimmer$lambda$22(XOPageCommonUI.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return CollectionGroupCardShimmer$lambda$22;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x008f  */
    /* renamed from: RemoteIcon-hYmLsZ8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19309RemoteIconhYmLsZ8(final RemoteIconUIModel remoteIconUIModel, final String str, Modifier modifier, long j, Shape shape, boolean z, Modifier modifier2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier3;
        long j2;
        int i4;
        Shape shape2;
        int i5;
        boolean z2;
        int i6;
        Modifier modifier4;
        Composer composer2;
        final Modifier modifier5;
        final long j3;
        final Shape shape3;
        final boolean z3;
        final Modifier modifier6;
        ScopeUpdateScope endRestartGroup;
        int i7;
        Composer startRestartGroup = composer.startRestartGroup(-2036114362);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteIcon)N(model,contentDescription,modifier,tintColour:c#ui.graphics.Color,shimmerShape,forceShimmer,imageContentModifier)286@11630L836,281@11390L1082:XOPageCommonUI.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(remoteIconUIModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier3 = modifier;
            i3 |= startRestartGroup.changed(modifier3) ? 256 : 128;
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    j2 = j;
                    if (startRestartGroup.changed(j2)) {
                        i7 = 2048;
                        i3 |= i7;
                    }
                } else {
                    j2 = j;
                }
                i7 = 1024;
                i3 |= i7;
            } else {
                j2 = j;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                shape2 = shape;
                i3 |= startRestartGroup.changed(shape2) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((196608 & i) == 0) {
                    z2 = z;
                    i3 |= startRestartGroup.changed(z2) ? 131072 : 65536;
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i3 |= 1572864;
                    } else if ((1572864 & i) == 0) {
                        modifier4 = modifier2;
                        i3 |= startRestartGroup.changed(modifier4) ? 1048576 : 524288;
                        if (startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
                            startRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(startRestartGroup, "277@11211L6");
                            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                                if (i8 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                }
                                if ((i2 & 8) != 0) {
                                    j2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU();
                                    i3 &= -7169;
                                }
                                if (i4 != 0) {
                                    shape2 = RectangleShapeKt.getRectangleShape();
                                }
                                if (i5 != 0) {
                                    z2 = false;
                                }
                                if (i6 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                }
                            } else {
                                startRestartGroup.skipToGroupEnd();
                                if ((i2 & 8) != 0) {
                                    i3 &= -7169;
                                }
                            }
                            final boolean z4 = z2;
                            Modifier modifier7 = modifier3;
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2036114362, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.RemoteIcon (XOPageCommonUI.kt:281)");
                            }
                            String url = remoteIconUIModel != null ? remoteIconUIModel.getUrl() : null;
                            Color m6094boximpl = Color.m6094boximpl(j2);
                            m6094boximpl.m6114unboximpl();
                            if (remoteIconUIModel == null || !remoteIconUIModel.getApplyTint()) {
                                m6094boximpl = null;
                            }
                            final long j4 = j2;
                            final Shape shape4 = shape2;
                            final Modifier modifier8 = modifier4;
                            composer2 = startRestartGroup;
                            SingletonSubcomposeAsyncImageKt.m9929SubcomposeAsyncImagegl8XCv8(url, str, modifier7, null, null, null, null, 0.0f, m6094boximpl != null ? ColorFilter.Companion.m6145tintxETnrds$default(ColorFilter.INSTANCE, m6094boximpl.m6114unboximpl(), 0, 2, null) : null, 0, false, ComposableLambdaKt.rememberComposableLambda(1460102725, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit RemoteIcon_hYmLsZ8$lambda$25;
                                    RemoteIcon_hYmLsZ8$lambda$25 = XOPageCommonUI.RemoteIcon_hYmLsZ8$lambda$25(z4, modifier8, j4, shape4, (SubcomposeAsyncImageScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return RemoteIcon_hYmLsZ8$lambda$25;
                                }
                            }, startRestartGroup, 54), composer2, i3 & PointerIconCompat.TYPE_TEXT, 48, 1784);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z3 = z4;
                            j3 = j2;
                            shape3 = shape2;
                            modifier5 = modifier7;
                            modifier6 = modifier8;
                        } else {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier5 = modifier3;
                            j3 = j2;
                            shape3 = shape2;
                            z3 = z2;
                            modifier6 = modifier4;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit RemoteIcon_hYmLsZ8$lambda$26;
                                    RemoteIcon_hYmLsZ8$lambda$26 = XOPageCommonUI.RemoteIcon_hYmLsZ8$lambda$26(XOPageCommonUI.this, remoteIconUIModel, str, modifier5, j3, shape3, z3, modifier6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    return RemoteIcon_hYmLsZ8$lambda$26;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    modifier4 = modifier2;
                    if (startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                z2 = z;
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                modifier4 = modifier2;
                if (startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            shape2 = shape;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            z2 = z;
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            modifier4 = modifier2;
            if (startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier3 = modifier;
        if ((i & 3072) != 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        shape2 = shape;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        z2 = z;
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        modifier4 = modifier2;
        if (startRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteIcon_hYmLsZ8$lambda$25(boolean z, Modifier modifier, long j, Shape shape, SubcomposeAsyncImageScope SubcomposeAsyncImage, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(SubcomposeAsyncImage, "$this$SubcomposeAsyncImage");
        ComposerKt.sourceInformation(composer, "C287@11671L29:XOPageCommonUI.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(SubcomposeAsyncImage) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1460102725, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.RemoteIcon.<anonymous> (XOPageCommonUI.kt:287)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(SubcomposeAsyncImage.getPainter().getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            if (!z && (RemoteIcon_hYmLsZ8$lambda$25$lambda$24(collectAsStateWithLifecycle) instanceof AsyncImagePainter.State.Error)) {
                composer.startReplaceGroup(-1508292934);
                ComposerKt.sourceInformation(composer, "290@11842L227");
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("file-unknown"), null, SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null), j, false, 0, composer, HugeIcons.$stable | 48, 48);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1508026706);
                ComposerKt.sourceInformation(composer, "299@12201L171,297@12107L335");
                SubcomposeAsyncImageKt.SubcomposeAsyncImageContent(SubcomposeAsyncImage, MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, (RemoteIcon_hYmLsZ8$lambda$25$lambda$24(collectAsStateWithLifecycle) instanceof AsyncImagePainter.State.Loading) || z, 0L, shape, 0L, null, null, composer, 6, 58).then(modifier), null, null, null, null, 0.0f, null, false, composer, i2 & 14, 254);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CollectionGroupCard(final XOCollectionGroupUIModel.Item model, Modifier modifier, boolean z, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        final Modifier modifier2;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1541641645);
        ComposerKt.sourceInformation(startRestartGroup, "C(CollectionGroupCard)N(model,modifier,singleLine,onClick)312@12729L7,315@12782L750,333@13554L104,338@13743L360,314@12746L1367:XOPageCommonUI.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onClick) ? 2048 : 1024;
            }
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
                z3 = z2;
            } else {
                if (i4 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                Modifier modifier3 = modifier;
                boolean z4 = i5 != 0 ? true : z2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1541641645, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.CollectionGroupCard (XOPageCommonUI.kt:310)");
                }
                final int i6 = z4 ? 1 : Integer.MAX_VALUE;
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                MiniCardPreviewKt.MiniCardPreview(ComposableLambdaKt.rememberComposableLambda(-386644754, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit CollectionGroupCard$lambda$27;
                        CollectionGroupCard$lambda$27 = XOPageCommonUI.CollectionGroupCard$lambda$27(XOCollectionGroupUIModel.Item.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return CollectionGroupCard$lambda$27;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1507172888, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CollectionGroupCard$lambda$28;
                        CollectionGroupCard$lambda$28 = XOPageCommonUI.CollectionGroupCard$lambda$28(XOCollectionGroupUIModel.Item.this, i6, (Composer) obj, ((Integer) obj2).intValue());
                        return CollectionGroupCard$lambda$28;
                    }
                }, startRestartGroup, 54), modifier3, onClick, ComposableLambdaKt.rememberComposableLambda(1536484571, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CollectionGroupCard$lambda$29;
                        CollectionGroupCard$lambda$29 = XOPageCommonUI.CollectionGroupCard$lambda$29(SmithersContext.this, model, i6, (Composer) obj, ((Integer) obj2).intValue());
                        return CollectionGroupCard$lambda$29;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 << 3) & 896) | 24630 | (i3 & 7168), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z4;
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CollectionGroupCard$lambda$30;
                        CollectionGroupCard$lambda$30 = XOPageCommonUI.CollectionGroupCard$lambda$30(XOPageCommonUI.this, model, modifier2, z3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return CollectionGroupCard$lambda$30;
                    }
                });
                return;
            }
            return;
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroupCard$lambda$27(XOCollectionGroupUIModel.Item item, BoxScope MiniCardPreview, Composer composer, int i) {
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(MiniCardPreview, "$this$MiniCardPreview");
        ComposerKt.sourceInformation(composer, "C319@12939L6,316@12800L718:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-386644754, i, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.CollectionGroupCard.<anonymous> (XOPageCommonUI.kt:316)");
            }
            XOPageCommonUI xOPageCommonUI = INSTANCE;
            RemoteIconUIModel icon = item.getIcon();
            long m12538getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getInfo().m12538getStrong0d7_KjU();
            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
            RemoteIconUIModel icon2 = item.getIcon();
            if (icon2 != null && icon2.getApplyTint()) {
                composer.startReplaceGroup(568753160);
                ComposerKt.sourceInformation(composer, "324@13229L6");
                companion = PaddingKt.m1221padding3ABfNKs(BackgroundKt.m645backgroundbw27NRU(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getInfo().m12536getLightest0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), Dp.m8848constructorimpl(6));
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(569079900);
                composer.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            xOPageCommonUI.m19309RemoteIconhYmLsZ8(icon, null, null, m12538getStrong0d7_KjU, circleShape, false, companion, composer, 12582960, 36);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroupCard$lambda$28(XOCollectionGroupUIModel.Item item, int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C334@13572L72:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1507172888, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.CollectionGroupCard.<anonymous> (XOPageCommonUI.kt:334)");
            }
            TextKt.m2626Text4IGK_g(item.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m8756getEllipsisgIe3tQ8(), false, i, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 48, 120830);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectionGroupCard$lambda$29(SmithersContext smithersContext, XOCollectionGroupUIModel.Item item, int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C339@13761L328:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1536484571, i2, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.CollectionGroupCard.<anonymous> (XOPageCommonUI.kt:339)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13515getDiscoverExecutionOnlyCollectionsCardAssetsJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, item.getAssetsCount())), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m8756getEllipsisgIe3tQ8(), false, i, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 48, 120830);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AssetItem(final boolean z, final boolean z2, final String str, final XOAssetItemUIModel data, boolean z3, boolean z4, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z5;
        int i4;
        final boolean z6;
        final boolean z7;
        ScopeUpdateScope endRestartGroup;
        float m8848constructorimpl;
        float m8848constructorimpl2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-1449178541);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetItem)N(isTop,isBottom,searchQuery,data,shimmer,compactStyle,onClick)353@14344L988,377@15375L32,385@15689L1363,419@17070L80,436@17625L644,454@18293L242,352@14318L4223:XOPageCommonUI.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(data) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            z5 = z3;
            i3 |= startRestartGroup.changed(z5) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((196608 & i) == 0) {
                z6 = z4;
                i3 |= startRestartGroup.changed(z6) ? 131072 : 65536;
                if ((1572864 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(onClick) ? 1048576 : 524288;
                }
                if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    z7 = z5;
                } else {
                    if (i5 != 0) {
                        z5 = false;
                    }
                    final boolean z8 = i4 != 0 ? false : z6;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1449178541, i3, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.AssetItem (XOPageCommonUI.kt:352)");
                    }
                    ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-339198667, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit AssetItem$lambda$33;
                            AssetItem$lambda$33 = XOPageCommonUI.AssetItem$lambda$33(z5, z8, data, str, (Composer) obj, ((Integer) obj2).intValue());
                            return AssetItem$lambda$33;
                        }
                    }, startRestartGroup, 54);
                    int i6 = i3 << 3;
                    final boolean z9 = z5;
                    final boolean z10 = z8;
                    Modifier m12157sliceBackground83Szm6w = SliceModifierKt.m12157sliceBackground83Szm6w(Modifier.INSTANCE, z, z2, 0.0f, 0L, 0L, null, startRestartGroup, (i6 & b.p) | 6 | (i6 & 896), 60);
                    if (z) {
                        m8848constructorimpl = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                    } else {
                        m8848constructorimpl = Dp.m8848constructorimpl(0);
                    }
                    float f = m8848constructorimpl;
                    if (z2) {
                        m8848constructorimpl2 = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                    } else {
                        m8848constructorimpl2 = Dp.m8848constructorimpl(0);
                    }
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(m12157sliceBackground83Szm6w, 0.0f, f, 0.0f, m8848constructorimpl2, 5, null);
                    if (!z9) {
                        m1225paddingqDBjuR0$default = ClickableKt.m687clickableoSLSa3U$default(m1225paddingqDBjuR0$default, false, null, null, null, onClick, 15, null);
                    }
                    ListItemKt.ListItem(rememberComposableLambda, m1225paddingqDBjuR0$default, ComposableLambdaKt.rememberComposableLambda(-1605937412, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit AssetItem$lambda$39;
                            AssetItem$lambda$39 = XOPageCommonUI.AssetItem$lambda$39(z9, data, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return AssetItem$lambda$39;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1697908114, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit AssetItem$lambda$40;
                            AssetItem$lambda$40 = XOPageCommonUI.AssetItem$lambda$40(XOAssetItemUIModel.this, z9, (Composer) obj, ((Integer) obj2).intValue());
                            return AssetItem$lambda$40;
                        }
                    }, startRestartGroup, 54), (!data.getHasPromo() || z10) ? null : ComposableSingletons$XOPageCommonUIKt.INSTANCE.getLambda$1569153486$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(-2058080472, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit AssetItem$lambda$41;
                            AssetItem$lambda$41 = XOPageCommonUI.AssetItem$lambda$41(z10, data, z9, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return AssetItem$lambda$41;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-559952401, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit AssetItem$lambda$42;
                            AssetItem$lambda$42 = XOPageCommonUI.AssetItem$lambda$42(XOAssetItemUIModel.this, z9, (Composer) obj, ((Integer) obj2).intValue());
                            return AssetItem$lambda$42;
                        }
                    }, startRestartGroup, 54), false, startRestartGroup, 1772934, 128);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z9;
                    z6 = z10;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit AssetItem$lambda$43;
                            AssetItem$lambda$43 = XOPageCommonUI.AssetItem$lambda$43(XOPageCommonUI.this, z, z2, str, data, z7, z6, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return AssetItem$lambda$43;
                        }
                    });
                    return;
                }
                return;
            }
            z6 = z4;
            if ((1572864 & i) == 0) {
            }
            if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z5 = z3;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        z6 = z4;
        if ((1572864 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetItem$lambda$39(boolean z, XOAssetItemUIModel xOAssetItemUIModel, BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C392@15927L589,404@16558L6,405@16594L18,388@15755L1287:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1605937412, i, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.AssetItem.<anonymous> (XOPageCommonUI.kt:386)");
            }
            final float m12350getXxxsD9Ej5fM = Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM();
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1412585463, "CC(remember):XOPageCommonUI.kt#9igjgp");
            boolean changed = composer.changed(m12350getXxxsD9Ej5fM);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        MeasureResult AssetItem$lambda$39$lambda$37$lambda$36;
                        AssetItem$lambda$39$lambda$37$lambda$36 = XOPageCommonUI.AssetItem$lambda$39$lambda$37$lambda$36(m12350getXxxsD9Ej5fM, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                        return AssetItem$lambda$39$lambda$37$lambda$36;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(BackgroundKt.m646backgroundbw27NRU$default(MfShimmerKt.m12098mfShimmerFAJjwEA(ClipKt.clip(LayoutModifierKt.layout(fillMaxSize$default, (Function3) rememberedValue), MoneyfarmTheme.INSTANCE.getShapes(composer, MoneyfarmTheme.$stable).getMedium()), z, 0L, null, 0L, null, null, composer, 0, 62), Color.INSTANCE.m6141getWhite0d7_KjU(), null, 2, null), m12350getXxxsD9Ej5fM);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2006362310, "C409@16758L36,411@16812L216:XOPageCommonUI.kt#6i9sck");
            Painter painterResource = PainterResources_androidKt.painterResource(xOAssetItemUIModel.getPlaceholderRes(), composer, 0);
            SingletonAsyncImageKt.m9926AsyncImagex1rPTaM(xOAssetItemUIModel.getIconUrl(), null, null, null, painterResource, painterResource, null, null, null, null, null, 0.0f, null, 0, false, composer, 48, 0, 32716);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult AssetItem$lambda$39$lambda$37$lambda$36(float f, MeasureScope layout, Measurable measurable, Constraints constraints) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int i = layout.mo802roundToPx0680j_4(f) * 2;
        final Placeable mo7522measureBRTryo0 = measurable.mo7522measureBRTryo0(Constraints.m8791copyZbe2FdA$default(constraints.getValue(), 0, Constraints.m8801getMaxWidthimpl(constraints.getValue()) + i, 0, Constraints.m8800getMaxHeightimpl(constraints.getValue()) + i, 5, null));
        return MeasureScope.layout$default(layout, mo7522measureBRTryo0.getWidth(), mo7522measureBRTryo0.getHeight(), null, new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit AssetItem$lambda$39$lambda$37$lambda$36$lambda$35;
                AssetItem$lambda$39$lambda$37$lambda$36$lambda$35 = XOPageCommonUI.AssetItem$lambda$39$lambda$37$lambda$36$lambda$35(Placeable.this, (Placeable.PlacementScope) obj);
                return AssetItem$lambda$39$lambda$37$lambda$36$lambda$35;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetItem$lambda$39$lambda$37$lambda$36$lambda$35(Placeable placeable, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.place$default(layout, placeable, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetItem$lambda$40(XOAssetItemUIModel xOAssetItemUIModel, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C420@17121L18,420@17084L56:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1697908114, i, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.AssetItem.<anonymous> (XOPageCommonUI.kt:420)");
            }
            TextKt.m2626Text4IGK_g(xOAssetItemUIModel.getPrice(), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z, 0L, null, 0L, null, null, composer, 6, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetItem$lambda$41(boolean z, XOAssetItemUIModel xOAssetItemUIModel, boolean z2, RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C449@18110L18,445@17950L309:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2058080472, i, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.AssetItem.<anonymous> (XOPageCommonUI.kt:439)");
            }
            if (!z || !xOAssetItemUIModel.getHasPromo()) {
                composer.startReplaceGroup(-1634675942);
            } else {
                composer.startReplaceGroup(-1617020791);
                ComposerKt.sourceInformation(composer, "440@17816L107");
                MfTag.INSTANCE.IconOnly(MfTag.Style.Tip, null, ComposableSingletons$XOPageCommonUIKt.INSTANCE.m19182getLambda$491975570$app_playStoreRelease(), composer, (MfTag.$stable << 9) | 390, 2);
            }
            composer.endReplaceGroup();
            String description = xOAssetItemUIModel.getDescription();
            Modifier.Companion companion = Modifier.INSTANCE;
            MfTag mfTag = MfTag.INSTANCE;
            TextKt.m2626Text4IGK_g(description, MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1223paddingVpY3zN4$default(companion, 0.0f, Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), 1, null), z2, 0L, null, 0L, null, null, composer, 0, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m8756getEllipsisgIe3tQ8(), false, z ? 1 : Integer.MAX_VALUE, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 48, 120828);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetItem$lambda$42(XOAssetItemUIModel xOAssetItemUIModel, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C457@18421L18,458@18492L19,455@18307L218:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-559952401, i, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.AssetItem.<anonymous> (XOPageCommonUI.kt:455)");
            }
            TextKt.m2626Text4IGK_g(PerformanceUtilsKt.getPerformance(xOAssetItemUIModel.getPerformancePercentage(), false).getFirst(), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z, 0L, null, 0L, null, null, composer, 6, 62), INSTANCE.getGetPerformanceColor(xOAssetItemUIModel.getPerformancePercentage(), composer, 48), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void PromoIcon(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-788237134);
        ComposerKt.sourceInformation(startRestartGroup, "C(PromoIcon)464@18589L75:XOPageCommonUI.kt#6i9sck");
        int i2 = i & 1;
        if (!startRestartGroup.shouldExecute(i2 != 0, i2)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-788237134, i, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.PromoIcon (XOPageCommonUI.kt:464)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("gift-card"), null, null, 0L, false, 0, startRestartGroup, HugeIcons.$stable | 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PromoIcon$lambda$44;
                    PromoIcon$lambda$44 = XOPageCommonUI.PromoIcon$lambda$44(XOPageCommonUI.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PromoIcon$lambda$44;
                }
            });
        }
    }

    private final long getGetPerformanceColor(double d, Composer composer, int i) {
        long m12661getLight0d7_KjU;
        ComposerKt.sourceInformationMarkerStart(composer, 813607587, "C(<get-getPerformanceColor>)471@18784L6:XOPageCommonUI.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(813607587, i, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.<get-getPerformanceColor> (XOPageCommonUI.kt:470)");
        }
        MoneyfarmColors colors = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable);
        if (d > 0.0d) {
            m12661getLight0d7_KjU = colors.getText().getLabel().m12664getPositive0d7_KjU();
        } else if (d < 0.0d) {
            m12661getLight0d7_KjU = colors.getText().getLabel().m12663getNegative0d7_KjU();
        } else {
            m12661getLight0d7_KjU = colors.getText().getLabel().m12661getLight0d7_KjU();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12661getLight0d7_KjU;
    }

    /* renamed from: getTintedCollectionGroupIconPadding-D9Ej5fM, reason: not valid java name */
    private final float m19308getTintedCollectionGroupIconPaddingD9Ej5fM() {
        return Dp.m8848constructorimpl(6);
    }

    private static final AsyncImagePainter.State RemoteIcon_hYmLsZ8$lambda$25$lambda$24(State<? extends AsyncImagePainter.State> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetItem$lambda$33(boolean z, boolean z2, XOAssetItemUIModel xOAssetItemUIModel, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C371@15173L18,354@14358L964:XOPageCommonUI.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-339198667, i, -1, "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI.AssetItem.<anonymous> (XOPageCommonUI.kt:354)");
            }
            composer.startReplaceGroup(447599431);
            ComposerKt.sourceInformation(composer, "");
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            builder.append(xOAssetItemUIModel.getName());
            if (str != null && str.length() >= 3) {
                composer.startReplaceGroup(447611596);
                ComposerKt.sourceInformation(composer, "*365@14933L10");
                for (MatchResult matchResult : Regex.findAll$default(new Regex("(?i)" + Regex.INSTANCE.escape(str)), xOAssetItemUIModel.getName(), 0, 2, null)) {
                    builder.addStyle(MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2().toSpanStyle(), matchResult.getRange().getFirst(), matchResult.getRange().getLast() + 1);
                }
                composer.endReplaceGroup();
            }
            AnnotatedString annotatedString = builder.toAnnotatedString();
            composer.endReplaceGroup();
            TextKt.m2627TextIbK3jfQ(annotatedString, MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z, 0L, null, 0L, null, null, composer, 6, 62), 0L, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8756getEllipsisgIe3tQ8(), false, z2 ? 1 : Integer.MAX_VALUE, 0, null, null, null, composer, 0, 48, 251900);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
