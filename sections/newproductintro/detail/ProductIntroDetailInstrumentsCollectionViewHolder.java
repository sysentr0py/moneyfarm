package com.moneyfarm.sections.newproductintro.detail;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.databinding.EntryProductIntroDetailInstrumentsCollectionBinding;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.AssetsCarousel;
import com.moneyfarm.sections.instrument.discovery.XOAssetItemUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailInstrumentsCollectionViewHolder.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016Bj\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00126\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R>\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailInstrumentsCollectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryProductIntroDetailInstrumentsCollectionBinding;", "onInstrumentClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "product", "", "onDiscoverClick", "Lkotlin/Function1;", "<init>", "(Lcom/moneyfarm/databinding/EntryProductIntroDetailInstrumentsCollectionBinding;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryProductIntroDetailInstrumentsCollectionBinding;", "bind", "data", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailInstrumentsCollectionViewHolder extends RecyclerView.ViewHolder {
    private final EntryProductIntroDetailInstrumentsCollectionBinding binding;
    private final Function1<XOProductEntity, Unit> onDiscoverClick;
    private final Function2<String, XOProductEntity, Unit> onInstrumentClick;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public final EntryProductIntroDetailInstrumentsCollectionBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProductIntroDetailInstrumentsCollectionViewHolder(EntryProductIntroDetailInstrumentsCollectionBinding binding, Function2<? super String, ? super XOProductEntity, Unit> onInstrumentClick, Function1<? super XOProductEntity, Unit> onDiscoverClick) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onInstrumentClick, "onInstrumentClick");
        Intrinsics.checkNotNullParameter(onDiscoverClick, "onDiscoverClick");
        this.binding = binding;
        this.onInstrumentClick = onInstrumentClick;
        this.onDiscoverClick = onDiscoverClick;
    }

    public final void bind(final ProductIntro.InstrumentsCollection data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.getRoot().setContent(ComposableLambdaKt.composableLambdaInstance(1992471174, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit bind$lambda$7;
                bind$lambda$7 = ProductIntroDetailInstrumentsCollectionViewHolder.bind$lambda$7(ProductIntro.InstrumentsCollection.this, this, (Composer) obj, ((Integer) obj2).intValue());
                return bind$lambda$7;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$7(final ProductIntro.InstrumentsCollection instrumentsCollection, final ProductIntroDetailInstrumentsCollectionViewHolder productIntroDetailInstrumentsCollectionViewHolder, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C32@1641L348,32@1626L363:ProductIntroDetailInstrumentsCollectionViewHolder.kt#w3z8ub");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1992471174, i, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder.bind.<anonymous> (ProductIntroDetailInstrumentsCollectionViewHolder.kt:32)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-523904118, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit bind$lambda$7$lambda$6;
                    bind$lambda$7$lambda$6 = ProductIntroDetailInstrumentsCollectionViewHolder.bind$lambda$7$lambda$6(ProductIntro.InstrumentsCollection.this, productIntroDetailInstrumentsCollectionViewHolder, (Composer) obj, ((Integer) obj2).intValue());
                    return bind$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$7$lambda$6(final ProductIntro.InstrumentsCollection instrumentsCollection, final ProductIntroDetailInstrumentsCollectionViewHolder productIntroDetailInstrumentsCollectionViewHolder, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C33@1671L308,33@1655L324:ProductIntroDetailInstrumentsCollectionViewHolder.kt#w3z8ub");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-523904118, i, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder.bind.<anonymous>.<anonymous> (ProductIntroDetailInstrumentsCollectionViewHolder.kt:33)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-987197270, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit bind$lambda$7$lambda$6$lambda$5;
                    bind$lambda$7$lambda$6$lambda$5 = ProductIntroDetailInstrumentsCollectionViewHolder.bind$lambda$7$lambda$6$lambda$5(ProductIntro.InstrumentsCollection.this, productIntroDetailInstrumentsCollectionViewHolder, (Composer) obj, ((Integer) obj2).intValue());
                    return bind$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$7$lambda$6$lambda$5(final ProductIntro.InstrumentsCollection instrumentsCollection, final ProductIntroDetailInstrumentsCollectionViewHolder productIntroDetailInstrumentsCollectionViewHolder, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C34@1697L268,34@1689L276:ProductIntroDetailInstrumentsCollectionViewHolder.kt#w3z8ub");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-987197270, i, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (ProductIntroDetailInstrumentsCollectionViewHolder.kt:34)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1577945838, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit bind$lambda$7$lambda$6$lambda$5$lambda$4;
                    bind$lambda$7$lambda$6$lambda$5$lambda$4 = ProductIntroDetailInstrumentsCollectionViewHolder.bind$lambda$7$lambda$6$lambda$5$lambda$4(ProductIntro.InstrumentsCollection.this, productIntroDetailInstrumentsCollectionViewHolder, (Composer) obj, ((Integer) obj2).intValue());
                    return bind$lambda$7$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$7$lambda$6$lambda$5$lambda$4(final ProductIntro.InstrumentsCollection instrumentsCollection, final ProductIntroDetailInstrumentsCollectionViewHolder productIntroDetailInstrumentsCollectionViewHolder, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C37@1809L39,38@1892L33,35@1719L228:ProductIntroDetailInstrumentsCollectionViewHolder.kt#w3z8ub");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1577945838, i, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductIntroDetailInstrumentsCollectionViewHolder.kt:35)");
            }
            Companion companion = Companion;
            ComposerKt.sourceInformationMarkerStart(composer, 282498453, "CC(remember):ProductIntroDetailInstrumentsCollectionViewHolder.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(productIntroDetailInstrumentsCollectionViewHolder) | composer.changedInstance(instrumentsCollection);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0;
                        bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0 = ProductIntroDetailInstrumentsCollectionViewHolder.bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(ProductIntroDetailInstrumentsCollectionViewHolder.this, instrumentsCollection, (String) obj);
                        return bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1<? super String, Unit> function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 282501103, "CC(remember):ProductIntroDetailInstrumentsCollectionViewHolder.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(productIntroDetailInstrumentsCollectionViewHolder) | composer.changedInstance(instrumentsCollection);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                        bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2 = ProductIntroDetailInstrumentsCollectionViewHolder.bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(ProductIntroDetailInstrumentsCollectionViewHolder.this, instrumentsCollection);
                        return bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.Content(instrumentsCollection, function1, (Function0) rememberedValue2, composer, 3072);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(ProductIntroDetailInstrumentsCollectionViewHolder productIntroDetailInstrumentsCollectionViewHolder, ProductIntro.InstrumentsCollection instrumentsCollection, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        productIntroDetailInstrumentsCollectionViewHolder.onInstrumentClick.invoke(it, instrumentsCollection.getProduct());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(ProductIntroDetailInstrumentsCollectionViewHolder productIntroDetailInstrumentsCollectionViewHolder, ProductIntro.InstrumentsCollection instrumentsCollection) {
        productIntroDetailInstrumentsCollectionViewHolder.onDiscoverClick.invoke(instrumentsCollection.getProduct());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProductIntroDetailInstrumentsCollectionViewHolder.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00050\tH\u0007¢\u0006\u0002\u0010\u000eJF\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailInstrumentsCollectionViewHolder$Companion;", "", "<init>", "()V", "Carousel", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;", "onInstrumentClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "id", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Content", "data", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;", "onDiscoverClick", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Carousel$lambda$0(Companion companion, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection, Function1 function1, int i, Composer composer, int i2) {
            companion.Carousel(singleCollection, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Carousel$lambda$1(Companion companion, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection, Function1 function1, int i, Composer composer, int i2) {
            companion.Carousel(singleCollection, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$3(Companion companion, ProductIntro.InstrumentsCollection instrumentsCollection, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
            companion.Content(instrumentsCollection, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        private Companion() {
        }

        public final void Carousel(final XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection, final Function1<? super String, Unit> onInstrumentClick, Composer composer, final int i) {
            int i2;
            final Function1<? super String, Unit> function1;
            List<XOAssetItemUIModel> dummyInstruments;
            boolean z;
            Intrinsics.checkNotNullParameter(onInstrumentClick, "onInstrumentClick");
            Composer startRestartGroup = composer.startRestartGroup(1226726154);
            ComposerKt.sourceInformation(startRestartGroup, "C(Carousel)N(model,onInstrumentClick)64@2687L229:ProductIntroDetailInstrumentsCollectionViewHolder.kt#w3z8ub");
            if ((i & 6) == 0) {
                i2 = ((i & 8) == 0 ? startRestartGroup.changed(singleCollection) : startRestartGroup.changedInstance(singleCollection) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= startRestartGroup.changedInstance(onInstrumentClick) ? 32 : 16;
            }
            if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                function1 = onInstrumentClick;
                startRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1226726154, i2, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder.Companion.Carousel (ProductIntroDetailInstrumentsCollectionViewHolder.kt:48)");
                }
                XOUIStateModel<List<? extends XOAssetItemUIModel>> state = singleCollection != null ? singleCollection.getState() : null;
                if (!Intrinsics.areEqual(state, XOUIStateModel.Error.INSTANCE)) {
                    if (Intrinsics.areEqual(state, XOUIStateModel.Loading.INSTANCE) || state == null) {
                        dummyInstruments = AssetsCarousel.INSTANCE.getDummyInstruments();
                        z = true;
                    } else {
                        if (!(state instanceof XOUIStateModel.Success)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        dummyInstruments = (List) ((XOUIStateModel.Success) state).getResult();
                        z = false;
                    }
                    function1 = onInstrumentClick;
                    AssetsCarousel.INSTANCE.invoke(XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large, dummyInstruments, null, z, function1, startRestartGroup, ((i2 << 9) & 57344) | 196614, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder$Companion$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit Carousel$lambda$0;
                                Carousel$lambda$0 = ProductIntroDetailInstrumentsCollectionViewHolder.Companion.Carousel$lambda$0(ProductIntroDetailInstrumentsCollectionViewHolder.Companion.this, singleCollection, onInstrumentClick, i, (Composer) obj, ((Integer) obj2).intValue());
                                return Carousel$lambda$0;
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            ScopeUpdateScope endRestartGroup2 = startRestartGroup.endRestartGroup();
            if (endRestartGroup2 != null) {
                endRestartGroup2.updateScope(new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder$Companion$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Carousel$lambda$1;
                        Carousel$lambda$1 = ProductIntroDetailInstrumentsCollectionViewHolder.Companion.Carousel$lambda$1(ProductIntroDetailInstrumentsCollectionViewHolder.Companion.this, singleCollection, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                        return Carousel$lambda$1;
                    }
                });
            }
        }

        public final void Content(final ProductIntro.InstrumentsCollection data, final Function1<? super String, Unit> onInstrumentClick, final Function0<Unit> onDiscoverClick, Composer composer, final int i) {
            int i2;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onInstrumentClick, "onInstrumentClick");
            Intrinsics.checkNotNullParameter(onDiscoverClick, "onDiscoverClick");
            Composer startRestartGroup = composer.startRestartGroup(1896933553);
            ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(data,onInstrumentClick,onDiscoverClick)73@3082L873:ProductIntroDetailInstrumentsCollectionViewHolder.kt#w3z8ub");
            if ((i & 6) == 0) {
                i2 = ((i & 8) == 0 ? startRestartGroup.changed(data) : startRestartGroup.changedInstance(data) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= startRestartGroup.changedInstance(onInstrumentClick) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= startRestartGroup.changedInstance(onDiscoverClick) ? 256 : 128;
            }
            if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1896933553, i2, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder.Companion.Content (ProductIntroDetailInstrumentsCollectionViewHolder.kt:73)");
                }
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -928004333, "C76@3211L7,85@3546L6,86@3612L10,78@3232L407,88@3652L51,89@3716L229:ProductIntroDetailInstrumentsCollectionViewHolder.kt#w3z8ub");
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SmithersContext smithersContext = (SmithersContext) consume;
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16683getProductIntroShareInvestingBrowseTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 10, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, 0, 0, 65528);
                startRestartGroup = startRestartGroup;
                ProductIntroDetailInstrumentsCollectionViewHolder.Companion.Carousel(data.getCollectionUIModel(), onInstrumentClick, startRestartGroup, (i2 & b.p) | 384);
                LinkSimpleKt.m12065LinkSimple64BRcE(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16682getProductIntroShareInvestingBrowseAllJxLJQgU(), new MfSParam[0]), columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0, null, null, null, null, false, onDiscoverClick, startRestartGroup, (i2 << 18) & 234881024, 252);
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
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailInstrumentsCollectionViewHolder$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$3;
                        Content$lambda$3 = ProductIntroDetailInstrumentsCollectionViewHolder.Companion.Content$lambda$3(ProductIntroDetailInstrumentsCollectionViewHolder.Companion.this, data, onInstrumentClick, onDiscoverClick, i, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$3;
                    }
                });
            }
        }
    }
}
